package com.junjie.domain.po;

import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

@Data
public class Student {
    @TableId
    private Integer id;
    private String name;
    private  int age;
    private  String address;
    private  String email;
    private  String gender;

}

