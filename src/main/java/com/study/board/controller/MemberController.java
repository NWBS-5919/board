package com.study.board.controller;

import com.study.board.dto.*;
import com.study.board.service.MemberService;

import com.study.board.dto.ApiResponse;
import com.study.board.dto.LoginRequest;
import com.study.board.dto.LoginResponse;
import com.study.board.dto.MemberResponse;
import com.study.board.dto.SignupRequest;
import com.study.board.jwt.JwtProvider;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/members")
public class MemberController {
    private final MemberService memberService;
    private final JwtProvider jwtProvider;

    public MemberController(MemberService memberService, JwtProvider jwtProvider) {
        this.memberService = memberService;
        this.jwtProvider = jwtProvider;
    }

    @PostMapping("/signup")                       // POST /members/signup
    @ResponseStatus(HttpStatus.CREATED)            // ① 새로 생겼으니 몇 번?
    public ApiResponse<MemberResponse> signup(@RequestBody SignupRequest req) {    // ② 봉투 이름표
        return ApiResponse.ok(memberService.signup(req));                                         // ③
    }

    @PostMapping("/login")
    public ApiResponse<LoginResponse> login(@RequestBody LoginRequest req) {
        return ApiResponse.ok(memberService.login(req));
    }

    @GetMapping("/me")
    public ApiResponse<MemberResponse> me(@RequestHeader("Authorization") String header) {
        String token = header.replace("Bearer ", "");
        Long memberId = jwtProvider.getMemberId(token);               // ② 밴드 검사 메서드 (JwtProvider에 있는 2개 중 하나!)
        return ApiResponse.ok(memberService.me(memberId));   // ③ 방금 만든 서비스 메서드
    }
}