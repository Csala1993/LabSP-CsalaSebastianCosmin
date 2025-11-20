package com.example.plsgod.command;

import com.example.plsgod.model.Book;
import com.example.plsgod.persistence.CrudRepository;

public class CommandContext {
    private final CrudRepository<Book, Long> books;

    public CommandContext(CrudRepository<Book, Long> books) {
        this.books = books;
    }

    public CrudRepository<Book, Long> books() {
        return books;
    }
}
