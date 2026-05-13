package com.example.demo.controller;

import com.example.demo.mapper.AppMapper;
import com.example.demo.model.*;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class ProductController {

    @Autowired
    private AppMapper appMapper;

    @GetMapping("/products")
    public String listProducts(Model model) {
        List<Product> products = appMapper.findAllProducts();
        model.addAttribute("products", products);
        return "products";
    }

    @GetMapping("/product/{id}")
    public String productDetail(@PathVariable int id, Model model) {
        Product product = appMapper.findProductById(id);
        model.addAttribute("product", product);
        return "product_detail";
    }

    @PostMapping("/product/{id}/buy")
    public String buyProduct(@PathVariable int id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        Product product = appMapper.findProductById(id);
        if (product == null) return "redirect:/products";

        // 購入履歴の追加
        Inventory inventory = new Inventory();
        inventory.setUserId(user.getId());
        inventory.setProductId(id);
        appMapper.insertInventory(inventory);

        // カテゴリ別の初期化処理
        if ("その他".equals(product.getCategory())) {
            RoomItem roomItem = new RoomItem();
            roomItem.setInventoryId(inventory.getId());
            roomItem.setX(5);
            roomItem.setY(5);
            appMapper.insertRoomItem(roomItem);
        } else if ("野菜".equals(product.getCategory())) {
            GardenPlant plant = new GardenPlant();
            plant.setInventoryId(inventory.getId());
            plant.setPlantedLoginCount(user.getLoginCount());
            appMapper.insertGardenPlant(plant);
        }

        return "redirect:/products";
    }
}
