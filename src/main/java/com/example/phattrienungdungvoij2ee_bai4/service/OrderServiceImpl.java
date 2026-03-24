package com.example.phattrienungdungvoij2ee_bai4.service;

import com.example.phattrienungdungvoij2ee_bai4.model.CartItem;
import com.example.phattrienungdungvoij2ee_bai4.model.Order;
import com.example.phattrienungdungvoij2ee_bai4.model.OrderDetail;
import com.example.phattrienungdungvoij2ee_bai4.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Override
    @Transactional
    public Order createOrder(String customerName, String customerAddress, String customerPhone, List<CartItem> cartItems) {
        Order order = new Order();
        order.setCustomerName(customerName);
        order.setCustomerAddress(customerAddress);
        order.setCustomerPhone(customerPhone);
        order.setOrderDate(new Date());

        double totalAmount = 0;
        List<OrderDetail> orderDetails = new ArrayList<>();
        
        for (CartItem item : cartItems) {
            OrderDetail detail = new OrderDetail();
            detail.setOrder(order);
            detail.setProduct(item.getProduct());
            detail.setQuantity(item.getQuantity());
            detail.setPrice(item.getProduct().getPrice());
            
            totalAmount += item.getTotalPrice();
            orderDetails.add(detail);
        }
        
        order.setTotalAmount(totalAmount);
        order.setOrderDetails(orderDetails);
        
        return orderRepository.save(order);
    }
}
