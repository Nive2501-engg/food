package com.food.model;

import java.sql.Timestamp;
import java.util.List;

public class Order {

    private int    orderId;
    private int    userId;
    private String customerName;
    private double totalAmount;
    private String deliveryAddress;
    private String paymentMethod;
    private String status;
    private Timestamp orderDate;
    private List<OrderItem> items;

    // ── Constructors ──────────────────────────
    public Order() {}

    // ── Getters ───────────────────────────────
    public int              getOrderId()         { return orderId; }
    public int              getUserId()          { return userId; }
    public String           getCustomerName()    { return customerName; }
    public double           getTotalAmount()     { return totalAmount; }
    public String           getDeliveryAddress() { return deliveryAddress; }
    public String           getPaymentMethod()   { return paymentMethod; }
    public String           getStatus()          { return status; }
    public Timestamp        getOrderDate()       { return orderDate; }
    public List<OrderItem>  getItems()           { return items; }

    // ── Setters ───────────────────────────────
    public void setOrderId(int orderId)                  { this.orderId         = orderId; }
    public void setUserId(int userId)                    { this.userId          = userId; }
    public void setCustomerName(String customerName)     { this.customerName    = customerName; }
    public void setTotalAmount(double totalAmount)       { this.totalAmount     = totalAmount; }
    public void setDeliveryAddress(String a)             { this.deliveryAddress = a; }
    public void setPaymentMethod(String paymentMethod)   { this.paymentMethod   = paymentMethod; }
    public void setStatus(String status)                 { this.status          = status; }
    public void setOrderDate(Timestamp orderDate)        { this.orderDate       = orderDate; }
    public void setItems(List<OrderItem> items)          { this.items           = items; }
}