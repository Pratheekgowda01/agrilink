// ============================================
// AgriLink - Payment JavaScript
// Razorpay Integration Helper
// ============================================

/**
 * Full Razorpay payment flow:
 * 1. Create order on backend → get razorpayOrderId
 * 2. Open Razorpay checkout modal
 * 3. On success → verify signature on backend
 * 4. On failure → record failure, show retry
 */

async function startRazorpayPayment(orderId, onSuccess, onFailure) {
  // Step 1: Create payment session
  const sessionData = await apiCall('/payment/create', 'POST', { orderId });
  if (!sessionData || !sessionData.success) {
    if (onFailure) onFailure(sessionData?.message || 'Failed to create payment session');
    return;
  }

  const session = sessionData.data;
  const user = getUser();

  // Step 2: Open Razorpay
  const options = {
    key: session.keyId,
    amount: session.amount,          // already in paise
    currency: session.currency,
    name: 'AgriLink',
    description: session.description,
    order_id: session.razorpayOrderId,
    image: 'data:image/svg+xml,<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 100 100"><text y=".9em" font-size="90">🌱</text></svg>',
    prefill: {
      name: session.buyerName || user?.fullName || '',
      email: session.buyerEmail || user?.email || '',
      contact: session.buyerPhone || ''
    },
    theme: { color: '#1a6b3c' },
    handler: async (response) => {
      // Step 3: Verify on backend
      const verifyData = await apiCall('/payment/verify', 'POST', {
        razorpayPaymentId: response.razorpay_payment_id,
        razorpayOrderId:   response.razorpay_order_id,
        razorpaySignature: response.razorpay_signature,
        orderId: String(orderId)
      });
      if (verifyData && verifyData.success) {
        if (onSuccess) onSuccess(verifyData.data);
      } else {
        if (onFailure) onFailure(verifyData?.message || 'Verification failed');
      }
    }
  };

  try {
    const rzp = new Razorpay(options);
    rzp.on('payment.failed', async (resp) => {
      await apiCall('/payment/failure', 'POST', {
        orderId: String(orderId),
        razorpayOrderId: session.razorpayOrderId,
        reason: resp.error?.description || 'Payment failed'
      });
      if (onFailure) onFailure(resp.error?.description || 'Payment failed');
    });
    rzp.open();
  } catch (e) {
    // Razorpay SDK not loaded — demo mode
    console.warn('Razorpay SDK not available, using demo mode');
    await demoPayment(orderId, session, onSuccess, onFailure);
  }
}

// Demo payment for development (no real Razorpay key)
async function demoPayment(orderId, session, onSuccess, onFailure) {
  await new Promise(r => setTimeout(r, 1200));
  const data = await apiCall('/payment/verify', 'POST', {
    razorpayPaymentId: 'pay_DEMO_' + Date.now(),
    razorpayOrderId: session.razorpayOrderId,
    razorpaySignature: '',
    orderId: String(orderId)
  });
  if (data && data.success) {
    if (onSuccess) onSuccess(data.data);
  } else {
    if (onFailure) onFailure(data?.message || 'Demo payment failed');
  }
}
