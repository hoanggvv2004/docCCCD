<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.example.frontend_service.dto.TemplateDefinitionDto" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <title>Tìm kiếm và lọc mẫu</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/app.css">
</head>
<body>
<%
    List<TemplateDefinitionDto> searchResults = (List<TemplateDefinitionDto>) request.getAttribute("searchResults");
    Boolean hasFilter = (Boolean) request.getAttribute("hasFilter");
    String errorMessage = (String) request.getAttribute("errorMessage");

    String name = (String) request.getAttribute("name");
    String description = (String) request.getAttribute("description");
    Integer minFields = (Integer) request.getAttribute("minFields");
    Integer maxFields = (Integer) request.getAttribute("maxFields");
    String createdFrom = (String) request.getAttribute("createdFrom");
    String createdTo = (String) request.getAttribute("createdTo");

    if (name == null) name = "";
    if (description == null) description = "";
    if (createdFrom == null) createdFrom = "";
    if (createdTo == null) createdTo = "";
%>

<div class="container">
    <div class="page-header">
        <h1>Tìm kiếm và lọc mẫu</h1>
        <div class="header-actions">
            <a class="button ghost" href="<%= request.getContextPath() %>/templates/stats">Tổng quan</a>
            <a class="button ghost" href="<%= request.getContextPath() %>/templates/stats/time">Theo thời gian</a>
            <a class="button ghost" href="<%= request.getContextPath() %>/templates">Danh sách mẫu</a>
        </div>
    </div>

    <% if (errorMessage != null && !errorMessage.isBlank()) { %>
        <div class="error-box"><%= errorMessage %></div>
    <% } %>

<div class="card">
    <form method="get" action="/templates/stats/search">
        <div class="form-grid" style="margin-bottom:12px;">
            <div>
                <label for="name">Tên mẫu</label>
                <input id="name" name="name" value="<%= name %>" />
            </div>
            <div>
                <label for="description">Mô tả</label>
                <input id="description" name="description" value="<%= description %>" />
            </div>
            <div>
                <label for="minFields">Số field tối thiểu</label>
                <input id="minFields" type="number" name="minFields" value="<%= minFields != null ? minFields : "" %>" />
            </div>
            <div>
                <label for="maxFields">Số field tối đa</label>
                <input id="maxFields" type="number" name="maxFields" value="<%= maxFields != null ? maxFields : "" %>" />
            </div>
            <div>
                <label for="createdFrom">Tạo từ ngày giờ</label>
                <input id="createdFrom" type="datetime-local" name="createdFrom" value="<%= createdFrom %>" />
            </div>
            <div>
                <label for="createdTo">Tạo đến ngày giờ</label>
                <input id="createdTo" type="datetime-local" name="createdTo" value="<%= createdTo %>" />
            </div>
        </div>
        <button class="button secondary" type="submit">Lọc dữ liệu</button>
    </form>
</div>

<% if (Boolean.TRUE.equals(hasFilter)) { %>
<div class="card">
    <h2 style="margin-top:0;">Kết quả lọc</h2>
    <table class="table">
        <thead>
        <tr>
            <th>ID</th>
            <th>Tên mẫu</th>
            <th>Mô tả</th>
            <th>Số field</th>
            <th>Ngày tạo</th>
        </tr>
        </thead>
        <tbody>
        <% if (searchResults != null && !searchResults.isEmpty()) {
            for (TemplateDefinitionDto template : searchResults) {
                int fieldCount = template.getFields() != null ? template.getFields().size() : 0;
        %>
            <tr>
                <td><%= template.getId() %></td>
                <td><%= template.getTemplateName() %></td>
                <td><%= template.getDescription() %></td>
                <td><%= fieldCount %></td>
                <td><%= template.getCreatedAt() %></td>
            </tr>
        <%  }
           } else { %>
            <tr>
                <td colspan="5">Không có mẫu nào phù hợp điều kiện lọc.</td>
            </tr>
        <% } %>
        </tbody>
    </table>
</div>
<% } %>
</div>
</body>
</html>
