package com.junjie.domain.po;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("student_course")
public class StudentCourse extends BaseEntity{
    private Long studentId;
    private Long courseId;
    private String semester;
    private Integer status;
    private LocalDateTime selectedTime;
    private LocalDateTime dropTime;

    @TableLogic
    private Integer isDeleted;
}
