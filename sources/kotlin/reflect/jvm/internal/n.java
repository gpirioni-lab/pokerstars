package kotlin.reflect.jvm.internal;

import java.util.Comparator;
import kotlin.jvm.functions.Function2;

class n implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    private final Function2 f43224a;

    public n(Function2 function2) {
        this.f43224a = function2;
    }

    public int compare(Object obj, Object obj2) {
        return o.x(this.f43224a, obj, obj2);
    }
}
