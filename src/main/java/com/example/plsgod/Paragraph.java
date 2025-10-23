package com.example.plsgod;

public class Paragraph {
    private final String text;
    private AlignStrategy strategy;

    public Paragraph(String text) { this.text = text == null ? "" : text; }

    public void setAlignStrategy(AlignStrategy strategy) { this.strategy = strategy; }

    public String getText() { return text; }

    public void render(Context ctx) {
        AlignStrategy s = (strategy != null) ? strategy : new AlignLeft();
        s.render(this, ctx);
    }
}
