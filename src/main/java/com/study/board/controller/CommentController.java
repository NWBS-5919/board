package com.study.board.controller;

import com.study.board.dto.*;
import com.study.board.service.CommentService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/posts/{postId}/comments")       // ← 아래 경로 앞에 자동으로 붙음
public class CommentController {
    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @PostMapping                                       // ① POST 요청
    @ResponseStatus(HttpStatus.CREATED)            // ② 새로 만들었을 때 상태 코드
    public CommentResponse create(@PathVariable Long postId, @RequestBody CommentRequest req) {   // ③ JSON 본문 → DTO
        return commentService.create(postId, req);    // ④⑤
    }

    @GetMapping                                       // ⑥ GET 요청
    public List<CommentResponse> findByPost(@PathVariable Long postId) {
        return commentService.findByPost(postId);     // ⑦
    }
}