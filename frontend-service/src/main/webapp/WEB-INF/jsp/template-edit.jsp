<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.example.frontend_service.dto.TemplateDefinitionDto" %>
<%@ page import="com.example.frontend_service.dto.TemplateFieldDto" %>
<%!
    private String escapeHtml(String value) {
        if (value == null) {
            return "";
        }
        return value
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }

    private String escapeJs(String value) {
        if (value == null) {
            return "";
        }
        return value
                .replace("\\", "\\\\")
                .replace("'", "\\'")
                .replace("\"", "\\\"")
                .replace("\r", "\\r")
                .replace("\n", "\\n")
                .replace("</", "<\\/");
    }
%>
<%
    TemplateDefinitionDto template = (TemplateDefinitionDto) request.getAttribute("template");
    if (template == null) {
        template = new TemplateDefinitionDto();
    }
    List<TemplateFieldDto> templateFields = template.getFields();
    String sampleImageUrl = template.getSampleImageUrl();
    if (sampleImageUrl == null || sampleImageUrl.isBlank()) {
        sampleImageUrl = "";
    }
    Object errorMessage = request.getAttribute("errorMessage");
%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <title>Chỉnh sửa mẫu</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/app.css">
    <style>
        body { font-family: Inter, Arial, sans-serif; padding: 24px; background: #f6f8fa; color: #222; }
        .card { background: #fff; border-radius: 8px; box-shadow: 0 1px 4px rgba(16,24,40,0.06); padding: 16px; }
        h1 { margin-top: 0; }
        label { display: block; margin-top: 8px; font-weight: 600; }
        input, textarea, select { width: 100%; padding: 8px 10px; margin-top: 6px; border: 1px solid #e6e9ee; border-radius: 6px; box-sizing: border-box; }
        .button { background: #0366d6; color: white; padding: 8px 12px; border: none; border-radius: 6px; cursor: pointer; }
        .button.secondary { background: #eef3fb; color: #034ea2; }
        .button-group { margin-top: 12px; }
        .editor { display: grid; grid-template-columns: 420px 1fr; gap: 16px; align-items: start; }
        .sidebar { display: flex; flex-direction: column; gap: 12px; }
        .preview-panel { display: flex; flex-direction: column; gap: 8px; }
        .preview-wrapper { position: relative; display: inline-block; border: 1px solid #ddd; padding: 8px; background: #fafafa; border-radius: 6px; max-width: 100%; }
        .preview-wrapper img { display: block; max-width: 100%; height: auto; }
        .field-box { position: absolute; border: 2px dashed #0056b3; background: rgba(0, 86, 179, 0.06); cursor: move; box-sizing: border-box; overflow: visible; color:#003b7a; font-weight:600; padding:4px; }
        .field-box .resizer { position: absolute; width: 12px; height: 12px; background: #fff; border: 2px solid #0056b3; right: -8px; bottom: -8px; cursor: se-resize; border-radius: 2px; box-shadow: 0 0 1px rgba(0,0,0,0.2); }
        .fields-table { width: 100%; border-collapse: collapse; }
        .fields-table th, .fields-table td { text-align: left; padding: 6px 8px; border-bottom: 1px solid #f0f2f5; }
        .fields-table th { font-size: 12px; color: #5c6b7a; }
        .field-row { display: flex; gap: 8px; align-items: center; }
        .field-row input[type=number] { width: 72px; }
        .field-item { border: 1px solid #eef2f7; border-radius: 8px; padding: 10px; margin-bottom: 10px; }
        .field-item:last-child { margin-bottom: 0; }
        .field-top { display: flex; gap: 8px; align-items: center; }
        .field-top .button { flex: 0 0 auto; }
        .field-meta { margin-top: 8px; }
        .field-size-row {
            margin-top: 8px;
            display: grid;
            grid-template-columns: repeat(4, minmax(70px, 1fr));
            gap: 8px;
        }
        .field-size-row label {
            margin-top: 0;
            font-size: 12px;
            color: #5c6b7a;
            font-weight: 600;
        }
        .field-size-row input { width: 100%; }
        .notice {
            border-radius: 8px;
            padding: 10px 12px;
            margin-bottom: 12px;
            border: 1px solid #f1d18a;
            background: #fff8e5;
            color: #8a5a00;
        }
        .hint {
            font-size: 12px;
            color: #5c6b7a;
            margin-top: 6px;
            line-height: 1.4;
        }
    </style>
</head>
<body>
<div class="container">
    <h1>Chỉnh sửa mẫu nhận dạng vùng chứa thông tin</h1>
    <p><a class="link" href="${pageContext.request.contextPath}/templates">Quay lại danh sách mẫu</a></p>

    <% if (errorMessage != null) { %>
        <div class="notice"><%= escapeHtml(String.valueOf(errorMessage)) %></div>
    <% } %>

    <form id="templateForm" action="${pageContext.request.contextPath}/templates/save" method="post" onsubmit="return prepareSubmit(event)">
        <input type="hidden" name="id" value="<%= template.getId() != null ? template.getId() : "" %>">
        <div class="editor">
            <div class="sidebar card">
                <div>
                    <label>Tên mẫu</label>
                    <input type="text" name="templateName" value="<%= escapeHtml(template.getTemplateName()) %>" required>
                </div>
                <div>
                    <label>Mô tả</label>
                    <textarea name="description" rows="3"><%= escapeHtml(template.getDescription()) %></textarea>
                </div>
                <div>
                    <label>Ảnh mẫu</label>
                    <input type="file" id="imageFile" accept="image/*">
                    <input type="hidden" name="imageBase64" id="imageBase64">
                    <input type="hidden" name="imageFilename" id="imageFilename" value="<%= escapeHtml(template.getImageFilename()) %>">
                    <div class="hint">Để nguyên nếu chỉ muốn sửa thông tin mẫu. Chọn ảnh mới sẽ ghi đè ảnh hiện tại.</div>
                </div>
                <div class="card" style="padding:10px; margin-top:6px;">
                    <div style="display:flex;justify-content:space-between;align-items:center;margin-bottom:6px">
                        <strong>Trường</strong>
                        <button type="button" class="button secondary" onclick="addField()">Thêm</button>
                    </div>
                    <div id="fieldsContainer"></div>
                </div>
            </div>
            <div class="preview-panel">
                <div style="display:flex;justify-content:space-between;align-items:center">
                    <strong>Preview</strong>
                </div>
                <div class="card preview-wrapper" id="previewWrapper" style="display:<%= sampleImageUrl.isBlank() ? "none" : "inline-block" %> ;">
                    <img id="previewImage" src="<%= escapeHtml(sampleImageUrl) %>" alt="Ảnh mẫu" />
                </div>
                <div class="button-group">
                    <button type="submit" class="button">Lưu thay đổi</button>
                </div>
            </div>
        </div>
    </form>
</div>

<script>
    const fieldsContainer = document.getElementById('fieldsContainer');
    const previewWrapper = document.getElementById('previewWrapper');
    const previewImage = document.getElementById('previewImage');
    const imageBase64Input = document.getElementById('imageBase64');
    const imageFilenameInput = document.getElementById('imageFilename');
    const imageFileInput = document.getElementById('imageFile');
    const initialFields = [
        <%
            if (templateFields != null) {
                for (int i = 0; i < templateFields.size(); i++) {
                    TemplateFieldDto field = templateFields.get(i);
        %>
        {
            id: <%= field.getId() != null ? field.getId() : "null" %>,
            fieldName: '<%= escapeJs(field.getFieldName()) %>',
            description: '<%= escapeJs(field.getDescription()) %>',
            x: <%= field.getX() != null ? field.getX() : 10 %>,
            y: <%= field.getY() != null ? field.getY() : 10 %>,
            width: <%= field.getWidth() != null ? field.getWidth() : 120 %>,
            height: <%= field.getHeight() != null ? field.getHeight() : 40 %>
        }<%= i < templateFields.size() - 1 ? "," : "" %>
        <%
                }
            }
        %>
    ];
    let fields = initialFields.length ? initialFields : [];

    imageFileInput.addEventListener('change', function () {
        const file = this.files[0];
        if (!file) {
            return;
        }
        imageFilenameInput.value = file.name;
        const reader = new FileReader();
        reader.onload = function (event) {
            previewImage.src = event.target.result;
            previewWrapper.style.display = 'inline-block';
            applyZoom();
            renderFieldBoxes();
        };
        reader.readAsDataURL(file);
    });

    function addField(field = {}) {
        const index = fields.length;
        fields.push({
            fieldName: field.fieldName || '',
            description: field.description || '',
            x: field.x || 10,
            y: field.y || 10,
            width: field.width || 120,
            height: field.height || 40
        });
        renderFields();
        renderFieldBoxes();
    }

    function escapeHtml(value) {
        return value == null ? '' : String(value)
            .replace(/&/g, '&amp;')
            .replace(/"/g, '&quot;')
            .replace(/</g, '&lt;')
            .replace(/>/g, '&gt;');
    }

    function renderFields() {
        fieldsContainer.innerHTML = '';
        fields.forEach((field, index) => {
            const item = document.createElement('div');
            item.className = 'field-item';
            item.innerHTML = ''
                + '<div class="field-top">'
                + '  <input type="text" name="fields[' + index + '].fieldName" value="' + escapeHtml(field.fieldName) + '" placeholder="Tên trường" required />'
                + '  <button type="button" class="button secondary" onclick="removeField(' + index + ')">Xóa</button>'
                + '</div>'
                + '<div class="field-meta">'
                + '  <input type="text" name="fields[' + index + '].description" value="' + escapeHtml(field.description) + '" placeholder="Mô tả" />'
                + '</div>'
                + '<div class="field-size-row">'
                + '  <div><label>W</label><input type="number" name="fields[' + index + '].width" value="' + field.width + '" min="10" /></div>'
                + '  <div><label>H</label><input type="number" name="fields[' + index + '].height" value="' + field.height + '" min="10" /></div>'
                + '  <div><label>X</label><input type="number" name="fields[' + index + '].x" value="' + field.x + '" min="0" /></div>'
                + '  <div><label>Y</label><input type="number" name="fields[' + index + '].y" value="' + field.y + '" min="0" /></div>'
                + '</div>';
            fieldsContainer.appendChild(item);
            item.querySelectorAll('input').forEach(input => {
                input.addEventListener('input', () => {
                    field[input.name.substring(input.name.indexOf('.') + 1)] = parseFieldValue(input);
                    renderFieldBoxes();
                });
            });
        });
    }

    function parseFieldValue(input) {
        if (['x', 'y', 'width', 'height'].includes(input.name.split('.')[1])) {
            return parseInt(input.value, 10) || 0;
        }
        return input.value;
    }

    function removeField(index) {
        fields.splice(index, 1);
        renderFields();
        renderFieldBoxes();
    }

    function renderFieldBoxes() {
        const existing = previewWrapper.querySelectorAll('.field-box');
        existing.forEach(box => box.remove());
        if (!previewImage.src || previewImage.src === '#') {
            return;
        }
        previewWrapper.style.display = 'inline-block';
        const scaleX = previewImage.naturalWidth ? previewImage.clientWidth / previewImage.naturalWidth : 1;
        const scaleY = previewImage.naturalHeight ? previewImage.clientHeight / previewImage.naturalHeight : 1;
        fields.forEach((field, index) => {
            const box = document.createElement('div');
            box.className = 'field-box';
            box.dataset.index = index;
            box.style.left = (field.x * scaleX) + 'px';
            box.style.top = (field.y * scaleY) + 'px';
            box.style.width = (field.width * scaleX) + 'px';
            box.style.height = (field.height * scaleY) + 'px';
            box.textContent = field.fieldName || 'Field ' + (index + 1);
            makeDraggable(box);
            previewWrapper.appendChild(box);
        });
    }

    function makeDraggable(element) {
        let startX, startY, startLeft, startTop, startWidth, startHeight;

        const resizer = document.createElement('div');
        resizer.className = 'resizer';
        element.appendChild(resizer);

        element.addEventListener('mousedown', function (event) {
            if (event.target === resizer) return;
            event.preventDefault();
            startX = event.clientX;
            startY = event.clientY;
            startLeft = parseInt(element.style.left, 10) || 0;
            startTop = parseInt(element.style.top, 10) || 0;
            document.addEventListener('mousemove', onMouseMove);
            document.addEventListener('mouseup', onMouseUp);
        });

        function onMouseMove(event) {
            const dx = event.clientX - startX;
            const dy = event.clientY - startY;
            element.style.left = Math.max(0, startLeft + dx) + 'px';
            element.style.top = Math.max(0, startTop + dy) + 'px';
        }

        function onMouseUp() {
            document.removeEventListener('mousemove', onMouseMove);
            document.removeEventListener('mouseup', onMouseUp);
            const index = parseInt(element.dataset.index, 10);
            const scaleX = previewImage.naturalWidth ? previewImage.clientWidth / previewImage.naturalWidth : 1;
            const scaleY = previewImage.naturalHeight ? previewImage.clientHeight / previewImage.naturalHeight : 1;
            fields[index].x = Math.round((parseInt(element.style.left, 10) || 0) / scaleX);
            fields[index].y = Math.round((parseInt(element.style.top, 10) || 0) / scaleY);
            renderFields();
        }

        function onResizeMove(event) {
            const dx = event.clientX - startX;
            const dy = event.clientY - startY;
            const newWidth = Math.max(10, startWidth + dx);
            const newHeight = Math.max(10, startHeight + dy);
            element.style.width = newWidth + 'px';
            element.style.height = newHeight + 'px';
        }

        function onResizeUp() {
            document.removeEventListener('mousemove', onResizeMove);
            document.removeEventListener('mouseup', onResizeUp);
            const index = parseInt(element.dataset.index, 10);
            const scaleX = previewImage.naturalWidth ? previewImage.clientWidth / previewImage.naturalWidth : 1;
            const scaleY = previewImage.naturalHeight ? previewImage.clientHeight / previewImage.naturalHeight : 1;
            fields[index].width = Math.round((parseInt(element.style.width, 10) || element.offsetWidth) / scaleX);
            fields[index].height = Math.round((parseInt(element.style.height, 10) || element.offsetHeight) / scaleY);
            renderFields();
        }

        resizer.addEventListener('mousedown', function (event) {
            event.stopPropagation();
            event.preventDefault();
            startX = event.clientX;
            startY = event.clientY;
            startWidth = parseInt(element.style.width, 10) || element.offsetWidth;
            startHeight = parseInt(element.style.height, 10) || element.offsetHeight;
            document.addEventListener('mousemove', onResizeMove);
            document.addEventListener('mouseup', onResizeUp);
        });
    }

    async function prepareSubmit(event) {
        event.preventDefault();
        const file = imageFileInput.files[0];
        if (file) {
            const dataUrl = await readFileAsDataUrl(file);
            imageBase64Input.value = dataUrl;
            imageFilenameInput.value = file.name;
        } else {
            imageBase64Input.value = '';
        }
        document.getElementById('templateForm').submit();
    }

    function readFileAsDataUrl(file) {
        return new Promise((resolve, reject) => {
            const reader = new FileReader();
            reader.onload = e => resolve(e.target.result);
            reader.onerror = reject;
            reader.readAsDataURL(file);
        });
    }

    let currentZoom = 1;
    function applyZoom() {
        if (!previewImage.naturalWidth) return;
        previewImage.style.width = Math.round(previewImage.naturalWidth * currentZoom) + 'px';
        renderFieldBoxes();
    }
    function zoomIn() { currentZoom = Math.min(5, currentZoom * 1.15); applyZoom(); }
    function zoomOut() { currentZoom = Math.max(0.1, currentZoom / 1.15); applyZoom(); }
    function resetZoom() { currentZoom = 1; applyZoom(); }

    previewImage.addEventListener('load', () => {
        applyZoom();
        renderFieldBoxes();
    });
    window.addEventListener('resize', () => {
        renderFieldBoxes();
    });

    if (fields.length > 0) {
        renderFields();
    } else {
        addField();
    }

    if (previewImage.getAttribute('src')) {
        previewWrapper.style.display = 'inline-block';
    }
</script>
</body>
</html>
