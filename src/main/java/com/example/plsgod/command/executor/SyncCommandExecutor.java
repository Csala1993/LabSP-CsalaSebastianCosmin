package com.example.plsgod.command.executor;

import com.example.plsgod.command.Command;  // ✅ acest import lipsea

public class SyncCommandExecutor implements CommandExecutor {
    @Override
    public <R> R execute(Command<R> command) throws Exception {
        return command.execute();
    }
}
