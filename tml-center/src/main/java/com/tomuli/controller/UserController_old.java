//package com.tomuli.controller;
//
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.cloud.context.config.annotation.RefreshScope;
//import org.springframework.context.annotation.ScopedProxyMode;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//@RestController
//@RefreshScope(proxyMode = ScopedProxyMode.DEFAULT) // 配置自动刷新
//public class UserController {
//
//    @Value("${sys.username:defaultNull}")
//    private String sysUserName;
//
//    @GetMapping("/user/printName")
//    private String printName() {
////        String sysUserName = nacosConfigurationVo.getSysUserName();
//        System.out.println(sysUserName);
//        return sysUserName;
//    }
//}
