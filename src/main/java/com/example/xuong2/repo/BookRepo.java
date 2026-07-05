package com.example.xuong2.repo;

import com.example.xuong2.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface BookRepo extends JpaRepository<Book, String> {
    @Query(value = """
            SELECT b.*
            FROM Books b
            JOIN Authors a ON b.au_id = a.au_id
            WHERE b.book_id LIKE CONCAT('%', :keyword, '%')
               OR b.title LIKE CONCAT('%', :keyword, '%')
               OR a.au_name LIKE CONCAT('%', :keyword, '%')
            """, nativeQuery = true)
    List<Book> SearchByKeyword(@Param("keyword") String keyword);
}
