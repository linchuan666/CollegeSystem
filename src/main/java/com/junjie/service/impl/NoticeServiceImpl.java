package com.junjie.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.junjie.domain.po.Notice;
import com.junjie.mapper.NoticeMapper;
import com.junjie.service.NoticeService;
import org.springframework.stereotype.Service;

/**
 * 通知公告业务服务实现类
 * <p>
 * 继承MyBatis-Plus的ServiceImpl，自动实现通知公告的通用CRUD操作。
 * 通知公告通常用于学校发布各类行政通知、教学安排、考试信息等内容。
 * 如需实现按类型筛选、置顶排序、发布状态管理等功能，可在此类中扩展。
 * </p>
 */
@Service
public class NoticeServiceImpl
    extends ServiceImpl<NoticeMapper, Notice>
        implements NoticeService {

}
