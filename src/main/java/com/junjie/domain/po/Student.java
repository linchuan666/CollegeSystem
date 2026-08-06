package com.junjie.domain.po;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("student")
public class Student extends BaseEntity {
    private Long userId;
    private String stuId;
    private Long deptId;
    private String className;
    private String gender;
    private LocalDate birthday;
    private LocalDate enterDate;
    private String address;

}

