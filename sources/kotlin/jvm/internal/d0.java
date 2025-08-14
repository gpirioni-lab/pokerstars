package kotlin.jvm.internal;

import kotlin.reflect.c;
import kotlin.reflect.n;

public abstract class d0 extends h0 implements n {
    public d0() {
    }

    /* access modifiers changed from: protected */
    public c computeReflected() {
        return n0.j(this);
    }

    public Object invoke(Object obj) {
        return get(obj);
    }

    public d0(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }

    public n.a d() {
        return ((n) getReflected()).d();
    }
}
