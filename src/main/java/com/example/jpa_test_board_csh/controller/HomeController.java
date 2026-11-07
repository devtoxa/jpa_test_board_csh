package com.example.jpa_test_board_csh.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    @GetMapping({ "/", "/home" })
    public String home() {
        return "redirect:/boards";
    }

}