package com.raven.springsecurityjwt.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class PagesController {

    @RequestMapping({ "/", "/home", "/login", "/register", "/demo" })
    public String redirect() {
        return "forward:/index.html";
    }
}
