package edu.cwi.data;

import java.math.BigDecimal;
import java.util.Date;

public class OrderItem {
    private int id;
    private int orderId;
    private String itemName;
    private String itemDescription;
    private BigDecimal itemPrice;
    private int quantity;
    private BigDecimal total;
    private Date createdAt;

    public OrderItem() {
        this.createdAt = new Date();
    }
    public OrderItem(int id, int orderId, String itemName, String itemDescription, BigDecimal itemPrice, int quantity, BigDecimal total, Date createdAt) {
        this.id = id;
        this.orderId = orderId;
        this.itemName = itemName;
        this.itemDescription = itemDescription;
        this.itemPrice = itemPrice;
        this.quantity = quantity;
        this.total = total;
        this.createdAt = createdAt;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getItemDescription() {
        return itemDescription;
    }

    public void setItemDescription(String itemDescription) {
        this.itemDescription = itemDescription;
    }

    public BigDecimal getItemPrice() {
        return itemPrice;
    }

    public void setItemPrice(BigDecimal itemPrice) {
        this.itemPrice = itemPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }
}
