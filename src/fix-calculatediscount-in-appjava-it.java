package com.example;

public class App {

    public double calculateDiscount(double price, double discountRate) {
        if (discountRate == 0) {
            return price;
        }
        double discountAmount = price * (discountRate / 100.0);
        return price - discountAmount;
    }
}