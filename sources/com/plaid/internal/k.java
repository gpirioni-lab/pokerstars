package com.plaid.internal;

import com.google.protobuf.Internal;

public enum k implements Internal.EnumLite {
    HIDDEN_SELECTION_TOGGLE_UNKNOWN(0),
    HIDDEN_SELECTION_TOGGLE_CARAT(1),
    HIDDEN_SELECTION_TOGGLE_DISCLAIMER(2),
    UNRECOGNIZED(-1);
    
    public static final int HIDDEN_SELECTION_TOGGLE_CARAT_VALUE = 1;
    public static final int HIDDEN_SELECTION_TOGGLE_DISCLAIMER_VALUE = 2;
    public static final int HIDDEN_SELECTION_TOGGLE_UNKNOWN_VALUE = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final Internal.EnumLiteMap<k> f22599b = null;

    /* renamed from: a  reason: collision with root package name */
    public final int f22601a;

    public class a implements Internal.EnumLiteMap<k> {
        public Internal.EnumLite findValueByNumber(int i10) {
            return k.forNumber(i10);
        }
    }

    public static final class b implements Internal.EnumVerifier {

        /* renamed from: a  reason: collision with root package name */
        public static final Internal.EnumVerifier f22602a = null;

        static {
            f22602a = new b();
        }

        public boolean isInRange(int i10) {
            return k.forNumber(i10) != null;
        }
    }

    /* access modifiers changed from: public */
    static {
        f22599b = new a();
    }

    /* access modifiers changed from: public */
    k(int i10) {
        this.f22601a = i10;
    }

    public static k forNumber(int i10) {
        if (i10 == 0) {
            return HIDDEN_SELECTION_TOGGLE_UNKNOWN;
        }
        if (i10 == 1) {
            return HIDDEN_SELECTION_TOGGLE_CARAT;
        }
        if (i10 != 2) {
            return null;
        }
        return HIDDEN_SELECTION_TOGGLE_DISCLAIMER;
    }

    public static Internal.EnumLiteMap<k> internalGetValueMap() {
        return f22599b;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return b.f22602a;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f22601a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static k valueOf(int i10) {
        return forNumber(i10);
    }
}
