package org.joda.time;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import oo.f;

public final class b extends f {
    private static final long serialVersionUID = -5171125899451703815L;

    public static final class a extends ro.a {
        private static final long serialVersionUID = -6983323811635733510L;

        /* renamed from: a  reason: collision with root package name */
        private b f45243a;

        /* renamed from: b  reason: collision with root package name */
        private c f45244b;

        a(b bVar, c cVar) {
            this.f45243a = bVar;
            this.f45244b = cVar;
        }

        private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
            this.f45243a = (b) objectInputStream.readObject();
            this.f45244b = ((d) objectInputStream.readObject()).F(this.f45243a.getChronology());
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.writeObject(this.f45243a);
            objectOutputStream.writeObject(this.f45244b.s());
        }

        /* access modifiers changed from: protected */
        public a d() {
            return this.f45243a.getChronology();
        }

        public c e() {
            return this.f45244b;
        }

        /* access modifiers changed from: protected */
        public long i() {
            return this.f45243a.getMillis();
        }
    }

    public b() {
    }

    public a A() {
        return new a(this, getChronology().f());
    }

    public b B(int i10) {
        if (i10 == 0) {
            return this;
        }
        return F(getChronology().i().p(getMillis(), i10));
    }

    public b C(int i10) {
        if (i10 == 0) {
            return this;
        }
        return F(getChronology().i().a(getMillis(), i10));
    }

    public m D() {
        return new m(getMillis(), getChronology());
    }

    public b E() {
        return F(c().a(getMillis(), false));
    }

    public b F(long j10) {
        return j10 == getMillis() ? this : new b(j10, getChronology());
    }

    public b G() {
        return D().l(c());
    }

    public a H() {
        return new a(this, getChronology().N());
    }

    public b e() {
        return this;
    }

    public b p(f fVar) {
        f i10 = e.i(fVar);
        if (c() == i10) {
            return this;
        }
        return super.p(i10);
    }

    public b(long j10) {
        super(j10);
    }

    public b(long j10, f fVar) {
        super(j10, fVar);
    }

    public b(long j10, a aVar) {
        super(j10, aVar);
    }

    public b(Object obj) {
        super(obj, (a) null);
    }

    public b(int i10, int i11, int i12, int i13, int i14, int i15, int i16, a aVar) {
        super(i10, i11, i12, i13, i14, i15, i16, aVar);
    }
}
