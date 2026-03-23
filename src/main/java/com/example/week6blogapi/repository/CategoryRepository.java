package com.example.week6blogapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.week6blogapi.model.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
