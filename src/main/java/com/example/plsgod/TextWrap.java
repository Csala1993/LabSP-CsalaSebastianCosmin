package com.example.plsgod;

import java.util.ArrayList;
import java.util.List;

final class TextWrap {
    private TextWrap() {}

    static List<String> wrapWords(String text, int lineWidth) {
        List<String> lines = new ArrayList<>();
        if (text == null || text.isEmpty()) { lines.add(""); return lines; }
        String[] words = text.trim().split("\\s+");
        StringBuilder line = new StringBuilder();
        for (String w : words) {
            if (line.length() == 0) line.append(w);
            else if (line.length() + 1 + w.length() <= lineWidth) line.append(' ').append(w);
            else { lines.add(line.toString()); line.setLength(0); line.append(w); }
        }
        if (line.length() > 0) lines.add(line.toString());
        return lines;
    }

    static String padLeft(String s, int width) {
        if (s.length() >= width) return s;
        return " ".repeat(width - s.length()) + s;
    }
    static String padRight(String s, int width) {
        if (s.length() >= width) return s;
        return s + " ".repeat(width - s.length());
    }
    static String padBoth(String s, int width) {
        if (s.length() >= width) return s;
        int total = width - s.length();
        int left = total / 2, right = total - left;
        return " ".repeat(left) + s + " ".repeat(right);
    }
}
