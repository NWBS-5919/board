package com.study.board.controller;

import com.study.board.dto.*;
import com.study.board.service.PostService;

import com.study.board.dto.ApiResponse;

import com.study.board.jwt.JwtProvider;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/posts")                  // 이 클래스 주소 앞에 다 /posts 붙음
public class PostController {
    private final PostService postService;
    private final JwtProvider jwtProvider;

    public PostController(PostService postService, JwtProvider jwtProvider) {  // ← DI! Spring이 넣어줌
        this.postService = postService;
        this.jwtProvider = jwtProvider;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)    // 201로 응답
    public ApiResponse<PostResponse> create(@RequestBody PostRequest req, @RequestHeader("Authorization") String header) {  // 본문 JSON → DTO
        String token = header.replace("Bearer ", "");
        Long memberId = jwtProvider.getMemberId(token);
        return ApiResponse.ok(postService.create(req, memberId));
    }

    @GetMapping
    public ApiResponse<List<PostResponse>> findAll() {
        return ApiResponse.ok(postService.findAll());
    }

    @GetMapping("/{id}")                                   // GET /posts/1
    public ApiResponse<PostResponse> findById(@PathVariable Long id) {  // 주소의 1 → id
    return ApiResponse.ok(postService.findById(id));
    }

    @PatchMapping("/{id}")                                 // PATCH /posts/1
    public ApiResponse<PostResponse> update(@PathVariable Long id, @RequestBody PostRequest req) {
        return ApiResponse.ok(postService.update(id, req));
    }

    // PostController.java — 받고, 서비스에 넘기기만
    @DeleteMapping("/{id}")
    // @ResponseStatus(HttpStatus.NO_CONTENT)      // 204
    public ApiResponse<Void> delete(@PathVariable Long id, @RequestHeader("Authorization") String header) {
        String token = header.replace("Bearer ", "");
        Long memberId = jwtProvider.getMemberId(token);
        postService.delete(id, memberId);
        return ApiResponse.ok(null);   
}

}