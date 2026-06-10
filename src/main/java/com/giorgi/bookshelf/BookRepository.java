package com.giorgi.bookshelf;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByTitleContainingOrAuthorContaining(String keyword1, String keyword2);
    List<Book> findByGenre(String genre);
    List<Book> findByRead(boolean read);



}

