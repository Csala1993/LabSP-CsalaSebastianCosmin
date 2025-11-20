package com.example.plsgod.persistence;

import com.example.plsgod.model.Book;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class JpaBooksRepositoryAdapter implements CrudRepository<Book, Long> {
    private final BooksRepository repo;

    public JpaBooksRepositoryAdapter(BooksRepository repo) {
        this.repo = repo;
    }

    @Override public Book save(Book entity) { return repo.save(entity); }
    @Override public Optional<Book> findById(Long id) { return repo.findById(id); }
    @Override public List<Book> findAll() { return repo.findAll(); }
    @Override public boolean deleteById(Long id) {
        if (!repo.existsById(id)) return false;
        repo.deleteById(id);
        return true;
    }
}
