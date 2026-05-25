<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.Map" %>
<%@ page import="com.example.frontend_service.dto.TemplateTimeStatsDto" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <title>Thống kê theo thời gian</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/app.css">
</head>
<body>
<%
    TemplateTimeStatsDto timeStats = (TemplateTimeStatsDto) request.getAttribute("timeStats");
    String period = (String) request.getAttribute("period");
    String errorMessage = (String) request.getAttribute("errorMessage");
    if (period == null || period.isBlank()) {
        period = "day";
    }
%>

<div class="container">
    <div class="page-header">
        <h1>Thống kê theo thời gian</h1>
        <div class="header-actions">
            <a class="button ghost" href="<%= request.getContextPath() %>/templates/stats">Tổng quan</a>
            <a class="button ghost" href="<%= request.getContextPath() %>/templates/stats/search">Tìm kiếm/lọc</a>
            <a class="button ghost" href="<%= request.getContextPath() %>/templates">Danh sách mẫu</a>
        </div>
    </div>

    <% if (errorMessage != null && !errorMessage.isBlank()) { %>
        <div class="error-box"><%= errorMessage %></div>
    <% } %>

<div class="card">
    <form method="get" action="/templates/stats/time">
        <div class="inline-form">
            <div class="field">
                <label for="period">Chu kỳ</label>
                <select id="period" name="period">
                    <option value="day" <%= "day".equals(period) ? "selected" : "" %>>Theo ngày</option>
                    <option value="week" <%= "week".equals(period) ? "selected" : "" %>>Theo tuần</option>
                    <option value="month" <%= "month".equals(period) ? "selected" : "" %>>Theo tháng</option>
                </select>
            </div>
            <button class="button secondary" type="submit">Xem thống kê</button>
        </div>
    </form>

    <% if (timeStats != null && timeStats.getBuckets() != null && !timeStats.getBuckets().isEmpty()) { %>
        <table class="table">
            <thead>
            <tr>
                <th>Mốc thời gian</th>
                <th>Số mẫu tạo mới</th>
            </tr>
            </thead>
            <tbody>
            <% for (Map.Entry<String, Long> entry : timeStats.getBuckets().entrySet()) { %>
                <tr>
                    <td><%= entry.getKey() %></td>
                    <td><%= entry.getValue() %></td>
                </tr>
            <% } %>
            </tbody>
        </table>
    <% } else if (timeStats != null) { %>
        <p class="small muted">Chưa có dữ liệu thời gian (cần trường createdAt từ dịch vụ nguồn).</p>
    <% } %>
</div>
</div>
</body>
</html>
