package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.d0;
import androidx.datastore.preferences.protobuf.t1;
import androidx.datastore.preferences.protobuf.u;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

final class v0<T> implements g1<T> {

    /* renamed from: a  reason: collision with root package name */
    private final r0 f5224a;

    /* renamed from: b  reason: collision with root package name */
    private final n1<?, ?> f5225b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f5226c;

    /* renamed from: d  reason: collision with root package name */
    private final q<?> f5227d;

    private v0(n1<?, ?> n1Var, q<?> qVar, r0 r0Var) {
        this.f5225b = n1Var;
        this.f5226c = qVar.e(r0Var);
        this.f5227d = qVar;
        this.f5224a = r0Var;
    }

    private <UT, UB> int c(n1<UT, UB> n1Var, T t10) {
        return n1Var.i(n1Var.g(t10));
    }

    private <UT, UB, ET extends u.b<ET>> void d(n1<UT, UB> n1Var, q<ET> qVar, T t10, f1 f1Var, p pVar) throws IOException {
        UB f10 = n1Var.f(t10);
        u<ET> d10 = qVar.d(t10);
        do {
            try {
                if (f1Var.getFieldNumber() == Integer.MAX_VALUE) {
                    n1Var.o(t10, f10);
                    return;
                }
            } finally {
                n1Var.o(t10, f10);
            }
        } while (f(f1Var, pVar, qVar, d10, n1Var, f10));
    }

    static <T> v0<T> e(n1<?, ?> n1Var, q<?> qVar, r0 r0Var) {
        return new v0<>(n1Var, qVar, r0Var);
    }

    private <UT, UB, ET extends u.b<ET>> boolean f(f1 f1Var, p pVar, q<ET> qVar, u<ET> uVar, n1<UT, UB> n1Var, UB ub2) throws IOException {
        int tag = f1Var.getTag();
        if (tag == t1.f5192a) {
            int i10 = 0;
            Object obj = null;
            h hVar = null;
            while (f1Var.getFieldNumber() != Integer.MAX_VALUE) {
                int tag2 = f1Var.getTag();
                if (tag2 == t1.f5194c) {
                    i10 = f1Var.readUInt32();
                    obj = qVar.b(pVar, this.f5224a, i10);
                } else if (tag2 == t1.f5195d) {
                    if (obj != null) {
                        qVar.h(f1Var, obj, pVar, uVar);
                    } else {
                        hVar = f1Var.readBytes();
                    }
                } else if (!f1Var.skipField()) {
                    break;
                }
            }
            if (f1Var.getTag() == t1.f5193b) {
                if (hVar != null) {
                    if (obj != null) {
                        qVar.i(hVar, obj, pVar, uVar);
                    } else {
                        n1Var.d(ub2, i10, hVar);
                    }
                }
                return true;
            }
            throw b0.a();
        } else if (t1.b(tag) != 2) {
            return f1Var.skipField();
        } else {
            Object b10 = qVar.b(pVar, this.f5224a, t1.a(tag));
            if (b10 == null) {
                return n1Var.m(ub2, f1Var);
            }
            qVar.h(f1Var, b10, pVar, uVar);
            return true;
        }
    }

    private <UT, UB> void g(n1<UT, UB> n1Var, T t10, u1 u1Var) throws IOException {
        n1Var.s(n1Var.g(t10), u1Var);
    }

    public void a(T t10, f1 f1Var, p pVar) throws IOException {
        d(this.f5225b, this.f5227d, t10, f1Var, pVar);
    }

    public void b(T t10, u1 u1Var) throws IOException {
        Iterator<Map.Entry<?, Object>> s10 = this.f5227d.c(t10).s();
        while (s10.hasNext()) {
            Map.Entry next = s10.next();
            u.b bVar = (u.b) next.getKey();
            if (bVar.getLiteJavaType() != t1.c.MESSAGE || bVar.isRepeated() || bVar.isPacked()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            } else if (next instanceof d0.b) {
                u1Var.writeMessageSetItem(bVar.getNumber(), ((d0.b) next).a().e());
            } else {
                u1Var.writeMessageSetItem(bVar.getNumber(), next.getValue());
            }
        }
        g(this.f5225b, t10, u1Var);
    }

    public boolean equals(T t10, T t11) {
        if (!this.f5225b.g(t10).equals(this.f5225b.g(t11))) {
            return false;
        }
        if (this.f5226c) {
            return this.f5227d.c(t10).equals(this.f5227d.c(t11));
        }
        return true;
    }

    public int getSerializedSize(T t10) {
        int c10 = c(this.f5225b, t10) + 0;
        if (this.f5226c) {
            return c10 + this.f5227d.c(t10).j();
        }
        return c10;
    }

    public int hashCode(T t10) {
        int hashCode = this.f5225b.g(t10).hashCode();
        if (this.f5226c) {
            return (hashCode * 53) + this.f5227d.c(t10).hashCode();
        }
        return hashCode;
    }

    public final boolean isInitialized(T t10) {
        return this.f5227d.c(t10).p();
    }

    public void makeImmutable(T t10) {
        this.f5225b.j(t10);
        this.f5227d.f(t10);
    }

    public void mergeFrom(T t10, T t11) {
        i1.G(this.f5225b, t10, t11);
        if (this.f5226c) {
            i1.E(this.f5227d, t10, t11);
        }
    }

    public T newInstance() {
        return this.f5224a.newBuilderForType().buildPartial();
    }
}
