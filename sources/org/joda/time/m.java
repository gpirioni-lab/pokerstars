package org.joda.time;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;
import oo.h;
import org.joda.convert.ToString;
import org.joda.time.format.j;
import po.u;

public final class m extends h implements Serializable {

    /* renamed from: d  reason: collision with root package name */
    private static final Set<i> f45455d;
    private static final long serialVersionUID = -8775358157899L;

    /* renamed from: a  reason: collision with root package name */
    private final long f45456a;

    /* renamed from: b  reason: collision with root package name */
    private final a f45457b;

    /* renamed from: c  reason: collision with root package name */
    private transient int f45458c;

    static {
        HashSet hashSet = new HashSet();
        f45455d = hashSet;
        hashSet.add(i.b());
        hashSet.add(i.l());
        hashSet.add(i.j());
        hashSet.add(i.m());
        hashSet.add(i.n());
        hashSet.add(i.a());
        hashSet.add(i.c());
    }

    public m() {
        this(e.b(), u.V());
    }

    private Object readResolve() {
        a aVar = this.f45457b;
        if (aVar == null) {
            return new m(this.f45456a, u.X());
        }
        if (!f.f45274b.equals(aVar.o())) {
            return new m(this.f45456a, this.f45457b.L());
        }
        return this;
    }

    /* renamed from: a */
    public int compareTo(u uVar) {
        if (this == uVar) {
            return 0;
        }
        if (uVar instanceof m) {
            m mVar = (m) uVar;
            if (this.f45457b.equals(mVar.f45457b)) {
                long j10 = this.f45456a;
                long j11 = mVar.f45456a;
                if (j10 < j11) {
                    return -1;
                }
                if (j10 == j11) {
                    return 0;
                }
                return 1;
            }
        }
        return super.a(uVar);
    }

    /* access modifiers changed from: protected */
    public c c(int i10, a aVar) {
        if (i10 == 0) {
            return aVar.N();
        }
        if (i10 == 1) {
            return aVar.A();
        }
        if (i10 == 2) {
            return aVar.f();
        }
        throw new IndexOutOfBoundsException("Invalid index: " + i10);
    }

    /* access modifiers changed from: protected */
    public long d() {
        return this.f45456a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (this.f45457b.equals(mVar.f45457b)) {
                if (this.f45456a == mVar.f45456a) {
                    return true;
                }
                return false;
            }
        }
        return super.equals(obj);
    }

    public int g() {
        return getChronology().N().c(d());
    }

    public a getChronology() {
        return this.f45457b;
    }

    public int getValue(int i10) {
        if (i10 == 0) {
            return getChronology().N().c(d());
        }
        if (i10 == 1) {
            return getChronology().A().c(d());
        }
        if (i10 == 2) {
            return getChronology().f().c(d());
        }
        throw new IndexOutOfBoundsException("Invalid index: " + i10);
    }

    public int hashCode() {
        int i10 = this.f45458c;
        if (i10 != 0) {
            return i10;
        }
        int hashCode = super.hashCode();
        this.f45458c = hashCode;
        return hashCode;
    }

    public boolean j(d dVar) {
        if (dVar == null) {
            return false;
        }
        i E = dVar.E();
        if (f45455d.contains(E) || E.d(getChronology()).m() >= getChronology().i().m()) {
            return dVar.F(getChronology()).v();
        }
        return false;
    }

    public int k(d dVar) {
        if (dVar == null) {
            throw new IllegalArgumentException("The DateTimeFieldType must not be null");
        } else if (j(dVar)) {
            return dVar.F(getChronology()).c(d());
        } else {
            throw new IllegalArgumentException("Field '" + dVar + "' is not supported");
        }
    }

    public b l(f fVar) {
        f i10 = e.i(fVar);
        a M = getChronology().M(i10);
        return new b(M.f().y(i10.b(d() + 21600000, false)), M).E();
    }

    public int size() {
        return 3;
    }

    @ToString
    public String toString() {
        return j.a().g(this);
    }

    public m(long j10, a aVar) {
        a c10 = e.c(aVar);
        long o10 = c10.o().o(f.f45274b, j10);
        a L = c10.L();
        this.f45456a = L.f().y(o10);
        this.f45457b = L;
    }
}
