package com.example.demo.controller;

import com.example.demo.mapper.AppMapper;
import com.example.demo.model.User;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;

@Controller
public class AuthController {

    @Autowired
    private AppMapper appMapper;

    @GetMapping("/register")
    public String register() {
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@RequestParam String name, HttpSession session) {
        User user = new User();
        user.setName(name);
        user.setLoginCount(1);
        user.setLastLoginDate(LocalDate.now());
        user.setAvatarX(5);
        user.setAvatarY(5);
        appMapper.insertUser(user);
        session.setAttribute("user", user);
        return "redirect:/";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @PostMapping("/login")
    public String loginUser(@RequestParam String name, HttpSession session) {
        User user = appMapper.findUserByName(name);
        if (user != null) {
            // ログイン日数の更新チェック
            LocalDate today = LocalDate.now();
            if (user.getLastLoginDate() == null || !user.getLastLoginDate().equals(today)) {
                user.setLoginCount(user.getLoginCount() + 1);
                user.setLastLoginDate(today);
                appMapper.updateUser(user);
            }
            session.setAttribute("user", user);
            return "redirect:/";
        }
        return "login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

    @GetMapping("/account")
    public String account(HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";
        return "account";
    }
}
