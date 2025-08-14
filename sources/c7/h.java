package c7;

import c7.a;

public class h extends a {

    /* renamed from: a  reason: collision with root package name */
    private String f17400a;

    public h(String str) {
        if (str == null) {
            this.f17400a = "";
        } else {
            this.f17400a = str.trim();
        }
    }

    public String a() {
        return b(this.f17400a);
    }

    public a.C0250a c() {
        return a.C0250a.TEXT;
    }

    /* renamed from: d */
    public String getMessage() {
        return this.f17400a;
    }
}
