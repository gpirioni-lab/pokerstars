package com.plaid.internal;

import com.google.protobuf.Internal;

public enum q2 implements Internal.EnumLite {
    TABLE_ROW_STYLE_UNKNOWN(0),
    TABLE_ROW_STYLE_LEADING_LABEL(1),
    TABLE_ROW_STYLE_TRAILING_LABEL(2),
    UNRECOGNIZED(-1);
    
    public static final int TABLE_ROW_STYLE_LEADING_LABEL_VALUE = 1;
    public static final int TABLE_ROW_STYLE_TRAILING_LABEL_VALUE = 2;
    public static final int TABLE_ROW_STYLE_UNKNOWN_VALUE = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final Internal.EnumLiteMap<q2> f23151b = null;

    /* renamed from: a  reason: collision with root package name */
    public final int f23153a;

    public class a implements Internal.EnumLiteMap<q2> {
        public Internal.EnumLite findValueByNumber(int i10) {
            return q2.forNumber(i10);
        }
    }

    public static final class b implements Internal.EnumVerifier {

        /* renamed from: a  reason: collision with root package name */
        public static final Internal.EnumVerifier f23154a = null;

        static {
            f23154a = new b();
        }

        public boolean isInRange(int i10) {
            return q2.forNumber(i10) != null;
        }
    }

    /* access modifiers changed from: public */
    static {
        f23151b = new a();
    }

    /* access modifiers changed from: public */
    q2(int i10) {
        this.f23153a = i10;
    }

    public static q2 forNumber(int i10) {
        if (i10 == 0) {
            return TABLE_ROW_STYLE_UNKNOWN;
        }
        if (i10 == 1) {
            return TABLE_ROW_STYLE_LEADING_LABEL;
        }
        if (i10 != 2) {
            return null;
        }
        return TABLE_ROW_STYLE_TRAILING_LABEL;
    }

    public static Internal.EnumLiteMap<q2> internalGetValueMap() {
        return f23151b;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return b.f23154a;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f23153a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static q2 valueOf(int i10) {
        return forNumber(i10);
    }
}
