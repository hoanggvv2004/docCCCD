# Hệ Thống Quản Lý Người Dùng - Microservices Architecture

## 📚 Tổng Quan Dự Án

Hệ thống gồm 4 service chính:
1. **user-service** - Quản lý đăng nhập, đăng ký người dùng
2. **frontend-service** - Giao diện web chính
3. **mau-service** - Quản lý dữ liệu mẫu
4. **tkmau-service** - Quản lý thông tin kiếm tàu
5. **docCCCDbangvideo-service** - Quản lý video và tài liệu

## 🎯 Tính Năng User-Service

### ✅ Đã Hoàn Thành
- [x] Trang đăng nhập (Login)
- [x] Trang đăng ký (Register)
- [x] Trang chủ (Home) sau đăng nhập
- [x] Xác thực mật khẩu (Password Hashing - BCrypt)
- [x] Xác thực Email (Regex pattern matching)
- [x] Xác thực độ dài username/password
- [x] Xác thực trùng lặp username/email
- [x] Session management
- [x] Logout functionality

### 🔐 Verifications (Xác Thực) Trong Đăng Ký

```java
// Verification 1: Kiểm tra trường trống
✓ Username không trống
✓ Email không trống
✓ Password không trống

// Verification 2: Kiểm tra độ dài tối thiểu
✓ Username ≥ 3 ký tự
✓ Password ≥ 6 ký tự

// Verification 3: Kiểm tra định dạng
✓ Email phải hợp lệ (regex pattern)

// Verification 4: Kiểm tra xác nhận
✓ Password phải trùng khớp confirmPassword

// Verification 5: Kiểm tra trùng lặp
✓ Username chưa tồn tại
✓ Email chưa tồn tại
```

## 🏗️ Cấu Trúc Thư Mục

```
user-service/
├── src/main/
│   ├── java/com/example/user_service/
│   │   ├── config/
│   │   │   ├── SecurityConfig.java      # Cấu hình Spring Security
│   │   │   └── WebConfig.java           # Cấu hình Web & Password Encoder
│   │   │
│   │   ├── controller/
│   │   │   ├── AuthController.java      # Xử lý Login/Register
│   │   │   └── HomeController.java      # Xử lý trang Home
│   │   │
│   │   ├── dto/
│   │   │   ├── LoginRequest.java        # DTO cho login
│   │   │   ├── LoginResponse.java       # Response login
│   │   │   ├── RegisterRequest.java     # DTO cho register
│   │   │   └── RegisterResponse.java    # Response register
│   │   │
│   │   ├── model/
│   │   │   └── User.java                # Entity User
│   │   │
│   │   ├── repository/
│   │   │   └── UserRepository.java      # JPA Repository
│   │   │
│   │   ├── service/
│   │   │   └── UserService.java         # Business Logic
│   │   │
│   │   └── UserServiceApplication.java
│   │
│   ├── resources/
│   │   ├── application.properties
│   │   ├── db/
│   │   │   └── schema.sql
│   │   ├── static/
│   │   └── templates/
│   │
│   └── webapp/WEB-INF/views/
│       ├── login.jsp                    # Form đăng nhập
│       ├── register.jsp                 # Form đăng ký
│       └── home.jsp                     # Trang chủ
│
├── pom.xml
├── SETUP.md                             # Hướng dẫn thiết lập
└── README.md                            # File này
```

## 🗄️ Database Schema

```sql
CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,      -- Hashed with BCrypt
    full_name VARCHAR(100),
    phone_number VARCHAR(20),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_username (username),
    INDEX idx_email (email)
);
```

## 🌐 REST Endpoints & Pages

### Public Endpoints (Không cần đăng nhập)
| Method | URL | Mô Tả |
|--------|-----|-------|
| GET | `/auth/login` | Trang đăng nhập |
| POST | `/auth/login` | Xử lý đăng nhập |
| GET | `/auth/register` | Trang đăng ký |
| POST | `/auth/register` | Xử lý đăng ký |
| GET | `/auth/logout` | Đăng xuất |

### Protected Endpoints (Cần đăng nhập)
| Method | URL | Mô Tả |
|--------|-----|-------|
| GET | `/` | Redirect đến `/home` |
| GET | `/home` | Trang chủ |

## 📊 Authentication Flow

```
┌─────────────────────────────────────────────────────────────┐
│                   REGISTER FLOW                             │
├─────────────────────────────────────────────────────────────┤
│ 1. User → GET /auth/register (Hiển thị form)               │
│ 2. User → POST /auth/register (Gửi dữ liệu)               │
│ 3. System → Verify (7 kiểm tra)                            │
│ 4. Success → User saved, redirect /auth/login              │
│ 5. Error → Show error message, stay on form                │
└─────────────────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────────────────┐
│                   LOGIN FLOW                                │
├─────────────────────────────────────────────────────────────┤
│ 1. User → GET /auth/login (Hiển thị form)                  │
│ 2. User → POST /auth/login (Gửi username + password)       │
│ 3. System → Find user by username                          │
│ 4. System → Verify password (BCrypt)                       │
│ 5. Success → Create session, redirect /home                │
│ 6. Error → Show error message, stay on login page          │
│ 7. Home → Display user info from session                   │
│ 8. Logout → Invalidate session, redirect /auth/login       │
└─────────────────────────────────────────────────────────────┘
```

## 🔧 Công Nghệ Sử Dụng

```
Framework:      Spring Boot 4.0.6
Language:       Java 17
Database:       MySQL 8.0+
ORM:            JPA/Hibernate
Security:       Spring Security
Encoding:       BCryptPasswordEncoder
View:           JSP
Build:          Maven 3.6+
Logging:        SLF4J (built-in)
```

## 📝 Application Properties

```properties
# Application Name
spring.application.name=user-service

# Database Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/user_db
spring.datasource.username=root
spring.datasource.password=your_password
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# JPA/Hibernate Configuration
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect

# View Configuration (JSP)
spring.mvc.view.prefix=/WEB-INF/views/
spring.mvc.view.suffix=.jsp
```

## 🚀 Quick Start

### Bước 1: Setup Database
```bash
mysql -u root -p < src/main/resources/db/schema.sql
```

### Bước 2: Cấu hình Properties
```bash
# Sửa src/main/resources/application.properties
spring.datasource.password=YOUR_PASSWORD
```

### Bước 3: Build & Run
```bash
mvn clean install
mvn spring-boot:run
```

### Bước 4: Truy cập Ứng Dụng
```
http://localhost:8080/auth/register  → Đăng ký tài khoản
http://localhost:8080/auth/login     → Đăng nhập
http://localhost:8080/home           → Trang chủ (sau đăng nhập)
```

## 🧪 Testing Scenarios

### Scenario 1: Đăng Ký Thành Công
```
Input: 
  - Username: john_doe
  - Email: john@example.com
  - Password: password123
  - ConfirmPassword: password123
  
Expected: Redirect to /auth/login with success message
```

### Scenario 2: Email Không Hợp Lệ
```
Input:
  - Username: user123
  - Email: invalid-email
  - Password: password123
  
Expected: Error message "Email không hợp lệ"
```

### Scenario 3: Username Trùng Lặp
```
Input:
  - Username: john_doe (đã tồn tại)
  - Email: new@example.com
  - Password: password123
  
Expected: Error message "Tên đăng nhập đã được sử dụng"
```

### Scenario 4: Đăng Nhập Thành Công
```
Input:
  - Username: john_doe
  - Password: password123
  
Expected: 
  - Session created
  - Redirect to /home
  - Display user info
```

### Scenario 5: Đăng Nhập Thất Bại
```
Input:
  - Username: john_doe
  - Password: wrong_password
  
Expected: Error message "Tên đăng nhập hoặc mật khẩu không chính xác"
```

## 🔒 Security Features

✅ Password Hashing (BCryptPasswordEncoder)
✅ Email Validation (Regex pattern)
✅ Session Management
✅ CSRF Protection (Spring Security)
✅ Input Validation
✅ Unique constraints (Username, Email)
✅ SQL Injection prevention (JPA PreparedStatement)

## 📈 Future Enhancements

- [ ] Email verification (OTP)
- [ ] Two-factor authentication (2FA)
- [ ] Password reset functionality
- [ ] User profile update
- [ ] Password change
- [ ] Role-based access control (RBAC)
- [ ] Social login (Google, Facebook)
- [ ] JWT token-based authentication (for APIs)
- [ ] Redis session storage
- [ ] User activity logging

## 🤝 Integration with Other Services

```
Frontend-Service
    ↓
User-Service (Authentication)
    ↓
Database (MySQL)

Mau-Service (uses User-Service for auth)
Tkmau-Service (uses User-Service for auth)
DocCCCDbangvideo-Service (uses User-Service for auth)
```

## 📞 Support & Documentation

Xem file [SETUP.md](./SETUP.md) để biết hướng dẫn chi tiết.

---
**Last Updated**: 2026-05-06
**Version**: 1.0.0
