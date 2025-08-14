package kotlin.jvm.internal;

import kotlin.reflect.c;
import kotlin.reflect.o;

public abstract class f0 extends h0 implements o {
    public f0() {
    }

    /* access modifiers changed from: protected */
    public c computeReflected() {
        return n0.k(this);
    }

    public Object invoke(Object obj, Object obj2) {
        return get(obj, obj2);
    }

    public f0(Class cls, String str, String str2, int i10) {
        super(f.NO_RECEIVER, cls, str, str2, i10);
    }

    public o.a d() {
        return ((o) getReflected()).d();
    }
}
