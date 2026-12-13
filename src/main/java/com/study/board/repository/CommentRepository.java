    package com.study.board.repository;

    import com.study.board.entity.Comment;
    import org.springframework.data.jpa.repository.JpaRepository;
    import java.util.List;

    public interface CommentRepository extends JpaRepository<Comment, Long> {
        List<Comment> findByPostId(Long postId);   // ← 이름만 쓰면 JPA가 SQL을 만들어 줌!
    }