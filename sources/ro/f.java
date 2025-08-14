package ro;

import java.io.Serializable;
import java.util.Locale;
import org.joda.time.c;
import org.joda.time.d;
import org.joda.time.h;
import org.joda.time.u;

public class f extends c implements Serializable {
    private static final long serialVersionUID = -4730164440214502503L;

    /* renamed from: a  reason: collision with root package name */
    private final c f46384a;

    /* renamed from: b  reason: collision with root package name */
    private final h f46385b;

    /* renamed from: c  reason: collision with root package name */
    private final d f46386c;

    public f(c cVar) {
        this(cVar, (d) null);
    }

    public long A(long j10) {
        return this.f46384a.A(j10);
    }

    public long B(long j10) {
        return this.f46384a.B(j10);
    }

    public long C(long j10, int i10) {
        return this.f46384a.C(j10, i10);
    }

    public long D(long j10, String str, Locale locale) {
        return this.f46384a.D(j10, str, locale);
    }

    public long a(long j10, int i10) {
        return this.f46384a.a(j10, i10);
    }

    public long b(long j10, long j11) {
        return this.f46384a.b(j10, j11);
    }

    public int c(long j10) {
        return this.f46384a.c(j10);
    }

    public String d(int i10, Locale locale) {
        return this.f46384a.d(i10, locale);
    }

    public String e(long j10, Locale locale) {
        return this.f46384a.e(j10, locale);
    }

    public String f(u uVar, Locale locale) {
        return this.f46384a.f(uVar, locale);
    }

    public String g(int i10, Locale locale) {
        return this.f46384a.g(i10, locale);
    }

    public String h(long j10, Locale locale) {
        return this.f46384a.h(j10, locale);
    }

    public String i(u uVar, Locale locale) {
        return this.f46384a.i(uVar, locale);
    }

    public int j(long j10, long j11) {
        return this.f46384a.j(j10, j11);
    }

    public long k(long j10, long j11) {
        return this.f46384a.k(j10, j11);
    }

    public h l() {
        return this.f46384a.l();
    }

    public h m() {
        return this.f46384a.m();
    }

    public int n(Locale locale) {
        return this.f46384a.n(locale);
    }

    public int o() {
        return this.f46384a.o();
    }

    public int p() {
        return this.f46384a.p();
    }

    public String q() {
        return this.f46386c.G();
    }

    public h r() {
        h hVar = this.f46385b;
        if (hVar != null) {
            return hVar;
        }
        return this.f46384a.r();
    }

    public d s() {
        return this.f46386c;
    }

    public boolean t(long j10) {
        return this.f46384a.t(j10);
    }

    public String toString() {
        return "DateTimeField[" + q() + ']';
    }

    public boolean u() {
        return this.f46384a.u();
    }

    public boolean v() {
        return this.f46384a.v();
    }

    public long w(long j10) {
        return this.f46384a.w(j10);
    }

    public long x(long j10) {
        return this.f46384a.x(j10);
    }

    public long y(long j10) {
        return this.f46384a.y(j10);
    }

    public long z(long j10) {
        return this.f46384a.z(j10);
    }

    public f(c cVar, d dVar) {
        this(cVar, (h) null, dVar);
    }

    public f(c cVar, h hVar, d dVar) {
        if (cVar != null) {
            this.f46384a = cVar;
            this.f46385b = hVar;
            this.f46386c = dVar == null ? cVar.s() : dVar;
            return;
        }
        throw new IllegalArgumentException("The field must not be null");
    }
}
