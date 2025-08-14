package org.joda.time.format;

import java.util.Locale;
import org.joda.time.p;
import org.joda.time.v;

public class o {

    /* renamed from: a  reason: collision with root package name */
    private final r f45388a;

    /* renamed from: b  reason: collision with root package name */
    private final q f45389b;

    /* renamed from: c  reason: collision with root package name */
    private final Locale f45390c;

    /* renamed from: d  reason: collision with root package name */
    private final p f45391d;

    public o(r rVar, q qVar) {
        this.f45388a = rVar;
        this.f45389b = qVar;
        this.f45390c = null;
        this.f45391d = null;
    }

    private void a(v vVar) {
        if (vVar == null) {
            throw new IllegalArgumentException("Period must not be null");
        }
    }

    private void b() {
        if (this.f45388a == null) {
            throw new UnsupportedOperationException("Printing not supported");
        }
    }

    public q c() {
        return this.f45389b;
    }

    public r d() {
        return this.f45388a;
    }

    public String e(v vVar) {
        b();
        a(vVar);
        r d10 = d();
        StringBuffer stringBuffer = new StringBuffer(d10.c(vVar, this.f45390c));
        d10.b(stringBuffer, vVar, this.f45390c);
        return stringBuffer.toString();
    }

    public o f(p pVar) {
        if (pVar == this.f45391d) {
            return this;
        }
        return new o(this.f45388a, this.f45389b, this.f45390c, pVar);
    }

    o(r rVar, q qVar, Locale locale, p pVar) {
        this.f45388a = rVar;
        this.f45389b = qVar;
        this.f45390c = locale;
        this.f45391d = pVar;
    }
}
