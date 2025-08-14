package com.plaid.internal;

import com.google.protobuf.Internal;

public enum m1 implements Internal.EnumLite {
    CARD_COLLECT_NO_ERROR(0),
    CARD_COLLECT_INTERNAL_SERVICE_ERROR(1),
    CARD_COLLECT_INVALID_CARD_DETAILS(2),
    UNRECOGNIZED(-1);
    
    public static final int CARD_COLLECT_INTERNAL_SERVICE_ERROR_VALUE = 1;
    public static final int CARD_COLLECT_INVALID_CARD_DETAILS_VALUE = 2;
    public static final int CARD_COLLECT_NO_ERROR_VALUE = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final Internal.EnumLiteMap<m1> f22794b = null;

    /* renamed from: a  reason: collision with root package name */
    public final int f22796a;

    public class a implements Internal.EnumLiteMap<m1> {
        public Internal.EnumLite findValueByNumber(int i10) {
            return m1.forNumber(i10);
        }
    }

    public static final class b implements Internal.EnumVerifier {

        /* renamed from: a  reason: collision with root package name */
        public static final Internal.EnumVerifier f22797a = null;

        static {
            f22797a = new b();
        }

        public boolean isInRange(int i10) {
            return m1.forNumber(i10) != null;
        }
    }

    /* access modifiers changed from: public */
    static {
        f22794b = new a();
    }

    /* access modifiers changed from: public */
    m1(int i10) {
        this.f22796a = i10;
    }

    public static m1 forNumber(int i10) {
        if (i10 == 0) {
            return CARD_COLLECT_NO_ERROR;
        }
        if (i10 == 1) {
            return CARD_COLLECT_INTERNAL_SERVICE_ERROR;
        }
        if (i10 != 2) {
            return null;
        }
        return CARD_COLLECT_INVALID_CARD_DETAILS;
    }

    public static Internal.EnumLiteMap<m1> internalGetValueMap() {
        return f22794b;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return b.f22797a;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f22796a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static m1 valueOf(int i10) {
        return forNumber(i10);
    }
}
