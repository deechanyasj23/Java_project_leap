package com.sece.project_leap.Controller;
import com.sece.project_leap.dto.Dish;
//:TODO restoController
//:TODO request mapping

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
    @PostMapping("/category")
    public Dish addDish(@RequestBody Dish dish){
        return sampleService.addCategory(dish);
    }

    @PutMapping("/dish/{id}")
    public Dish updateDish(
            @PathVariable Long id,
            @RequestBody Dish dish){
        return sampleService.updateDish(id,dish);
    }


    @DeleteMapping("/dish/{id}")
    public void deleteDish(@PathVariable Long id){
        sampleService.deleteDish(id);
    }
    @GetMapping("/search/{name}")
    public List<Dish> searchDish(
            @PathVariable String name){
        return sampleService.searchDishes(name);
    }
    @GetMapping("search")
    public List<Dish> searchDishesWithParams(
            @RequestParam String name,
            @RequestParam Double price,
            @RequestParam boolean isAvailable
    ){
        return sampleService.searchDishesWithParams(name,price,isAvailable);
    }

}