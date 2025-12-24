package com.example.library.Controller;

import com.example.library.Entity.Book;
import com.example.library.Service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("books")
public class BookController {

    @Autowired
    public BookService bookSer;

    @GetMapping
    public List<Book> getAll() {
        return bookSer.getBooks();
    }

    @GetMapping("{id}")
    public Optional<Book> findBook(@PathVariable Long id) {
        return bookSer.getBook(id);
    }

    @PostMapping("save")
    public String saveBook(@RequestBody Book b) {
        bookSer.saveBook(b);
        return "Book saved!";
    }

    @DeleteMapping("del/{id}")
    public String deleteBook(@PathVariable Long id) {
        bookSer.deleteBook(id);
        return "Book deleted!";
    }

    @PostMapping("update/{id}")
    public String updateBook(@PathVariable Long id, @RequestBody Book b) {
        bookSer.updateBook(id, b);
        return "Book updated!";
    }

}
