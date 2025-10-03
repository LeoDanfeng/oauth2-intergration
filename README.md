# OAuth2 集成示例项目

这是一个基于 Spring Security 和 Spring Authorization Server 构建的 OAuth2 集成示例项目，演示了完整的 OAuth2 授权流程和不同组件间的交互。

## 技术栈及版本

- **Java 版本**: Java 17
- **Spring Boot**: 3.3.0
- **Spring Security**: 6.3.0
- **Spring Authorization Server**: 1.2.4
- **构建工具**: Maven

## 项目结构及功能

该项目采用模块化设计，主要包括以下几个子模块：

### 1. authorization-server (授权服务器)

实现了符合 OAuth2 和 OpenID Connect 规范的授权服务器：

- 支持多种授权模式（Authorization Code、Refresh Token、Client Credentials）
- 提供 JWT 和 opaque token 两种令牌类型支持
- 内置用户认证和客户端注册管理
- 提供 JWKS 端点用于 JWT 验证
- 实现了 OIDC 的发现端点

关键配置：
- 端口: 9000
- 默认用户: user/password
- 客户端:
    - login-client/openid-connect (用于登录流程)
    - messaging-client/secret (用于服务间通信)

### 2. login (OAuth2 客户端)

实现了标准的 OAuth2 登录客户端应用：

- 集成 Thymeleaf 模板引擎
- 支持通过授权服务器进行用户身份验证
- 展示获取到的用户信息和访问令牌
- 实现了循环地址重定向过滤器以确保正确运行

关键配置：
- 端口: 8080
- 自动重定向 localhost 到 127.0.0.1

### 3. resource-server (资源服务器)

包含两个不同的资源服务器实现：

#### hello-security (JWT 资源服务器)

- 基于 JWT 令牌验证的资源服务器
- 通过 JWKS 端点验证令牌签名
- 实现了基于 scope 的访问控制

关键配置：
- 端口: 8081

#### apaque (Opaque Token 资源服务器)

- 基于不透明令牌验证的资源服务器
- 通过内省(Introspection)端点验证令牌有效性
- 同样实现了基于 scope 的访问控制

关键配置：
- 端口: 8082

## 运行说明

1. 首先启动 `authorization-server` 模块
2. 然后可以启动 `login` 或任一 `resource-server` 模块
3. 访问 `http://127.0.0.1:8080` 开始 OAuth2 登录流程

## 主要特性演示

- OAuth2 授权码流程
- OpenID Connect 用户认证
- JWT 和 Opaque Token 两种令牌机制
- 单点登录(SSO)能力
- 基于 Scope 的访问控制
- 微服务架构下的安全通信
