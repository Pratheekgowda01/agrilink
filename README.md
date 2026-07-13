# 🌱 AgriLink - AI-Powered Agriculture Marketplace

A complete Java Full Stack Agriculture Marketplace platform where farmers can directly sell fruits, vegetables, grains, seeds, and organic products to buyers without middlemen.

---

## 🚀 Tech Stack

| Layer | Technology |
|-------|-----------|
| Frontend | HTML5, CSS3, JavaScript, Bootstrap 5, Chart.js |
| Backend | Java 17, Spring Boot 3.2, Spring Security, JWT |
| Database | MySQL 8 |
| Build Tool | Maven |
| Email | JavaMailSender (Gmail SMTP) |
| Payment | Razorpay |
| PDF | iText 5 |
| Auth | JWT (JJWT 0.11.5) |

---

## 📁 Project Structure

```
agrilink/
├── backend/                    # Spring Boot Application
│   ├── src/main/java/com/agrilink/
│   │   ├── controller/         # REST API Controllers
│   │   ├── service/            # Business Logic
│   │   ├── repository/         # JPA Repositories
│   │   ├── entity/             # JPA Entities
│   │   ├── dto/                # Data Transfer Objects
│   │   ├── security/           # JWT + Spring Security
│   │   ├── config/             # App Configuration
│   │   └── util/               # Global Exception Handler
│   ├── src/main/resources/
│   │   └── application.properties
│   └── pom.xml
├── frontend/
│   ├── assets/
│   │   ├── css/                # Stylesheets
│   │   └── js/                 # JavaScript files
│   └── pages/                  # HTML Pages
├── database/
│   ├── agrilink.sql            # Schema
│   └── sample-data.sql         # Sample data
└── README.md
```

---

## ⚙️ Setup Instructions

### Prerequisites
- Java 17+
- MySQL 8+
- Maven 3.8+
- Node.js (optional, for live server)

### 1. Database Setup
```sql
-- Run in MySQL Workbench or CLI
source database/agrilink.sql;
source database/sample-data.sql;
```

### 2. Backend Configuration
Edit `backend/src/main/resources/application.properties`:
```properties
spring.datasource.username=your_mysql_username
spring.datasource.password=your_mysql_password
spring.mail.username=your_gmail@gmail.com
spring.mail.password=your_gmail_app_password
razorpay.key.id=your_razorpay_key
razorpay.key.secret=your_razorpay_secret
```

### 3. Run Backend
```bash
cd backend
mvn spring-boot:run
```
Backend starts at: `http://localhost:8080`

### 4. Run Frontend
Open `frontend/pages/index.html` in browser, or use VS Code Live Server.

---

## 🔑 Demo Credentials

| Role | Email | Password |
|------|-------|----------|
| Admin | admin@agrilink.com | Farmer@1234 |
| Farmer | rajesh@farmer.com | Farmer@1234 |
| Buyer | amit@buyer.com | Farmer@1234 |

---

## 📡 API Endpoints

### Authentication
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/auth/register` | Register user |
| POST | `/api/auth/login` | Login |
| POST | `/api/auth/forgot-password` | Send OTP |
| POST | `/api/auth/reset-password` | Reset password |

### Products
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/products/all` | Get all products |
| GET | `/api/products/filter` | Filter products |
| GET | `/api/products/{id}` | Get product by ID |
| POST | `/api/products/add` | Add product (Farmer) |
| PUT | `/api/products/update/{id}` | Update product (Farmer) |
| DELETE | `/api/products/delete/{id}` | Delete product (Farmer) |

### Orders
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/orders/create` | Place order (Buyer) |
| GET | `/api/orders/history` | Order history (Buyer) |
| GET | `/api/orders/{id}/track` | Track order |
| POST | `/api/orders/{id}/verify-otp` | Verify delivery OTP |
| PUT | `/api/orders/{id}/status` | Update status (Farmer/Admin) |

### Payment
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/payment/create` | Create payment session |
| POST | `/api/payment/verify` | Verify payment |

### Admin
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/admin/dashboard` | Dashboard stats |
| GET | `/api/admin/users` | All users |
| PUT | `/api/admin/farmers/{id}/approve` | Approve farmer |
| PUT | `/api/admin/products/{id}/suspend` | Suspend product |

---

## ✨ Key Features

- ✅ JWT Authentication with role-based access (Farmer/Buyer/Admin)
- ✅ Farmer registration with admin approval workflow
- ✅ Product management with image upload (up to 5 images)
- ✅ Smart product search and filtering
- ✅ Cart and Wishlist management
- ✅ Razorpay payment integration
- ✅ OTP-based delivery verification
- ✅ PDF Invoice generation (iText)
- ✅ Email notifications (JavaMailSender)
- ✅ Analytics dashboards with Chart.js
- ✅ Admin panel with fraud detection
- ✅ Responsive green-themed UI with glassmorphism
- ✅ Delivery tracking timeline

---

## 🎨 UI Theme

- **Primary**: Dark Green (#1a6b3c)
- **Accent**: Emerald Green (#4caf50)
- **Background**: Off-White (#f8fdf9)
- **Effects**: Glassmorphism, Gradient buttons, Animated cards

---

## 📄 License

© 2024 AgriLink. All rights reserved.
Supporting Farmers, Feeding India 🇮🇳
