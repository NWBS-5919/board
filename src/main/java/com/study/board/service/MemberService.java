package com.study.board.service;                         // 이 파일의 주소

import com.study.board.dto.MemberResponse;               // 내가 만든 DTO
import com.study.board.dto.SignupRequest;
import com.study.board.entity.Member;                    // 내가 만든 엔티티
import com.study.board.repository.MemberRepository;      // 내가 만든 리포지토리

import com.study.board.dto.LoginRequest;
import com.study.board.dto.LoginResponse;

import org.springframework.http.HttpStatus;                                  // CONFLICT
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;     // 믹서기
import org.springframework.stereotype.Service;                               // @Service
import org.springframework.web.server.ResponseStatusException;               // throw 할 에러 읽는 법

import com.study.board.jwt.JwtProvider;

@Service
public class MemberService {
    private final MemberRepository memberRepository;
    private final JwtProvider jwtProvider;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();   // 믹서기

    public MemberService(MemberRepository memberRepository, JwtProvider jwtProvider) {
        this.memberRepository = memberRepository;
        this.jwtProvider = jwtProvider;
    }

    public MemberResponse signup(SignupRequest req) {
        if (memberRepository.existsByEmail(req.email())) {                  // ① 이미 있는 이메일?
            throw new ResponseStatusException(HttpStatus.CONFLICT, "이미 가입된 이메일입니다");   // 409
        }
        String hashed = encoder.encode(req.password());                       // ② 뭘 갈아야 해?
        Member member = memberRepository.save(new Member(req.email(), hashed, req.nickname()));   // ③ 뭘 저장?
        return new MemberResponse(member.getId(), member.getEmail(), member.getNickname());
    }

    public LoginResponse login(LoginRequest req) {
    Member member = memberRepository.findByEmail(req.email())        // ① 이메일로 찾기 (리포지토리에 만든 이름!)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "이메일 또는 비밀번호가 틀렸습니다"));

    if (!encoder.matches(req.password(), member.getPassword())) {     // ② 저장된 해시 꺼내는 getter
        throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "이메일 또는 비밀번호가 틀렸습니다");
    }
    String token = jwtProvider.createToken(member.getId());           // ③ 밴드 만드는 메서드
    return new LoginResponse(token); 
    }

    public MemberResponse me(Long memberId) {
        Member member = memberRepository.findById(memberId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "회원이 없습니다"));
        return new MemberResponse(member.getId(), member.getEmail(), member.getNickname());
        
    }
}