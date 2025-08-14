package com.plaid.internal;

import com.google.protobuf.Internal;

public enum c0 implements Internal.EnumLite {
    BUSINESS_UNIT_UNKNOWN(0),
    BUSINESS_UNIT_PLAID(1),
    BUSINESS_UNIT_CRA(2),
    BUSINESS_UNIT_NONE(3),
    UNRECOGNIZED(-1);
    
    public static final int BUSINESS_UNIT_CRA_VALUE = 2;
    public static final int BUSINESS_UNIT_NONE_VALUE = 3;
    public static final int BUSINESS_UNIT_PLAID_VALUE = 1;
    public static final int BUSINESS_UNIT_UNKNOWN_VALUE = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final Internal.EnumLiteMap<c0> f21566b = null;

    /* renamed from: a  reason: collision with root package name */
    public final int f21568a;

    public class a implements Internal.EnumLiteMap<c0> {
        public Internal.EnumLite findValueByNumber(int i10) {
            return c0.forNumber(i10);
        }
    }

    public static final class b implements Internal.EnumVerifier {

        /* renamed from: a  reason: collision with root package name */
        public static final Internal.EnumVerifier f21569a = null;

        static {
            f21569a = new b();
        }

        public boolean isInRange(int i10) {
            return c0.forNumber(i10) != null;
        }
    }

    /* access modifiers changed from: public */
    static {
        f21566b = new a();
    }

    /* access modifiers changed from: public */
    c0(int i10) {
        this.f21568a = i10;
    }

    public static c0 forNumber(int i10) {
        if (i10 == 0) {
            return BUSINESS_UNIT_UNKNOWN;
        }
        if (i10 == 1) {
            return BUSINESS_UNIT_PLAID;
        }
        if (i10 == 2) {
            return BUSINESS_UNIT_CRA;
        }
        if (i10 != 3) {
            return null;
        }
        return BUSINESS_UNIT_NONE;
    }

    public static Internal.EnumLiteMap<c0> internalGetValueMap() {
        return f21566b;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return b.f21569a;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f21568a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static c0 valueOf(int i10) {
        return forNumber(i10);
    }
}
