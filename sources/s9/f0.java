package s9;

import u7.c;

public class f0 {

    /* renamed from: a  reason: collision with root package name */
    private String f27875a;

    /* renamed from: b  reason: collision with root package name */
    private String f27876b;

    /* renamed from: c  reason: collision with root package name */
    private String f27877c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f27878d;

    public f0(String str, String str2, boolean z10, String str3) {
        this.f27875a = str;
        this.f27876b = str2;
        this.f27878d = z10;
        this.f27877c = str3;
        c cVar = c.f17176a;
        cVar.a("MaskedMessage", "dbMessage: " + cVar.m(str) + ", serverMessage: " + cVar.m(str2) + ", isMasked: " + this.f27878d);
    }

    public String a() {
        return this.f27875a;
    }

    public String b() {
        return this.f27877c;
    }

    public String c() {
        return this.f27876b;
    }

    public boolean d() {
        return this.f27878d;
    }

    public void e(String str) {
        this.f27875a = str;
    }

    public void f(String str) {
        this.f27876b = str;
        c cVar = c.f17176a;
        cVar.p("MaskedMessage", "dbMessage------> " + cVar.m(this.f27875a));
    }
}
