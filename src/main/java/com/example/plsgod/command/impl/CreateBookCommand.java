package com.example.plsgod.command.impl;

import com.example.plsgod.command.Command;
import com.example.plsgod.command.CommandContext;
import com.example.plsgod.model.Book;

public class CreateBookCommand implements Command<Book> {
    private final CommandContext ctx;
    private final String title;
    private final String isbn;  // îl primim direct din request

    public CreateBookCommand(CommandContext ctx, String title, String isbn) {
        this.ctx = ctx;
        this.title = title;
        this.isbn = isbn;
    }

    @Override
    public Book execute() {
        Book book = new Book(title, isbn);
        return ctx.books().save(book); // persistență JPA
    }
}
