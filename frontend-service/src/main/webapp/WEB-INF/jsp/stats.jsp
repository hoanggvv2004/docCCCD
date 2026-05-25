<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.example.frontend_service.dto.TemplateStatsDto" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <title>Tổng quan thống kê mẫu</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/app.css">
</head>
<body>
<%
    TemplateStatsDto summary = (TemplateStatsDto) request.getAttribute("summary");
    String errorMessage = (String) request.getAttribute("errorMessage");
%>

<div class="container">
    <div class="page-header">
        <h1>Tổng quan thống kê mẫu nhận dạng</h1>
        <div class="header-actions">
            <a class="button ghost" href="<%= request.getContextPath() %>/">Trang chủ</a>
            <a class="button ghost" href="<%= request.getContextPath() %>/templates">Danh sách mẫu</a>
        </div>
    </div>

    <% if (errorMessage != null && !errorMessage.isBlank()) { %>
        <div class="error-box"><%= errorMessage %></div>
    <% } %>

    <% if (summary != null) {
        Number totalFieldCount = summary.getMetrics() != null ? summary.getMetrics().get("totalFieldCount") : 0;
        Number averageFields = summary.getMetrics() != null ? summary.getMetrics().get("averageFieldsPerTemplate") : 0;
    %>
    <div class="stats-grid" style="margin-bottom:12px;">
    <div class="card">
        <h2 class="stat-title">Số lượng mẫu</h2>
        <p class="stat-value"><%= summary.getTemplateCount() %></p>
        <p class="small muted">mẫu hiện có</p>
    </div>
    <div class="card">
        <h2 class="stat-title">Tổng số trường dữ liệu</h2>
        <p class="stat-value"><%= totalFieldCount != null ? totalFieldCount : 0 %></p>
        <p class="small muted">trường đã cấu hình</p>
    </div>
    <div class="card">
        <h2 class="stat-title">Trung bình trường / mẫu</h2>
        <p class="stat-value"><%= averageFields != null ? averageFields : 0 %></p>
        <p class="small muted">trên mỗi mẫu</p>
    </div>
</div>
    <% } %>

<div class="card">
    <h2 style="margin-top:0;">Điều hướng thống kê chi tiết</h2>
    <p>Chọn loại thống kê bạn muốn xem ở màn hình riêng.</p>
    <div class="header-actions">
        <a class="button secondary" href="<%= request.getContextPath() %>/templates/stats/time">Thống kê theo thời gian</a>
        <a class="button secondary" href="<%= request.getContextPath() %>/templates/stats/search">Tìm kiếm và lọc mẫu</a>
    </div>
</div>
</div>
</body>
</html>
