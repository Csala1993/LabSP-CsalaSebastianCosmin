package com.example.plsgod;

public class Context {
    private final int lineWidth;

    public Context(int lineWidth) {
        if (lineWidth <= 0) throw new IllegalArgumentException("lineWidth must be > 0");
        this.lineWidth = lineWidth;
    }
    public int getLineWidth() { return lineWidth; }
}
