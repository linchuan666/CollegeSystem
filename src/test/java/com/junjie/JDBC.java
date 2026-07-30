package com.junjie;
import com.junjie.domain.po.Student;

import java.sql.*;
import java.util.ArrayList;

public class JDBC {



        public static void main(String[] args) throws ClassNotFoundException, SQLException {
            //                                          库名
            String url = "jdbc:mysql://localhost:3306/tenghu";
            String username="root";
            String  password = "Root@0621";
            //加载驱动
            Class.forName("com.mysql.cj.jdbc.Driver");
            //连接数据库
            Connection connection = DriverManager.getConnection(url, username, password);
            //向数据库发送SQL的Statement
            Statement statement = connection.createStatement();
            //编写sql
            String sql = "select * from Student";
            //执行sql，返回结果集
            ResultSet resultSet = statement.executeQuery(sql);

//            String other = "update Student set name='更改成功'where id=1";
//            int otherresult = statement.executeUpdate(other);
//            List<Student> slist = new ArrayList<>();
            while (resultSet.next()) {

                String id = resultSet.getObject("id").toString();
                String name = resultSet.getObject("name").toString();
                String age = resultSet.getObject("age").toString();

            }
            //关闭连接  先创建的最后关闭
            resultSet.close();
            statement.close();
            connection.close();
        }
    }
