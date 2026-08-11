package com.junjie.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.junjie.domain.po.Score;

/**
 * 成绩业务服务接口
 * <p>
 * 继承自MyBatis-Plus的IService<Score>，自动拥有成绩表的通用CRUD方法。
 * 后续可扩展成绩相关的业务方法，如：查询学生成绩单、班级成绩排名、
 * 课程平均分统计、成绩导入导出等功能。
 * </p>
 */
public interface ScoreService extends IService<Score> {
}
