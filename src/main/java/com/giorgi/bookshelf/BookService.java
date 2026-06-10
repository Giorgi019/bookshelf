package com.giorgi.bookshelf;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    public List<Book> getBooks() {return bookRepository.findAll(); }

    public Optional<Book> getBook(Long id) {return bookRepository.findById(id); }

    public Book addBook(Book book) { return bookRepository.save(book); }

    public Book updateBook(Book book) { return bookRepository.save(book); }

    public void deleteBook (Long id){bookRepository.deleteById(id);}


    public List<Book> searchBooks(String keyword) {
        return bookRepository.findByTitleContainingOrAuthorContaining(keyword, keyword);
    }
    public List<Book> getBooksByGenre(String genre) {
        return bookRepository.findByGenre(genre);
    }

    public List<Book> getBooksByRead(boolean read) {
        return bookRepository.findByRead(read);
    }
}
