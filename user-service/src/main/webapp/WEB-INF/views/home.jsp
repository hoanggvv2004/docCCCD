<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Trang Chủ</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
        }

        .navbar {
            background: rgba(0, 0, 0, 0.2);
            padding: 20px 40px;
            display: flex;
            justify-content: space-between;
            align-items: center;
            backdrop-filter: blur(10px);
        }

        .navbar h2 {
            color: white;
            font-size: 24px;
        }

        .navbar-right {
            display: flex;
            gap: 20px;
            align-items: center;
        }

        .user-info {
            color: white;
        }

        .user-info p {
            margin: 3px 0;
            font-size: 14px;
        }

        .logout-btn {
            background: #ff4757;
            color: white;
            border: none;
            padding: 10px 20px;
            border-radius: 5px;
            cursor: pointer;
            font-weight: 600;
            transition: background 0.3s;
        }

        .logout-btn:hover {
            background: #ff3838;
        }

        .container {
            max-width: 1000px;
            margin: 50px auto;
            padding: 40px;
            background: white;
            border-radius: 10px;
            box-shadow: 0 10px 25px rgba(0, 0, 0, 0.2);
        }

        h1 {
            color: #333;
            margin-bottom: 20px;
            font-size: 32px;
        }

        .welcome-message {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            padding: 20px;
            border-radius: 5px;
            margin-bottom: 30px;
            font-size: 18px;
        }

        .info-card {
            background: #f8f9fa;
            padding: 20px;
            border-radius: 5px;
            margin-bottom: 20px;
            border-left: 4px solid #667eea;
        }

        .info-card h3 {
            color: #667eea;
            margin-bottom: 10px;
        }

        .info-card p {
            color: #555;
            margin: 8px 0;
        }

        .footer {
            text-align: center;
            margin-top: 30px;
            color: #999;
            font-size: 14px;
        }
    </style>
</head>
<body>
    <div class="navbar">
        <h2>Hệ Thống Quản Lý Người Dùng</h2>
        <div class="navbar-right">
            <div class="user-info">
                <p><strong>Người dùng:</strong> <%= request.getSession().getAttribute("fullName") != null ? request.getSession().getAttribute("fullName") : request.getSession().getAttribute("username") %></p>
                <p><strong>Email:</strong> <%= request.getSession().getAttribute("email") %></p>
            </div>
            <form action="/auth/logout" method="GET" style="margin: 0;">
                <button type="submit" class="logout-btn">Đăng Xuất</button>
            </form>
        </div>
    </div>

    <div class="container">
        <h1>Chào mừng, <%= request.getSession().getAttribute("fullName") != null ? request.getSession().getAttribute("fullName") : request.getSession().getAttribute("username") %>!</h1>

        <div class="welcome-message">
            Bạn đã đăng nhập thành công vào hệ thống. Đây là trang chủ của bạn.
        </div>

        <div class="info-card">
            <h3>Thông Tin Tài Khoản</h3>
            <p><strong>Tên Đăng Nhập:</strong> <%= request.getSession().getAttribute("username") %></p>
            <p><strong>Email:</strong> <%= request.getSession().getAttribute("email") %></p>
            <p><strong>Họ Tên:</strong> <%= request.getSession().getAttribute("fullName") != null ? request.getSession().getAttribute("fullName") : "Chưa cập nhật" %></p>
        </div>

        <div class="info-card">
            <h3>Các Chức Năng Hiện Có</h3>
            <p>✓ Đăng nhập và đăng ký tài khoản</p>
            <p>✓ Xem thông tin cá nhân</p>
            <p>✓ Đăng xuất an toàn</p>
        </div>

        <div class="footer">
            <p>&copy; 2026 Hệ Thống Quản Lý Người Dùng. Tất cả quyền được bảo lưu.</p>
        </div>
    </div>
</body>
</html>
