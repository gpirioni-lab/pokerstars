package oo;

import java.io.Serializable;
import org.joda.time.a;
import org.joda.time.e;
import po.u;
import qo.d;
import qo.g;

public abstract class f extends a implements Serializable {
    private static final long serialVersionUID = -6728882245981L;

    /* renamed from: a  reason: collision with root package name */
    private volatile long f44649a;

    /* renamed from: b  reason: collision with root package name */
    private volatile a f44650b;

    public f() {
        this(e.b(), (a) u.V());
    }

    private void v() {
        if (this.f44649a == Long.MIN_VALUE || this.f44649a == Long.MAX_VALUE) {
            this.f44650b = this.f44650b.L();
        }
    }

    public a getChronology() {
        return this.f44650b;
    }

    public long getMillis() {
        return this.f44649a;
    }

    /* access modifiers changed from: protected */
    public a w(a aVar) {
        return e.c(aVar);
    }

    /* access modifiers changed from: protected */
    public long x(long j10, a aVar) {
        return j10;
    }

    /* access modifiers changed from: protected */
    public void y(a aVar) {
        this.f44650b = w(aVar);
    }

    /* access modifiers changed from: protected */
    public void z(long j10) {
        this.f44649a = x(j10, this.f44650b);
    }

    public f(long j10) {
        this(j10, (a) u.V());
    }

    public f(long j10, org.joda.time.f fVar) {
        this(j10, (a) u.W(fVar));
    }

    public f(long j10, a aVar) {
        this.f44650b = w(aVar);
        this.f44649a = x(j10, this.f44650b);
        v();
    }

    public f(Object obj, a aVar) {
        g b10 = d.a().b(obj);
        this.f44650b = w(b10.a(obj, aVar));
        this.f44649a = x(b10.b(obj, aVar), this.f44650b);
        v();
    }

    public f(int i10, int i11, int i12, int i13, int i14, int i15, int i16, a aVar) {
        this.f44650b = w(aVar);
        this.f44649a = x(this.f44650b.n(i10, i11, i12, i13, i14, i15, i16), this.f44650b);
        v();
    }
}
