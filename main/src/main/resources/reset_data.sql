-- Xoá toàn bộ dữ liệu cũ trong bảng users và các bảng phụ thuộc (follows), sau đó reset lại ID về 1
TRUNCATE TABLE users RESTART IDENTITY CASCADE;

-- Thêm 3 dữ liệu mặc định mới (Bổ sung date_of_birth, gender, location)
INSERT INTO users (username, name, email, avatar_url, bio, phone_number, followers_count, following_count, posts_count, date_of_birth, gender, location) VALUES
('nguyenvana', 'Nguyễn Văn A', 'nguyenvana@gmail.com', 'https://example.com/avatar1.jpg', 'Người đam mê du lịch và khám phá.', '0123456789', 0, 0, 0, '1995-05-15', 'Male', 'Hanoi, Vietnam'),
('tranthib', 'Trần Thị B', 'tranthib@gmail.com', 'https://example.com/avatar2.jpg', 'Thích đi phượt và thưởng thức ẩm thực.', '0987654321', 0, 0, 0, '1998-10-20', 'Female', 'Ho Chi Minh City, Vietnam'),
('leminhc', 'Lê Minh C', 'leminhc@gmail.com', 'https://example.com/avatar3.jpg', 'Nhiếp ảnh gia tự do.', '0369852147', 0, 0, 0, '1990-02-14', 'Male', 'Da Nang, Vietnam');

-- =====================================================================
-- GỢI Ý CÁC API TƯƠNG ỨNG CHO TRANG PROFILE
-- =====================================================================
-- 1. Xem thông tin Profile (gồm các trường mới: dateOfBirth, gender, location, isFollowing)
--    GET /api/users/{id}
--
-- 2. Xem danh sách những người đang theo dõi user này (Followers)
--    GET /api/users/{id}/followers?page=0&size=20
--    (Trả về danh sách dạng UserSummaryResponse)
--
-- 3. Xem danh sách những người user này đang theo dõi (Following)
--    GET /api/users/{id}/following?page=0&size=20
--    (Trả về danh sách dạng UserSummaryResponse)
--
-- 4. Chỉnh sửa thông tin cá nhân (Edit Profile)
--    PUT /api/users/{id}/profile
--    Body JSON minh họa:
--    {
--      "username": "nguyenvana_traveler",
--      "name": "Nguyễn Văn A",
--      "bio": "Người đam mê du lịch và khám phá.",
--      "dateOfBirth": "1995-05-15",
--      "gender": "Male",
--      "location": "Hanoi, Vietnam"
--    }
-- =====================================================================