package kotlin.jvm.internal;

import kotlin.reflect.d;
import kotlin.reflect.f;

public class p extends o {
    public p(int i10, f fVar, String str, String str2) {
        super(i10, f.NO_RECEIVER, ((h) fVar).j(), str, str2, (fVar instanceof d) ^ true ? 1 : 0);
    }

    public p(int i10, Class cls, String str, String str2, int i11) {
        super(i10, f.NO_RECEIVER, cls, str, str2, i11);
    }

    public p(int i10, Object obj, Class cls, String str, String str2, int i11) {
        super(i10, obj, cls, str, str2, i11);
    }
}
