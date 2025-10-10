package com.example.plsgod;
import java.util.ArrayList;
import java.util.List;

class Book {
    private String title;
    private List<Author> authors = new ArrayList<>();
    private List<Chapter> chapters = new ArrayList<>();
    private TableOfContents toc;

    public Book(String title) {
        this.title = title;
    }

    public void addAuthor(Author author) {
        authors.add(author);
    }

    public int createChapter(String name) {
        Chapter chapter = new Chapter(name);
        chapters.add(chapter);
        return chapters.indexOf(chapter);
    }

    public Chapter getChapter(int index) {
        return chapters.get(index);
    }

    public void setTableOfContents(TableOfContents toc) {
        this.toc = toc;
    }

    public void print() {
        System.out.println("Book: " + title);
        System.out.println("Authors:");
        for (Author a : authors) {
            a.print();
        }
        if (toc != null) {
            toc.print();
        }
        System.out.println("Chapters:");
        for (Chapter c : chapters) {
            c.print();
        }
    }
}