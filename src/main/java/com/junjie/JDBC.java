package com.junjie;
import java.sql.*;

/**
 * 原生JDBC数据库连接测试示例
 * <p>
 * 该类是一个基础的JDBC使用Demo，演示了不依赖任何框架（MyBatis、JPA等）时，
 * 如何通过Java标准的JDBC API手动操作MySQL数据库，是学习JDBC流程的入门参考。
 * 在正式业务代码中，项目统一使用MyBatis-Plus进行数据库操作。
 * </p>
 * <p>
 * 典型JDBC操作流程（7步法）：
 * 1. 注册（加载）数据库驱动：Class.forName("驱动类全类名")
 * 2. 建立数据库连接：DriverManager.getConnection(url, user, password)
 * 3. 创建Statement/PreparedStatement对象，用于向数据库发送SQL
 * 4. 编写SQL语句（DQL/DML/DDL）
 * 5. 执行SQL并处理执行结果：executeQuery()返回ResultSet，executeUpdate()返回影响行数
 * 6. 遍历ResultSet，读取查询结果（如有）
 * 7. 按"先创建后关闭"的顺序释放数据库资源（关闭ResultSet → Statement → Connection）
 * </p>
 * <p>
 * 注意事项：
 * - 本示例代码仅用于教学参考，连接参数（库名、用户名、密码）均为硬编码，请勿在生产代码中使用
 * - 生产环境推荐使用数据库连接池（HikariCP/Druid）管理连接，避免频繁创建和销毁Connection
 * - 生产环境推荐使用PreparedStatement替代Statement，防止SQL注入并提升性能
 * - 生产环境应使用try-with-resources语法自动关闭资源，避免连接泄露
 * </p>
 */
public class JDBC {


        /**
         * 程序入口：执行原生JDBC数据库查询演示
         * <p>
         * 本方法演示了完整的JDBC使用流程：
         * 加载驱动 → 获取连接 → 创建Statement → 执行SELECT语句 → 遍历ResultSet → 依次关闭资源
         * 同时在注释中保留了一条UPDATE语句的示例，用于对比增删改操作的写法差异。
         * </p>
         *
         * @param args 命令行参数（未使用）
         * @throws ClassNotFoundException 当找不到MySQL驱动类时抛出，通常是未引入mysql-connector-java依赖
         * @throws SQLException           当任何数据库操作失败时抛出（连接失败、SQL语法错误、列不存在等）
         */
        public static void main(String[] args) throws ClassNotFoundException, SQLException {
            // 步骤1：构造数据库连接URL
            // 格式：jdbc:mysql://主机名:端口号/数据库名
            // 示例：连接本机(localhost)的3306端口上名为tenghu的数据库
            //                                          库名
            String url = "jdbc:mysql://localhost:3306/tenghu";
            // 步骤2：指定数据库登录用户名（此处硬编码为root）
            String username="root";
            // 步骤3：指定数据库登录密码（此处硬编码为Root@0621，实际生产务必使用配置文件加密存储）
            String  password = "Root@0621";

            // 步骤4：加载并注册MySQL JDBC驱动类
            // MySQL Connector/J 8.x版本的驱动全类名：com.mysql.cj.jdbc.Driver
            // 5.x老版本的驱动名是com.mysql.jdbc.Driver，需要注意版本匹配
            //加载驱动
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 步骤5：通过DriverManager创建并获取数据库连接（Connection对象）
            // Connection代表Java进程与MySQL数据库之间的一条物理通信通道
            //连接数据库
            Connection connection = DriverManager.getConnection(url, username, password);

            // 步骤6：创建Statement对象，用于向数据库发送静态SQL语句
            // 注意：Statement存在SQL注入风险，生产代码请使用预编译的PreparedStatement
            //向数据库发送SQL的Statement
            Statement statement = connection.createStatement();

            // 步骤7：编写要执行的SQL语句（此处为DQL查询语句，查询Student表所有记录）
            //编写sql
            String sql = "select * from Student";

            // 步骤8：执行SQL查询，获取结果集ResultSet
            // executeQuery() 用于执行SELECT语句，返回包含所有查询行的ResultSet对象
            // executeUpdate() 用于执行INSERT/UPDATE/DELETE/DDL语句，返回int类型的影响行数
            //执行sql，返回结果集
            ResultSet resultSet = statement.executeQuery(sql);
//
//            // 以下是UPDATE语句的用法示例（已注释），演示DML语句的执行方式
//            // SQL：将id=1的学生name字段更新为"更改成功"
//            String other = "update Student set name='更改成功'where id=1";
//            // executeUpdate返回受影响的行数，值大于0表示更新成功
//            int otherresult = statement.executeUpdate(other);

            // 步骤9：遍历ResultSet读取查询结果
            // resultSet.next()方法将游标向下移动一行，返回true表示还有数据，返回false表示已到末尾
            // 初始时游标位于第一行之前，因此需要先调用next()才能读取第一行数据
            while (resultSet.next()) {
                // 通过列名获取该行对应字段的值并转为String
                // 注：更推荐根据字段类型使用强类型方法，如：getLong("id"), getInt("age")等
                String id = resultSet.getObject("id").toString();
                String name = resultSet.getObject("name").toString();
                String age = resultSet.getObject("age").toString();
                String sex = resultSet.getObject("sex").toString();
                // （Demo中仅取出数据，未打印或后续处理；实际代码中此处应做封装处理）
            }

            // 步骤10：关闭数据库资源，顺序必须是：ResultSet → Statement → Connection（先打开的后关闭）
            // 注意：生产代码强烈建议使用 try-with-resources 语法，无需手动关闭且避免异常时资源泄漏
            //关闭连接  先创建的最后关闭
            resultSet.close();   // 关闭结果集对象
            statement.close();   // 关闭SQL发送对象
            connection.close();  // 关闭数据库连接（归还连接池或释放TCP连接）
        }
    }
