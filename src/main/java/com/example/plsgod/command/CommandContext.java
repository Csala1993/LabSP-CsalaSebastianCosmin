package com.example.plsgod.command;

import com.example.plsgod.service.BooksService;

/** Dependențe comune pe care le folosesc comenzile. */
public class CommandContext {
    private final BooksService booksService;

    public CommandContext(BooksService booksService) {
        this.booksService = booksService;
    }

    public BooksService books() { return booksService; }
}
