package com.junjie.domain.po;

import com.junjie.mapper.ScoreMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@SpringBootTest
@Transactional
public class ScoreMapperTest {
    @Autowired
    private ScoreMapper scoreMapper;

    @Test
    public void testAddTenPoints() {
        String courseName = "数据结构";

        // 1. 执行加分
        int updatedRows = scoreMapper.addTenPointsByCourseName(courseName);
        System.out.println("更新了 " + updatedRows + " 条记录");

        // 2. 查询加分后的结果
        List<Map<String, Object>> list = scoreMapper.selectScoresAfterAdd(courseName);
        System.out.println("查询到 " + list.size() + " 条记录");
        for (Map<String, Object> row : list) {
            System.out.println(row);
        }
    }
    // ========== 测试清空作弊成绩 ==========
    @Test
    public void testClearCheatingScores() {
        String className = "MATH202302";
        String courseName = "数据结构";

        // 1. 执行清空
        int updatedRows = scoreMapper.clearCheatingScores(className, courseName);
        System.out.println("清空了 " + updatedRows + " 条成绩记录");

        // 2. 查询验证
        List<Map<String, Object>> list = scoreMapper.selectClearedScores(className, courseName);
        System.out.println("查询到 " + list.size() + " 条记录");
        for (Map<String, Object> row : list) {
            System.out.println(row);
        }
    }

    @Test
    public void testCountFailStudentsByDept() {
        List<Map<String, Object>> list = scoreMapper.countFailStudentsByDept();
        System.out.println("=== 各学院不及格人数统计 ===");
        for (Map<String, Object> row : list) {
            System.out.println(row.get("学院") + " -> " + row.get("不及格人数") + " 人");
        }
    }

    // ========== 测试：列出不及格学生详细信息 ==========
    @Test
    public void testListFailStudentDetails() {
        List<Map<String, Object>> list = scoreMapper.listFailStudentDetails();
        System.out.println("=== 不及格学生详细信息 ===");
        for (Map<String, Object> row : list) {
            System.out.println(
                    row.get("学院") + " | " +
                            row.get("学号") + " | " +
                            row.get("姓名") + " | " +
                            row.get("不及格门数") + " 门 | " +
                            row.get("不及格课程列表")
            );
        }
    }
    @Test
    public void testSelectDeptWithFailCountEquals() {
        int targetFailCount = 222;  // 你想查的人数
        List<Map<String, Object>> list = scoreMapper.selectDeptWithFailCountEquals(targetFailCount);
        System.out.println("=== 不及格人数为 " + targetFailCount + " 的学院 ===");
        if (list.isEmpty()) {
            System.out.println("没有学院的不及格人数恰好为 " + targetFailCount);
        } else {
            for (Map<String, Object> row : list) {
                System.out.println(row.get("学院") + " -> " + row.get("不及格人数") + " 人");
            }
        }
    }

}
