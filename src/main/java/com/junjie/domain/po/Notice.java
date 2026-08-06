package com.junjie.domain.po;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("notice")
public class Notice extends  BaseEntity
{
    private String title;
    private String content;
    private Integer targetType;
    private LocalDateTime publishTime;
    private Integer status;
}
