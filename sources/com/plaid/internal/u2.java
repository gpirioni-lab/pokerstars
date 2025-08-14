package com.plaid.internal;

import com.google.protobuf.Internal;

public enum u2 implements Internal.EnumLite {
    URL_BEHAVIOR_SUBMIT_OAUTH_CONTINUATION(0),
    URL_BEHAVIOR_PREFER_UNIVERSAL_LINK(1),
    UNRECOGNIZED(-1);
    
    public static final int URL_BEHAVIOR_PREFER_UNIVERSAL_LINK_VALUE = 1;
    public static final int URL_BEHAVIOR_SUBMIT_OAUTH_CONTINUATION_VALUE = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final Internal.EnumLiteMap<u2> f23359b = null;

    /* renamed from: a  reason: collision with root package name */
    public final int f23361a;

    public class a implements Internal.EnumLiteMap<u2> {
        public Internal.EnumLite findValueByNumber(int i10) {
            return u2.forNumber(i10);
        }
    }

    public static final class b implements Internal.EnumVerifier {

        /* renamed from: a  reason: collision with root package name */
        public static final Internal.EnumVerifier f23362a = null;

        static {
            f23362a = new b();
        }

        public boolean isInRange(int i10) {
            return u2.forNumber(i10) != null;
        }
    }

    /* access modifiers changed from: public */
    static {
        f23359b = new a();
    }

    /* access modifiers changed from: public */
    u2(int i10) {
        this.f23361a = i10;
    }

    public static u2 forNumber(int i10) {
        if (i10 == 0) {
            return URL_BEHAVIOR_SUBMIT_OAUTH_CONTINUATION;
        }
        if (i10 != 1) {
            return null;
        }
        return URL_BEHAVIOR_PREFER_UNIVERSAL_LINK;
    }

    public static Internal.EnumLiteMap<u2> internalGetValueMap() {
        return f23359b;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return b.f23362a;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f23361a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static u2 valueOf(int i10) {
        return forNumber(i10);
    }
}
