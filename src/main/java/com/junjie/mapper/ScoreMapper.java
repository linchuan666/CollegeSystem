package com.junjie.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.junjie.domain.po.Score;
import com.junjie.domain.po.SysUser;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface ScoreMapper extends BaseMapper<Score> {
    /**
     * 给指定课程的所有学生加10分
     * @param courseName 课程名称
     * @return 影响的行数
     */
    int addTenPointsByCourseName(@Param("courseName") String courseName);

    /**
     * 查询指定课程加分后的学生成绩列表
     * @param courseName 课程名称
     * @return 包含学号、姓名、加分后成绩、等级、课程名、加分前成绩的Map列表
     */
    List<Map<String, Object>> selectScoresAfterAdd(@Param("courseName") String courseName);

    // ========== 新增：清空作弊成绩 ==========

    /**
     * 清空指定班级某门课程的所有成绩（作弊处理）
     * @param className 班级名称
     * @param courseName 课程名称
     * @return 影响的行数
     */
    int clearCheatingScores(@Param("className") String className,
                            @Param("courseName") String courseName);

    /**
     * 查询指定班级某门课程清空后的成绩列表（用于验证）
     * @param className 班级名称
     * @param courseName 课程名称
     * @return 成绩列表
     */
    List<Map<String, Object>> selectClearedScores(@Param("className") String className,
                                                  @Param("courseName") String courseName);

    // ========== 新增：统计各学院不及格人数 ==========
    /**
     * 统计每个学院的不及格人数（去重）
     */
    List<Map<String, Object>> countFailStudentsByDept();

    /**
     * 列出每个不及格学生的详细信息（学号、姓名、不及格门数、不及格课程列表）
     */
    List<Map<String, Object>> listFailStudentDetails();

    /**
     * 查询不及格人数恰好等于指定值的学院
     * @param failCount 不及格人数阈值
     * @return 学院名称和不及格人数
     */
    List<Map<String, Object>> selectDeptWithFailCountEquals(@Param("failCount") int failCount);
}
