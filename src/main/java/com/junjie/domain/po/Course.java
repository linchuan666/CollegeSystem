package com.junjie.domain.po;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("course")
public class Course extends BaseEntity {
    private String courseName;
    private String courseCode;
    private Long teacherId;
    private Integer credit;
    private Integer classHour;
    private Integer courseType;
    private String semester;
    private String classroom;
    private String weekTime;
    private Integer maxNum;
    private Long deptId;
}
