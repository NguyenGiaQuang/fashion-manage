CREATE DATABASE FASHIONDB
GO

-- Bảng TaiKhoan: thông tin tài khoản, mật khẩu
CREATE TABLE [TaiKhoan] (
    [id] INTEGER NOT NULL IDENTITY UNIQUE,
    [username] NVARCHAR(100) NOT NULL,
    [password] NVARCHAR(255) NOT NULL,
    [role] NVARCHAR(50) NOT NULL,
    PRIMARY KEY([id])
);
GO

-- Bảng NhanVien: thông tin nhân viên
CREATE TABLE [NhanVien] (
    [MaNhanVien] INTEGER NOT NULL UNIQUE,
    [TenNhanVien] NVARCHAR(100) NOT NULL,
    [NgaySinh] DATE NOT NULL,
    [GioiTinh] NVARCHAR(10) NOT NULL,
    [DienThoai] NVARCHAR(20) NOT NULL UNIQUE,
    [Email] NVARCHAR(100) NOT NULL UNIQUE,
    [DiaChi] NVARCHAR(255) NOT NULL,
    [NgayLam] DATETIME NOT NULL,
    PRIMARY KEY([MaNhanVien])
);
GO

-- Bảng NhaCungCap: thông tin nhà cung cấp
CREATE TABLE [NhaCungCap] (
    [MaCungCap] INTEGER NOT NULL UNIQUE,
    [TenCungCap] NVARCHAR(100) NOT NULL,
    [DiaChi] NVARCHAR(255) NOT NULL,
    [DienThoai] NVARCHAR(20) NOT NULL UNIQUE,
    PRIMARY KEY([MaCungCap])
);
GO

-- Bảng ThuongHieu: thông tin thương hiệu sản phẩm
CREATE TABLE [ThuongHieu] (
    [MaThuongHieu] INTEGER NOT NULL UNIQUE,
    [TenThuongHieu] NVARCHAR(100) NOT NULL,
    [QuocGia] NVARCHAR(50) NOT NULL,
    PRIMARY KEY([MaThuongHieu])
);
GO

-- Bảng LoaiSanPham: thông tin loại sản phẩm
CREATE TABLE [LoaiSanPham] (
    [MaLoai] INTEGER NOT NULL UNIQUE,
    [TenLoai] NVARCHAR(100) NOT NULL,
    [DonViTinh] NVARCHAR(50) NOT NULL,
    PRIMARY KEY([MaLoai])
);
GO

-- Bảng SanPham: thông tin sản phẩm
CREATE TABLE [SanPham] (
    [MaSanPham] INTEGER NOT NULL UNIQUE,
    [TenSanPham] NVARCHAR(100) NOT NULL,
    [MaThuongHieu] INTEGER NOT NULL,
    [MaLoai] INTEGER NOT NULL,
    [Gia] DECIMAL(18, 2) NOT NULL CHECK ([Gia] >= 0),
    [SoLuong] INTEGER NOT NULL CHECK ([SoLuong] >= 0),
    PRIMARY KEY([MaSanPham]),
    FOREIGN KEY([MaThuongHieu]) REFERENCES [ThuongHieu]([MaThuongHieu]),
    FOREIGN KEY([MaLoai]) REFERENCES [LoaiSanPham]([MaLoai])
);
GO

-- Bảng KhachHang: thông tin khách hàng
CREATE TABLE [KhachHang] (
    [MaKhachHang] INTEGER NOT NULL UNIQUE,
    [TenKhachHang] NVARCHAR(100) NOT NULL,
    [NgaySinh] DATE NOT NULL,
    [GioiTinh] NVARCHAR(10) NOT NULL,
    [DienThoai] NVARCHAR(20) NOT NULL UNIQUE,
    [Email] NVARCHAR(100) NOT NULL UNIQUE,
    [DiaChi] NVARCHAR(255) NOT NULL,
    PRIMARY KEY([MaKhachHang])
);
GO

-- Bảng DonHang: thông tin đơn hàng, mỗi khách hàng có thể có nhiều đơn hàng
--CREATE TABLE [DonHang] (
--    [MaDonHang] INTEGER NOT NULL UNIQUE,
--    [MaKhachHang] INTEGER NOT NULL,
--    [MaNhanVien] INTEGER NOT NULL,
--    [NgayDat] DATETIME NOT NULL,
--	  [TinhTrang] NVARCHAR(20) NOT NULL,
--    PRIMARY KEY([MaDonHang]),
--    FOREIGN KEY([MaKhachHang]) REFERENCES [KhachHang]([MaKhachHang]),
--    FOREIGN KEY([MaNhanVien]) REFERENCES [NhanVien]([MaNhanVien])
--);
--GO

-- Bảng PhieuNhap: thông tin phiếu nhập, liên kết với đơn hàng
CREATE TABLE [PhieuNhap] (
    [MaPhieuNhap] INTEGER NOT NULL UNIQUE,
    [MaNhanVien] INTEGER NOT NULL,
    [MaCungCap] INTEGER NOT NULL,
    [NgayNhap] DATETIME NOT NULL,
    PRIMARY KEY([MaPhieuNhap]),
    FOREIGN KEY([MaNhanVien]) REFERENCES [NhanVien]([MaNhanVien]),
    FOREIGN KEY([MaCungCap]) REFERENCES [NhaCungCap]([MaCungCap])
);
GO

-- Bảng PhieuXuat: thông tin phiếu xuất, liên kết với khách hàng và đơn hàng
CREATE TABLE [PhieuXuat] (
    [MaPhieuXuat] INTEGER NOT NULL UNIQUE,
    [MaNhanVien] INTEGER NOT NULL,
    [MaKhachHang] INTEGER NOT NULL,
    [NgayXuat] DATETIME NOT NULL,
    PRIMARY KEY([MaPhieuXuat]),
    FOREIGN KEY([MaNhanVien]) REFERENCES [NhanVien]([MaNhanVien]),
    FOREIGN KEY([MaKhachHang]) REFERENCES [KhachHang]([MaKhachHang])
);
GO

-- Bảng ChiTietPhieuXuat: chi tiết phiếu xuất
CREATE TABLE [ChiTietPhieuXuat] (
    [MaPhieuXuat] INTEGER NOT NULL,
    [MaSanPham] INTEGER NOT NULL,
    [SoLuongXuat] INTEGER NOT NULL CHECK ([SoLuongXuat] > 0),
    [ThanhTien] DECIMAL(18, 2) NOT NULL CHECK ([ThanhTien] >= 0),
    PRIMARY KEY([MaPhieuXuat], [MaSanPHam]),
    FOREIGN KEY([MaPhieuXuat]) REFERENCES [PhieuXuat]([MaPhieuXuat]),
    FOREIGN KEY([MaSanPHam]) REFERENCES [SanPham]([MaSanPham])
);
GO

-- Bảng ChiTietDonHang: chi tiết đơn hàng
--CREATE TABLE [ChiTietDonHang] (
--    [MaDonHang] INTEGER NOT NULL,
--    [MaSanPham] INTEGER NOT NULL,
--    [SoLuongDat] INTEGER NOT NULL CHECK ([SoLuongDat] > 0),
--    PRIMARY KEY([MaDonHang], [MaSanPham]),
--    FOREIGN KEY([MaDonHang]) REFERENCES [DonHang]([MaDonHang]),
--    FOREIGN KEY([MaSanPham]) REFERENCES [SanPham]([MaSanPham])
--);
--GO

-- Bảng ChiTietPhieuNhap: chi tiết phiếu nhập
CREATE TABLE [ChiTietPhieuNhap] (
    [MaPhieuNhap] INTEGER NOT NULL,
    [MaSanPham] INTEGER NOT NULL,
    [SoLuongNhap] INTEGER NOT NULL CHECK ([SoLuongNhap] > 0),
    [DonGia] DECIMAL(18, 2) NOT NULL CHECK ([DonGia] >= 0),
    PRIMARY KEY([MaPhieuNhap], [MaSanPham]),
    FOREIGN KEY([MaPhieuNhap]) REFERENCES [PhieuNhap]([MaPhieuNhap]),
    FOREIGN KEY([MaSanPham]) REFERENCES [SanPham]([MaSanPham])
);
GO

-- Bảng ChiTietSanPham: thông tin chi tiết sản phẩm
CREATE TABLE [ChiTietSanPham] (
    [MaSanPham] INTEGER NOT NULL,
    [KichCo] NVARCHAR(50) NOT NULL,
    [MauSac] NVARCHAR(50) NOT NULL,
    [ChatLieu] NVARCHAR(100) NOT NULL,
    PRIMARY KEY([MaSanPham], [KichCo], [MauSac]),
    FOREIGN KEY([MaSanPham]) REFERENCES [SanPham]([MaSanPham])
);
GO

INSERT INTO TaiKhoan
VALUES	('admin','admin123','admin'),
		('custom1','123456','customer'),
		('custom2','123456','customer'),
		('custom3','123456','customer'),
		('custom4','123456','customer'),
		('custom5','123456','customer')
go

INSERT INTO ThuongHieu
VALUES	('10100001',N'YODY',N'Việt Nam'),
		('10100002',N'Levi',N'Mỹ'),
		('10100003',N'Nike',N'Mỹ'),
		('10100004',N'Adidas',N'Đức'),
		('10100005',N'Uniqlo',N'Nhật Bản')
go

INSERT INTO LoaiSanPham
VALUES	('10300001',N'Quần áo',N'Chiếc'),
		('10300002',N'Giày dép',N'Đôi'),
		('10300003',N'Phụ kiện',N'Cái')
go

INSERT INTO SanPham (MaSanPham, TenSanPham, MaThuongHieu, MaLoai, Gia, SoLuong)
VALUES
    ('10011200', N'Áo thun YODY Basic', '10100001', '10300001', 250000.00, 100), 
    ('10011201', N'Quần jean Levis', '10100002', '10300001', 800000.00, 50),   
    ('10011202', N'Giày Nike Air Max', '10100003', '10300002', 2200000.00, 30), 
    ('10011203', N'Giày Adidas Superstar', '10100004', '10300002', 1800000.00, 20), 
    ('10011204', N'Áo khoác Uniqlo', '10100005', '10300001', 1500000.00, 40),    
    ('10011205', N'Quần shorts thể thao', '10100001', '10300001', 300000.00, 60), 
    ('10011206', N'Túi xách thời trang', '10100004', '10300003', 500000.00, 80), 
    ('10011207', N'Đầm maxi Uniqlo', '10100005', '10300001', 600000.00, 25),     
    ('10011208', N'Giày thể thao Adidas', '10100004', '10300002', 1200000.00, 15),
    ('10011209', N'Áo sơ mi Levis', '10100002', '10300001', 700000.00, 35),
	('10011210', N'Áo thun YODY Tím', '10100001', '10300001', 260000.00, 90),
    ('10011211', N'Quần kaki Levi', '10100002', '10300001', 850000.00, 40),   
    ('10011212', N'Giày Nike Air Force 1', '10100003', '10300002', 2400000.00, 25),  
    ('10011213', N'Giày Adidas NMD', '10100004', '10300002', 2000000.00, 35), 
    ('10011214', N'Áo khoác Uniqlo Mỏng', '10100005', '10300001', 1200000.00, 30),  
    ('10011215', N'Quần dài thể thao YODY', '10100001', '10300001', 350000.00, 50),
    ('10011216', N'Túi xách Adidas Thời trang', '10100004', '10300003', 600000.00, 60), 
    ('10011217', N'Đầm suông Uniqlo', '10100005', '10300001', 750000.00, 20),  
    ('10011218', N'Giày thể thao Adidas 2.0', '10100004', '10300002', 1400000.00, 10), 
    ('10011219', N'Áo sơ mi Levis Dáng ngắn', '10100002', '10300001', 720000.00, 28); 
go

INSERT INTO ChiTietSanPham (MaSanPham, KichCo, MauSac, ChatLieu)
VALUES
    ('10011200', 'M', N'Đen', N'Cotton'),      
    --('10011200', 'L', N'Trắng', N'Cotton'),    
    ('10011201', '32', N'Xanh', N'Denim'),     
    --('10011201', '34', N'Đen', N'Denim'),       
    ('10011202', '42', N'Đỏ', N'Da tổng hợp'),  
    --('10011202', '40', N'Trắng', N'Da tổng hợp'), 
    ('10011203', '42', N'Trắng', N'Da'),       
    --('10011203', '40', N'Đen', N'Da'),          
    ('10011204', 'M', N'Đen', N'Nylon'),        
    --('10011204', 'L', N'Xanh', N'Nylon'),       
    ('10011205', 'M', N'Xám', N'Polyester'),    
    --('10011205', 'L', N'Hồng', N'Polyester'),   
    ('10011206', 'Cái', N'Đen', N'Vải tổng hợp'), 
    --('10011206', 'Cái', N'Nâu', N'Vải tổng hợp'), 
    ('10011207', 'M', N'Đỏ', N'Cotton'),     
    --('10011207', 'L', N'Xanh', N'Cotton'),   
    ('10011208', '42', N'Trắng', N'Nylon'), 
    --('10011208', '40', N'Xám', N'Nylon'),   
    ('10011209', 'M', N'Trắng', N'Cotton'),
    --('10011209', 'L', N'Xanh', N'Cotton'),
	('10011210', 'M', N'Tím', N'Cotton'),   
    --('10011210', 'L', N'Đen', N'Cotton'),   
    ('10011211', '32', N'Nâu', N'Kaki'),    
    --('10011211', '34', N'Be', N'Kaki'),   
    ('10011212', '42', N'Trắng', N'Da tổng hợp'), 
    --('10011212', '40', N'Đen', N'Da tổng hợp'), 
    ('10011213', '42', N'Xanh', N'Da'),   
    --('10011213', '40', N'Đen', N'Da'),     
    ('10011214', 'M', N'Cam', N'Nylon'),       
    --('10011214', 'L', N'Xanh', N'Nylon'),   
    ('10011215', 'M', N'Xám', N'Polyester'),  
    --('10011215', 'L', N'Hồng', N'Polyester'),  
    ('10011216', 'Cái', N'Đen', N'Vải tổng hợp'), 
    --('10011216', 'Cái', N'Trắng', N'Vải tổng hợp'),
    ('10011217', 'M', N'Đỏ', N'Cotton'),    
    --('10011217', 'L', N'Vàng', N'Cotton'),   
    ('10011218', '42', N'Đen', N'Nylon'),    
    --('10011218', '40', N'Trắng', N'Nylon'),    
    ('10011219', 'M', N'Xanh', N'Cotton');    
    --('10011219', 'L', N'Trắng', N'Cotton');     
go

INSERT INTO NhanVien (MaNhanVien, TenNhanVien, NgaySinh, GioiTinh, DienThoai, Email, DiaChi, NgayLam)
VALUES
    ('10000001', N'Nguyễn Văn Nam', '1990-05-10', N'Nam', '0901234567', 'vannam@gmail.com', N'Hà Nội', '2020-01-15'),
    ('10000002', N'Trần Thị Kim Ngân', '1992-07-20', N'Nữ', '0912345678', 'ngantran@gmail.com', N'Hải Dương', '2020-03-10'),
    ('10000003', N'Lê Văn Liêm', '1988-03-25', N'Nam', '0923456789', 'liemle@gmail.com', N'Bắc Ninh', '2020-05-20'),
    ('10000004', N'Phạm Thị Dung', '1995-11-15', N'Nữ', '0934567890', 'dpham@gmail.com', N'Hải Phòng', '2020-07-30'),
    ('10000005', N'Ngô Văn Thái', '1991-09-30', N'Nam', '0945678901', 'thaivan@gmail.com', N'Hưng Yên', '2020-09-25'),
    ('10000006', N'Đỗ Thị Phương', '1985-12-01', N'Nữ', '0956789012', 'phuongdo@gmail.com', N'Yên Bái', '2020-06-15'),
    ('10000007', N'Nguyễn Văn Giang', '1993-01-20', N'Nam', '0967890123', 'giangnguyen@gmail.com', N'Nam Định', '2020-08-05'),
    ('10000008', N'Trần Thị Hải Yến', '1994-04-18', N'Nữ', '0978901234', 'hytran@gmail.com', N'Hải Dương', '2020-02-14'),
    ('10000009', N'Trần Đăng Khoa', '1987-08-22', N'Nam', '0989012345', 'khoatran@gmail.com', N'Hà Nội', '2020-11-30'),
    ('10000010', N'Phạm Thị Huyền', '1996-06-10', N'Nữ', '0990123456', 'huyenpham@gmail.com', N'Ninh Bình', '2020-10-20'),
    ('10000011', N'Đặng Ngọc Sơn', '1992-02-15', N'Nam', '0901123456', 'sonngoc@gmail.com', N'Bắc Ninh', '2020-04-22'),
    ('10000012', N'Đỗ Thị Lý', '1995-03-30', N'Nữ', '0912234567', 'lydo@gmail.com', N'Thái Nguyên', '2020-01-05'),
    ('10000013', N'Nguyễn Văn Mạnh', '1990-05-10', N'Nam', '0923345678', 'manhnguyen@gmail.com', N'Nam Định', '2020-09-18'),
    ('10000014', N'Nguyễn Ngọc Anh', '1993-07-25', N'Nữ', '0934456789', 'nnanh@gmail.com', N'Thái Bình', '2020-12-11'),
    ('10000015', N'Đào Xuân Toản', '1989-11-11', N'Nam', '0945567890', 'toandaoxuan@gmail.com', N'Hòa Bình', '2020-08-30');
go

INSERT INTO NhaCungCap (MaCungCap, TenCungCap, DiaChi, DienThoai)
VALUES
    ('10300001', N'Công ty TNHH Thời Trang Hà Nội', N'123 Đường Láng, Đống Đa, Hà Nội', '02434567890'),
    ('10300002', N'Công ty Cổ phần Thời Trang Bắc Ninh', N'456 Đường Trần Phú, Bắc Ninh', '02228383838'),
    ('10300003', N'Công ty TNHH May Mặc Thăng Long', N'789 Đường Nguyễn Trãi, Thanh Xuân, Hà Nội', '02437654321'),
    ('10300004', N'Công ty TNHH Dệt May Hà Nam', N'321 Đường Lê Duẩn, Phủ Lý, Hà Nam', '02263888888'),
    ('10300005', N'Công ty Cổ phần Thời Trang Quảng Ninh', N'654 Đường Hạ Long, Hạ Long, Quảng Ninh', '02033555555'),
    ('10300006', N'Công ty TNHH Sản Xuất Thời Trang Hải Phòng', N'987 Đường Trần Nguyên Hãn, Hải Phòng', '02253567890'),
    ('10300007', N'Công ty TNHH Thời Trang Việt Hưng', N'159 Đường Yên Hòa, Cầu Giấy, Hà Nội', '02437567890'),
    ('10300008', N'Công ty Cổ phần Thời Trang Thanh Hóa', N'753 Đường Điện Biên Phủ, Thanh Hóa', '02373888888'),
    ('10300009', N'Công ty TNHH Thời Trang Bắc Giang', N'951 Đường Hùng Vương, Bắc Giang', '02043888888'),
    ('10300010', N'Công ty TNHH Thời Trang Tuyên Quang', N'147 Đường Lê Lợi, Tuyên Quang', '02072456789');
go

INSERT INTO PhieuNhap (MaPhieuNhap, MaNhanVien, MaCungCap, NgayNhap)
VALUES
    ('10022001', '10000001', '10300001', '2024-09-15'),  
    ('10022002', '10000002', '10300002', '2024-09-20'), 
    ('10022003', '10000003', '10300003', '2024-09-25'),
    ('10022004', '10000004', '10300004', '2024-10-01'),  
    ('10022005', '10000005', '10300005', '2024-10-05'),  
    ('10022006', '10000006', '10300006', '2024-10-10'), 
    ('10022007', '10000007', '10300007', '2024-10-12'), 
    ('10022008', '10000008', '10300008', '2024-10-15'), 
    ('10022009', '10000009', '10300009', '2024-10-18'),
    ('10022010', '10000010', '10300010', '2024-10-20'); 
go

INSERT INTO ChiTietPhieuNhap (MaPhieuNhap, MaSanPham, SoLuongNhap, DonGia)
VALUES
    ('10022001', '10011200', 150, 220000), 
    ('10022001', '10011201', 100, 800000),  
    ('10022002', '10011202', 200, 2200000), 
    ('10022002', '10011203', 80, 1800000), 
    ('10022003', '10011204', 250, 1500000), 
    ('10022003', '10011205', 300, 300000),  
    ('10022004', '10011206', 400, 500000), 
    ('10022004', '10011207', 50, 600000),  
    ('10022005', '10011208', 75, 1200000), 
    ('10022005', '10011209', 90, 700000),  
    ('10022006', '10011210', 120, 260000),  
    ('10022006', '10011211', 150, 850000),  
    ('10022007', '10011212', 200, 2400000), 
    ('10022007', '10011213', 250, 2000000), 
    ('10022008', '10011214', 80, 1200000),  
    ('10022008', '10011215', 100, 350000),  
    ('10022009', '10011216', 60, 600000),  
    ('10022009', '10011217', 120, 750000),  
    ('10022010', '10011218', 30, 1400000),  
    ('10022010', '10011219', 100, 720000);   
go

INSERT INTO KhachHang (MaKhachHang, TenKhachHang, NgaySinh, GioiTinh, DienThoai, Email, DiaChi)
VALUES
    ('20000001', N'Nguyễn Văn Toàn', '1990-01-15', N'Nam', '0912345671', 'nguyenvantoan@gmail.com', N'Hà Nội'),
    ('20000002', N'Trần Thị Ngọc', '1992-03-22', N'Nữ', '0912345672', 'tranthingoc@gmail.com', N'Hải Phòng'),
    ('20000003', N'Lê Văn Cường', '1988-07-10', N'Nam', '0912345673', 'levancuong@gmail.com', N'Hồ Chí Minh'),
    ('20000004', N'Phạm Thị Dương', '1995-11-30', N'Nữ', '0912345674', 'phamthiduong@gmail.com', N'Đà Nẵng'),
    ('20000005', N'Hoàng Văn Thái', '1985-06-25', N'Nam', '0912345675', 'hoangvanthai@gmail.com', N'Bắc Ninh'),
    ('20000006', N'Ngô Thị Diệu Linh', '1998-02-18', N'Nữ', '0912345676', 'ngothidieulinh@gmail.com', N'Nam Định'),
    ('20000007', N'Đỗ Đức Giang', '1993-09-09', N'Nam', '0912345677', 'dovangiang@gmail.com', N'Hải Dương'),
    ('20000008', N'Vũ Thị Hải', '1990-12-20', N'Nữ', '0912345678', 'vuthihai@gmail.com', N'Nghệ An'),
    ('20000009', N'Phan Văn Đức', '1996-05-14', N'Nam', '0912345679', 'phanvanduc@gmail.com', N'Hòa Bình'),
    ('20000010', N'Bùi Thị Kim Chi', '1987-08-05', N'Nữ', '0912345680', 'buithikc@gmail.com', N'Quảng Ninh');
GO

INSERT INTO PhieuXuat (MaPhieuXuat, MaNhanVien, MaKhachHang, NgayXuat)
VALUES 
    ('10033001', '10000001', '20000001', '2024-12-01'),
    ('10033002', '10000002', '20000002', '2024-12-02'),
    ('10033003', '10000003', '20000003', '2024-12-03'),
    ('10033004', '10000004', '20000004', '2024-12-04'),
    ('10033005', '10000005', '20000005', '2024-12-05'),
    ('10033006', '10000006', '20000006', '2024-12-06'),
    ('10033007', '10000007', '20000007', '2024-12-07'),
    ('10033008', '10000008', '20000008', '2024-12-08'),
    ('10033009', '10000009', '20000009', '2024-12-09'),
    ('10033010', '10000010', '20000010', '2024-12-10');

INSERT INTO ChiTietPhieuXuat (MaPhieuXuat, MaSanPham, SoLuongXuat, ThanhTien)
VALUES
    ('10033001', '10011201', '2', '500000.00'),
    ('10033001', '10011202', '1', '800000.00'),
    ('10033002', '10011203', '3', '2200000.00'),
    ('10033002', '10011204', '1', '360000.00'),
    ('10033003', '10011205', '2', '1500000.00'),
    ('10033003', '10011206', '4', '2000000.00'),
    ('10033004', '10011207', '1', '600000.00'),
    ('10033005', '10011208', '5', '2400000.00'),
    ('10033005', '10011209', '2', '2100000.00'),
    ('10033006', '10011200', '3', '1250000.00'),
    ('10033006', '10011211', '1', '900000.00'),
    ('10033007', '10011212', '4', '1200000.00'),
    ('10033008', '10011213', '6', '3300000.00'),
    ('10033009', '10011214', '1', '450000.00'),
    ('10033010', '10011215', '2', '760000.00');


ALTER TABLE PhieuXuat
ADD CONSTRAINT FK_PhieuXuat_KhachHang FOREIGN KEY (MaKhachHang)
REFERENCES KhachHang(MaKhachHang)
ON DELETE CASCADE;

ALTER TABLE ChiTietPhieuXuat
ADD CONSTRAINT FK_ChiTietPhieuXuat_PhieuXuat FOREIGN KEY (MaPhieuXuat)
REFERENCES PhieuXuat(MaPhieuXuat)
ON DELETE CASCADE;

ALTER TABLE PhieuXuat
ADD CONSTRAINT FK_PhieuXuat_NhanVien FOREIGN KEY (MaNhanVien)
REFERENCES NhanVien(MaNhanVien)
ON DELETE CASCADE;

ALTER TABLE PhieuNhap
ADD CONSTRAINT FK_PhieuNhap_NhanVien FOREIGN KEY (MaNhanVien)
REFERENCES NhanVien(MaNhanVien)
ON DELETE CASCADE;

ALTER TABLE ChiTietPhieuNhap
ADD CONSTRAINT FK_ChiTietPhieuNhap_PhieuNhap
FOREIGN KEY (MaPhieuNhap) REFERENCES PhieuNhap(MaPhieuNhap)
ON DELETE CASCADE;

ALTER TABLE ChiTietPhieuNhap
ADD CONSTRAINT FK_ChiTietPhieuNhap_SanPham
FOREIGN KEY (MaSanPham) REFERENCES SanPham(MaSanPham)
ON DELETE CASCADE;

ALTER TABLE ChiTietPhieuXuat
ADD CONSTRAINT FK_ChiTietPhieuXuat_SanPham
FOREIGN KEY (MaSanPham) REFERENCES SanPham(MaSanPham)
ON DELETE CASCADE;