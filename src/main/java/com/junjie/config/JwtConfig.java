package com.junjie.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * JWT（JSON Web Token）配置属性类
 * <p>
 * 该类使用Spring Boot的@ConfigurationProperties机制，从application.yml或application.properties
 * 配置文件中读取前缀为"jwt"的配置项，并自动按字段名进行类型安全的绑定。
 * 使用@Component注解将该类注册为Spring容器中的Bean，其他组件（如JwtUtil、JwtAuthenticationFilter）
 * 可通过@Resource/@Autowired直接注入使用。
 * </p>
 * <p>
 * 配置文件示例（application.yml）：
 * <pre>
 * jwt:
 *   secret: YourSuperSecretKeyMustBeAtLeast256BitsLongForHS256xxxxx   # 签名密钥（强烈建议生产环境使用随机强密码）
 *   expire: 86400                                                    # Token有效期，单位：秒（86400秒 = 24小时）
 *   header: Authorization                                            # 存放Token的HTTP请求头名称
 *   tokenPrefix: "Bearer "                                           # Token前缀（注意末尾空格）
 * </pre>
 * </p>
 *
 * @author example
 */
@Data
@Component
@ConfigurationProperties(prefix = "jwt")
public class JwtConfig {

    /**
     * JWT签名密钥（Secret Key）
     * <p>
     * 用于HMAC-SHA256算法对JWT进行签名和验签的对称密钥，是保障JWT安全性的核心配置。
     * 使用要求：
     * 1. 长度要求：HS256算法要求密钥至少为256位（即32个ASCII字符以上），否则会抛出异常
     * 2. 复杂度要求：建议使用大小写字母+数字+特殊符号混合的随机字符串，避免使用弱密码
     * 3. 保密要求：该密钥属于敏感信息，严禁硬编码、提交到Git仓库、或泄露给无关人员
     *    生产环境建议通过环境变量、配置中心加密配置等方式注入
     * 4. 一致性要求：多实例部署时所有实例必须使用相同的密钥，否则实例间无法互相验证Token
     * </p>
     */
    private String secret;

    /**
     * JWT Token的有效期（单位：秒）
     * <p>
     * 从Token签发时刻（iat）算起，超过该秒数后Token自动失效，后端会拒绝认证。
     * 过期后用户必须重新登录获取新的Token。该值需要根据业务场景权衡设置：
     * - 安全要求高的后台管理系统：建议设置较短（如1小时 = 3600秒），配合刷新Token机制
     * - 学生/教师日常使用的系统：可设置为1-7天（86400 ~ 604800秒），提升用户体验
     * 设置为永久有效存在安全风险，一旦Token泄露可被无限期滥用。
     * </p>
     */
    private Long expire;

    /**
     * 携带JWT Token的HTTP请求头名称
     * <p>
     * 前端发起需要认证的请求时，必须将Token放入此名称的请求头中。
     * 按HTTP协议和OAuth2规范，标准名称为"Authorization"。
     * JwtAuthenticationFilter会从该请求头中取值并解析。
     * 例：Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.xxx...
     * </p>
     */
    private String header;

    /**
     * JWT Token前缀
     * <p>
     * 按OAuth2 Bearer Token规范，Token在请求头中通常带有固定前缀（如"Bearer "），
     * 实际JWT字符串在该前缀之后。JwtAuthenticationFilter解析时会先去除此前缀，
     * 再将剩余部分传给JwtUtil进行验签解析。
     * 注意：标准前缀末尾包含一个空格，配置时不要遗漏，例如"Bearer "（有空格）。
     * </p>
     */
    private String tokenPrefix;
} 