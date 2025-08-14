package com.pokerstars.mppoker.impl;

public class ChatTextLine {
    public int color;
    public boolean hidden;
    public CharSequence text;

    public ChatTextLine(int i10, int i11, int i12, String str, boolean z10) {
        this.color = ((i10 << 16) & 16711680) | -16777216 | ((i11 << 8) & 65280) | (i12 & 255);
        this.text = str;
        this.hidden = z10;
    }
}
