package com.example.library.Service;

import com.example.library.Entity.Author;
import com.example.library.Repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AuthorService {

    @Autowired
    public AuthorRepository authorRep;

    public List<Author> getAuthors() {
        return authorRep.findAll();
    }

    public Optional<Author> getAuthor(Long id) {
        return authorRep.findById(id);
    }

    public void saveAuthor(Author author) {
        authorRep.save(author);
    }

    public void deleteAuthor(Long id) {
        authorRep.deleteById(id);
    }

    public void updateAuthor(Long id, Author author) {
        Author a = authorRep.findById(id).get();
        a.setName(author.getName());
        authorRep.save(a);
    }
}
