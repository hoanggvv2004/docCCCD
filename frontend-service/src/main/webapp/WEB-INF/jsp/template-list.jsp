<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.example.frontend_service.dto.TemplateDefinitionDto" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <title>Danh sách mẫu</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/app.css">
</head>
<body>
<div style="display:flex;justify-content:space-between;align-items:center;margin-bottom:12px">
    <h1>Danh sách mẫu nhận dạng vùng chứa thông tin</h1>
    <div class="header-actions">
        <a class="button ghost" href="<%= request.getContextPath() %>/">Trang chủ</a>
        <a class="button" href="<%= request.getContextPath() %>/templates/create">Tạo mới mẫu</a>
        <a class="button secondary" href="<%= request.getContextPath() %>/templates/stats">Thống kê</a>
    </div>
</div>
<% if (request.getAttribute("errorMessage") != null) { %>
    <div class="card" style="margin-bottom:12px;color:#b00020;">
        <strong>Lỗi:</strong> <%= request.getAttribute("errorMessage") %>
    </div>
<% } %>
<div class="card">
    <table class="table">
    <thead>
    <tr>
        <th>#</th>
        <th>Tên mẫu</th>
        <th>Số trường</th>
        <th>Thao tác</th>
    </tr>
    </thead>
    <tbody>
    <%
        List templates = (List) request.getAttribute("templates");
        if (templates != null && !templates.isEmpty()) {
            for (Object tObj : templates) {
                TemplateDefinitionDto template = (TemplateDefinitionDto) tObj;
    %>
        <tr>
            <td><%= template.getId() %></td>
            <td><%= template.getTemplateName() %></td>
            <td><%= template.getFields() != null ? template.getFields().size() : 0 %></td>
            <td class="actions">
                <a class="button" href="<%= request.getContextPath() %>/templates/edit/<%= template.getId() %>">Sửa</a>
                <form action="<%= request.getContextPath() %>/templates/delete" method="post" style="display:inline;">
                    <input type="hidden" name="id" value="<%= template.getId() %>" />
                    <button class="button ghost" type="submit" onclick="return confirm('Bạn có chắc muốn xóa mẫu này?');">Xóa</button>
                </form>
            </td>
        </tr>
    <%  }
        } else { %>
        <tr>
            <td colspan="4">Chưa có mẫu nào trong cơ sở dữ liệu.</td>
        </tr>
    <% } %>
    </tbody>
</table>
</body>
</html>
