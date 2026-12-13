package com.study.board.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "comments")
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String content;

    private LocalDateTime createdAt;

    @ManyToOne                           // 댓글 여러 개(Many) → 글 하나(One)
    @JoinColumn(name = "post_id")        // DB 칸 이름은 post_id
    private Post post;                 // ① 이 칸에 뭐가 들어갈까?

    protected Comment() {}

    public Comment(String content, Post post) {
        this.content = content;           // ②
        this.post = post;              // ③
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public String getContent() { return content; }
}