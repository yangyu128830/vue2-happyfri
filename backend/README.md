# HappyFri Backend API

## 项目介绍
HappyFri后端API服务，提供用户登录、注册等功能。

## 技术栈
- Spring Boot 2.7.15
- Spring Security
- JWT
- Spring Data JPA
- MySQL

## 项目结构
```
backend/
├── src/
│   ├── main/
│   │   ├── java/com/happyfri/
│   │   │   ├── HappyFriApplication.java  # Spring Boot主类
│   │   │   ├── config/                   # 配置类
│   │   │   │   └── SecurityConfig.java   # 安全配置
│   │   │   ├── controller/               # 控制器
│   │   │   │   └── AuthController.java   # 认证控制器
│   │   │   ├── entity/                   # 实体类
│   │   │   │   └── User.java             # 用户实体
│   │   │   ├── model/                    # 请求响应模型
│   │   │   │   ├── AuthRequest.java      # 认证请求
│   │   │   │   └── AuthResponse.java     # 认证响应
│   │   │   ├── repository/               # 数据访问层
│   │   │   │   └── UserRepository.java   # 用户仓库
│   │   │   ├── service/                  # 服务层
│   │   │   │   └── UserDetailsServiceImpl.java  # 用户详情服务
│   │   │   └── util/                     # 工具类
│   │   │       └── JwtUtil.java          # JWT工具
│   │   └── resources/
│   │       ├── application.properties     # 配置文件
│   │       └── schema.sql                 # 数据库初始化脚本
│   └── test/                              # 测试代码
└── pom.xml                                # Maven配置
```

## 配置说明

### 数据库配置
在`application.properties`中配置数据库连接：
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/happyfri?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=root
```

### JWT配置
```properties
jwt.secret=happyfri-secret-key-123456789012345678901234567890
jwt.expiration=86400000  # 24小时
```

### 服务器配置
```properties
server.port=8081
```

## API接口

### 登录
- URL: `/api/login`
- Method: POST
- Request Body:
  ```json
  {
    "username": "admin",
    "password": "123456"
  }
  ```
- Response:
  ```json
  {
    "token": "eyJhbGciOiJIUzUxMiJ9...",
    "username": "admin",
    "message": "登录成功",
    "code": 200
  }
  ```

### 注册
- URL: `/api/register`
- Method: POST
- Request Body:
  ```json
  {
    "username": "admin",
    "password": "123456"
  }
  ```
- Response:
  ```json
  {
    "token": null,
    "username": "admin",
    "message": "注册成功",
    "code": 200
  }
  ```

## 运行项目

### 1. 创建数据库
```sql
CREATE DATABASE happyfri;
```

### 2. 运行后端服务
```bash
cd backend
mvn spring-boot:run
```

### 3. 运行前端服务
```bash
npm run dev
```

## 注意事项

1. 确保MySQL服务已启动
2. 默认端口为8081，可在配置文件中修改
3. 首次运行会自动创建user表
4. 密码使用BCrypt加密存储