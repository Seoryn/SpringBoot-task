package com.inspirecamp7.myspringboot4lab.controller;

import com.inspirecamp7.myspringboot4lab.dto.BookDTO;
import com.inspirecamp7.myspringboot4lab.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    // Book 등록
    @PostMapping
    public BookDTO.BookResponse createBook(@Valid @RequestBody BookDTO.BookCreateRequest request) {
        return bookService.createBook(request);
    }

    // ID로 Book 조회
    @GetMapping("/{id}")
    public BookDTO.BookResponse getBookById(@PathVariable Long id) {
        return bookService.getBookById(id);
    }

    // ISBN으로 Book 조회
    @GetMapping("/isbn/{isbn}/")
    public BookDTO.BookResponse getBookByIsbn(@PathVariable String isbn) {
        return bookService.getBookByIsbn(isbn);
    }

    // Book 목록 조회
    @GetMapping
    public List<BookDTO.BookResponse> getAllBooks() {
        return bookService.getAllBooks();
    }

    // Book 수정
    @PutMapping("/{id}")
    public BookDTO.BookResponse updateBook(
            @PathVariable Long id,
            @Valid @RequestBody BookDTO.BookUpdateRequest request) {
        return bookService.updateBook(id, request);
    }

    // Book 삭제
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return ResponseEntity.ok("Id = " + id + " Book이 삭제 되었습니다.");
    }
}