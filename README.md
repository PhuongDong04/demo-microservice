🚀 ele-microservice-base (demo-microservice)

Base template cho hệ thống Microservices viết bằng Java 17 & Spring Boot 4, tích hợp sẵn API Gateway, MySQL (Liquibase), Redis Cache, Apache Kafka (KRaft) và Docker Compose để khởi tạo nhanh các dự án mới.

✨ Tính năng nền tảng có sẵn
Maven Multi-Module: Tách biệt common-core (thư viện dùng chung), api-gateway (cổng vào duy nhất) và base-service (khuôn mẫu microservice).
Chuẩn hóa API & Xử lý lỗi tập trung: Mọi response đều bọc trong ApiResponse<T> (code, message, result); GlobalExceptionHandler trả đúng HTTP Status cho AppException, lỗi @Valid và lỗi hệ thống.
Distributed Tracing cơ bản: CorrelationIdFilter tự động gắn X-Correlation-Id vào Header và MDC log xuyên suốt từ HTTP Request đến Kafka Event.
Redis Cache (JSON): Cấu hình sẵn RedisTemplate<String, Object> lưu key dạng String và value dạng JSON kèm TTL mặc định.
Kafka Event-Driven (KRaft): Đóng gói message theo chuẩn BaseEvent<T> (eventId, eventType, sourceService, correlationId, timestamp, payload), kèm Kafka UI để quan sát trực quan.
Database Migration: Tích hợp sẵn Liquibase kết hợp JPA ddl-auto: validate.
Code Quality: Tích hợp Spotless (Google Java Format).
🛠️ Công nghệ sử dụng
Thành phần	Công nghệ / Phiên bản
Language & Core	Java 17, Spring Boot 4.0.4
API Gateway	Spring Cloud 2025.1.2 (Gateway WebFlux)
Database & Migration	MySQL 8.0, Spring Data JPA, Liquibase
Cache	Redis 7 (spring-boot-starter-data-redis)
Message Broker	Apache Kafka 3.8.0 (KRaft mode) + Kafka UI
Docs & Monitoring	SpringDoc OpenAPI 3.1.1, Spring Boot Actuator
Code Format	Lombok, Spotless (google-java-format)
🏗️ Kiến trúc & Luồng dữ liệu
Tổng quan hệ thống
Luồng Request, Redis & Kafka
📂 Cấu trúc thư mục
text
ele-microservice-base/
├── pom.xml                      # Parent POM (quản lý version, Spotless, modules)
├── docker-compose.yml           # MySQL, Redis, Kafka (KRaft), Kafka UI
├── docker/mysql/init.sql        # Script khởi tạo database ele_base_db
├── common-core/                 # Thư viện dùng chung (ApiResponse, BaseEntity, BaseEvent, AutoConfig...)
├── base-service/                # Service mẫu kết nối sẵn DB, Redis, Kafka (Port 8081)
└── api-gateway/                 # Cổng vào duy nhất & cấu hình CORS tập trung (Port 8080)
⚡ Hướng dẫn chạy nhanh (Quick Start)
1. Yêu cầu môi trường
JDK 17+
Docker Desktop
Git
2. Clone dự án & bật hạ tầng Docker
bash
git clone https://github.com/PhuongDong04/demo-microservice.git
cd demo-microservice
# Khởi chạy MySQL, Redis, Kafka, Kafka UI
docker compose up -d
docker compose ps

Đợi trạng thái của ele-mysql, ele-redis, ele-kafka chuyển sang (healthy).

3. Build & chạy các service

Mở 2 cửa sổ Terminal tại thư mục gốc:

bash
# Terminal 1 - Chạy base-service (Port 8081)
./mvnw -pl base-service spring-boot:run
# Terminal 2 - Chạy api-gateway (Port 8080)
./mvnw -pl api-gateway spring-boot:run

(Trên Windows PowerShell, thay ./mvnw bằng .\mvnw.cmd).

🧪 Kiểm thử nhanh các Endpoint mẫu
Mục đích	Method	URL	Kết quả kỳ vọng
Kiểm tra Health (DB & Redis)	GET	http://localhost:8081/actuator/health	"status": "UP"
Kiểm tra Gateway	GET	http://localhost:8080/api/system/ping	200 OK + "base-service is running"
Test ghi/đọc Redis	POST	http://localhost:8080/api/system/test-redis?value=abc	200 OK + "result": "abc"
Test bắn/nhận Kafka	POST	http://localhost:8080/api/system/test-kafka?msg=hello	200 OK + Consumer log & Kafka UI có message
Test Exception Handler	GET	http://localhost:8080/api/system/test-error	404 Not Found + JSON ApiResponse
Các cổng mặc định
API Gateway: http://localhost:8080
Swagger UI (base-service): http://localhost:8081/swagger-ui.html
Kafka UI: http://localhost:8090
MySQL (Docker): localhost:3307 (ele_base_db)
Redis: localhost:6379
Kafka Broker: localhost:9092
🧩 Cách tạo thêm Microservice mới từ Base
Copy thư mục base-service thành <ten-service>-service (đổi artifactId và tên package).
Khai báo <module><ten-service>-service</module> vào pom.xml gốc.
Thêm câu lệnh CREATE DATABASE mới vào docker/mysql/init.sql, đổi server.port và DB_URL trong application.yml.
Thêm route mới vào api-gateway/src/main/resources/application.yml.
