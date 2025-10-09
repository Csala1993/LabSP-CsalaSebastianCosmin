package com.example.plsgod;

import java.util.ArrayList;
import java.util.List;


abstract class Element {
    public abstract void print();

    public void add(Element element) {
        throw new UnsupportedOperationException("Not supported.");
    }

    public void remove(Element element) {
        throw new UnsupportedOperationException("Not supported.");
    }

    public Element get(int index) {
        throw new UnsupportedOperationException("Not supported.");
    }
}