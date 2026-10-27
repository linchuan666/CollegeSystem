package com.junjie.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.junjie.domain.po.Score;
import com.junjie.domain.vo.ScoreVO;
import com.junjie.mapper.ScoreMapper;
import com.junjie.service.ScoreService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Map;

/**
 * 成绩业务服务实现类
 * <p>
 * 继承MyBatis-Plus的ServiceImpl，自动实现成绩表的通用CRUD操作。
 * 成绩管理是教务系统的核心功能，通常包括：成绩录入、成绩修改、成绩查询、
 * 成绩统计分析（平均分、最高分、最低分、及格率、排名等）、成绩报告单等。
 * 如需实现以上复杂功能，可在此类中编写具体业务逻辑。
 * </p>
 */
@Service
public class ScoreServiceImpl
        extends ServiceImpl<ScoreMapper, Score>
        implements ScoreService
{

    /**
     * 分页查询成绩列表（关联学生、课程、教师信息），支持数据权限过滤、搜索和排序
     */
    @Override
    public IPage<ScoreVO> selectScorePage(int pageNum, int pageSize, Long studentId, Long teacherId,
                                          String courseName, String courseCode, String studentName, String stuId,
                                          String className, Long deptId, String sortBy, String order) {
        Page<ScoreVO> page = new Page<>(pageNum, pageSize);
        return this.baseMapper.selectScorePage(page, studentId, teacherId, courseName, courseCode,
                studentName, stuId, className, deptId, sortBy, order);
    }

    /**
     * 修改成绩（教师录入/修改学生成绩，自动计算等级）
     */
    @Override
    public boolean updateScore(Long id, BigDecimal usualScore, BigDecimal examScore, BigDecimal totalScore, String remark) {
        Score score = new Score();
        score.setId(id);
        score.setUsualScore(usualScore);
        score.setExamScore(examScore);
        score.setTotalScore(totalScore);
        score.setGradeLevel(calcGradeLevel(totalScore));
        score.setRemark(remark);
        return this.updateById(score);
    }

    /**
     * 根据总评成绩计算等级
     * >=90为A，>=80为B，>=70为C，>=60为D，<60为F
     */
    @Override
    public String calcGradeLevel(BigDecimal totalScore) {
        if (totalScore == null) return null;
        int score = totalScore.intValue();
        if (score >= 90) return "A";
        if (score >= 80) return "B";
        if (score >= 70) return "C";
        if (score >= 60) return "D";
        return "F";
    }

    /**
     * 按课程+班级统计成绩分布
     */
    @Override
    public Map<String, Object> getScoreStats(Long courseId, Long teacherId, String className) {
        return this.baseMapper.selectScoreStats(courseId, teacherId, className);
    }

    /**
     * 按教师统计其所有教学班的整体成绩分布
     */
    @Override
    public Map<String, Object> getTeacherScoreStats(Long teacherId) {
        return this.baseMapper.selectTeacherScoreStats(teacherId);
    }

    /**
     * 根据成绩记录ID查询对应的课程ID（用于教师权限校验）
     */
    @Override
    public Long getCourseIdByScoreId(Long scoreId) {
        return this.baseMapper.selectCourseIdByScoreId(scoreId);
    }

    /**
     * 根据课程ID查询授课教师ID（用于教师权限校验）
     */
    @Override
    public Long getTeacherIdByCourseId(Long courseId) {
        return this.baseMapper.selectTeacherIdByCourseId(courseId);
    }
}
