-- Mật khẩu "123456" đã được mã hóa bằng BCrypt hợp lệ (đủ 60 ký tự)
INSERT INTO users (id, username, password, enabled, role)
VALUES ('a5989e24-9b2f-48d8-a006-c87a55097bc8', 'john', '$2a$12$0NxRFhmyC309bQ3CgzWEyOFtU2pBLlSKlDdXbRTCKJCLKP.1.bkh6', true, 'ROLE_USER')
ON CONFLICT (username) DO NOTHING;
