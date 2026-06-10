package com.giorgi.bookshelf;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RequestMapping("/books")
@RestController
public class BookController {
    @Autowired
    private BookService bookService;

    //@GetMapping
    //public List<Book> getBooks() { return bookService.getBooks(); }

    @GetMapping("/{id}")
    public Optional<Book> getBook(@PathVariable Long id){return bookService.getBook(id);}

    @PostMapping
    public Book createBook(@RequestBody Book book){return bookService.addBook(book);}

    @PutMapping("/{id}")
    public Book updateBook(@PathVariable Long id, @RequestBody Book book) {
        return bookService.updateBook(book);
    }

    @DeleteMapping ("/{id}")
    public void deleteBook(@PathVariable Long id){bookService.deleteBook(id);}

    @GetMapping("/search")
    public List<Book> searchBooks(@RequestParam String keyword){
        return bookService.searchBooks(keyword);
    }
    @GetMapping
    public List<Book> getBooks(
            @RequestParam(required = false) String genre,
            @RequestParam(required = false) Boolean read) {
        if (genre != null) return bookService.getBooksByGenre(genre);
        if (read != null) return bookService.getBooksByRead(read);
        return bookService.getBooks();
    }

}
