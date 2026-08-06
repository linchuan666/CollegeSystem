package com.junjie.domain.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 实体类基类（所有表共有的字段）
 */
@Data
public class BaseEntity {

    // 1. 主键ID（自增）
    @TableId(type = IdType.AUTO)
    private Long id;

    // 2. 创建人ID
    private Long createBy;

    // 3. 创建时间
    private LocalDateTime createTime;

    // 4. 更新人ID
    private Long updateBy;

    // 5. 更新时间
    private LocalDateTime updateTime;
}