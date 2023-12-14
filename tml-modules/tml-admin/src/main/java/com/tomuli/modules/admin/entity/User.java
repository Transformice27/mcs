package com.tomuli.modules.admin.entity;

import lombok.Data;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;

@Table(name = "base_user")
@Data
public class User {

    @Id
    private Integer id;

    private String userName;

    private String email;

    private String password;

    @Column(name = "crt_time")
    private Date crtTime;

    @Column(name = "upd_time")
    private Date updTime;



}
