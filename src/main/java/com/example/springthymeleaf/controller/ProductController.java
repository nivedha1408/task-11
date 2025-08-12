package com.example.springthymeleaf.controller;

import org.springframework.ui.Model;
import com.example.springthymeleaf.Model.Product;
import com.example.springthymeleaf.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


import java.util.List;

@Controller
public class ProductController {
    @Autowired
    private ProductService service;

    @GetMapping("/")
    public String home() {
        return "home";  // view with Add Product & Display Product buttons
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("product", new Product());
        return "add-product";
    }

    @PostMapping("/add")
    public String addProduct(@ModelAttribute Product product) {
        service.addProduct(product);
        return "redirect:/list";
    }

    @GetMapping("/list")
    public String listProducts(@RequestParam(value = "category", required = false) String category, Model model) {
        List<Product> products = (category == null || category.isEmpty())
                ? service.getAllProducts()
                : service.getByCategory(category);
        model.addAttribute("products", products);
        return "list-products";
    }
}
