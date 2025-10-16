package com.sece.project_leap.repository;

import io.micrometer.observation.transport.SenderContext;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import com.sece.project_leap.dto.Dish;
public interface DishRepository extends JpaRepository<Dish,Long>{
    List<Dish> findByName(String name);
    //List<Dish>findByPriceAndAvailableAndName(String price, Boolean available, String name);
    List<Dish> findByAvailableAndPriceLessThanAndNameContaining(Boolean available, Double price, String name);
}
