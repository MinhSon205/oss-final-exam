-- Chỉ chạy lần đầu khi volume MySQL còn trống
SET NAMES utf8mb4;
CREATE TABLE IF NOT EXISTS sinhvien (
  id INT AUTO_INCREMENT PRIMARY KEY,
  mssv VARCHAR(20) NOT NULL,
  hoten VARCHAR(100) NOT NULL,
  lop VARCHAR(50)
) DEFAULT CHARSET=utf8mb4;

INSERT INTO sinhvien (mssv, hoten, lop) VALUES
('SV001', 'Nguyễn Văn An', 'CNTT1'),
('SV002', 'Trần Thị Bình', 'CNTT2');
