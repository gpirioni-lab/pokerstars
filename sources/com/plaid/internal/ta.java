package com.plaid.internal;

import com.google.protobuf.Internal;

public enum ta implements Internal.EnumLite {
    BACK_STACK_BEHAVIOR_UNKNOWN(0),
    BACK_STACK_BEHAVIOR_PERSISTENT(1),
    BACK_STACK_BEHAVIOR_TRANSIENT(2),
    UNRECOGNIZED(-1);
    
    public static final int BACK_STACK_BEHAVIOR_PERSISTENT_VALUE = 1;
    public static final int BACK_STACK_BEHAVIOR_TRANSIENT_VALUE = 2;
    public static final int BACK_STACK_BEHAVIOR_UNKNOWN_VALUE = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final Internal.EnumLiteMap<ta> f23318b = null;

    /* renamed from: a  reason: collision with root package name */
    public final int f23320a;

    public class a implements Internal.EnumLiteMap<ta> {
        public Internal.EnumLite findValueByNumber(int i10) {
            return ta.forNumber(i10);
        }
    }

    public static final class b implements Internal.EnumVerifier {

        /* renamed from: a  reason: collision with root package name */
        public static final Internal.EnumVerifier f23321a = null;

        static {
            f23321a = new b();
        }

        public boolean isInRange(int i10) {
            return ta.forNumber(i10) != null;
        }
    }

    /* access modifiers changed from: public */
    static {
        f23318b = new a();
    }

    /* access modifiers changed from: public */
    ta(int i10) {
        this.f23320a = i10;
    }

    public static ta forNumber(int i10) {
        if (i10 == 0) {
            return BACK_STACK_BEHAVIOR_UNKNOWN;
        }
        if (i10 == 1) {
            return BACK_STACK_BEHAVIOR_PERSISTENT;
        }
        if (i10 != 2) {
            return null;
        }
        return BACK_STACK_BEHAVIOR_TRANSIENT;
    }

    public static Internal.EnumLiteMap<ta> internalGetValueMap() {
        return f23318b;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return b.f23321a;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f23320a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static ta valueOf(int i10) {
        return forNumber(i10);
    }
}
