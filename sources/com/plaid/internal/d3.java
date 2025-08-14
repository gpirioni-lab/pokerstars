package com.plaid.internal;

import com.google.protobuf.Internal;

public enum d3 implements Internal.EnumLite {
    NULLABLE_BOOL_UNKNOWN(0),
    NULLABLE_BOOL_UNDEFINED(1),
    NULLABLE_BOOL_TRUE(2),
    NULLABLE_BOOL_FALSE(3),
    UNRECOGNIZED(-1);
    
    public static final int NULLABLE_BOOL_FALSE_VALUE = 3;
    public static final int NULLABLE_BOOL_TRUE_VALUE = 2;
    public static final int NULLABLE_BOOL_UNDEFINED_VALUE = 1;
    public static final int NULLABLE_BOOL_UNKNOWN_VALUE = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final Internal.EnumLiteMap<d3> f22001b = null;

    /* renamed from: a  reason: collision with root package name */
    public final int f22003a;

    public class a implements Internal.EnumLiteMap<d3> {
        public Internal.EnumLite findValueByNumber(int i10) {
            return d3.forNumber(i10);
        }
    }

    public static final class b implements Internal.EnumVerifier {

        /* renamed from: a  reason: collision with root package name */
        public static final Internal.EnumVerifier f22004a = null;

        static {
            f22004a = new b();
        }

        public boolean isInRange(int i10) {
            return d3.forNumber(i10) != null;
        }
    }

    /* access modifiers changed from: public */
    static {
        f22001b = new a();
    }

    /* access modifiers changed from: public */
    d3(int i10) {
        this.f22003a = i10;
    }

    public static d3 forNumber(int i10) {
        if (i10 == 0) {
            return NULLABLE_BOOL_UNKNOWN;
        }
        if (i10 == 1) {
            return NULLABLE_BOOL_UNDEFINED;
        }
        if (i10 == 2) {
            return NULLABLE_BOOL_TRUE;
        }
        if (i10 != 3) {
            return null;
        }
        return NULLABLE_BOOL_FALSE;
    }

    public static Internal.EnumLiteMap<d3> internalGetValueMap() {
        return f22001b;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return b.f22004a;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f22003a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static d3 valueOf(int i10) {
        return forNumber(i10);
    }
}
