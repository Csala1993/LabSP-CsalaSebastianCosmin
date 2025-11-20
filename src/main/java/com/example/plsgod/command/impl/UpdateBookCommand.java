package com.example.plsgod.command.impl;

import com.example.plsgod.command.Command;
import com.example.plsgod.command.CommandContext;
import com.example.plsgod.model.Book;

public class UpdateBookCommand implements Command<Book> {
    private final CommandContext ctx;
    private final Long id;
    private final String title; // poate fi null => nu se modifică
    private final String isbn;  // poate fi null => nu se modifică

    public UpdateBookCommand(CommandContext ctx, Long id, String title, String isbn) {
        this.ctx = ctx;
        this.id = id;
        this.title = title;
        this.isbn = isbn;
    }

    @Override
    public Book execute() {
        Book existing = ctx.books().findById(id).orElse(null);
        if (existing == null) return null;

        if (title != null) existing.setTitle(title);
        if (isbn != null)  existing.setIsbn(isbn);

        return ctx.books().save(existing);
    }
}
