package com.junjie.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.junjie.domain.po.Score;
import com.junjie.mapper.ScoreMapper;
import com.junjie.service.ScoreService;
import org.springframework.stereotype.Service;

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
}
