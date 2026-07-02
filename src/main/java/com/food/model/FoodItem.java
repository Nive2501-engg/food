package com.food.model;


public class FoodItem {

    private int    itemId;
    private int    categoryId;
    private String categoryName;
    private String name;
    private String description;
    private double price;
    private String imageUrl;
    private boolean available;

    // ── Constructors ──────────────────────────
    public FoodItem() {}

    public FoodItem(int categoryId, String name, String description,
                    double price, String imageUrl) {
        this.categoryId  = categoryId;
        this.name        = name;
        this.description = description;
        this.price       = price;
        this.imageUrl    = imageUrl;
        this.available   = true;
    }

    // ── Getters ───────────────────────────────
    public int     getItemId()       { return itemId; }
    public int     getCategoryId()   { return categoryId; }
    public String  getCategoryName() { return categoryName; }
    public String  getName()         { return name; }
    public String  getDescription()  { return description; }
    public double  getPrice()        { return price; }
    public String  getImageUrl()     { return imageUrl; }
    public boolean isAvailable()     { return available; }

    // ── Setters ───────────────────────────────
    public void setItemId(int itemId)            { this.itemId       = itemId; }
    public void setCategoryId(int categoryId)    { this.categoryId   = categoryId; }
    public void setCategoryName(String n)        { this.categoryName = n; }
    public void setName(String name)             { this.name         = name; }
    public void setDescription(String d)         { this.description  = d; }
    public void setPrice(double price)           { this.price        = price; }
    public void setImageUrl(String imageUrl)     { this.imageUrl     = imageUrl; }
    public void setAvailable(boolean available)  { this.available    = available; }
}