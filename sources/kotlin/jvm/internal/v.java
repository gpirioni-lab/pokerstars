package kotlin.jvm.internal;

import kotlin.reflect.c;
import kotlin.reflect.i;
import kotlin.reflect.m;

public abstract class v extends z implements i {
    public v() {
    }

    /* access modifiers changed from: protected */
    public c computeReflected() {
        return n0.e(this);
    }

    public Object invoke() {
        return get();
    }

    public v(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }

    public m.a d() {
        return ((i) getReflected()).d();
    }

    public i.a g() {
        return ((i) getReflected()).g();
    }
}
