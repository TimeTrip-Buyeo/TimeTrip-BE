package com.example.timetrip.global.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class PageController {

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/home")
    public String homePage(@RequestParam(required = false) String nickname,
                           @RequestParam(required = false) Long userId,
                           @RequestParam(required = false) String accessToken,
                           @RequestParam(required = false) String refreshToken,
                           Model model) {
        model.addAttribute("nickname", nickname);
        model.addAttribute("userId", userId);
        model.addAttribute("accessToken", accessToken);
        model.addAttribute("refreshToken", refreshToken);
        return "home";
    }
}
