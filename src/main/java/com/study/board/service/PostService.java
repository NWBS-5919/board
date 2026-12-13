package com.study.board.service;

import com.study.board.dto.*;

import com.study.board.entity.Post;
import com.study.board.repository.PostRepository;

import java.util.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.transaction.annotation.Transactional;



@Service
public class PostService {
    private final PostRepository postRepository;

    public PostService(PostRepository postRepository) {   // DI: Spring이 넣어 줌
        this.postRepository = postRepository;
    }

    public PostResponse create(PostRequest req, Long memberId) {
        Post post = new Post(req.title(), req.content(), memberId);             // ① 요청에서 제목·내용 꺼내기
        Post saved = postRepository.save(post);          // ② DB에 저장 (표 오른쪽 참고)
        return new PostResponse(saved.getId(), saved.getTitle(), saved.getContent());
    }

    public List<PostResponse> findAll() {
        List<PostResponse> result = new ArrayList<>();
        for (Post post : postRepository.findAll()) {           // ① DB에서 전부 꺼내기
            result.add(new PostResponse(post.getId(), post.getTitle(), post.getContent()));
        }
        return result;
    }

    public PostResponse findById(Long id) {
        Post post = postRepository.findById(id)                 // ② id로 찾기
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "게시글을 찾을 수 없습니다."));  // ③ 없으면?
        return new PostResponse(post.getId(), post.getTitle(), post.getContent());
    }

    @Transactional // 
    public PostResponse update(Long id, PostRequest req) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "게시글을 찾을 수 없습니다."));
        post.update(req.title(), req.content());          // ① 요청의 제목·내용으로 바꾸기
        return new PostResponse(post.getId(), post.getTitle(), post.getContent());
    }

    public void delete(Long id, Long memberId) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "게시글을 찾을 수 없습니다."));                   // ② 위 두 줄처럼 찾기 (없으면 404)
        if (!memberId.equals(post.getMemberId())) {                  // ① 글의 작성자 번호 꺼내는 getter
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "내 글만 삭제할 수 있습니다");   // ② 403 이름?
        }
        postRepository.delete(post);          // ③ 삭제
    }
}