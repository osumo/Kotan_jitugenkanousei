package com.example.demo.model;

import java.time.LocalDate;

public class User {
    private Integer id;
    private String name;
    private Integer loginCount;
    private LocalDate lastLoginDate;
    private Integer avatarX;
    private Integer avatarY;

    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Integer getLoginCount() { return loginCount; }
    public void setLoginCount(Integer loginCount) { this.loginCount = loginCount; }
    public LocalDate getLastLoginDate() { return lastLoginDate; }
    public void setLastLoginDate(LocalDate lastLoginDate) { this.lastLoginDate = lastLoginDate; }
    public Integer getAvatarX() { return avatarX; }
    public void setAvatarX(Integer avatarX) { this.avatarX = avatarX; }
    public Integer getAvatarY() { return avatarY; }
    public void setAvatarY(Integer avatarY) { this.avatarY = avatarY; }
}
