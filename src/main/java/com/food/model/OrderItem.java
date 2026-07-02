package com.food.model;

public class OrderItem {

    private int    orderItemId;
    private int    orderId;
    private int    itemId;
    private String itemName;
    private String imageUrl;
    private int    quantity;
    private double unitPrice;

    // ── Constructors ──────────────────────────
    public OrderItem() {}

    public OrderItem(int orderId, int itemId, int quantity, double unitPrice) {
        this.orderId   = orderId;
        this.itemId    = itemId;
        this.quantity  = quantity;
        this.unitPrice = unitPrice;
    }

    // ── Getters ───────────────────────────────
    public int    getOrderItemId() { return orderItemId; }
    public int    getOrderId()     { return orderId; }
    public int    getItemId()      { return itemId; }
    public String getItemName()    { return itemName; }
    public String getImageUrl()    { return imageUrl; }
    public int    getQuantity()    { return quantity; }
    public double getUnitPrice()   { return unitPrice; }
    public double getSubtotal()    { return unitPrice * quantity; }

    // ── Setters ───────────────────────────────
    public void setOrderItemId(int orderItemId)  { this.orderItemId = orderItemId; }
    public void setOrderId(int orderId)          { this.orderId     = orderId; }
    public void setItemId(int itemId)            { this.itemId      = itemId; }
    public void setItemName(String itemName)     { this.itemName    = itemName; }
    public void setImageUrl(String imageUrl)     { this.imageUrl    = imageUrl; }
    public void setQuantity(int quantity)        { this.quantity    = quantity; }
    public void setUnitPrice(double unitPrice)   { this.unitPrice   = unitPrice; }
}