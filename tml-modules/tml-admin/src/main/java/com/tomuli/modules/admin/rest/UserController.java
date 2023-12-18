package com.tomuli.modules.admin.rest;


import com.tomuli.common.rest.BaseController;
import com.tomuli.modules.admin.biz.UserBiz;
import com.tomuli.modules.admin.entity.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.swing.text.html.parser.Entity;

@RestController
@RequestMapping("api/user")
public class UserController extends BaseController<UserBiz, User> {  //继承父类基本控制器

    @PostMapping()
    private ResponseEntity<?> addUser(User addUserInfo) {
        if (super.baseBiz.getUserByUsername(addUserInfo.getUsername()) != null) {
            System.out.print("exists");
            return ResponseEntity.ok().body(new String("存在"));
        } else {
            System.out.print("not exists");
            return ResponseEntity.ok().body(new String("不存在"));
        }
    }

}
