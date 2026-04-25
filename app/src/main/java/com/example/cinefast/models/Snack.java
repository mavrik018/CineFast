package com.example.cinefast.models;

import java.io.Serializable;

public class Snack implements Serializable {
    private int snack_id;
    private String emoji;
    private int bgColor;
    private String name;
    private String description;
    private double price;
    private int quantity;

    public Snack() {
    }

    public Snack(int snack_id, String emoji, int bgColor, String name, String description, double price) {
        this.snack_id = snack_id;
        this.emoji = emoji;
        this.bgColor = bgColor;
        this.name = name;
        this.description = description;
        this.price = price;
        this.quantity = 0;
    }

    public Snack(String emoji, int bgColor, String name, String description, double price) {
        this.emoji = emoji;
        this.bgColor = bgColor;
        this.name = name;
        this.description = description;
        this.price = price;
        this.quantity = 0;
    }

    public int getSnack_id() {
        return snack_id;
    }

    public void setSnack_id(int snack_id) {
        this.snack_id = snack_id;
    }

    public String getEmoji() {
        return emoji;
    }

    public void setEmoji(String emoji) {
        this.emoji = emoji;
    }

    public int getBgColor() {
        return bgColor;
    }

    public void setBgColor(int bgColor) {
        this.bgColor = bgColor;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
