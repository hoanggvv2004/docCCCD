<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Đọc CCCD từ video</title>
    <style>
        body { font-family: Arial, sans-serif; padding: 24px; }
        label { display: block; margin-top: 12px; }
        input, textarea { width: 100%; padding: 8px; margin-top: 4px; }
        .card { border: 1px solid #ddd; border-radius: 8px; padding: 20px; margin-top: 16px; }
    </style>
</head>
<body>
<h1>Đọc và xuất thông tin CCCD từ video</h1>
<p><a href="/">Trang chủ</a> | <a href="/templates">Danh sách mẫu</a></p>
<div class="card">
    <p>Chức năng này cho phép tải video CCCD và chuyển sang nội dung văn bản.</p>
    <label>Chọn file video <input type="file" accept="video/*"></label>
    <button type="button" onclick="alert('Tính năng demo: phần đọc video sẽ được xử lý riêng bởi dịch vụ OCR.');">Đọc video</button>
</div>
<div class="card">
    <h2>Kết quả xuất thông tin</h2>
    <textarea rows="8" readonly>Chưa có kết quả. Vui lòng tích hợp dịch vụ OCR để đọc tiếp.</textarea>
</div>
</body>
</html>
