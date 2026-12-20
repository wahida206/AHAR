package com.example.aharweb.repository;

import com.example.aharweb.entity.Food;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FoodRepository extends JpaRepository<Food, Long> {

    List<Food> findByCategory_NameIgnoreCase(String categoryName);

}
