package com.test.aop.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class UserController {

    @GetMapping("/public/hello")
    public String publicApi() {
        return "Public API";
    }

    @GetMapping("/private/hello")
    public String privateApi() {
        return "Private API (secured)";
    }
}