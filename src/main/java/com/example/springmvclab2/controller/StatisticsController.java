package com.example.springmvclab2.controller;

import com.example.springmvclab2.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class StatisticsController {

    private final ProductService productService;

    public StatisticsController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/statistics")
    public String statistics(Model model) {

        model.addAttribute("totalProducts", productService.countAll());
        model.addAttribute("byCategory", productService.countByCategory());
        model.addAttribute("mostExpensive", productService.getMostExpensive());
        model.addAttribute("cheapest", productService.getCheapest());
        model.addAttribute("avgPrice", productService.getAveragePrice());
        model.addAttribute("lowStock", productService.countLowStock());

        return "statistics";
    }
}