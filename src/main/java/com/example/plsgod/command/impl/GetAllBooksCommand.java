package com.example.plsgod.command.impl;

import com.example.plsgod.command.Command;
import com.example.plsgod.command.CommandContext;
import com.example.plsgod.model.Book;

import java.util.List;

public class GetAllBooksCommand implements Command<List<Book>> {
    private final CommandContext ctx;

    public GetAllBooksCommand(CommandContext ctx) {
        this.ctx = ctx;
    }

    @Override
    public List<Book> execute() {
        return ctx.books().findAll();
    }
}
