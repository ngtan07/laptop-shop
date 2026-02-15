package com.example.laptopshop.controller.admin;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.laptopshop.domain.Order;
import com.example.laptopshop.domain.User;
import com.example.laptopshop.service.OrderService;
import com.example.laptopshop.service.UserService;

@Controller
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/admin/order")
    public String getAllOrderPage(Model model) {
        List<Order> orderList = this.orderService.getAllOrders();
        model.addAttribute("orderList", orderList);
        return "admin/order/listOrder";
    }

}
