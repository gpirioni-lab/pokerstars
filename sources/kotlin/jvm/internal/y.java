package kotlin.jvm.internal;

import kotlin.reflect.d;
import kotlin.reflect.f;

public class y extends x {
    public y(f fVar, String str, String str2) {
        super(f.NO_RECEIVER, ((h) fVar).j(), str, str2, (fVar instanceof d) ^ true ? 1 : 0);
    }

    public Object get(Object obj) {
        return d().call(obj);
    }

    public y(Class cls, String str, String str2, int i10) {
        super(f.NO_RECEIVER, cls, str, str2, i10);
    }
}
