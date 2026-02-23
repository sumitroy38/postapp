package com.postapp.postapp.model;

import jakarta.persistence.*;

@Entity
@Table(name = "comments")
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;          // ✅ Integer

    private String content;

    @Column(name = "commenter_name")
    private String commenterName;

    @Column(name = "post_id")
    private Integer postId;      // ✅ Integer

    public Comment() {}

    public Comment(String content, String commenterName, Integer postId) {
        this.content = content;
        this.commenterName = commenterName;
        this.postId = postId;
    }

    // Getters
    public Integer getId() { return id; }
    public String getContent() { return content; }
    public String getCommenterName() { return commenterName; }
    public Integer getPostId() { return postId; }   // ✅ Integer

    // Setters
    public void setId(Integer id) { this.id = id; }
    public void setContent(String content) { this.content = content; }
    public void setCommenterName(String commenterName) { this.commenterName = commenterName; }
    public void setPostId(Integer postId) { this.postId = postId; } // ✅ Integer
}