package com.example.library.Controller;

import com.example.library.Entity.Author;
import com.example.library.Service.AuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("authors")
public class AuthorController {

    @Autowired
    public AuthorService authSer;

    @GetMapping
    public List<Author> getAll() {
        return authSer.getAuthors();
    }

    @GetMapping("{id}")
    public Optional<Author> findAuthor(@PathVariable Long id) {
        return authSer.getAuthor(id);
    }

    @PostMapping("save")
    public String saveAuthor(@RequestBody Author a) {
        authSer.saveAuthor(a);
        return "Author is saved!";
    }

    @DeleteMapping("del/{id}")
    public String deleteAuthor(@PathVariable Long id) {
        authSer.deleteAuthor(id);
        return "Author deleted!";
    }

    @PostMapping("update/{id}")
    public String updateAuthor(@PathVariable Long id, @RequestBody Author a) {
        authSer.updateAuthor(id, a);
        return "Author updated!";
    }
}
