package com.postapp.postapp.repository;

import com.postapp.postapp.model.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PostRepository extends JpaRepository<Post, Integer> {
    // That's it! Spring gives you save, findAll, findById, delete for FREE! 🎁
}