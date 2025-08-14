package kotlin.jvm.internal;

import kotlin.reflect.c;
import kotlin.reflect.j;
import kotlin.reflect.n;

public abstract class x extends z implements j {
    public x() {
    }

    /* access modifiers changed from: protected */
    public c computeReflected() {
        return n0.f(this);
    }

    public Object invoke(Object obj) {
        return get(obj);
    }

    public x(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }

    public n.a d() {
        return ((j) getReflected()).d();
    }

    public j.a g() {
        return ((j) getReflected()).g();
    }
}
