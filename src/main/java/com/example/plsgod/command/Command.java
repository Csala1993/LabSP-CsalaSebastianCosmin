package com.example.plsgod.command;

public interface Command<R> {
    R execute() throws Exception;
}
