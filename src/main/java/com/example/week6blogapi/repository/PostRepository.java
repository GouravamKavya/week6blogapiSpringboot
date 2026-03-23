package com.example.week6blogapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.week6blogapi.model.entity.Post;
import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {
    List<Post> findByCategoryId(Long categoryId);
}