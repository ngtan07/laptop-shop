package com.example.laptopshop.controller.admin;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.laptopshop.domain.Product;
import com.example.laptopshop.domain.User;
import com.example.laptopshop.service.UserService;

@Controller
public class ProductController {

    @GetMapping("/admin/product")
    public String getAllProductPage(Model model) {
        return "admin/product/listProduct";
    }

}
