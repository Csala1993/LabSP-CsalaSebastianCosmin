package com.example.plsgod.command.impl;

import com.example.plsgod.command.Command;
import com.example.plsgod.command.CommandContext;
import com.example.plsgod.model.Book;

public class CreateBookCommand implements Command<Book> {
    private final CommandContext ctx;
    private final String title;
    private final String author;

    public CreateBookCommand(CommandContext ctx, String title, String author) {
        this.ctx = ctx; this.title = title; this.author = author;
    }

    @Override
    public Book execute() {
        String isbn = ctx.books().obtainExternalIsbn(title, author);
        return ctx.books().create(new Book(null, title, author, isbn));
    }
}
