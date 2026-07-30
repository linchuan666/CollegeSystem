package com.junjie.service.impl;

import com.junjie.domain.po.Student;
import com.junjie.service.StudentService;
import org.springframework.stereotype.Service;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService   {
    private static final String URL = "jdbc:mysql://localhost:3306/tenghu";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "Root@0621";

    // 抽取获取连接方法
    private Connection getConnection() throws ClassNotFoundException, SQLException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }

    // 统一关闭资源
    private void close(Connection conn, PreparedStatement pstmt, ResultSet rs) {
        try {
            if (rs != null) rs.close();
            if (pstmt != null) pstmt.close();
            if (conn != null) conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void addStudent(Student student) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        try {
            conn = getConnection();
            // 实体字段：name age address，去掉gender
            String sql = "INSERT INTO tenghu.student(name, age, address,gender,email) " +
                    "VALUES (?,?,?,?,?)";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, student.getName());
            pstmt.setInt(2, student.getAge());
            pstmt.setString(3, student.getAddress());
            pstmt.setString(4,student.getGender());
            pstmt.setString(5, student.getEmail());

            int rows = pstmt.executeUpdate();
            System.out.println("新增影响行数：" + rows);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            close(conn, pstmt, null);
        }
    }

    @Override
    public void updateStudent(Student student) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        try {
            conn = getConnection();
            String sql = "UPDATE tenghu.student SET name=?,age=?,address=?,gender=?,email=? WHERE id=?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, student.getName());
            pstmt.setInt(2, student.getAge());
            pstmt.setString(3, student.getAddress());
            pstmt.setString(4,student.getGender());
            pstmt.setString(5, student.getEmail());
            pstmt.setInt(6, student.getId());
            int rows = pstmt.executeUpdate();
            System.out.println("修改影响行数：" + rows);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            close(conn, pstmt, null);
        }
    }

    @Override
    public void deleteStudent(Student student) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        try {
            conn = getConnection();
            String sql = "DELETE FROM tenghu.student WHERE id=?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, student.getId());
            int rows = pstmt.executeUpdate();
            System.out.println("删除影响行数：" + rows);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            close(conn, pstmt, null);
        }
    }

    @Override
    public List<Student> selectStudent(Student student) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        Student resStu = null;
        List<Student> rsList = new ArrayList<>();
        try {
            conn = getConnection();
            String sql = "SELECT id,name,age,address,gender,email FROM tenghu.student WHERE id=?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, student.getId());

            rs = pstmt.executeQuery();
            if (rs.next()) {
                System.out.println("查询结果：");
                System.out.println("id:" + rs.getInt("id"));
                System.out.println("name:" + rs.getString("name"));
                System.out.println("age:" + rs.getInt("age"));
                System.out.println("address:" + rs.getString("address"));
                System.out.println("gender:" + rs.getString("gender"));
                System.out.println("email:" + rs.getString("email"));

                resStu = new Student();
                resStu.setId(rs.getInt("id"));
                resStu.setName(rs.getString("name"));
                resStu.setAge(rs.getInt("age"));
                resStu.setAddress(rs.getString("address"));
                resStu.setGender(rs.getString("gender"));
                resStu.setEmail(rs.getString("email"));
                rsList.add(resStu);
            } else {
                System.out.println("未找到该学生");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            close(conn, pstmt, rs);
        }
        return  rsList;
    }
    }
