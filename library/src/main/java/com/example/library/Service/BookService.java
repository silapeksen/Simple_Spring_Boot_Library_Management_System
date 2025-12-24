package com.example.library.Service;

import com.example.library.Entity.Book;
import com.example.library.Repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    @Autowired
    public BookRepository bookRep;

    public List<Book> getBooks() {
        return bookRep.findAll();
    }

    public Optional<Book> getBook(Long id) {
        return bookRep.findById(id);
    }

    public void saveBook(Book book) {
        bookRep.save(book);
    }

    public void deleteBook(Long id) {
        bookRep.deleteById(id);
    }

    public void updateBook(Long id, Book book) {
        Book b = bookRep.findById(id).get();
        b.setTitle(book.getTitle());
        
        if(book.getAuthor() != null) {
            b.setAuthor(book.getAuthor());
        }
        
        bookRep.save(b);
    }

}
