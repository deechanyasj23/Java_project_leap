package com.sece.project_leap.service.impl;

import com.sece.project_leap.dto.Dish;
import com.sece.project_leap.repository.DishRepository;
import com.sece.project_leap.service.SampleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;

@Service
public class SampleServiceImpl implements SampleService {
    @Autowired
    DishRepository dishRepository;
    @Override
    public List<Dish> getDishes(){
        return dishRepository.findAll();
        //List<Dish> dishes = new ArrayList<>();
        //dishes.add(new Dish("1","Biryani",250.0,true));
        //dishes.add(new Dish("2","Shawarma",250.0,true));
        //dishes.add(new Dish("3","Noodles",250.0,true));
        //return dishes;
    }

    @Override
    public Dish addDish(Dish dish) {
        return dishRepository.save(dish);
    }



    @Override
    public Dish updateDish(Long id,Dish dish){
        Dish existingDish=dishRepository.findById(id)
                .orElse(null);
        if(existingDish != null){
            existingDish.setName(Dish.getName());
            existingDish.setPrice(Dish.getPrice());
            existingDish.setAvailable(Dish.getAvailable());
            return dishRepository.save(existingDish);
        }
        return null;
    }


}