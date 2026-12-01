package com.inspirecamp7.myspringboot4lab.repository;

import com.inspirecamp7.myspringboot4lab.entity.Book;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class BookRepositoryTest {

    @Autowired
    BookRepository bookRepository;

    @Test
    @Order(1)
    @Transactional
    @Rollback(value = false)
    void testCreateBook() {
        Book book1 = new Book();
        book1.setTitle("스프링 부트 입문");
        book1.setAuthor("홍길동");
        book1.setIsbn("9788956746425");
        book1.setPrice(30000);
        book1.setPublishDate(LocalDate.of(2025, 5, 7));

        Book book2 = new Book();
        book2.setTitle("JPA 프로그래밍");
        book2.setAuthor("박둘리");
        book2.setIsbn("9788956746432");
        book2.setPrice(35000);
        book2.setPublishDate(LocalDate.of(2025, 4, 30));

        Book addedBook1 = bookRepository.findByIsbn(book1.getIsbn())
                .orElseGet(() -> bookRepository.save(book1));

        Book addedBook2 = bookRepository.findByIsbn(book2.getIsbn())
                .orElseGet(() -> bookRepository.save(book2));

        assertThat(addedBook1.getId()).isNotNull();
        assertThat(addedBook1.getTitle()).isEqualTo("스프링 부트 입문");
        assertThat(addedBook2.getAuthor()).isEqualTo("박둘리");
    }

    @Test
    @Order(2)
    @Transactional(readOnly = true)
    void testFindByIsbn() {
        Book existBook = bookRepository.findByIsbn("9788956746425")
                .orElseThrow(() -> new RuntimeException("Book Not Found."));

        assertThat(existBook.getTitle()).isEqualTo("스프링 부트 입문");

        Optional<Book> notExist = bookRepository.findByIsbn("0000000000000");
        assertThat(notExist).isEmpty();
    }

    @Test
    @Order(3)
    @Transactional(readOnly = true)
    void testFindByAuthor() {
        List<Book> bookList = bookRepository.findByAuthor("박둘리");
        assertThat(bookList).isNotEmpty();
        assertThat(bookList.get(0).getTitle()).isEqualTo("JPA 프로그래밍");
        bookList.forEach(book -> System.out.println(book.getTitle()));
    }

    @Test
    @Order(4)
    @Transactional
    @Rollback(value = false)
    void testUpdateBook() {
        Book book = bookRepository.findByIsbn("9788956746425")
                .orElseThrow(() -> new RuntimeException("Book Not Found"));
        book.setPrice(32000);
        book.setTitle("스프링 부트 입문 2편");
        assertThat(book.getPrice()).isEqualTo(32000);
        assertThat(book.getTitle()).isEqualTo("스프링 부트 입문 2편");
    }

    @Test
    @Order(5)
    @Transactional
    @Rollback(value = false)
    void testDeleteBook() {
        Book book = bookRepository.findByIsbn("9788956746432")
                .orElseThrow(() -> new RuntimeException("Book Not Found."));
        bookRepository.delete(book);
        assertThat(bookRepository.findByIsbn("9788956746432")).isEmpty();
    }
}
