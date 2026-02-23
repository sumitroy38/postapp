package com.postapp.postapp.repository;

import com.postapp.postapp.model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Integer> {
    // Custom method - Spring understands this automatically!
    List<Comment> findByPostId(int postId);
}