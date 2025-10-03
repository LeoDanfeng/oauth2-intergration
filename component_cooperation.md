# OAuth2 登录流程中的 Spring 框架组件

## 核心组件分类

### 授权服务器组件

- `OAuth2AuthorizationServerConfiguration`: 应用 OAuth2 授权服务器默认配置
- `AuthorizationServerSettings`: 配置授权服务器的基本设置如 issuer 等
- `RegisteredClientRepository`: 管理注册的客户端信息
- `JwtDecoder`: 解码和验证 JWT 令牌
- `JWKSource`: 提供 JSON Web Key Set 用于 JWT 签名验证
- `UserDetailsService`: 处理用户认证详情
- `SecurityFilterChain`: 配置安全过滤器链，包括授权端点保护

### 客户端组件

- `OAuth2AuthorizedClient`: 代表已授权的客户端，包含访问令牌等信息
- `OAuth2User`: 代表已认证的 OAuth2 用户信息
- `OAuth2LoginAuthenticationFilter`: 处理 OAuth2 登录认证请求
- `OAuth2AuthorizationRequestRedirectFilter`: 将用户重定向到授权服务器
- `SecurityFilterChain`: 配置客户端的安全过滤器链

### 资源服务器组件

#### JWT 资源服务器
- `JwtDecoder`: 验证 JWT 令牌的有效性和签名
- `BearerTokenAuthenticationFilter`: 从请求中提取 bearer token
- `SecurityFilterChain`: 配置资源服务器的安全策略

#### Opaque Token 资源服务器
- `OpaqueTokenIntrospector`: 通过内省端点验证不透明令牌
- `BearerTokenAuthenticationFilter`: 从请求中提取 bearer token
- `SecurityFilterChain`: 配置资源服务器的安全策略

## 流程交互说明

1. **授权请求阶段**
    - `OAuth2AuthorizationRequestRedirectFilter` 拦截未认证请求
    - 重定向用户到授权服务器的授权端点

2. **用户认证阶段**
    - 授权服务器通过 `UserDetailsService` 验证用户身份
    - 用户同意授权后生成授权码

3. **令牌交换阶段**
    - 客户端通过 `OAuth2LoginAuthenticationFilter` 处理回调
    - 使用授权码向授权服务器请求访问令牌

4. **资源访问阶段**
    - JWT 资源服务器通过 `JwtDecoder` 验证令牌
    - Opaque Token 资源服务器通过 `OpaqueTokenIntrospector` 验证令牌
    - `BearerTokenAuthenticationFilter` 提取并验证访问令牌
    - 验证通过后允许访问受保护资源