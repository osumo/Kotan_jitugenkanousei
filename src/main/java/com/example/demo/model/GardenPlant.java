package com.example.demo.model;

public class GardenPlant {
    private Integer id;
    private Integer inventoryId;
    private Integer plantedLoginCount;
    
    // Join data
    private Inventory inventory;

    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getInventoryId() { return inventoryId; }
    public void setInventoryId(Integer inventoryId) { this.inventoryId = inventoryId; }
    public Integer getPlantedLoginCount() { return plantedLoginCount; }
    public void setPlantedLoginCount(Integer plantedLoginCount) { this.plantedLoginCount = plantedLoginCount; }
    public Inventory getInventory() { return inventory; }
    public void setInventory(Inventory inventory) { this.inventory = inventory; }
}
