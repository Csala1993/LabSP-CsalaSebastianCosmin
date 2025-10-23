package com.example.plsgod;

public class Main {
    public static void main(String[] args) {
        Context ctx = new Context(50);

        Paragraph p1 = new Paragraph("First paragraph aligned to CENTER using Strategy.");
        Paragraph p2 = new Paragraph("Second paragraph aligned to RIGHT using Strategy.");
        Paragraph p3 = new Paragraph("Third paragraph aligned to LEFT using Strategy.");

        p1.setAlignStrategy(new AlignCenter());
        p2.setAlignStrategy(new AlignRight());
        p3.setAlignStrategy(new AlignLeft());

        System.out.println("== P1 (CENTER) ==");
        p1.render(ctx);

        System.out.println("\n== P2 (RIGHT) ==");git
        p2.render(ctx);

        System.out.println("\n== P3 (LEFT) ==");
        p3.render(ctx);
    }
}
