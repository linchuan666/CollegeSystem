package com.junjie.domain.po;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("department")
public class Department extends BaseEntity {
    private String deptName;
    private String deptCode;
    private String leaderName;
    private String phone;
    private Integer status;

    @TableLogic
    private Integer isDeleted;
}
