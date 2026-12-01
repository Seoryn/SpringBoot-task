package com.inspirecamp7.myspringboot4lab.repository;

import com.inspirecamp7.myspringboot4lab.entity.Book;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
class BookRepositoryTest {

    @Autowired
    BookRepository bookRepository;

    // 1. 도서 등록 테스트
    @Test
    void testCreateBook() {
        // Given
        Book book = new Book();
        book.setTitle("스프링 부트 입문");
        book.setAuthor("홍길동");
        book.setIsbn("9788956746425");
        book.setPrice(30000);
        book.setPublishDate(LocalDate.of(2025, 5, 7));

        // When
        Book addedBook = bookRepository.save(book);

        // Then
        assertThat(addedBook.getId()).isNotNull();
        assertThat(addedBook.getTitle()).isEqualTo("스프링 부트 입문");
        assertThat(addedBook.getIsbn()).isEqualTo("9788956746425");
    }

    // 2. ISBN으로 도서 조회 테스트
    @Test
    void testFindByIsbn() {
        // Given
        Book book = new Book();
        book.setTitle("스프링 부트 입문");
        book.setAuthor("홍길동");
        book.setIsbn("9788956746425");
        book.setPrice(30000);
        book.setPublishDate(LocalDate.of(2025, 5, 7));
        bookRepository.save(book);

        // When
        Optional<Book> optionalBook = bookRepository.findByIsbn("9788956746425");

        // Then
        assertThat(optionalBook.isPresent()).isTrue();
        assertThat(optionalBook.get().getTitle()).isEqualTo("스프링 부트 입문");
    }

    // 3. 저자명으로 도서 목록 조회 테스트
    @Test
    void testFindByAuthor() {
        // Given
        Book book = new Book();
        book.setTitle("JPA 프로그래밍");
        book.setAuthor("박둘리");
        book.setIsbn("9788956746432");
        book.setPrice(35000);
        book.setPublishDate(LocalDate.of(2025, 4, 30));
        bookRepository.save(book);

        // When
        List<Book> books = bookRepository.findByAuthor("박둘리");

        // Then
        assertThat(books).isNotEmpty();
        assertThat(books.get(0).getAuthor()).isEqualTo("박둘리");
    }

    // 4. 도서 정보 수정 테스트
    @Test
    void testUpdateBook() {
        // Given
        Book book = new Book();
        book.setTitle("스프링 부트 입문");
        book.setAuthor("홍길동");
        book.setIsbn("9788956746425");
        book.setPrice(30000);
        book.setPublishDate(LocalDate.of(2025, 5, 7));
        bookRepository.save(book);

        // When
        Book existBook = bookRepository.findByIsbn("9788956746425").orElseThrow(() -> new RuntimeException("Book Not Found"));
        existBook.setPrice(40000);
        Book updatedBook = bookRepository.save(existBook);

        // Then
        assertThat(updatedBook.getPrice()).isEqualTo(40000);
    }

    // 5. 도서 삭제 테스트
    @Test
    void testDeleteBook() {
        // Given
        Book book = new Book();
        book.setTitle("JPA 프로그래밍");
        book.setAuthor("박둘리");
        book.setIsbn("9788956746432");
        book.setPrice(35000);
        book.setPublishDate(LocalDate.of(2025, 4, 30));
        Book addedBook = bookRepository.save(book);

        // When
        bookRepository.deleteById(addedBook.getId());

        // Then
        assertThat(bookRepository.findById(addedBook.getId()).isEmpty()).isTrue();
    }
}