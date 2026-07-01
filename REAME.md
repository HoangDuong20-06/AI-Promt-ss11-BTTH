# Hệ Thống Quản Lý Ứng Viên Nam Vương

## 1. Giới Thiệu

Hệ thống Quản Lý Ứng Viên Nam Vương là một RESTful API được xây dựng bằng **Spring Boot** nhằm hỗ trợ quản lý thông tin các ứng viên tham gia cuộc thi Nam Vương.

Hệ thống cho phép thực hiện đầy đủ các chức năng CRUD (Create, Read, Update, Delete) đối với thông tin ứng viên thông qua các REST API.

---

# 2. Kiến Trúc Hệ Thống

Dự án được xây dựng theo mô hình phân tầng (Layered Architecture).

| Tầng | Thành phần | Vai trò |
|------|------------|----------|
| Controller | CandidateController | Tiếp nhận HTTP Request và trả về Response |
| Service | CandidateService | Xử lý nghiệp vụ |
| Repository | CandidateRepository | Làm việc với Database thông qua Spring Data JPA |
| Entity | Candidate | Đại diện bảng candidates |
| DTO | CandidateDTO | Đối tượng trao đổi dữ liệu giữa Client và Server |
| Exception | GlobalExceptionHandler | Xử lý lỗi tập trung |

Luồng xử lý:

```
Client
   │
   ▼
CandidateController
   │
   ▼
CandidateService
   │
   ▼
CandidateRepository
   │
   ▼
MySQL Database
```

---

# 3. Công Nghệ Sử Dụng

| Thành phần | Công nghệ |
|------------|-----------|
| Language | Java 17 |
| Framework | Spring Boot 3.3.1 |
| REST API | Spring Web |
| ORM | Spring Data JPA + Hibernate |
| Database | MySQL |
| Build Tool | Gradle |
| Testing | Spring Boot Test |

---

# 4. Cấu Trúc Project

```
src
├── main
│   ├── java
│   │   └── ...
│   │       ├── controller
│   │       ├── service
│   │       ├── repository
│   │       ├── entity
│   │       ├── dto
│   │       ├── exception
│   │       └── RestApiApplication.java
│   │
│   └── resources
│       └── application.yml
│
└── test
```

---

# 5. Cấu Hình Database

Tạo database:

```sql
CREATE DATABASE restapi_db;
```

Cấu hình trong **application.yml**

```yaml
server:
  port: 8080

spring:
  datasource:
    url: jdbc:mysql://localhost:3306/restapi_db
    username: root
    password:

  jpa:
    hibernate:
      ddl-auto: update
```

---

# 6. Thiết Kế Cơ Sở Dữ Liệu

```sql
CREATE TABLE candidates (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(255) NOT NULL,
    contestant_number VARCHAR(255) NOT NULL UNIQUE,
    date_of_birth DATE,
    nationality VARCHAR(255),
    height DOUBLE,
    weight DOUBLE,
    representative_region VARCHAR(255),
    biography VARCHAR(1000),
    profile_image_url VARCHAR(255)
);
```

---

# 7. Đặc Tả Dữ Liệu

| Trường | Kiểu dữ liệu | Mô tả |
|---------|-------------|--------|
| id | Long | Mã ứng viên |
| fullName | String | Họ tên |
| contestantNumber | String | Số báo danh |
| dateOfBirth | LocalDate | Ngày sinh |
| nationality | String | Quốc tịch |
| height | Double | Chiều cao |
| weight | Double | Cân nặng |
| representativeRegion | String | Khu vực đại diện |
| biography | String | Giới thiệu |
| profileImageUrl | String | Đường dẫn ảnh |

---

# 8. REST API

Base URL

```
/api/candidates
```

## 8.1 Lấy danh sách ứng viên

| Method | Endpoint |
|---------|-----------|
| GET | /api/candidates |

Response

```json
[
  {
    "id":1,
    "fullName":"Nguyen Van Nam"
  }
]
```

---

## 8.2 Lấy thông tin ứng viên

| Method | Endpoint |
|---------|-----------|
| GET | /api/candidates/{id} |

---

## 8.3 Thêm ứng viên

| Method | Endpoint |
|---------|-----------|
| POST | /api/candidates |

Ví dụ Request

```json
{
  "fullName":"Tran Minh Khoa",
  "contestantNumber":"NV002",
  "dateOfBirth":"1999-09-18",
  "nationality":"Vietnam",
  "height":184,
  "weight":76.5,
  "representativeRegion":"Da Nang",
  "biography":"Candidate profile...",
  "profileImageUrl":"https://example.com/image.jpg"
}
```

---

## 8.4 Cập nhật ứng viên

| Method | Endpoint |
|---------|-----------|
| PUT | /api/candidates/{id} |

---

## 8.5 Xóa ứng viên

| Method | Endpoint |
|---------|-----------|
| DELETE | /api/candidates/{id} |

---

# 9. Xử Lý Lỗi

Hệ thống sử dụng **GlobalExceptionHandler** để xử lý ngoại lệ tập trung.

## Không tìm thấy dữ liệu

```json
{
    "timestamp":"2026-07-01T16:10:00",
    "message":"Candidate not found with id: 99",
    "status":404
}
```

## Lỗi hệ thống

```json
{
    "timestamp":"2026-07-01T16:10:00",
    "message":"Unexpected error",
    "status":500
}
```

---

# 10. Chức Năng

- Xem danh sách ứng viên
- Xem chi tiết ứng viên
- Thêm ứng viên
- Cập nhật ứng viên
- Xóa ứng viên
- Xử lý ngoại lệ tập trung
- Chuyển đổi Entity ↔ DTO

---

# 11. Hướng Dẫn Chạy Project

## Clone project

```bash
git clone <repository-url>
```

## Build

Linux/Mac

```bash
./gradlew build
```

Windows

```bash
gradlew.bat build
```

## Run

Linux/Mac

```bash
./gradlew bootRun
```

Windows

```bash
gradlew.bat bootRun
```

Ứng dụng chạy tại

```
http://localhost:8080
```

---

# 12. Hướng Phát Triển

- Validation bằng Jakarta Validation
- Tìm kiếm theo tên
- Tìm kiếm theo số báo danh
- Phân trang
- Sắp xếp
- Upload ảnh
- JWT Authentication
- Swagger/OpenAPI
- Unit Test
- Integration Test

---

# 13. Kết Luận

Hệ thống được xây dựng theo kiến trúc phân tầng của Spring Boot, sử dụng Spring Data JPA để thao tác cơ sở dữ liệu MySQL. Phiên bản hiện tại đã hỗ trợ đầy đủ các chức năng CRUD đối với đối tượng Candidate, đồng thời có cấu trúc rõ ràng giúp dễ dàng mở rộng thêm các tính năng như xác thực người dùng, tìm kiếm, phân trang và kiểm thử trong tương lai.