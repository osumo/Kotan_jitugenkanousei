package com.example.demo.controller;

import com.example.demo.mapper.AppMapper;
import com.example.demo.model.*;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Random;

@Controller
public class MainController {

    @Autowired
    private AppMapper appMapper;

    @GetMapping("/")
    public String index(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        List<RoomItem> items = appMapper.findRoomItemsByUserId(user.getId());
        model.addAttribute("roomItems", items);
        return "index";
    }

    @PostMapping("/room/move")
    public String moveItem(@RequestParam int id, @RequestParam int x, @RequestParam int y, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        RoomItem item = new RoomItem();
        item.setId(id);
        item.setX(x);
        item.setY(y);
        appMapper.updateRoomItem(item);
        return "redirect:/";
    }

    @PostMapping("/room/avatar/move")
    public String moveAvatar(@RequestParam int x, @RequestParam int y, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        user.setAvatarX(x);
        user.setAvatarY(y);
        appMapper.updateUser(user);
        session.setAttribute("user", user);
        return "redirect:/";
    }

    @GetMapping("/garden")
    public String garden(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        List<GardenPlant> plants = appMapper.findGardenPlantsByUserId(user.getId());
        model.addAttribute("plants", plants);
        model.addAttribute("userLoginCount", user.getLoginCount());
        return "garden";
    }

    @GetMapping("/aquarium")
    public String aquarium(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        List<Inventory> inventory = appMapper.findInventoryByUserId(user.getId());
        long totalWeight = inventory.stream()
                .filter(i -> "魚".equals(i.getProduct().getCategory()))
                .mapToLong(i -> i.getProduct().getWeight())
                .sum();

        Boss boss = appMapper.findBoss();
        model.addAttribute("totalWeight", totalWeight);
        model.addAttribute("boss", boss);
        return "aquarium";
    }

    @PostMapping("/aquarium/attack")
    public String attackBoss(HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        List<Inventory> inventory = appMapper.findInventoryByUserId(user.getId());
        int totalWeight = (int) inventory.stream()
                .filter(i -> "魚".equals(i.getProduct().getCategory()))
                .mapToLong(i -> i.getProduct().getWeight())
                .sum();

        Boss boss = appMapper.findBoss();
        if (boss != null && boss.getHp() > 0) {
            boss.setHp(Math.max(0, boss.getHp() - totalWeight));
            appMapper.updateBossHp(boss);
        }
        return "redirect:/aquarium";
    }

    @GetMapping("/farm")
    public String farm(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        List<Inventory> inventory = appMapper.findInventoryByUserId(user.getId());
        long totalAnimalPrice = inventory.stream()
                .filter(i -> "どうぶつ".equals(i.getProduct().getCategory()))
                .mapToLong(i -> i.getProduct().getPrice())
                .sum();

        List<Coupon> coupons = appMapper.findCouponsByUserId(user.getId());
        model.addAttribute("totalAnimalPrice", totalAnimalPrice);
        model.addAttribute("coupons", coupons);
        return "farm";
    }

    @PostMapping("/farm/gacha")
    public String pullGacha(HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        List<Inventory> inventory = appMapper.findInventoryByUserId(user.getId());
        long totalAnimalPrice = inventory.stream()
                .filter(i -> "どうぶつ".equals(i.getProduct().getCategory()))
                .mapToLong(i -> i.getProduct().getPrice())
                .sum();

        if (totalAnimalPrice > 0) {
            // 金額に応じた重み付けガチャ（簡易版）
            // 金額の1/100を期待値とするクーポンの抽選
            Random random = new Random();
            int maxAmount = (int) (totalAnimalPrice / 10); // 最大10%還元
            if (maxAmount < 10) maxAmount = 10;
            int couponAmount = random.nextInt(maxAmount) + 1;

            Coupon coupon = new Coupon();
            coupon.setUserId(user.getId());
            coupon.setAmount(couponAmount);
            appMapper.insertCoupon(coupon);
        }
        return "redirect:/farm";
    }
}
