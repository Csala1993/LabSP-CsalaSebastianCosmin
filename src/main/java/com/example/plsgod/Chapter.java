package com.example.plsgod;

import java.util.ArrayList;
import java.util.List;
class Chapter {
    private String name;
    private List<SubChapter> subChapters = new ArrayList<>();

    public Chapter(String name) {
        this.name = name;
    }

    public SubChapter createSubChapter(String name) {
        SubChapter subChapter = new SubChapter(name);
        subChapters.add(subChapter);
        return subChapter;
    }

    public void print() {
        System.out.println("Chapter: " + name);
        for (SubChapter s : subChapters) {
            s.print();
        }
    }
}