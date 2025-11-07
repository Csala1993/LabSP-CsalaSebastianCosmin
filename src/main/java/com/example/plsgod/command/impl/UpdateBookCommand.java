package com.example.plsgod.command.impl;

import com.example.plsgod.command.Command;
import com.example.plsgod.command.CommandContext;
import com.example.plsgod.model.Book;

public class UpdateBookCommand implements Command<Book> {
    private final CommandContext ctx;
    private final Long id;
    private final String title;
    private final String author;
    private final String isbn;

    public UpdateBookCommand(CommandContext ctx, Long id, String title, String author, String isbn) {
        this.ctx = ctx;
        this.id = id;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
    }

    @Override
    public Book execute() {
        return ctx.books().replace(id, new Book(null, title, author, isbn)).orElse(null);
    }
}
