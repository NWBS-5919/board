package com.study.board.service;

import com.study.board.dto.*;
import com.study.board.entity.*;
import com.study.board.repository.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.*;

@Service
public class CommentService {
    private final CommentRepository commentRepository;
    private final PostRepository postRepository;        // 글을 찾아야 하니까 둘 다 필요

    public CommentService(CommentRepository commentRepository, PostRepository postRepository) {
        this.commentRepository = commentRepository;
        this.postRepository = postRepository;
    }

    public CommentResponse create(Long postId, CommentRequest req) {
        Post post = postRepository.findById(postId)                       // ① 어떤 글?
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "게시글을 찾을 수 없습니다."));
        Comment comment = new Comment(req.content(), post);             // ② 댓글에 글 연결
        Comment saved = commentRepository.save(comment);                 // ③ 저장
        return new CommentResponse(saved.getId(), saved.getContent());
    }

    public List<CommentResponse> findByPost(Long postId) {
        List<CommentResponse> result = new ArrayList<>();
        for (Comment c : commentRepository.findByPostId(postId)) {               // ④ 방금 만든 그 메서드
            result.add(new CommentResponse(c.getId(), c.getContent()));
        }
        return result;
    }
}