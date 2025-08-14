package kotlin.jvm.internal;

import kotlin.reflect.c;
import kotlin.reflect.m;

public abstract class b0 extends h0 implements m {
    public b0() {
    }

    /* access modifiers changed from: protected */
    public c computeReflected() {
        return n0.i(this);
    }

    public Object invoke() {
        return get();
    }

    public b0(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }

    public m.a d() {
        return ((m) getReflected()).d();
    }
}
