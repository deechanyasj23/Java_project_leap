package com.sece.project_leap.controller;

import com.sece.project_leap.dto.Dish;
import com.sece.project_leap.service.SampleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class ThymeLeafController {
    @Autowired
    SampleService sampleService;

    @GetMapping
    public String getIndex(){
        return "index";
    }
    @GetMapping("/dishesTemplate")
    public String getDishes(Model model){
        List<Dish> results = sampleService.getDishes();
        model.addAttribute("dishes",results);
        return "dishes";

    }
    @GetMapping("/dish/add")
    public String addDish(Model model){
        model.addAttribute("dish",new Dish());
        return "addDish";
    }
    @PostMapping(value = "/dish", consumes = "application/x-www-form-urlencoded")
    public String addDishFromForm(@ModelAttribute Dish dish) {
        sampleService.addDish(dish);
        return "redirect:/dishesTemplate";
    }
}