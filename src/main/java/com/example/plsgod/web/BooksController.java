package com.example.plsgod.web;

import com.example.plsgod.command.CommandContext;
import com.example.plsgod.command.executor.AsyncCommandExecutor;
import com.example.plsgod.command.executor.CommandExecutor;
import com.example.plsgod.command.impl.*;
import com.example.plsgod.model.Book;
import com.example.plsgod.dto.CreateBookRequest;
import com.example.plsgod.dto.UpdateBookRequest;
import com.example.plsgod.observer.AllBooksSubject;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/books")
public class BooksController {
    private final CommandContext ctx;
    private final CommandExecutor sync;
    private final AsyncCommandExecutor async;
    private final AllBooksSubject allBooksSubject;

    public BooksController(CommandContext ctx, CommandExecutor sync, AsyncCommandExecutor async, AllBooksSubject allBooksSubject) {
        this.ctx = ctx;
        this.sync = sync;
        this.async = async;
        this.allBooksSubject = allBooksSubject;
    }

    // GET /books
    @GetMapping
    public ResponseEntity<List<Book>> all() throws Exception {
        List<Book> books = sync.execute(new GetAllBooksCommand(ctx));
        return ResponseEntity.ok(books);
    }

    // GET /books/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Book> one(@PathVariable Long id) throws Exception {
        Book b = sync.execute(new GetBookByIdCommand(ctx, id));
        return (b == null) ? ResponseEntity.notFound().build() : ResponseEntity.ok(b);
    }

    // POST /books
    @PostMapping
    public ResponseEntity<?> create(@RequestBody CreateBookRequest req) {
        String jobId = async.submit(new CreateBookCommand(ctx, req.getTitle(), req.getIsbn()));

        // Creează un obiect Book simplificat pentru notificare
        Book book = new Book();
        book.setTitle(req.getTitle());
        book.setIsbn(req.getIsbn());

        // Notifică observatorii prin SSE
        allBooksSubject.add(book);

        return ResponseEntity.accepted().body(Map.of("jobId", jobId));
    }

    // PUT /books/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Book> replace(@PathVariable Long id, @RequestBody UpdateBookRequest req) throws Exception {
        Book b = sync.execute(new UpdateBookCommand(ctx, id, req.getTitle(), req.getIsbn()));
        return (b == null) ? ResponseEntity.notFound().build() : ResponseEntity.ok(b);
    }

    // DELETE /books/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) throws Exception {
        boolean deleted = sync.execute(new DeleteBookCommand(ctx, id));
        return deleted ? ResponseEntity.ok(Map.of("status", "deleted"))
                : ResponseEntity.notFound().build();
    }
}
