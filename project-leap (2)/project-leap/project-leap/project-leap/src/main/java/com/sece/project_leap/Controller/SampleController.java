package com.sece.project_leap.controller;
import com.sece.project_leap.dto.Dish;
//:TODO restocontroller
//:TODO requestmapping

import com.sece.project_leap.dto.Dish;
import com.sece.project_leap.service.SampleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class SampleController {
    @Autowired
    SampleService sampleService;
    @GetMapping("/dishes")
    public List<Dish> getDishes(){
        return sampleService.getDishes();
    }

    @GetMapping("/hello")
    public String helloworld(){
        return "Hello World!";
    }

    @GetMapping("/dish")
    public Dish getDish(){
        Dish dish=new Dish(1L,"Biriyani",250.0,true);
        return dish;
    }

    @PostMapping("/dish")
    public Dish addDish(@RequestBody Dish dish){
        return sampleService.addDish(dish);
    }

    @PutMapping("/dish/{id}")
    public Dish updateDish(
            @PathVariable Long id,
            @RequestBody Dish dish){
        return sampleService.updateDish(id,dish);
    }


    //@GetMapping("/dish")
    //public Dish getDish(){
    //Dish dish=new Dish("1","Biriyani",250.0,true);
    //return dish;
    //}


}