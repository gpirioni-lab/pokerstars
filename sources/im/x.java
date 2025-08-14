package im;

import kotlin.reflect.jvm.internal.impl.protobuf.j;

public enum x implements j.a {
    INTERNAL(0, 0),
    PRIVATE(1, 1),
    PROTECTED(2, 2),
    PUBLIC(3, 3),
    PRIVATE_TO_THIS(4, 4),
    LOCAL(5, 5);
    
    private static j.b<x> internalValueMap;
    private final int value;

    static class a implements j.b<x> {
        a() {
        }

        /* renamed from: a */
        public x findValueByNumber(int i10) {
            return x.valueOf(i10);
        }
    }

    static {
        internalValueMap = new a();
    }

    private x(int i10, int i11) {
        this.value = i11;
    }

    public final int getNumber() {
        return this.value;
    }

    public static x valueOf(int i10) {
        if (i10 == 0) {
            return INTERNAL;
        }
        if (i10 == 1) {
            return PRIVATE;
        }
        if (i10 == 2) {
            return PROTECTED;
        }
        if (i10 == 3) {
            return PUBLIC;
        }
        if (i10 == 4) {
            return PRIVATE_TO_THIS;
        }
        if (i10 != 5) {
            return null;
        }
        return LOCAL;
    }
}
