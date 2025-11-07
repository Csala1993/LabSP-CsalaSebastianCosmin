package com.example.plsgod.command.impl;

import com.example.plsgod.command.Command;
import com.example.plsgod.command.CommandContext;
import com.example.plsgod.model.Book;

public class GetBookByIdCommand implements Command<Book> {
    private final CommandContext ctx;
    private final Long id;

    public GetBookByIdCommand(CommandContext ctx, Long id) {
        this.ctx = ctx;
        this.id = id;
    }

    @Override
    public Book execute() {
        return ctx.books().findById(id).orElse(null);
    }
}
