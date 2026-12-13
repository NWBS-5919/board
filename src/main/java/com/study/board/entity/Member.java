package com.study.board.entity;

import jakarta.persistence.*;

@Entity                                  // ① "이 클래스는 테이블이야" 표시 (대문자로 시작하는 한 단어)
@Table(name = "members")
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;                    // ② BIGINT → Java 타입은?



    @Column(unique = true)
    private String email;

    private String password;

    private String nickname;

    protected Member() {}

    public Member(String email, String password, String nickname) {
        this.email = email;
        this.password = password;
        this.nickname = nickname;
    }

    public Long getId() {return id;}
    public String getEmail() {return email;}
    public String getPassword() {return password;}
    public String getNickname() {return nickname;}

}