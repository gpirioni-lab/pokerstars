package im;

import kotlin.reflect.jvm.internal.impl.protobuf.j;

public enum j implements j.a {
    DECLARATION(0, 0),
    FAKE_OVERRIDE(1, 1),
    DELEGATION(2, 2),
    SYNTHESIZED(3, 3);
    
    private static j.b<j> internalValueMap;
    private final int value;

    static class a implements j.b<j> {
        a() {
        }

        /* renamed from: a */
        public j findValueByNumber(int i10) {
            return j.valueOf(i10);
        }
    }

    static {
        internalValueMap = new a();
    }

    private j(int i10, int i11) {
        this.value = i11;
    }

    public final int getNumber() {
        return this.value;
    }

    public static j valueOf(int i10) {
        if (i10 == 0) {
            return DECLARATION;
        }
        if (i10 == 1) {
            return FAKE_OVERRIDE;
        }
        if (i10 == 2) {
            return DELEGATION;
        }
        if (i10 != 3) {
            return null;
        }
        return SYNTHESIZED;
    }
}
