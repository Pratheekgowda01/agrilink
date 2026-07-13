package com.agrilink.service;

import com.agrilink.entity.Notification;
import com.agrilink.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.MailException;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmailService {

    private final JavaMailSender mailSender;
    private final NotificationRepository notificationRepository;

    @Async
    public void sendRegistrationEmail(String to, String name) {
        String subject = "Welcome to AgriLink - Registration Successful!";
        String body = buildRegistrationEmailBody(name);
        sendEmail(to, subject, body, Notification.NotificationEvent.REGISTRATION);
    }

    @Async
    public void sendPasswordResetOtp(String to, String name, String otp) {
        String subject = "AgriLink - Password Reset OTP";
        String body = buildOtpEmailBody(name, otp, "Password Reset", 10);
        sendEmail(to, subject, body, Notification.NotificationEvent.PASSWORD_RESET);
    }

    @Async
    public void sendOrderConfirmation(String to, String name, String orderNumber, Double amount) {
        String subject = "AgriLink - Order Confirmed #" + orderNumber;
        String body = buildOrderConfirmationBody(name, orderNumber, amount);
        sendEmail(to, subject, body, Notification.NotificationEvent.ORDER_CONFIRMATION);
    }

    @Async
    public void sendNewOrderAlert(String to, String farmerName, String orderNumber) {
        String subject = "AgriLink - New Order Received #" + orderNumber;
        String body = buildNewOrderAlertBody(farmerName, orderNumber);
        sendEmail(to, subject, body, Notification.NotificationEvent.NEW_ORDER_ALERT);
    }

    @Async
    public void sendPaymentSuccess(String to, String name, String orderNumber, Double amount) {
        String subject = "AgriLink - Payment Successful #" + orderNumber;
        String body = buildPaymentSuccessBody(name, orderNumber, amount);
        sendEmail(to, subject, body, Notification.NotificationEvent.PAYMENT_SUCCESS);
    }

    @Async
    public void sendDeliveryOtp(String to, String name, String otp, String orderNumber) {
        String subject = "AgriLink - Delivery OTP for Order #" + orderNumber;
        String body = buildDeliveryOtpBody(name, otp, orderNumber);
        sendEmail(to, subject, body, Notification.NotificationEvent.DELIVERY_STATUS_CHANGE);
    }

    @Async
    public void sendFarmerApproval(String to, String farmerName) {
        String subject = "AgriLink - Your Farmer Account is Approved!";
        String body = buildFarmerApprovalBody(farmerName);
        sendEmail(to, subject, body, Notification.NotificationEvent.FARMER_APPROVAL);
    }

    @Async
    public void sendFarmerRejection(String to, String farmerName, String reason) {
        String subject = "AgriLink - Farmer Account Application Update";
        String body = buildFarmerRejectionBody(farmerName, reason);
        sendEmail(to, subject, body, Notification.NotificationEvent.PRODUCT_REJECTION);
    }

    @Async
    public void sendDeliveryStatusUpdate(String to, String name, String orderNumber, String status) {
        String subject = "AgriLink - Order #" + orderNumber + " Status Update";
        String body = buildDeliveryStatusBody(name, orderNumber, status);
        sendEmail(to, subject, body, Notification.NotificationEvent.DELIVERY_STATUS_CHANGE);
    }

    private void sendEmail(String to, String subject, String body, Notification.NotificationEvent event) {
        Notification notification = Notification.builder()
                .recipientEmail(to)
                .eventType(event)
                .subject(subject)
                .body(body)
                .deliveryStatus(Notification.DeliveryStatus.PENDING)
                .build();
        notification = notificationRepository.save(notification);

        int maxRetries = 3;
        int attempt = 0;
        long delay = 1000;

        while (attempt < maxRetries) {
            try {
                MimeMessage message = mailSender.createMimeMessage();
                MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
                helper.setTo(to);
                helper.setSubject(subject);
                helper.setText(body, true);
                helper.setFrom("agriglow8@gmail.com");
                mailSender.send(message);

                notification.setDeliveryStatus(Notification.DeliveryStatus.SENT);
                notification.setSentAt(LocalDateTime.now());
                notificationRepository.save(notification);
                return;
            } catch (MessagingException | MailException e) {
                attempt++;
                notification.setRetryCount(attempt);
                notification.setErrorMessage(e.getMessage());
                notificationRepository.save(notification);
                log.warn("Email send attempt {} failed for {}: {}", attempt, to, e.getMessage());

                if (attempt < maxRetries) {
                    try { Thread.sleep(delay); } catch (InterruptedException ie) { Thread.currentThread().interrupt(); }
                    delay *= 2;
                }
            }
        }

        notification.setDeliveryStatus(Notification.DeliveryStatus.FAILED);
        notificationRepository.save(notification);
        log.error("Failed to send email to {} after {} attempts", to, maxRetries);
    }

    // ===== Email Body Builders =====

    private String buildRegistrationEmailBody(String name) {
        return "<html><body style='font-family:Arial,sans-serif;background:#f4f4f4;padding:20px'>" +
               "<div style='max-width:600px;margin:auto;background:white;border-radius:10px;overflow:hidden'>" +
               "<div style='background:linear-gradient(135deg,#1a6b3c,#2d9e5f);padding:30px;text-align:center'>" +
               "<h1 style='color:white;margin:0'>🌱 AgriLink</h1>" +
               "<p style='color:#c8f5d8;margin:5px 0'>AI-Powered Agriculture Marketplace</p></div>" +
               "<div style='padding:30px'>" +
               "<h2 style='color:#1a6b3c'>Welcome, " + name + "!</h2>" +
               "<p>Your account has been successfully created on AgriLink.</p>" +
               "<p>You can now access the marketplace and start your journey.</p>" +
               "<a href='http://localhost:8080' style='background:#2d9e5f;color:white;padding:12px 24px;" +
               "border-radius:6px;text-decoration:none;display:inline-block;margin-top:15px'>Visit AgriLink</a>" +
               "</div><div style='background:#f9f9f9;padding:15px;text-align:center;color:#888;font-size:12px'>" +
               "© 2024 AgriLink. All rights reserved.</div></div></body></html>";
    }

    private String buildOtpEmailBody(String name, String otp, String purpose, int validMinutes) {
        return "<html><body style='font-family:Arial,sans-serif;background:#f4f4f4;padding:20px'>" +
               "<div style='max-width:600px;margin:auto;background:white;border-radius:10px;overflow:hidden'>" +
               "<div style='background:linear-gradient(135deg,#1a6b3c,#2d9e5f);padding:30px;text-align:center'>" +
               "<h1 style='color:white;margin:0'>🌱 AgriLink</h1></div>" +
               "<div style='padding:30px'>" +
               "<h2 style='color:#1a6b3c'>" + purpose + " OTP</h2>" +
               "<p>Hello " + name + ", your OTP is:</p>" +
               "<div style='background:#f0faf5;border:2px dashed #2d9e5f;border-radius:8px;padding:20px;" +
               "text-align:center;margin:20px 0'>" +
               "<span style='font-size:36px;font-weight:bold;color:#1a6b3c;letter-spacing:8px'>" + otp + "</span></div>" +
               "<p style='color:#e74c3c'>⚠️ This OTP is valid for " + validMinutes + " minutes only.</p>" +
               "<p>Do not share this OTP with anyone.</p>" +
               "</div></div></body></html>";
    }

    private String buildOrderConfirmationBody(String name, String orderNumber, Double amount) {
        return "<html><body style='font-family:Arial,sans-serif;background:#f4f4f4;padding:20px'>" +
               "<div style='max-width:600px;margin:auto;background:white;border-radius:10px;overflow:hidden'>" +
               "<div style='background:linear-gradient(135deg,#1a6b3c,#2d9e5f);padding:30px;text-align:center'>" +
               "<h1 style='color:white;margin:0'>🌱 AgriLink</h1></div>" +
               "<div style='padding:30px'>" +
               "<h2 style='color:#1a6b3c'>Order Confirmed! ✅</h2>" +
               "<p>Hello " + name + ", your order has been placed successfully.</p>" +
               "<table style='width:100%;border-collapse:collapse;margin:20px 0'>" +
               "<tr><td style='padding:8px;border-bottom:1px solid #eee'><strong>Order Number:</strong></td>" +
               "<td style='padding:8px;border-bottom:1px solid #eee'>#" + orderNumber + "</td></tr>" +
               "<tr><td style='padding:8px'><strong>Total Amount:</strong></td>" +
               "<td style='padding:8px;color:#1a6b3c;font-weight:bold'>₹" + String.format("%.2f", amount) + "</td></tr>" +
               "</table></div></div></body></html>";
    }

    private String buildNewOrderAlertBody(String farmerName, String orderNumber) {
        return "<html><body style='font-family:Arial,sans-serif;background:#f4f4f4;padding:20px'>" +
               "<div style='max-width:600px;margin:auto;background:white;border-radius:10px;overflow:hidden'>" +
               "<div style='background:linear-gradient(135deg,#1a6b3c,#2d9e5f);padding:30px;text-align:center'>" +
               "<h1 style='color:white;margin:0'>🌱 AgriLink</h1></div>" +
               "<div style='padding:30px'>" +
               "<h2 style='color:#1a6b3c'>New Order Received! 🎉</h2>" +
               "<p>Hello " + farmerName + ", you have received a new order <strong>#" + orderNumber + "</strong>.</p>" +
               "<p>Please log in to your dashboard to accept or manage this order.</p>" +
               "</div></div></body></html>";
    }

    private String buildPaymentSuccessBody(String name, String orderNumber, Double amount) {
        return "<html><body style='font-family:Arial,sans-serif;background:#f4f4f4;padding:20px'>" +
               "<div style='max-width:600px;margin:auto;background:white;border-radius:10px;overflow:hidden'>" +
               "<div style='background:linear-gradient(135deg,#1a6b3c,#2d9e5f);padding:30px;text-align:center'>" +
               "<h1 style='color:white;margin:0'>🌱 AgriLink</h1></div>" +
               "<div style='padding:30px'>" +
               "<h2 style='color:#1a6b3c'>Payment Successful! 💳</h2>" +
               "<p>Hello " + name + ", your payment of <strong>₹" + String.format("%.2f", amount) +
               "</strong> for order <strong>#" + orderNumber + "</strong> was successful.</p>" +
               "<p>Your invoice has been sent separately.</p>" +
               "</div></div></body></html>";
    }

    private String buildDeliveryOtpBody(String name, String otp, String orderNumber) {
        return "<html><body style='font-family:Arial,sans-serif;background:#f4f4f4;padding:20px'>" +
               "<div style='max-width:600px;margin:auto;background:white;border-radius:10px;overflow:hidden'>" +
               "<div style='background:linear-gradient(135deg,#1a6b3c,#2d9e5f);padding:30px;text-align:center'>" +
               "<h1 style='color:white;margin:0'>🌱 AgriLink</h1></div>" +
               "<div style='padding:30px'>" +
               "<h2 style='color:#1a6b3c'>Delivery OTP for Order #" + orderNumber + "</h2>" +
               "<p>Hello " + name + ", your order is out for delivery!</p>" +
               "<p>Share this OTP with the delivery agent to confirm receipt:</p>" +
               "<div style='background:#f0faf5;border:2px dashed #2d9e5f;border-radius:8px;padding:20px;" +
               "text-align:center;margin:20px 0'>" +
               "<span style='font-size:36px;font-weight:bold;color:#1a6b3c;letter-spacing:8px'>" + otp + "</span></div>" +
               "<p style='color:#e74c3c'>⚠️ Valid for 48 hours. Do NOT share with anyone other than the delivery agent.</p>" +
               "</div></div></body></html>";
    }

    private String buildFarmerApprovalBody(String farmerName) {
        return "<html><body style='font-family:Arial,sans-serif;background:#f4f4f4;padding:20px'>" +
               "<div style='max-width:600px;margin:auto;background:white;border-radius:10px;overflow:hidden'>" +
               "<div style='background:linear-gradient(135deg,#1a6b3c,#2d9e5f);padding:30px;text-align:center'>" +
               "<h1 style='color:white;margin:0'>🌱 AgriLink</h1></div>" +
               "<div style='padding:30px'>" +
               "<h2 style='color:#1a6b3c'>Congratulations! Your Account is Approved ✅</h2>" +
               "<p>Hello " + farmerName + ", your farmer account has been approved by our admin team.</p>" +
               "<p>You can now start listing your products on the AgriLink marketplace!</p>" +
               "</div></div></body></html>";
    }

    private String buildFarmerRejectionBody(String farmerName, String reason) {
        return "<html><body style='font-family:Arial,sans-serif;background:#f4f4f4;padding:20px'>" +
               "<div style='max-width:600px;margin:auto;background:white;border-radius:10px;overflow:hidden'>" +
               "<div style='background:linear-gradient(135deg,#1a6b3c,#2d9e5f);padding:30px;text-align:center'>" +
               "<h1 style='color:white;margin:0'>🌱 AgriLink</h1></div>" +
               "<div style='padding:30px'>" +
               "<h2 style='color:#e74c3c'>Application Update</h2>" +
               "<p>Hello " + farmerName + ", unfortunately your farmer account application was not approved.</p>" +
               "<p><strong>Reason:</strong> " + reason + "</p>" +
               "<p>Please contact support for more information.</p>" +
               "</div></div></body></html>";
    }

    private String buildDeliveryStatusBody(String name, String orderNumber, String status) {
        return "<html><body style='font-family:Arial,sans-serif;background:#f4f4f4;padding:20px'>" +
               "<div style='max-width:600px;margin:auto;background:white;border-radius:10px;overflow:hidden'>" +
               "<div style='background:linear-gradient(135deg,#1a6b3c,#2d9e5f);padding:30px;text-align:center'>" +
               "<h1 style='color:white;margin:0'>🌱 AgriLink</h1></div>" +
               "<div style='padding:30px'>" +
               "<h2 style='color:#1a6b3c'>Order Status Update 📦</h2>" +
               "<p>Hello " + name + ", your order <strong>#" + orderNumber +
               "</strong> status has been updated to: <strong style='color:#1a6b3c'>" + status + "</strong></p>" +
               "</div></div></body></html>";
    }
}
