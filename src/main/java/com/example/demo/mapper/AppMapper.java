package com.example.demo.mapper;

import com.example.demo.model.*;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface AppMapper {

    // User
    @Select("SELECT * FROM users WHERE name = #{name} LIMIT 1")
    User findUserByName(String name);

    @Insert("INSERT INTO users (name, login_count, last_login_date) VALUES (#{name}, #{loginCount}, #{lastLoginDate})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insertUser(User user);

    @Update("UPDATE users SET login_count = #{loginCount}, last_login_date = #{lastLoginDate}, avatar_x = #{avatarX}, avatar_y = #{avatarY} WHERE id = #{id}")
    void updateUser(User user);

    // Product
    @Select("SELECT * FROM products")
    List<Product> findAllProducts();

    @Select("SELECT * FROM products WHERE id = #{id}")
    Product findProductById(int id);

    @Select("SELECT * FROM products WHERE category = #{category}")
    List<Product> findProductsByCategory(String category);

    // Inventory
    @Insert("INSERT INTO inventory (user_id, product_id) VALUES (#{userId}, #{productId})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insertInventory(Inventory inventory);

    @Select("SELECT i.*, p.name as \"product.name\", p.category as \"product.category\", p.price as \"product.price\", p.weight as \"product.weight\" " +
            "FROM inventory i JOIN products p ON i.product_id = p.id WHERE i.user_id = #{userId}")
    @Results({
        @Result(property = "id", column = "id"),
        @Result(property = "userId", column = "user_id"),
        @Result(property = "productId", column = "product_id"),
        @Result(property = "purchasedAt", column = "purchased_at"),
        @Result(property = "product.name", column = "product.name"),
        @Result(property = "product.category", column = "product.category"),
        @Result(property = "product.price", column = "product.price"),
        @Result(property = "product.weight", column = "product.weight")
    })
    List<Inventory> findInventoryByUserId(int userId);

    // Room
    @Select("SELECT ri.*, i.product_id as \"inventory.productId\" FROM room_items ri JOIN inventory i ON ri.inventory_id = i.id WHERE i.user_id = #{userId}")
    List<RoomItem> findRoomItemsByUserId(int userId);

    @Insert("INSERT INTO room_items (inventory_id, x, y) VALUES (#{inventoryId}, #{x}, #{y})")
    void insertRoomItem(RoomItem roomItem);

    @Update("UPDATE room_items SET x = #{x}, y = #{y} WHERE id = #{id}")
    void updateRoomItem(RoomItem roomItem);

    // Garden
    @Select("SELECT gp.*, i.product_id as \"inventory.productId\" FROM garden_plants gp JOIN inventory i ON gp.inventory_id = i.id WHERE i.user_id = #{userId}")
    List<GardenPlant> findGardenPlantsByUserId(int userId);

    @Insert("INSERT INTO garden_plants (inventory_id, planted_login_count) VALUES (#{inventoryId}, #{plantedLoginCount})")
    void insertGardenPlant(GardenPlant gardenPlant);

    // Aquarium (Boss)
    @Select("SELECT * FROM boss LIMIT 1")
    Boss findBoss();

    @Update("UPDATE boss SET hp = #{hp} WHERE id = #{id}")
    void updateBossHp(Boss boss);

    // Farm (Coupons)
    @Select("SELECT * FROM coupons WHERE user_id = #{userId}")
    List<Coupon> findCouponsByUserId(int userId);

    @Insert("INSERT INTO coupons (user_id, amount) VALUES (#{userId}, #{amount})")
    void insertCoupon(Coupon coupon);
}
