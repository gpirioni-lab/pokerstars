package com.fasterxml.jackson.core.util;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.util.DefaultPrettyPrinter;
import java.io.IOException;

public class c extends DefaultPrettyPrinter.c {

    /* renamed from: e  reason: collision with root package name */
    public static final String f9352e;

    /* renamed from: f  reason: collision with root package name */
    public static final c f9353f;
    private static final long serialVersionUID = 1;

    /* renamed from: b  reason: collision with root package name */
    private final char[] f9354b;

    /* renamed from: c  reason: collision with root package name */
    private final int f9355c;

    /* renamed from: d  reason: collision with root package name */
    private final String f9356d;

    static {
        String str;
        try {
            str = System.getProperty("line.separator");
        } catch (Throwable unused) {
            str = "\n";
        }
        f9352e = str;
        f9353f = new c("  ", str);
    }

    public c(String str, String str2) {
        this.f9355c = str.length();
        this.f9354b = new char[(str.length() * 16)];
        int i10 = 0;
        for (int i11 = 0; i11 < 16; i11++) {
            str.getChars(0, str.length(), this.f9354b, i10);
            i10 += str.length();
        }
        this.f9356d = str2;
    }

    public void a(JsonGenerator jsonGenerator, int i10) throws IOException {
        jsonGenerator.s1(this.f9356d);
        if (i10 > 0) {
            int i11 = i10 * this.f9355c;
            while (true) {
                char[] cArr = this.f9354b;
                if (i11 > cArr.length) {
                    jsonGenerator.t1(cArr, 0, cArr.length);
                    i11 -= this.f9354b.length;
                } else {
                    jsonGenerator.t1(cArr, 0, i11);
                    return;
                }
            }
        }
    }

    public boolean isInline() {
        return false;
    }
}
