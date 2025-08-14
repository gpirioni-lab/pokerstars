package com.plaid.internal;

import com.google.protobuf.Internal;

public enum e2 implements Internal.EnumLite {
    GRID_SELECTION_BEHAVIOR_UNKNOWN(0),
    GRID_SELECTION_BEHAVIOR_SINGLE_SELECT(1),
    UNRECOGNIZED(-1);
    
    public static final int GRID_SELECTION_BEHAVIOR_SINGLE_SELECT_VALUE = 1;
    public static final int GRID_SELECTION_BEHAVIOR_UNKNOWN_VALUE = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final Internal.EnumLiteMap<e2> f22076b = null;

    /* renamed from: a  reason: collision with root package name */
    public final int f22078a;

    public class a implements Internal.EnumLiteMap<e2> {
        public Internal.EnumLite findValueByNumber(int i10) {
            return e2.forNumber(i10);
        }
    }

    public static final class b implements Internal.EnumVerifier {

        /* renamed from: a  reason: collision with root package name */
        public static final Internal.EnumVerifier f22079a = null;

        static {
            f22079a = new b();
        }

        public boolean isInRange(int i10) {
            return e2.forNumber(i10) != null;
        }
    }

    /* access modifiers changed from: public */
    static {
        f22076b = new a();
    }

    /* access modifiers changed from: public */
    e2(int i10) {
        this.f22078a = i10;
    }

    public static e2 forNumber(int i10) {
        if (i10 == 0) {
            return GRID_SELECTION_BEHAVIOR_UNKNOWN;
        }
        if (i10 != 1) {
            return null;
        }
        return GRID_SELECTION_BEHAVIOR_SINGLE_SELECT;
    }

    public static Internal.EnumLiteMap<e2> internalGetValueMap() {
        return f22076b;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return b.f22079a;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f22078a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static e2 valueOf(int i10) {
        return forNumber(i10);
    }
}
