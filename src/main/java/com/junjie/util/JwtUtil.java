package com.junjie.util;


import com.junjie.config.JwtConfig;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

/**
 * JWT（JSON Web Token）工具类
 * <p>
 * 该类封装了JWT相关的常用操作方法，是实现JWT无状态认证的核心工具。
 * 主要功能包括：
 * 1. 生成JWT Token：登录成功后根据用户信息生成Token
 * 2. 解析JWT Token：从Token中提取用户名、过期时间等信息（Claims）
 * 3. 验证JWT Token：检查Token是否属于指定用户、是否过期
 * </p>
 * <p>
 * 使用的JWT库是JJWT（io.jsonwebtoken），采用HS256对称加密算法进行签名。
 * 密钥通过JwtConfig从配置文件中读取。
 * </p>
 *
 * @author example
 */
@Component
public class JwtUtil {

    /**
     * JWT配置类，注入密钥、过期时间、请求头等配置信息
     */
    @Resource
    private JwtConfig jwtConfig;

    /**
     * 根据配置的密钥字符串生成JWT签名用的SecretKey对象
     * <p>
     * 使用Keys.hmacShaKeyFor()方法将配置中的字符串密钥（secret）
     * 转换为符合HMAC-SHA算法要求的SecretKey对象。
     * 密钥以UTF-8编码转换为字节数组，密钥长度需要满足算法要求（HS256至少256位）。
     * </p>
     *
     * @return SecretKey HMAC签名密钥对象
     */
    private SecretKey getSecretKey() {
        return Keys.hmacShaKeyFor(jwtConfig.getSecret().getBytes(StandardCharsets.UTF_8));
    }

    /**
     * 从JWT Token中提取用户名（Subject）
     * <p>
     * JWT的标准Claims中，subject字段通常存储用户的唯一标识，
     * 本项目中将其存储为登录用户名。
     * </p>
     *
     * @param token JWT Token字符串
     * @return String 提取出的用户名
     */
    public String getUsernameFromToken(String token) {
        return getClaimFromToken(token, Claims::getSubject);
    }

    /**
     * 从JWT Token中提取过期时间（Expiration）
     * <p>
     * 获取JWT标准Claims中的exp字段，表示Token的有效截止时间。
     * 用于判断Token是否已过期。
     * </p>
     *
     * @param token JWT Token字符串
     * @return Date Token的过期时间
     */
    public Date getExpirationFromToken(String token) {
        return getClaimFromToken(token, Claims::getExpiration);
    }

    /**
     * 从JWT Token中获取指定的声明（Claims）值
     * <p>
     * 通用的Claims提取方法，通过传入一个函数式接口（Claims -> T）来灵活提取任意Claims字段。
     * 使用示例：getClaimFromToken(token, Claims::getIssuedAt) 获取签发时间
     * 内部调用getAllClaimsFromToken解析出所有Claims后，再应用传入的解析函数。
     * </p>
     *
     * @param token          JWT Token字符串
     * @param claimsResolver Claims解析函数，入参Claims，出参目标类型T
     * @param <T>            返回值的泛型类型
     * @return T 解析出的声明值
     */
    public <T> T getClaimFromToken(String token, Function<Claims, T> claimsResolver) {
        Claims claims = getAllClaimsFromToken(token);
        return claimsResolver.apply(claims);
    }

    /**
     * 从JWT Token中解析并获取所有声明（Claims）
     * <p>
     * 使用JJWT的解析器Builder构建JWT解析器，设置签名密钥后对Token进行解析。
     * parseClaimsJws()方法会同时完成：
     * 1. Token格式验证
     * 2. 签名验证（防止篡改）
     * 3. 返回包含所有声明的Claims对象
     * 如果Token格式错误、签名无效或已过期，会抛出JwtException及其子类异常。
     * </p>
     *
     * @param token JWT Token字符串
     * @return Claims 包含所有自定义声明和标准声明的对象
     */
    private Claims getAllClaimsFromToken(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSecretKey())   // 设置验证签名的密钥
                .build()                         // 构建JWT解析器
                .parseClaimsJws(token)           // 解析Token，同时验证签名
                .getBody();                      // 获取Claims主体部分
    }

    /**
     * 检查JWT Token是否已过期
     * <p>
     * 从Token中提取过期时间，与当前系统时间进行比较。
     * 如果过期时间早于当前时间，则认为Token已过期。
     * </p>
     *
     * @param token JWT Token字符串
     * @return Boolean true-已过期 false-未过期
     */
    private Boolean isTokenExpired(String token) {
        Date expiration = getExpirationFromToken(token);
        return expiration.before(new Date());
    }

    /**
     * 根据用户详情生成JWT Token
     * <p>
     * 用户登录成功后调用此方法生成Token。
     * 以用户名为Subject，当前不添加额外的自定义Claims。
     * </p>
     *
     * @param userDetails 用户详情对象（包含用户名等信息）
     * @return String 生成的JWT Token字符串
     */
    public String generateToken(UserDetails userDetails) {
        // 创建空的Claims Map，如果需要添加用户ID、角色等自定义信息可以在这里put
        Map<String, Object> claims = new HashMap<>(2);
        return generateToken(claims, userDetails.getUsername());
    }

    /**
     * 内部方法：根据声明和主题生成JWT Token
     * <p>
     * 实际生成Token的方法，设置标准的JWT字段：
     * - claims：自定义声明（如用户ID、角色等额外信息）
     * - subject：主题，存储用户名
     * - issuedAt：签发时间，为当前时间
     * - expiration：过期时间，由当前时间加上配置的过期秒数计算
     * 最后使用HS256算法和密钥进行签名，调用compact()生成紧凑的字符串格式Token。
     * </p>
     *
     * @param claims  自定义声明Map，可放入需要随Token传输的非敏感数据
     * @param subject 主题（Subject），本项目存储用户登录名
     * @return String 生成的JWT Token字符串
     */
    private String generateToken(Map<String, Object> claims, String subject) {
        // 计算过期时间：配置的过期秒数 * 1000 转为毫秒
        long expiration = jwtConfig.getExpire() * 1000L;
        Date expirationDate = new Date(System.currentTimeMillis() + expiration);

        // 使用JJWT的Builder模式构建JWT并签名
        return Jwts.builder()
                .setClaims(claims)                     // 设置自定义声明
                .setSubject(subject)                   // 设置主题（用户名）
                .setIssuedAt(new Date())               // 设置签发时间
                .setExpiration(expirationDate)         // 设置过期时间
                .signWith(getSecretKey(), SignatureAlgorithm.HS256)  // 使用HS256算法和密钥签名
                .compact();                            // 生成紧凑格式的Token字符串
    }

    /**
     * 验证JWT Token是否有效
     * <p>
     * 验证Token有效性需要同时满足两个条件：
     * 1. Token中存储的用户名（subject）与传入的userDetails中的用户名一致
     *    （防止将A的Token用于B的请求）
     * 2. Token未超过过期时间
     * </p>
     * <p>
     * 注意：签名无效、格式错误的Token在调用getUsernameFromToken时就会抛出异常，
     * 能走到这一步已经说明Token格式和签名都是合法的。
     * </p>
     *
     * @param token       JWT Token字符串
     * @param userDetails 当前请求对应加载出的用户详情
     * @return Boolean true-Token有效 false-Token无效
     */
    public Boolean validateToken(String token, UserDetails userDetails) {
        String username = getUsernameFromToken(token);
        // 用户名匹配 + 未过期 = 有效
        return username.equals(userDetails.getUsername()) && !isTokenExpired(token);
    }
} 