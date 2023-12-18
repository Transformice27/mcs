package com.tomuli.modules.admin.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName(value = "base_user")
public class User {

    @TableId
    private Integer id;

    private String username;

    private String email;

    private String password;

    @TableField(value = "crt_time")
    private Date crtTime;

    @TableField(value = "upd_time")
    private Date updTime;



}
