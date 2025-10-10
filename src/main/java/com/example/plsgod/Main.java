package com.example.plsgod;

public class Main {
    public static void main(String[] args) {
        Book book = new Book("Carte 1");
        Author author = new Author("Marian Ilie");
        book.addAuthor(author);

        int indexChapter1 = book.createChapter("Capitol 1");
        Chapter chapter1 = book.getChapter(indexChapter1);

        SubChapter sub1 = chapter1.createSubChapter("Introducere");
        sub1.addElement(new Paragraph("Paragraf intro."));
        sub1.addElement(new Image("image1.png"));
        sub1.addElement(new Table("Tabel1"));

        book.setTableOfContents(new TableOfContents());

        book.print();
    }
}