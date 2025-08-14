package io.noties.markwon.html.jsoup.parser;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private int f38880a;

    /* renamed from: b  reason: collision with root package name */
    private String f38881b;

    b(int i10, String str) {
        this.f38880a = i10;
        this.f38881b = str;
    }

    public String toString() {
        return this.f38880a + ": " + this.f38881b;
    }

    b(int i10, String str, Object... objArr) {
        this.f38881b = String.format(str, objArr);
        this.f38880a = i10;
    }
}
