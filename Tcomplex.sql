CREATE DATABASE IF NOT EXISTS tcomplex CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE tcomplex;

CREATE TABLE IF NOT EXISTS apartment (
                                        ma_mat_bang    VARCHAR(10)  PRIMARY KEY,
                                        dien_tich      DOUBLE       NOT NULL,
                                        trang_thai     VARCHAR(20)  NOT NULL,
                                        tang           INT          NOT NULL,
                                        loai_van_phong VARCHAR(30)  NOT NULL,
                                        mo_ta          TEXT,
                                        gia_cho_thue   BIGINT       NOT NULL,
                                        ngay_bat_dau   DATE         NOT NULL,
                                        ngay_ket_thuc  DATE         NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO apartment VALUES
                         ('MB001',100, 'Trống',    3, 'Văn phòng chia sẻ', 'Văn phòng cơ bản', 10000000, '2022-12-12', '2023-10-12'),
                         ('MB002',100, 'Trống',    4, 'Văn phòng chia sẻ','Văn phòng cơ bản',    10000000, '2021-05-08', '2021-10-04'),
                         ('MB003',150, 'Trống', 8, 'Văn phòng trọn gói', 'Văn phòng sàn rộng', 20000000, '2020-01-04', '2024-09-10'),
                         ('MB004',200, 'Trống', 12, 'Văn phòng trọn gói','Văn phòng cao cấp', 50000000, '2022-07-11', '2023-11-01');