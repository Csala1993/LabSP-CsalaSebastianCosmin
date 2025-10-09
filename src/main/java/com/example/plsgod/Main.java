package com.example.plsgod;

public class Main {
    public static void main(String[] args) {
        Book book = new Book("Book 1");

        Author a1 = new Author("Adi", "Radu");
        Author a2 = new Author("Mihail", "Ionel");
        book.addAuthor(a1);
        book.addAuthor(a2);

        Section intro = new Section("Introducere");
        intro.add(new Paragraph("Paragraph 1"));
        intro.add(new Image("intro.png"));
        intro.add(new Table("Table 1"));

        Section chapter1 = new Section("Chapter 1");
        chapter1.add(new Paragraph("Chapter content 1."));

        book.addContent(new TableOfContents("Table of contents"));
        book.addContent(new TableOfContents("Table of contents 2"));
        book.addContent(intro);
        book.addContent(chapter1);

        book.print();
    }
}