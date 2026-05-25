-- Migration Script: Optimize CSDL Schema
-- Ngày: 2026-04-15
-- Mô tả: Gộp template_pattern vào template_field, refactor template_zone thành template_zone_override,
--        thêm constraint chặt chẽ hơn, tracking chất lượng extracted_field

-- ============================================
-- STEP 1: Thêm cột pattern_regex vào template_field (gộp từ template_pattern)
-- ============================================
ALTER TABLE template_field 
ADD COLUMN pattern_regex VARCHAR(512) NULL COMMENT 'Regex pattern cho trường (gộp từ template_pattern)';

-- ============================================
-- STEP 2: Thêm constraint FK NOT NULL cho template_id (nếu chưa có)
-- ============================================
ALTER TABLE template_field 
MODIFY COLUMN template_id BIGINT NOT NULL;

-- ============================================
-- STEP 3: Rename bảng template_zone thành template_zone_old (backup)
-- ============================================
RENAME TABLE template_zone TO template_zone_old;

-- ============================================
-- STEP 4: Tạo bảng template_zone_override mới (thay thế)
-- ============================================
CREATE TABLE template_zone_override (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    job_id BIGINT NOT NULL COMMENT 'Reference to image_job',
    template_field_id BIGINT NOT NULL COMMENT 'Reference to template_field',
    x INT NULL COMMENT 'X coordinate (override)',
    y INT NULL COMMENT 'Y coordinate (override)',
    width INT NULL COMMENT 'Width (override)',
    height INT NULL COMMENT 'Height (override)',
    reason VARCHAR(255) NULL COMMENT 'Lý do cần override tọa độ chuẩn',
    created_at TIMESTAMP NULL COMMENT 'Thời gian tạo override',
    CONSTRAINT fk_template_zone_override_image_job 
        FOREIGN KEY (job_id) REFERENCES image_job(id) ON DELETE CASCADE,
    CONSTRAINT fk_template_zone_override_template_field 
        FOREIGN KEY (template_field_id) REFERENCES template_field(id),
    INDEX idx_template_zone_override_job_id (job_id),
    INDEX idx_template_zone_override_template_field_id (template_field_id)
);

-- ============================================
-- STEP 5: Thêm cột vào extracted_field (tracking chất lượng)
-- ============================================
ALTER TABLE extracted_field 
ADD COLUMN template_field_id BIGINT NULL COMMENT 'Reference to template_field (mapping)' AFTER job_id,
ADD COLUMN confidence DECIMAL(5,2) NULL COMMENT 'Độ tin cậy trích xuất (0-100%)',
ADD COLUMN validation_status VARCHAR(50) NULL COMMENT 'VALID/INVALID/INCOMPLETE',
ADD COLUMN extracted_at TIMESTAMP NULL COMMENT 'Thời gian trích xuất';

-- ============================================
-- STEP 6: Thêm FK tới template_field cho extracted_field
-- ============================================
ALTER TABLE extracted_field 
ADD CONSTRAINT fk_extracted_field_template_field 
    FOREIGN KEY (template_field_id) REFERENCES template_field(id),
MODIFY COLUMN job_id BIGINT NOT NULL COMMENT 'Reference to image_job (NOT NULL)';

-- ============================================
-- STEP 7: Thêm index tối ưu query
-- ============================================
CREATE INDEX idx_extracted_field_template_field_id ON extracted_field(template_field_id);
CREATE INDEX idx_extracted_field_validation_status ON extracted_field(validation_status);

-- ============================================
-- STEP 8: Tùy chọn - Xóa bảng template_pattern (nếu không dùng)
-- ============================================
-- DROP TABLE template_pattern;

-- ============================================
-- STEP 9: Tùy chọn - Xóa bảng template_zone_old sau khi verify
-- ============================================
-- DROP TABLE template_zone_old;

-- ============================================
-- Ghi chú:
-- 1. Chạy script này sẽ tạo bảng mới template_zone_override
-- 2. Dữ liệu cũ vẫn lưu ở template_zone_old để backup
-- 3. Migrate dữ liệu cũ từ template_zone_old → template_zone_override (manual nếu cần)
-- 4. Sau khi verify dữ liệu, xóa template_zone_old
-- 5. Tương tự xóa template_pattern khi chắc chắn không dùng
-- ============================================
