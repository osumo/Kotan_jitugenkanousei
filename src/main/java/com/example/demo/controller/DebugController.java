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

    @PostMapping("/debug/buy-all-products")
    @ResponseBody
    public String buyAllProducts(HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "Error";

        java.util.List<com.example.demo.model.Product> products = appMapper.findAllProducts();
        for (com.example.demo.model.Product product : products) {
            com.example.demo.model.Inventory inventory = new com.example.demo.model.Inventory();
            inventory.setUserId(user.getId());
            inventory.setProductId(product.getId());
            appMapper.insertInventory(inventory);

            if ("その他".equals(product.getCategory())) {
                com.example.demo.model.RoomItem roomItem = new com.example.demo.model.RoomItem();
                roomItem.setInventoryId(inventory.getId());
                roomItem.setX(new java.util.Random().nextInt(15));
                roomItem.setY(new java.util.Random().nextInt(10));
                appMapper.insertRoomItem(roomItem);
            } else if ("野菜".equals(product.getCategory())) {
                com.example.demo.model.GardenPlant plant = new com.example.demo.model.GardenPlant();
                plant.setInventoryId(inventory.getId());
                plant.setPlantedLoginCount(user.getLoginCount());
                appMapper.insertGardenPlant(plant);
            }
        }
        return "OK";
    }
}
