package com.example.phattrienungdungvoij2ee_bai4.controller;

import com.example.phattrienungdungvoij2ee_bai4.model.CartItem;
import com.example.phattrienungdungvoij2ee_bai4.service.OrderService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/checkout")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping
    public String viewCheckout(HttpSession session, Model model) {
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
        if (cart == null || cart.isEmpty()) {
            return "redirect:/cart";
        }
        
        double total = 0;
        for (CartItem item : cart) {
            total += item.getTotalPrice();
        }
        
        model.addAttribute("total", total);
        model.addAttribute("title", "Đặt hàng");
        return "checkout";
    }

    @PostMapping
    public String submitCheckout(
            @RequestParam String customerName,
            @RequestParam String customerAddress,
            @RequestParam String customerPhone,
            HttpSession session, 
            Model model) {
        
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
        if (cart == null || cart.isEmpty()) {
            return "redirect:/cart";
        }
        
        try {
            orderService.createOrder(customerName, customerAddress, customerPhone, cart);
            session.removeAttribute("cart");
            return "redirect:/checkout/success";
        } catch (Exception e) {
            model.addAttribute("error", "Có lỗi xảy ra khi tạo đơn hàng: " + e.getMessage());
            
            double total = 0;
            for (CartItem item : cart) {
                total += item.getTotalPrice();
            }
            model.addAttribute("total", total);
            model.addAttribute("title", "Đặt hàng");
            return "checkout";
        }
    }

    @GetMapping("/success")
    public String checkoutSuccess(Model model) {
        model.addAttribute("title", "Đặt hàng thành công");
        return "checkout-success";
    }
}
