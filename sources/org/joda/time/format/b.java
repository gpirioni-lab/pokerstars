package org.joda.time.format;

import java.io.IOException;
import java.util.Locale;
import org.joda.time.a;
import org.joda.time.e;
import org.joda.time.f;
import org.joda.time.s;
import org.joda.time.u;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private final n f45290a;

    /* renamed from: b  reason: collision with root package name */
    private final l f45291b;

    /* renamed from: c  reason: collision with root package name */
    private final Locale f45292c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f45293d;

    /* renamed from: e  reason: collision with root package name */
    private final a f45294e;

    /* renamed from: f  reason: collision with root package name */
    private final f f45295f;

    /* renamed from: g  reason: collision with root package name */
    private final Integer f45296g;

    /* renamed from: h  reason: collision with root package name */
    private final int f45297h;

    b(n nVar, l lVar) {
        this.f45290a = nVar;
        this.f45291b = lVar;
        this.f45292c = null;
        this.f45293d = false;
        this.f45294e = null;
        this.f45295f = null;
        this.f45296g = null;
        this.f45297h = 2000;
    }

    private void i(Appendable appendable, long j10, a aVar) throws IOException {
        long j11 = j10;
        n n10 = n();
        a o10 = o(aVar);
        f o11 = o10.o();
        int s10 = o11.s(j11);
        long j12 = (long) s10;
        long j13 = j11 + j12;
        if ((j11 ^ j13) < 0 && (j12 ^ j11) >= 0) {
            o11 = f.f45274b;
            s10 = 0;
            j13 = j11;
        }
        n nVar = n10;
        Appendable appendable2 = appendable;
        long j14 = j13;
        nVar.printTo(appendable2, j14, o10.L(), s10, o11, this.f45292c);
    }

    private l m() {
        l lVar = this.f45291b;
        if (lVar != null) {
            return lVar;
        }
        throw new UnsupportedOperationException("Parsing not supported");
    }

    private n n() {
        n nVar = this.f45290a;
        if (nVar != null) {
            return nVar;
        }
        throw new UnsupportedOperationException("Printing not supported");
    }

    private a o(a aVar) {
        a c10 = e.c(aVar);
        a aVar2 = this.f45294e;
        if (aVar2 != null) {
            c10 = aVar2;
        }
        f fVar = this.f45295f;
        if (fVar != null) {
            return c10.M(fVar);
        }
        return c10;
    }

    public Locale a() {
        return this.f45292c;
    }

    public d b() {
        return m.b(this.f45291b);
    }

    /* access modifiers changed from: package-private */
    public l c() {
        return this.f45291b;
    }

    /* access modifiers changed from: package-private */
    public n d() {
        return this.f45290a;
    }

    public long e(String str) {
        return new e(0, o(this.f45294e), this.f45292c, this.f45296g, this.f45297h).l(m(), str);
    }

    public String f(s sVar) {
        StringBuilder sb2 = new StringBuilder(n().estimatePrintedLength());
        try {
            j(sb2, sVar);
        } catch (IOException unused) {
        }
        return sb2.toString();
    }

    public String g(u uVar) {
        StringBuilder sb2 = new StringBuilder(n().estimatePrintedLength());
        try {
            k(sb2, uVar);
        } catch (IOException unused) {
        }
        return sb2.toString();
    }

    public void h(Appendable appendable, long j10) throws IOException {
        i(appendable, j10, (a) null);
    }

    public void j(Appendable appendable, s sVar) throws IOException {
        i(appendable, e.g(sVar), e.f(sVar));
    }

    public void k(Appendable appendable, u uVar) throws IOException {
        n n10 = n();
        if (uVar != null) {
            n10.printTo(appendable, uVar, this.f45292c);
            return;
        }
        throw new IllegalArgumentException("The partial must not be null");
    }

    public void l(StringBuffer stringBuffer, long j10) {
        try {
            h(stringBuffer, j10);
        } catch (IOException unused) {
        }
    }

    public b p(a aVar) {
        if (this.f45294e == aVar) {
            return this;
        }
        return new b(this.f45290a, this.f45291b, this.f45292c, this.f45293d, aVar, this.f45295f, this.f45296g, this.f45297h);
    }

    public b q(Locale locale) {
        if (locale == a() || (locale != null && locale.equals(a()))) {
            return this;
        }
        return new b(this.f45290a, this.f45291b, locale, this.f45293d, this.f45294e, this.f45295f, this.f45296g, this.f45297h);
    }

    public b r(f fVar) {
        if (this.f45295f == fVar) {
            return this;
        }
        return new b(this.f45290a, this.f45291b, this.f45292c, false, this.f45294e, fVar, this.f45296g, this.f45297h);
    }

    public b s() {
        return r(f.f45274b);
    }

    private b(n nVar, l lVar, Locale locale, boolean z10, a aVar, f fVar, Integer num, int i10) {
        this.f45290a = nVar;
        this.f45291b = lVar;
        this.f45292c = locale;
        this.f45293d = z10;
        this.f45294e = aVar;
        this.f45295f = fVar;
        this.f45296g = num;
        this.f45297h = i10;
    }
}
