package com.example.plsgod;

import java.util.List;

public class AlignCenter implements AlignStrategy {
    @Override
    public void render(Paragraph paragraph, Context context) {
        int w = context.getLineWidth();
        List<String> lines = TextWrap.wrapWords(paragraph.getText(), w);
        for (String ln : lines) System.out.println(TextWrap.padBoth(ln, w));
    }
}
