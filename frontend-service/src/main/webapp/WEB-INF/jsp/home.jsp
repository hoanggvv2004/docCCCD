<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="vi">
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
            font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', 'Helvetica Neue', sans-serif;
            background: #f5f5f5;
            color: #333;
        }

        .navbar {
            background: #fff;
            border-bottom: 1px solid #e0e0e0;
            padding: 16px 40px;
            display: flex;
            justify-content: space-between;
            align-items: center;
        }

        .navbar-left {
            font-size: 18px;
            font-weight: 600;
            color: #333;
        }

        .navbar-right {
            display: flex;
            align-items: center;
            gap: 24px;
        }

        .user-info {
            display: flex;
            flex-direction: column;
            align-items: flex-end;
            font-size: 13px;
            line-height: 1.5;
            color: #666;
        }

        .user-name {
            color: #333;
            font-weight: 600;
        }

        .logout-btn {
            display: inline-block;
            background: #0066cc;
            color: white;
            border: none;
            padding: 8px 16px;
            text-decoration: none;
            font-weight: 600;
            font-size: 13px;
            border-radius: 4px;
            cursor: pointer;
            transition: background-color 0.2s;
        }

        .logout-btn:hover {
            background: #0052a3;
        }

        .container {
            max-width: 1000px;
            margin: 40px auto;
            padding: 0 20px;
        }

        .panel {
            border: 1px solid #e0e0e0;
            background: #fff;
            padding: 32px;
            margin-bottom: 24px;
        }

        h1 {
            font-size: 28px;
            margin-bottom: 24px;
            color: #333;
            font-weight: 600;
        }

        .lead {
            font-size: 15px;
            color: #666;
            line-height: 1.8;
            margin-bottom: 20px;
        }

        .section-title {
            font-size: 16px;
            margin-bottom: 16px;
            color: #333;
            font-weight: 600;
        }

        ul {
            padding-left: 20px;
            line-height: 1.9;
            font-size: 14px;
        }

        .link-row {
            margin-top: 24px;
            display: flex;
            gap: 16px;
            justify-content: center;
        }

        .btn-link {
            background: #0066cc;
            color: white;
            text-decoration: none;
            font-weight: 600;
            padding: 12px 24px;
            border-radius: 4px;
            display: inline-block;
            transition: background-color 0.2s;
            font-size: 14px;
        }

        .btn-link:hover {
            background-color: #0052a3;
        }
    </style>
</head>
<body>
    <div class="navbar">
        <div class="navbar-left">Hệ Thống Quản Lý</div>
        <div class="navbar-right">
            <div class="user-info">
                <span class="user-name"><%= request.getAttribute("displayName") %></span>
                <span><%= request.getAttribute("email") %></span>
            </div>
            <a href="/auth/logout" class="logout-btn">Đăng Xuất</a>
        </div>
    </div>

    <div class="container">
        <div class="panel">
            <div class="section-title">Chức Năng</div>
            <div class="link-row">
                <a href="/templates" class="btn-link">Quản Lý Mẫu</a>
                <a href="/templates/stats" class="btn-link">Xem Thống Kê</a>
                <a href="#" class="btn-link">Cài Đặt</a>
            </div>
        </div>
    </div>
</body>
</html>
