package com.example.demo.controller;

import com.example.demo.mapper.AppMapper;
import com.example.demo.model.Boss;
import com.example.demo.model.User;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class DebugController {

    @Autowired
    private AppMapper appMapper;

    @PostMapping("/debug/set-login-count")
    @ResponseBody
    public String setLoginCount(@RequestParam int count, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user != null) {
            user.setLoginCount(count);
            appMapper.updateUser(user);
            session.setAttribute("user", user);
            return "OK";
        }
        return "Error";
    }

    @PostMapping("/debug/set-boss-hp")
    @ResponseBody
    public String setBossHp(@RequestParam int hp) {
        Boss boss = appMapper.findBoss();
        if (boss != null) {
            boss.setHp(hp);
            appMapper.updateBossHp(boss);
            return "OK";
        }
        return "Error";
    }
}
