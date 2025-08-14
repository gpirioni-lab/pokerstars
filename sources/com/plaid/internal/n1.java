package com.plaid.internal;

import com.google.protobuf.Internal;

public enum n1 implements Internal.EnumLite {
    VAULT_NONE(0),
    VAULT_VGS(1),
    UNRECOGNIZED(-1);
    
    public static final int VAULT_NONE_VALUE = 0;
    public static final int VAULT_VGS_VALUE = 1;

    /* renamed from: b  reason: collision with root package name */
    public static final Internal.EnumLiteMap<n1> f22872b = null;

    /* renamed from: a  reason: collision with root package name */
    public final int f22874a;

    public class a implements Internal.EnumLiteMap<n1> {
        public Internal.EnumLite findValueByNumber(int i10) {
            return n1.forNumber(i10);
        }
    }

    public static final class b implements Internal.EnumVerifier {

        /* renamed from: a  reason: collision with root package name */
        public static final Internal.EnumVerifier f22875a = null;

        static {
            f22875a = new b();
        }

        public boolean isInRange(int i10) {
            return n1.forNumber(i10) != null;
        }
    }

    /* access modifiers changed from: public */
    static {
        f22872b = new a();
    }

    /* access modifiers changed from: public */
    n1(int i10) {
        this.f22874a = i10;
    }

    public static n1 forNumber(int i10) {
        if (i10 == 0) {
            return VAULT_NONE;
        }
        if (i10 != 1) {
            return null;
        }
        return VAULT_VGS;
    }

    public static Internal.EnumLiteMap<n1> internalGetValueMap() {
        return f22872b;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return b.f22875a;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f22874a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static n1 valueOf(int i10) {
        return forNumber(i10);
    }
}
