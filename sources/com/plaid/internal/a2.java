package com.plaid.internal;

import com.google.protobuf.Internal;

public enum a2 implements Internal.EnumLite {
    BUTTON_WEIGHT_UNKNOWN(0),
    BUTTON_WEIGHT_PRIMARY(1),
    BUTTON_WEIGHT_SECONDARY(2),
    BUTTON_WEIGHT_TERTIARY(3),
    UNRECOGNIZED(-1);
    
    public static final int BUTTON_WEIGHT_PRIMARY_VALUE = 1;
    public static final int BUTTON_WEIGHT_SECONDARY_VALUE = 2;
    public static final int BUTTON_WEIGHT_TERTIARY_VALUE = 3;
    public static final int BUTTON_WEIGHT_UNKNOWN_VALUE = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final Internal.EnumLiteMap<a2> f21462b = null;

    /* renamed from: a  reason: collision with root package name */
    public final int f21464a;

    public class a implements Internal.EnumLiteMap<a2> {
        public Internal.EnumLite findValueByNumber(int i10) {
            return a2.forNumber(i10);
        }
    }

    public static final class b implements Internal.EnumVerifier {

        /* renamed from: a  reason: collision with root package name */
        public static final Internal.EnumVerifier f21465a = null;

        static {
            f21465a = new b();
        }

        public boolean isInRange(int i10) {
            return a2.forNumber(i10) != null;
        }
    }

    /* access modifiers changed from: public */
    static {
        f21462b = new a();
    }

    /* access modifiers changed from: public */
    a2(int i10) {
        this.f21464a = i10;
    }

    public static a2 forNumber(int i10) {
        if (i10 == 0) {
            return BUTTON_WEIGHT_UNKNOWN;
        }
        if (i10 == 1) {
            return BUTTON_WEIGHT_PRIMARY;
        }
        if (i10 == 2) {
            return BUTTON_WEIGHT_SECONDARY;
        }
        if (i10 != 3) {
            return null;
        }
        return BUTTON_WEIGHT_TERTIARY;
    }

    public static Internal.EnumLiteMap<a2> internalGetValueMap() {
        return f21462b;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return b.f21465a;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f21464a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static a2 valueOf(int i10) {
        return forNumber(i10);
    }
}
