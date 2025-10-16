package com.sece.project_leap.repository;

import io.micrometer.observation.transport.SenderContext;
import org.springframework.data.jpa.repository.JpaRepository;

import com.sece.project_leap.dto.Dish;
public interface DishRepository extends JpaRepository<Dish,Long>{
}
