package com.example.plsgod.config;

import com.example.plsgod.command.CommandContext;
import com.example.plsgod.command.executor.AsyncCommandExecutor;
import com.example.plsgod.command.executor.CommandExecutor;
import com.example.plsgod.command.executor.SyncCommandExecutor;
import com.example.plsgod.service.BooksService;
import com.example.plsgod.service.JobStore;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public BooksService booksService() {
        return new BooksService();
    }

    @Bean
    public JobStore jobStore() {
        return new JobStore();
    }

    @Bean
    public CommandContext commandContext(BooksService booksService) {
        return new CommandContext(booksService);
    }

    @Bean
    public CommandExecutor syncExecutor() {
        return new SyncCommandExecutor();
    }

    @Bean
    public AsyncCommandExecutor asyncExecutor(JobStore jobStore) {
        return new AsyncCommandExecutor(jobStore);
    }
}
