package com.sece.project_leap.service;

import com.sece.project_leap.dto.Dish;
import java.util.List;
public interface SampleService {
    List<Dish> getDishes();
    Dish addDish(Dish dish);
    Dish updateDish(Long id,Dish dish);
}