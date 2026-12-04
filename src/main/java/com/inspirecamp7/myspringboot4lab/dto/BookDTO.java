package com.inspirecamp7.myspringboot4lab.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

public class BookDTO {

    // 도서 생성 시 사용되는 DTO
    @Getter @Setter
    public static class BookCreateRequest {

        @NotBlank
        private String title;

        @NotBlank
        private String author;

        @NotBlank
        private String isbn;

        @NotNull
        @PositiveOrZero
        private Integer price;

        @NotNull
        private LocalDate publishDate;
    }

    // 도서 정보 업데이트 시 사용되는 DTO
    @Getter @Setter
    public static class BookUpdateRequest {
        private String title;
        private String author;

        @PositiveOrZero
        private Integer price;

        private LocalDate publishDate;
    }

    // 클라이언트에게 반환되는 도서 정보 DTO
    @Getter @Setter
    public static class BookResponse {
        private Long id;
        private String title;
        private String author;
        private String isbn;
        private Integer price;
        private LocalDate publishDate;
    }
}