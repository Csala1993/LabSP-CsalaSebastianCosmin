package com.example.plsgod.web;

import com.example.plsgod.command.CommandContext;
import com.example.plsgod.command.executor.AsyncCommandExecutor;
import com.example.plsgod.command.executor.CommandExecutor;
import com.example.plsgod.command.impl.*;
import com.example.plsgod.dto.CreateBookRequest;
import com.example.plsgod.dto.UpdateBookRequest;
import com.example.plsgod.model.Book;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BooksController {

    private final CommandContext ctx;
    private final CommandExecutor sync;
    private final AsyncCommandExecutor async;

    public BooksController(CommandContext ctx,
                           CommandExecutor sync,
                           AsyncCommandExecutor async) {
        this.ctx = ctx;
        this.sync = sync;
        this.async = async;
    }

    @GetMapping
    public List<Book> all() throws Exception {
        return sync.execute(new GetAllBooksCommand(ctx));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> byId(@PathVariable Long id) throws Exception {
        Book b = sync.execute(new GetBookByIdCommand(ctx, id));
        return (b == null) ? ResponseEntity.notFound().build() : ResponseEntity.ok(b);
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody CreateBookRequest req) {
        String jobId = async.submit(new CreateBookCommand(ctx, req.getTitle(), req.getAuthor()));
        return ResponseEntity.accepted().body(java.util.Map.of("jobId", jobId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Book> replace(@PathVariable Long id, @RequestBody UpdateBookRequest req) throws Exception {
        Book b = sync.execute(new UpdateBookCommand(ctx, id, req.getTitle(), req.getAuthor(), req.getIsbn()));
        return (b == null) ? ResponseEntity.notFound().build() : ResponseEntity.ok(b);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) throws Exception {
        Boolean ok = sync.execute(new DeleteBookCommand(ctx, id));
        return ok ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
