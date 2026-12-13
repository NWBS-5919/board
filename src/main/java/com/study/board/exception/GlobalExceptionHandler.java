package com.study.board.exception;

import com.study.board.dto.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import io.jsonwebtoken.JwtException;                                  // 도장 가짜·만료 에러 (jjwt 라이브러리)
import org.springframework.web.bind.MissingRequestHeaderException;    // 헤더 없음 에러 (Spring)
import org.springframework.http.HttpStatus;


@RestControllerAdvice                     // ← "모든 컨트롤러의 에러는 내가 받는다" (매니저)
public class GlobalExceptionHandler {

    @ExceptionHandler(ResponseStatusException.class)    // ← 이 종류의 에러가 던져지면 여기로
    public ResponseEntity<ApiResponse<Void>> handle(ResponseStatusException e) {
        return ResponseEntity
                .status(e.getStatusCode())               // 404는 404 그대로
                .body(ApiResponse.fail(e.getReason()));   // ① 실패 봉투 단축 버튼은?
    }

    @ExceptionHandler(JwtException.class)                       // ① 어떤 에러를 잡을지
    public ResponseEntity<ApiResponse<Void>> handleJwt(JwtException e) {     // ② 같은 이름
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)               // ③ 몇 번?
            .body(ApiResponse.fail("로그인이 필요합니다"));
    }

    @ExceptionHandler(MissingRequestHeaderException.class)                       // ① 어떤 에러를 잡을지
public ResponseEntity<ApiResponse<Void>> handleNoheader(MissingRequestHeaderException e) {     // ② 같은 이름
    return ResponseEntity.status(HttpStatus.UNAUTHORIZED)               // ③ 몇 번?
            .body(ApiResponse.fail("로그인이 필요합니다"));
    }
}