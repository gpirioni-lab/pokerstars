package com.plaid.internal;

import com.google.protobuf.Internal;

public enum c implements Internal.EnumLite {
    JOIN_TYPE_INNER(0),
    JOIN_TYPE_LEFT(1),
    JOIN_TYPE_RIGHT(2),
    JOIN_TYPE_FULL(3),
    UNRECOGNIZED(-1);
    
    public static final int JOIN_TYPE_FULL_VALUE = 3;
    public static final int JOIN_TYPE_INNER_VALUE = 0;
    public static final int JOIN_TYPE_LEFT_VALUE = 1;
    public static final int JOIN_TYPE_RIGHT_VALUE = 2;

    /* renamed from: b  reason: collision with root package name */
    public static final Internal.EnumLiteMap<c> f21562b = null;

    /* renamed from: a  reason: collision with root package name */
    public final int f21564a;

    public class a implements Internal.EnumLiteMap<c> {
        public Internal.EnumLite findValueByNumber(int i10) {
            return c.forNumber(i10);
        }
    }

    public static final class b implements Internal.EnumVerifier {

        /* renamed from: a  reason: collision with root package name */
        public static final Internal.EnumVerifier f21565a = null;

        static {
            f21565a = new b();
        }

        public boolean isInRange(int i10) {
            return c.forNumber(i10) != null;
        }
    }

    /* access modifiers changed from: public */
    static {
        f21562b = new a();
    }

    /* access modifiers changed from: public */
    c(int i10) {
        this.f21564a = i10;
    }

    public static c forNumber(int i10) {
        if (i10 == 0) {
            return JOIN_TYPE_INNER;
        }
        if (i10 == 1) {
            return JOIN_TYPE_LEFT;
        }
        if (i10 == 2) {
            return JOIN_TYPE_RIGHT;
        }
        if (i10 != 3) {
            return null;
        }
        return JOIN_TYPE_FULL;
    }

    public static Internal.EnumLiteMap<c> internalGetValueMap() {
        return f21562b;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return b.f21565a;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f21564a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static c valueOf(int i10) {
        return forNumber(i10);
    }
}
