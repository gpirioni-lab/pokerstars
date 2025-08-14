package com.plaid.internal;

import com.google.protobuf.Internal;

public enum l2 implements Internal.EnumLite {
    SDK_ENCRYPTION_SCHEME_UNKNOWN(0),
    SDK_ENCRYPTION_SCHEME_RSA_PKCS1(1),
    SDK_ENCRYPTION_SCHEME_RSA_SHA256_MGF1(2),
    UNRECOGNIZED(-1);
    
    public static final int SDK_ENCRYPTION_SCHEME_RSA_PKCS1_VALUE = 1;
    public static final int SDK_ENCRYPTION_SCHEME_RSA_SHA256_MGF1_VALUE = 2;
    public static final int SDK_ENCRYPTION_SCHEME_UNKNOWN_VALUE = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final Internal.EnumLiteMap<l2> f22658b = null;

    /* renamed from: a  reason: collision with root package name */
    public final int f22660a;

    public class a implements Internal.EnumLiteMap<l2> {
        public Internal.EnumLite findValueByNumber(int i10) {
            return l2.forNumber(i10);
        }
    }

    public static final class b implements Internal.EnumVerifier {

        /* renamed from: a  reason: collision with root package name */
        public static final Internal.EnumVerifier f22661a = null;

        static {
            f22661a = new b();
        }

        public boolean isInRange(int i10) {
            return l2.forNumber(i10) != null;
        }
    }

    /* access modifiers changed from: public */
    static {
        f22658b = new a();
    }

    /* access modifiers changed from: public */
    l2(int i10) {
        this.f22660a = i10;
    }

    public static l2 forNumber(int i10) {
        if (i10 == 0) {
            return SDK_ENCRYPTION_SCHEME_UNKNOWN;
        }
        if (i10 == 1) {
            return SDK_ENCRYPTION_SCHEME_RSA_PKCS1;
        }
        if (i10 != 2) {
            return null;
        }
        return SDK_ENCRYPTION_SCHEME_RSA_SHA256_MGF1;
    }

    public static Internal.EnumLiteMap<l2> internalGetValueMap() {
        return f22658b;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return b.f22661a;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f22660a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static l2 valueOf(int i10) {
        return forNumber(i10);
    }
}
