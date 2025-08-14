package oj;

import androidx.annotation.NonNull;
import bj.s;
import ko.x;
import no.a;

class b implements a {

    /* renamed from: a  reason: collision with root package name */
    private final char f39411a;

    /* renamed from: b  reason: collision with root package name */
    private final char f39412b;

    /* renamed from: c  reason: collision with root package name */
    private final int f39413c;

    /* renamed from: d  reason: collision with root package name */
    private final s f39414d;

    b(char c10, char c11, int i10, @NonNull s sVar) {
        this.f39411a = c10;
        this.f39412b = c11;
        this.f39413c = i10;
        this.f39414d = sVar;
    }

    public int a(no.b bVar, no.b bVar2) {
        int i10;
        if (bVar.length() < this.f39413c || bVar2.length() < (i10 = this.f39413c)) {
            return 0;
        }
        return i10;
    }

    public char b() {
        return this.f39412b;
    }

    public int c() {
        return this.f39413c;
    }

    public char d() {
        return this.f39411a;
    }

    public void e(x xVar, x xVar2, int i10) {
        c cVar = new c(this.f39414d);
        ko.s e10 = xVar.e();
        while (e10 != null && e10 != xVar2) {
            ko.s e11 = e10.e();
            cVar.b(e10);
            e10 = e11;
        }
        xVar.h(cVar);
    }
}
