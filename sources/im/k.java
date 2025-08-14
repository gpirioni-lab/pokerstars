package im;

import kotlin.reflect.jvm.internal.impl.protobuf.j;

public enum k implements j.a {
    FINAL(0, 0),
    OPEN(1, 1),
    ABSTRACT(2, 2),
    SEALED(3, 3);
    
    private static j.b<k> internalValueMap;
    private final int value;

    static class a implements j.b<k> {
        a() {
        }

        /* renamed from: a */
        public k findValueByNumber(int i10) {
            return k.valueOf(i10);
        }
    }

    static {
        internalValueMap = new a();
    }

    private k(int i10, int i11) {
        this.value = i11;
    }

    public final int getNumber() {
        return this.value;
    }

    public static k valueOf(int i10) {
        if (i10 == 0) {
            return FINAL;
        }
        if (i10 == 1) {
            return OPEN;
        }
        if (i10 == 2) {
            return ABSTRACT;
        }
        if (i10 != 3) {
            return null;
        }
        return SEALED;
    }
}
