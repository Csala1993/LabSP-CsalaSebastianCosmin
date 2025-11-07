package com.example.plsgod.service;

import com.example.plsgod.model.Book;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

public class BooksService {
    private final Map<Long, Book> db = new LinkedHashMap<>();
    private final AtomicLong seq = new AtomicLong(1);

    public BooksService() {
        // seed de exemplu
        create(new Book(null, "Clean Code", "Robert C. Martin", "9780132350884"));
        create(new Book(null, "Domain-Driven Design", "Eric Evans", "9780321125217"));
    }

    public List<Book> findAll() { return new ArrayList<>(db.values()); }
    public Optional<Book> findById(Long id) { return Optional.ofNullable(db.get(id)); }

    public Book create(Book b) {
        long id = seq.getAndIncrement();
        b.setId(id);
        db.put(id, b);
        return b;
    }

    public Optional<Book> replace(Long id, Book b) {
        if (!db.containsKey(id)) return Optional.empty();
        b.setId(id);
        db.put(id, b);
        return Optional.of(b);
    }

    public boolean delete(Long id) { return db.remove(id) != null; }

    /** Simulăm un apel extern cu latență pentru a justifica execuția async. */
    public String obtainExternalIsbn(String title, String author) {
        try { Thread.sleep(1200); } catch (InterruptedException ignored) {}
        return "ISBN-" + Math.abs(Objects.hash(title, author, System.nanoTime()));
    }
}
