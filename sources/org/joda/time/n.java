package org.joda.time;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import oo.f;

public class n extends f implements Cloneable {
    private static final long serialVersionUID = 2852608688135209575L;

    /* renamed from: c  reason: collision with root package name */
    private c f45459c;

    /* renamed from: d  reason: collision with root package name */
    private int f45460d;

    public static final class a extends ro.a {
        private static final long serialVersionUID = -4481126543819298617L;

        /* renamed from: a  reason: collision with root package name */
        private n f45461a;

        /* renamed from: b  reason: collision with root package name */
        private c f45462b;

        a(n nVar, c cVar) {
            this.f45461a = nVar;
            this.f45462b = cVar;
        }

        private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
            this.f45461a = (n) objectInputStream.readObject();
            this.f45462b = ((d) objectInputStream.readObject()).F(this.f45461a.getChronology());
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.writeObject(this.f45461a);
            objectOutputStream.writeObject(this.f45462b.s());
        }

        /* access modifiers changed from: protected */
        public a d() {
            return this.f45461a.getChronology();
        }

        public c e() {
            return this.f45462b;
        }

        /* access modifiers changed from: protected */
        public long i() {
            return this.f45461a.getMillis();
        }

        public n l(int i10) {
            this.f45461a.z(e().C(this.f45461a.getMillis(), i10));
            return this.f45461a;
        }
    }

    public n() {
    }

    public a A(d dVar) {
        if (dVar != null) {
            c F = dVar.F(getChronology());
            if (F.v()) {
                return new a(this, F);
            }
            throw new IllegalArgumentException("Field '" + dVar + "' is not supported");
        }
        throw new IllegalArgumentException("The DateTimeFieldType must not be null");
    }

    public void B(f fVar) {
        f i10 = e.i(fVar);
        f i11 = e.i(c());
        if (i10 != i11) {
            long o10 = i11.o(i10, getMillis());
            y(getChronology().M(i10));
            z(o10);
        }
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError("Clone error");
        }
    }

    public void y(a aVar) {
        super.y(aVar);
    }

    public void z(long j10) {
        int i10 = this.f45460d;
        if (i10 == 1) {
            j10 = this.f45459c.y(j10);
        } else if (i10 == 2) {
            j10 = this.f45459c.x(j10);
        } else if (i10 == 3) {
            j10 = this.f45459c.B(j10);
        } else if (i10 == 4) {
            j10 = this.f45459c.z(j10);
        } else if (i10 == 5) {
            j10 = this.f45459c.A(j10);
        }
        super.z(j10);
    }

    public n(long j10, f fVar) {
        super(j10, fVar);
    }
}
