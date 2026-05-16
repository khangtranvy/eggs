# API Documentation - Trại Gà

## Authentication

API hỗ trợ 2 cách truyền JWT token:

### 1. Header Authorization (khuyên dùng cho API clients)
```
Authorization: Bearer <your_jwt_token>
```

### 2. HTTP Cookie (tự động cho browser)
Sau khi đăng nhập thành công, server sẽ tự động set cookie `jwt_token` với JWT token.
Browser sẽ tự động gửi cookie này trong các request tiếp theo.

## 1. Đăng nhập
**POST** `/api/auth/login`

**Request Body:**
```json
{
  "username": "your_username",
  "password": "your_password"
}
```

**Response:**
```json
{
  "statusCode": 200,
  "message": "Đăng nhập thành công",
  "data": {
    "id": 1,
    "username": "user",
    "hoTen": "Nguyễn Văn A",
    "soDienThoai": "0123456789",
    "ngayTao": "2026-05-08T10:00:00",
    "roles": [...],
    "farms": [...],
    "token": "eyJhbGciOiJIUzI1NiJ9..."
  }
}
```

**Cookie được set:** `jwt_token` (HTTP-only, expires in 24 hours)

## 2. Đăng xuất
**POST** `/api/auth/logout`

**Response:**
```json
{
  "statusCode": 200,
  "message": "Đăng xuất thành công",
  "data": null
}
```

**Cookie được xóa:** `jwt_token`

## 1. Đăng nhập
**POST** `/api/auth/login`

**Request Body:**
```json
{
  "username": "your_username",
  "password": "your_password"
}
```

**Response:**
```json
{
  "statusCode": 200,
  "message": "Đăng nhập thành công",
  "data": {
    "id": 1,
    "username": "user",
    "hoTen": "Nguyễn Văn A",
    "soDienThoai": "0123456789",
    "ngayTao": "2026-05-08T10:00:00",
    "roles": [...],
    "farms": [...],
    "token": "eyJhbGciOiJIUzI1NiJ9..."
  }
}
```

## 2. CRUD Trại Gà

### 2.1 Lấy danh sách trại gà (có phân trang và tìm kiếm)
**GET** `/api/trai-ga?page=0&size=10&search=keyword`

**Parameters:**
- `page` (optional, default: 0): Số trang
- `size` (optional, default: 10): Số bản ghi mỗi trang
- `search` (optional): Từ khóa tìm kiếm theo tên trại hoặc địa chỉ

**Response:**
```json
{
  "statusCode": 200,
  "message": "Danh sách trại gà",
  "data": {
    "content": [
      {
        "id": 1,
        "tenTrai": "Trại gà ABC",
        "diaChi": "123 Đường XYZ, Quận 1",
        "ngayTao": "2026-05-08T10:00:00"
      }
    ],
    "pageable": {
      "pageNumber": 0,
      "pageSize": 10,
      "sort": {
        "empty": true,
        "sorted": false,
        "unsorted": true
      },
      "offset": 0,
      "paged": true,
      "unpaged": false
    },
    "totalPages": 1,
    "totalElements": 1,
    "last": true,
    "size": 10,
    "number": 0,
    "sort": {
      "empty": true,
      "sorted": false,
      "unsorted": true
    },
    "numberOfElements": 1,
    "first": true,
    "empty": false
  }
}
```

### 2.2 Lấy chi tiết trại gà theo ID
**GET** `/api/trai-ga/{id}`

**Response:**
```json
{
  "statusCode": 200,
  "message": "Chi tiết trại gà",
  "data": {
    "id": 1,
    "tenTrai": "Trại gà ABC",
    "diaChi": "123 Đường XYZ, Quận 1",
    "ngayTao": "2026-05-08T10:00:00"
  }
}
```

### 2.3 Tạo trại gà mới
**POST** `/api/trai-ga`

**Request Body:**
```json
{
  "tenTrai": "Trại gà mới",
  "diaChi": "456 Đường DEF, Quận 2"
}
```

**Response:**
```json
{
  "statusCode": 201,
  "message": "Tạo trại gà thành công",
  "data": {
    "id": 2,
    "tenTrai": "Trại gà mới",
    "diaChi": "456 Đường DEF, Quận 2",
    "ngayTao": "2026-05-08T11:00:00"
  }
}
```

### 2.4 Cập nhật trại gà
**PUT** `/api/trai-ga/{id}`

**Request Body:**
```json
{
  "tenTrai": "Trại gà ABC (đã cập nhật)",
  "diaChi": "789 Đường GHI, Quận 3"
}
```

**Response:**
```json
{
  "statusCode": 200,
  "message": "Cập nhật trại gà thành công",
  "data": {
    "id": 1,
    "tenTrai": "Trại gà ABC (đã cập nhật)",
    "diaChi": "789 Đường GHI, Quận 3",
    "ngayTao": "2026-05-08T10:00:00"
  }
}
```

### 2.5 Xóa trại gà
**DELETE** `/api/trai-ga/{id}`

**Response:**
```json
{
  "statusCode": 200,
  "message": "Xóa trại gà thành công",
  "data": null
}
```

## Error Responses

### 401 Unauthorized (Token không hợp lệ hoặc hết hạn)
```json
{
  "statusCode": 401,
  "message": "Unauthorized",
  "data": null
}
```

### 400 Bad Request (Dữ liệu không hợp lệ)
```json
{
  "statusCode": 400,
  "message": "tenTrai: Tên trại không được để trống",
  "data": null
}
```

### 404 Not Found (Không tìm thấy trại gà)
```json
{
  "statusCode": 404,
  "message": "Trại gà không tồn tại",
  "data": null
}
```

### 500 Internal Server Error
```json
{
  "statusCode": 500,
  "message": "Lỗi hệ thống",
  "data": null
}
```

## Testing với Postman

### Cách 1: Sử dụng Header Authorization
1. **Login để lấy token:**
   - Method: POST
   - URL: `http://localhost:8080/api/auth/login`
   - Body: raw JSON với username/password
   - Copy token từ response

2. **Gọi API CRUD:**
   - Method: GET/POST/PUT/DELETE
   - URL: `http://localhost:8080/api/trai-ga` (với path params nếu cần)
   - Headers: `Authorization: Bearer <token>`

### Cách 2: Sử dụng Cookie (cho browser testing)
1. **Login:**
   - Method: POST
   - URL: `http://localhost:8080/api/auth/login`
   - Body: raw JSON với username/password
   - Server sẽ tự động set cookie `jwt_token`

2. **Gọi API CRUD:**
   - Method: GET/POST/PUT/DELETE
   - URL: `http://localhost:8080/api/trai-ga`
   - **Không cần header Authorization** - cookie sẽ được gửi tự động

### Cách 3: Testing với Browser
1. Truy cập `http://localhost:8080/mvc/login` để đăng nhập qua form
2. Sau khi đăng nhập, cookie sẽ được set
3. Sử dụng browser dev tools hoặc curl để test API:
   ```bash
   curl -X GET http://localhost:8080/api/trai-ga \
        -b "jwt_token=<your_token>"
   ```
