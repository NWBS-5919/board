package com.study.board.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity                                  // ① "이 클래스는 테이블이야" 표시 (대문자로 시작하는 한 단어)
@Table(name = "posts")
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;                    // ② BIGINT → Java 타입은?

    private String title;

    @Column(columnDefinition = "TEXT")
    private String content;               // ③ 글자 타입

    private LocalDateTime createdAt;

    private Long memberId;

    protected Post() {}

    public Post(String title, String content, Long memberId) {
        this.title = title;              // ④
        this.content = content;            // ⑤
        this.createdAt = LocalDateTime.now();
        this.memberId = memberId;
    }

    public Long getId() { return id; }          // ← 여기 3줄
    public String getTitle() { return title; }
    public String getContent() { return content; }
    public Long getMemberId() {return memberId;}

    public void update(String title, String content) {
        this.title = title;
        this.content = content;
    }
}