package com.junjie.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.junjie.domain.po.Score;
import com.junjie.domain.po.SysUser;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 成绩数据访问层（Mapper）接口
 * <p>
 * 继承自BaseMapper<Score>，自动拥有成绩表（score）的通用CRUD方法。
 * 此外还提供了多个自定义SQL方法，实现复杂的成绩管理业务功能：
 * 1. 批量加分：给指定课程的所有学生成绩加10分
 * 2. 作弊处理：清空指定班级某门课程的所有成绩
 * 3. 不及格统计：按学院统计不及格人数、列出不及格学生详情等
 * </p>
 * <p>
 * 注意：这些自定义方法的具体SQL实现写在resources/mapper/ScoreMapper.xml文件中。
 * </p>
 */
@Mapper
public interface ScoreMapper extends BaseMapper<Score> {
    /**
     * 给指定课程的所有学生加10分
     * <p>
     * 执行UPDATE操作，将指定课程名称的所有学生成绩在原有基础上加10分。
     * 该操作通常用于教师进行平时分加分、调分等场景。
     * </p>
     *
     * @param courseName 课程名称，用于定位需要加分的课程记录
     * @return int 受影响的行数，即实际被加分的学生成绩记录数量
     */
    int addTenPointsByCourseName(@Param("courseName") String courseName);

    /**
     * 查询指定课程加分后的学生成绩列表
     * <p>
     * 查询指定课程的学生成绩详情，返回的每条记录包含以下字段：
     * - 学号（student_no）
     * - 姓名（student_name）
     * - 加分后成绩（score_after）
     * - 成绩等级（grade，如优秀、良好、及格、不及格等）
     * - 课程名称（course_name）
     * - 加分前成绩（score_before）
     * 该方法通常用于加分操作后的结果验证和展示。
     * </p>
     *
     * @param courseName 课程名称
     * @return List<Map<String, Object>> 成绩信息列表，每条记录用Map封装多个字段
     */
    List<Map<String, Object>> selectScoresAfterAdd(@Param("courseName") String courseName);

    // ========== 新增：清空作弊成绩 ==========

    /**
     * 清空指定班级某门课程的所有成绩（作弊处理）
     * <p>
     * 执行UPDATE操作，将指定班级指定课程的所有学生成绩更新为0或null。
     * 典型应用场景：某班级某门课程发生作弊事件，全班成绩作废处理。
     * 该操作通过班级名称和课程名称两个条件联合定位需要清空的记录。
     * </p>
     *
     * @param className  班级名称，如"计算机一班"
     * @param courseName 课程名称，如"高等数学"
     * @return int 受影响的行数，即被清空成绩的学生人数
     */
    int clearCheatingScores(@Param("className") String className,
                            @Param("courseName") String courseName);

    /**
     * 查询指定班级某门课程清空后的成绩列表（用于验证）
     * <p>
     * 查询指定班级指定课程的学生成绩列表，通常在执行clearCheatingScores操作后
     * 调用此方法验证成绩是否已正确清空。返回的每条记录包含学生信息、课程信息、成绩等。
     * </p>
     *
     * @param className  班级名称
     * @param courseName 课程名称
     * @return List<Map<String, Object>> 成绩信息列表
     */
    List<Map<String, Object>> selectClearedScores(@Param("className") String className,
                                                  @Param("courseName") String courseName);

    // ========== 新增：统计各学院不及格人数 ==========
    /**
     * 统计每个学院的不及格人数（去重）
     * <p>
     * 按学院分组统计各学院的不及格学生人数。
     * 统计逻辑：成绩<60分视为不及格，同一个学生多门不及格只计1人（去重）。
     * 返回的每条记录包含：
     * - 学院名称（dept_name）
     * - 不及格人数（fail_count）
     * 该方法常用于教务处进行教学质量分析、学院排名等场景。
     * </p>
     *
     * @return List<Map<String, Object>> 各学院不及格人数统计列表
     */
    List<Map<String, Object>> countFailStudentsByDept();

    /**
     * 列出每个不及格学生的详细信息（学号、姓名、不及格门数、不及格课程列表）
     * <p>
     * 查询所有存在不及格科目的学生的详细信息，返回的每条记录包含：
     * - 学号（student_no）
     * - 姓名（student_name）
     * - 不及格门数（fail_course_count）：该学生不及格的课程总数
     * - 不及格课程列表（fail_courses）：不及格的课程名称，用逗号分隔拼接
     * 该方法常用于学籍管理、学业预警（不及格门数过多可能影响毕业）等场景。
     * </p>
     *
     * @return List<Map<String, Object>> 不及格学生详情列表
     */
    List<Map<String, Object>> listFailStudentDetails();

    /**
     * 查询不及格人数恰好等于指定值的学院
     * <p>
     * 在统计各学院不及格人数的基础上，筛选出不及格人数刚好等于指定阈值的学院。
     * 典型应用场景：HAVING子句查询练习，或查找特定不及格人数规模的学院进行分析。
     * 返回的每条记录包含学院名称和不及格人数。
     * </p>
     *
     * @param failCount 不及格人数阈值，只返回不及格人数恰好等于此数值的学院
     * @return List<Map<String, Object>> 符合条件的学院列表
     */
    List<Map<String, Object>> selectDeptWithFailCountEquals(@Param("failCount") int failCount);
}
