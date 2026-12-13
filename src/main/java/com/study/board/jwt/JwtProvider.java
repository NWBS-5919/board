package com.study.board.jwt;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

import org.springframework.beans.factory.annotation.Value;

@Component                                         // Spring이 만들어서 필요한 곳에 넣어 줌(DI)
public class JwtProvider {
    // 도장(비밀키). 32글자 이상. 실무에선 코드에 안 쓰고 환경변수로 뺌!

    private final SecretKey key;

    public JwtProvider(@Value("${jwt.secret}") String secret) {
        this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }
    
    private final long validMs = 1000L * 60 * 60;   // 유효시간 1시간

    // 밴드 만들기: 회원 번호를 적고 도장 찍기
    public String createToken(Long memberId) {
        Date now = new Date();
        return Jwts.builder()
                .subject(String.valueOf(memberId))              // 내용: "회원 1번"
                .issuedAt(now)                                  // 발급 시각
                .expiration(new Date(now.getTime() + validMs))  // 만료 시각
                .signWith(key)                                  // 도장
                .compact();                                     // 문자열로 완성
    }

    // 밴드 검사: 도장 확인하고 회원 번호 꺼내기 (가짜·만료면 여기서 에러)
    public Long getMemberId(String token) {
        String sub = Jwts.parser().verifyWith(key).build()
                .parseSignedClaims(token).getPayload().getSubject();
        return Long.valueOf(sub);
    }
}