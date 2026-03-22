package com.exam02.repository;

import com.exam02.model.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Map;

public interface BookRepository extends JpaRepository<Book,Long> {
    List<Book> findByTitleContainingIgnoreCase(String keyword);

    @Query("SELECT b FROM Book b WHERE b.price > (SELECT AVG(b2.price) FROM Book b2)")
    List<Book> findBooksAboveAveragePrice();

    @Query(value = "SELECT a.name AS authorName, COUNT(b.id) AS bookCount " +
            "FROM authors a LEFT JOIN books b ON a.id = b.author_id " +
            "GROUP BY a.id, a.name", nativeQuery = true)
    List<Map<String, Object>> countBooksByAuthor();

}
