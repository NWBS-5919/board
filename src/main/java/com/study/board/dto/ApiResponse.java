package com.study.board.dto;

public record ApiResponse<T>(boolean success, T data, String message) {   // ① true/false 타입 ② 글자 타입

    public static <T> ApiResponse<T> ok(T data) {            // 성공 봉투 만드는 단축 버튼
        return new ApiResponse<>(true, data, null);        // ③
    }

    public static <T> ApiResponse<T> fail(String message) {  // 실패 봉투 만드는 단축 버튼
        return new ApiResponse<>(false, null, message);     // ④
    }
}