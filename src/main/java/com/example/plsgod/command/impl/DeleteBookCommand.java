package com.example.plsgod.command.impl;

import com.example.plsgod.command.Command;
import com.example.plsgod.command.CommandContext;

public class DeleteBookCommand implements Command<Boolean> {
    private final CommandContext ctx;
    private final Long id;

    public DeleteBookCommand(CommandContext ctx, Long id) {
        this.ctx = ctx;
        this.id = id;
    }

    @Override
    public Boolean execute() {
        return ctx.books().deleteById(id);
    }
}
