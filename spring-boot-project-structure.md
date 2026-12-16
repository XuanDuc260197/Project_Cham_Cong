# Cấu Trúc Thư Mục Dự Án Spring Boot (`attendance-system`)

Tài liệu mô tả sơ đồ tổ chức mã nguồn cho hệ thống quản lý chấm công sử dụng kiến trúc phân tầng (Layered Architecture) trong **Spring Boot**.

## Sơ đồ cây thư mục

```text
attendance-system/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/company/attendance/
│   │   │       ├── AttendanceApplication.java          # Class khởi chạy ứng dụng (@SpringBootApplication)
│   │   │       │
│   │   │       ├── config/                             # Cấu hình hệ thống & Bean
│   │   │       │   ├── JacksonConfig.java              # Cấu hình ObjectMapper (định dạng ngày giờ)
│   │   │       │   └── AsyncConfig.java                # Cấu hình xử lý bất đồng bộ (@EnableAsync)
│   │   │       │
│   │   │       ├── controller/                         # Tầng tiếp nhận HTTP Request
│   │   │       │   ├── device/                         # API riêng cho máy chấm công gọi vào
│   │   │       │   │   └── AdmsPushController.java     # Hứng gói tin /iclock/cdata (Plain Text)
│   │   │       │   └── api/                            # RESTful API chuẩn JSON cho Web/App quản trị
│   │   │       │       ├── EmployeeController.java     # Quản lý hồ sơ nhân viên
│   │   │       │       └── AttendanceController.java   # Xem báo cáo, lịch sử chấm công
│   │   │       │
│   │   │       ├── parser/                             # Bộ chuyển đổi định dạng dữ liệu thô
│   │   │       │   └── AdmsDataParser.java             # Parse Plain Text (\t) -> JSON -> DTO/Entity
│   │   │       │
│   │   │       ├── service/                            # Tầng xử lý nghiệp vụ (Business Logic)
│   │   │       │   ├── AttendanceService.java          # Interface xử lý chấm công
│   │   │       │   ├── EmployeeService.java            # Interface quản lý nhân viên
│   │   │       │   └── impl/                           # Các class triển khai (@Service)
│   │   │       │       ├── AttendanceServiceImpl.java  # Xử lý lưu log, chống trùng lặp, map NV
│   │   │       │       └── EmployeeServiceImpl.java
│   │   │       │
│   │   │       ├── repository/                         # Tầng giao tiếp PostgreSQL (Spring Data JPA)
│   │   │       │   ├── EmployeeRepository.java
│   │   │       │   ├── DeviceRepository.java
│   │   │       │   └── AttendanceLogRepository.java
│   │   │       │
│   │   │       ├── entity/                             # Các class ánh xạ bảng PostgreSQL (@Entity)
│   │   │       │   ├── Employee.java
│   │   │       │   ├── Device.java
│   │   │       │   └── AttendanceLog.java
│   │   │       │
│   │   │       ├── dto/                                # Đối tượng truyền dữ liệu (Request/Response JSON)
│   │   │       │   ├── request/
│   │   │       │   │   └── EmployeeCreateRequest.java
│   │   │       │   └── response/
│   │   │       │       └── AttendanceLogResponse.java
│   │   │       │
│   │   │       └── exception/                          # Xử lý lỗi tập trung
│   │   │           └── GlobalExceptionHandler.java     # Bắt lỗi chung (@RestControllerAdvice)
│   │   │
│   │   └── resources/
│   │       ├── application.yml                         # Cấu hình kết nối PostgreSQL, port, logging
│   │       └── db/migration/                           # Quản lý phiên bản SQL (nếu dùng Flyway)
│   │           └── V1__init_attendance_tables.sql      # File SQL tạo 3 bảng đã thiết kế
│   │
│   └── test/                                           # Viết Unit Test & Integration Test
│       └── java/
│           └── com/company/attendance/
│               └── parser/
│                   └── AdmsDataParserTest.java         # Test thử chuỗi Plain Text từ máy TA-303
│
├── pom.xml                                             # Khai báo thư viện (Web, JPA, PostgreSQL, Lombok)
└── README.md
```

## Tóm tắt vai trò các thành phần chính

- **`config/`**: Chứa các lớp cấu hình Bean dùng chung như `ObjectMapper` (Jackson) và xử lý bất đồng bộ (`@EnableAsync`).
- **`controller/`**: Phân tách rõ giữa luồng nhận dữ liệu thô từ thiết bị (`device/`) và luồng RESTful API chuẩn JSON cho ứng dụng quản trị (`api/`).
- **`parser/`**: Đảm nhiệm việc bóc tách dữ liệu văn bản thuần phân tách Tab (`	`) từ máy chấm công sang chuẩn JSON và đối tượng Java.
- **`service/`**: Xử lý toàn bộ nghiệp vụ cốt lõi như đối chiếu mã nhân viên, chống trùng lặp bản ghi và ghi nhận lịch sử chấm công.
- **`repository/` & `entity/`**: Giao tiếp trực tiếp với cơ sở dữ liệu PostgreSQL thông qua Spring Data JPA.
- **`dto/` & `exception/`**: Chuẩn hóa cấu trúc dữ liệu giao tiếp API và xử lý ngoại lệ tập trung toàn hệ thống.
