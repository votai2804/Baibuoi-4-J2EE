package com.example.phattrienungdungvoij2ee_bai4.service;

import com.example.phattrienungdungvoij2ee_bai4.model.CartItem;
import com.example.phattrienungdungvoij2ee_bai4.model.Order;

import java.util.List;

public interface OrderService {
    Order createOrder(String customerName, String customerAddress, String customerPhone, List<CartItem> cartItems);
}
