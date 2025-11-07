package com.example.plsgod.command.executor;

import com.example.plsgod.command.Command;  // ✅ acest import e obligatoriu
import com.example.plsgod.service.JobStore;

import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class AsyncCommandExecutor {
    private final ExecutorService pool = Executors.newFixedThreadPool(4);
    private final JobStore jobs;

    public AsyncCommandExecutor(JobStore jobs) {
        this.jobs = jobs;
    }

    /** Trimite comanda spre execuție și întoarce un jobId; folosit pentru 202 Accepted. */
    public <R> String submit(Command<R> command) {
        String jobId = UUID.randomUUID().toString();
        jobs.create(jobId);
        pool.submit(() -> {
            try {
                jobs.running(jobId);
                command.execute();
                jobs.done(jobId, "completed");
            } catch (Exception e) {
                jobs.error(jobId, e.toString());
            }
        });
        return jobId;
    }
}
