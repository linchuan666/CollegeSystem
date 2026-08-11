package com.junjie;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Spring Boot 项目启动类（程序入口）
 * <p>
 * 该类是整个高校管理系统（CollegeSystem）Spring Boot应用的启动入口，
 * 运行其main方法即可启动内嵌的Tomcat容器并初始化整个Spring应用上下文。
 * </p>
 * <p>
 * 核心注解说明：
 * 1. @SpringBootApplication：这是一个组合注解，等同于以下三个注解的合集：
 *    - @SpringBootConfiguration：标记该类为Spring Boot的配置类，允许通过此类配置Bean
 *    - @EnableAutoConfiguration：开启Spring Boot的自动装配机制，根据项目依赖（如MyBatis、
 *      Spring Security、Spring Web等）自动加载和配置对应的Bean，省去大量XML配置
 *    - @ComponentScan：开启组件扫描，默认扫描该类所在包（com.junjie）及其子包下所有带
 *      @Component、@Service、@Controller、@Configuration、@Mapper等注解的类，将其注册到Spring容器中
 * <p>
 * 2. @MapperScan("com.junjie.mapper")：MyBatis提供的扫描注解，指定Mapper接口所在的包路径，
 *    Spring会自动为该包下所有的Mapper接口（如StudentMapper、TeacherMapper、ScoreMapper等）
 *    生成动态代理实现类并注册到容器中，Service层即可直接通过@Resource/@Autowired注入使用。
 *    若不使用该注解，则需要在每个Mapper接口上单独添加@Mapper注解。
 * </p>
 * <p>
 * 启动流程简述：
 * 1. 调用SpringApplication.run() → 加载Spring Boot启动引导
 * 2. 读取application.yml中的配置（端口、数据源、JWT参数、MyBatis-Plus配置等）
 * 3. 执行自动配置：创建DataSource、注册SqlSessionFactory、创建安全过滤链等
 * 4. 扫描并实例化所有Bean（Controller → Service → Mapper 等）
 * 5. 启动内嵌Tomcat服务器，默认监听8080端口
 * 6. 打印启动完成日志，应用开始对外提供REST API服务
 * </p>
 * <p>
 * 其他启动方式：
 * - 开发阶段：IDE中直接右键运行main方法
 * - 打包部署：先执行mvn package打成jar包，再运行 java -jar college-system.jar
 * - 自定义参数：可通过命令行参数覆盖配置，如 java -jar app.jar --server.port=8081
 * </p>
 */
@SpringBootApplication
@MapperScan("com.junjie.mapper")
public class SpringconfigApplication {

    /**
     * Spring Boot 应用程序主入口方法
     * <p>
     * JVM启动时会执行该静态方法，内部通过SpringApplication.run()方法
     * 完成整个Spring Boot应用的初始化和启动流程。
     * </p>
     *
     * @param args 命令行参数数组，支持通过--key=value格式传递启动参数覆盖配置文件
     *             例如：--server.port=8081 修改启动端口
     *             例如：--spring.profiles.active=prod 切换到生产环境配置
     */
    public static void main(String[] args) {
        // 参数1：当前启动类的Class对象，Spring用于确定根扫描包和加载相关注解
        // 参数2：命令行参数数组，透传给Spring进行参数解析
        // 返回值：ConfigurableApplicationContext（Spring容器上下文），此处未接收
        SpringApplication.run(SpringconfigApplication.class, args);
    }

}
