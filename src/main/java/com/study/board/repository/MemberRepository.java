package com.study.board.repository;

import com.study.board.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface MemberRepository extends JpaRepository<Member, Long> {   // ① ②
    Optional<Member> findByEmail(String email);     // ③ 이메일로 찾기 (없을 수도 있으니 Optional)
    boolean existsByEmail(String email);            // ④ 가입 때 "이미 있는 이메일?" 검사
}