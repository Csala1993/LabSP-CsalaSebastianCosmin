package com.example.plsgod.command.executor;

import com.example.plsgod.command.Command; // ✅ import necesar

public interface CommandExecutor {
    <R> R execute(Command<R> command) throws Exception;
}
