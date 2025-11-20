package com.example.plsgod.config;

import com.example.plsgod.command.CommandContext;
import com.example.plsgod.command.executor.AsyncCommandExecutor;
import com.example.plsgod.command.executor.CommandExecutor;
import com.example.plsgod.command.executor.SyncCommandExecutor;
import com.example.plsgod.model.Book;
import com.example.plsgod.persistence.CrudRepository;
import com.example.plsgod.persistence.JpaBooksRepositoryAdapter;
import com.example.plsgod.service.JobStore;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    @Bean public JobStore jobStore() { return new JobStore(); }
    @Bean public CommandExecutor syncExecutor() { return new SyncCommandExecutor(); }
    @Bean public AsyncCommandExecutor asyncExecutor(JobStore jobStore) { return new AsyncCommandExecutor(jobStore); }

    @Bean
    public CrudRepository<Book, Long> booksCrud(JpaBooksRepositoryAdapter adapter) { return adapter; }

    @Bean
    public CommandContext commandContext(CrudRepository<Book, Long> booksCrud) {
        return new CommandContext(booksCrud);
    }
}
