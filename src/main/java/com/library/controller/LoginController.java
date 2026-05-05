package com.library.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/book")
    public String bookPage() {
        return "book";
    }

    @GetMapping("/user")
    public String userPage() {
        return "user";
    }

    @GetMapping("/borrow")
    public String borrowPage() {
        return "borrow";
    }
}