package com.plaid.internal;

import com.google.protobuf.Internal;

public enum b3 implements Internal.EnumLite {
    INCREMENTAL_CALLBACK_SUPPORT_NONE(0),
    INCREMENTAL_CALLBACK_SUPPORT_ADDITIVE_ON_RESULT(1),
    UNRECOGNIZED(-1);
    
    public static final int INCREMENTAL_CALLBACK_SUPPORT_ADDITIVE_ON_RESULT_VALUE = 1;
    public static final int INCREMENTAL_CALLBACK_SUPPORT_NONE_VALUE = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final Internal.EnumLiteMap<b3> f21522b = null;

    /* renamed from: a  reason: collision with root package name */
    public final int f21524a;

    public class a implements Internal.EnumLiteMap<b3> {
        public Internal.EnumLite findValueByNumber(int i10) {
            return b3.forNumber(i10);
        }
    }

    public static final class b implements Internal.EnumVerifier {

        /* renamed from: a  reason: collision with root package name */
        public static final Internal.EnumVerifier f21525a = null;

        static {
            f21525a = new b();
        }

        public boolean isInRange(int i10) {
            return b3.forNumber(i10) != null;
        }
    }

    /* access modifiers changed from: public */
    static {
        f21522b = new a();
    }

    /* access modifiers changed from: public */
    b3(int i10) {
        this.f21524a = i10;
    }

    public static b3 forNumber(int i10) {
        if (i10 == 0) {
            return INCREMENTAL_CALLBACK_SUPPORT_NONE;
        }
        if (i10 != 1) {
            return null;
        }
        return INCREMENTAL_CALLBACK_SUPPORT_ADDITIVE_ON_RESULT;
    }

    public static Internal.EnumLiteMap<b3> internalGetValueMap() {
        return f21522b;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return b.f21525a;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f21524a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static b3 valueOf(int i10) {
        return forNumber(i10);
    }
}
