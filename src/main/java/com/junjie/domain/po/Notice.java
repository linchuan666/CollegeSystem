package com.junjie.domain.po;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 通知公告实体类（notice表）
 * <p>
 * 对应数据库中的notice（通知公告表），存储学校发布的各类通知信息，
 * 包括行政通知、教学安排、考试通知、活动公告等。
 * </p>
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("notice")
public class Notice extends  BaseEntity
{
    /**
     * 通知标题，显示在通知列表中的简要标题，如"关于2024年秋季学期开学的通知"
     */
    private String title;
    /**
     * 通知正文内容，存储通知的详细文字内容，支持富文本HTML，通常为TEXT或LONGTEXT类型
     */
    private String content;
    /**
     * 通知目标受众类型，1-全体师生 2-仅教师 3-仅学生 4-指定院系 等
     * 用于控制不同角色的用户能看到的通知范围
     */
    private Integer targetType;
    /**
     * 发布时间，通知正式对外发布的时间，可用于定时发布或按时间排序展示
     */
    private LocalDateTime publishTime;
    /**
     * 通知状态，0-草稿 1-已发布 2-已撤回/下架，控制通知是否对用户可见
     */
    private Integer status;
}
