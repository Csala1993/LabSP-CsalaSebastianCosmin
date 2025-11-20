package com.example.plsgod.observer;

import com.example.plsgod.model.Book;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class AllBooksSubject implements Subject {

    private final List<Observer> observers = new ArrayList<>();
    private final List<Book> books = new ArrayList<>();

    @Override
    public void attach(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void detach(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        Book latestBook = books.get(books.size() - 1);
        for (Observer observer : observers) {
            observer.update(latestBook);
        }
    }

    public void add(Book book) {
        books.add(book);
        notifyObservers();
    }
}
