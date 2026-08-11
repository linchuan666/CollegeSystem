package com.junjie.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.junjie.domain.po.Notice;
import org.apache.ibatis.annotations.Mapper;

/**
 * 通知公告数据访问层（Mapper）接口
 * <p>
 * 继承自BaseMapper<Notice>，自动拥有通知公告表（notice）的通用CRUD方法。
 * 通知公告表用于存储学校发布的各类通知信息，如行政通知、教学安排、考试提醒等。
 * </p>
 */
@Mapper
public interface NoticeMapper extends BaseMapper<Notice> {
}
