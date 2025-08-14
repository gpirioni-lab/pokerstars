package com.plaid.internal;

import com.google.protobuf.Internal;

public enum d2 implements Internal.EnumLite {
    NONE(0),
    BUTTON_ONE_TAP(1),
    BUTTON_TWO_TAP(2),
    BUTTON_THREE_TAP(3),
    UNRECOGNIZED(-1);
    
    public static final int BUTTON_ONE_TAP_VALUE = 1;
    public static final int BUTTON_THREE_TAP_VALUE = 3;
    public static final int BUTTON_TWO_TAP_VALUE = 2;
    public static final int NONE_VALUE = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final Internal.EnumLiteMap<d2> f21997b = null;

    /* renamed from: a  reason: collision with root package name */
    public final int f21999a;

    public class a implements Internal.EnumLiteMap<d2> {
        public Internal.EnumLite findValueByNumber(int i10) {
            return d2.forNumber(i10);
        }
    }

    public static final class b implements Internal.EnumVerifier {

        /* renamed from: a  reason: collision with root package name */
        public static final Internal.EnumVerifier f22000a = null;

        static {
            f22000a = new b();
        }

        public boolean isInRange(int i10) {
            return d2.forNumber(i10) != null;
        }
    }

    /* access modifiers changed from: public */
    static {
        f21997b = new a();
    }

    /* access modifiers changed from: public */
    d2(int i10) {
        this.f21999a = i10;
    }

    public static d2 forNumber(int i10) {
        if (i10 == 0) {
            return NONE;
        }
        if (i10 == 1) {
            return BUTTON_ONE_TAP;
        }
        if (i10 == 2) {
            return BUTTON_TWO_TAP;
        }
        if (i10 != 3) {
            return null;
        }
        return BUTTON_THREE_TAP;
    }

    public static Internal.EnumLiteMap<d2> internalGetValueMap() {
        return f21997b;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return b.f22000a;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f21999a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static d2 valueOf(int i10) {
        return forNumber(i10);
    }
}
