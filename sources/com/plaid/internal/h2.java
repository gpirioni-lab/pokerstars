package com.plaid.internal;

import com.google.protobuf.Internal;

public enum h2 implements Internal.EnumLite {
    NOTE_SIZE_32(0),
    NOTE_SIZE_24(1),
    NOTE_SIZE_20(2),
    UNRECOGNIZED(-1);
    
    public static final int NOTE_SIZE_20_VALUE = 2;
    public static final int NOTE_SIZE_24_VALUE = 1;
    public static final int NOTE_SIZE_32_VALUE = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final Internal.EnumLiteMap<h2> f22221b = null;

    /* renamed from: a  reason: collision with root package name */
    public final int f22223a;

    public class a implements Internal.EnumLiteMap<h2> {
        public Internal.EnumLite findValueByNumber(int i10) {
            return h2.forNumber(i10);
        }
    }

    public static final class b implements Internal.EnumVerifier {

        /* renamed from: a  reason: collision with root package name */
        public static final Internal.EnumVerifier f22224a = null;

        static {
            f22224a = new b();
        }

        public boolean isInRange(int i10) {
            return h2.forNumber(i10) != null;
        }
    }

    /* access modifiers changed from: public */
    static {
        f22221b = new a();
    }

    /* access modifiers changed from: public */
    h2(int i10) {
        this.f22223a = i10;
    }

    public static h2 forNumber(int i10) {
        if (i10 == 0) {
            return NOTE_SIZE_32;
        }
        if (i10 == 1) {
            return NOTE_SIZE_24;
        }
        if (i10 != 2) {
            return null;
        }
        return NOTE_SIZE_20;
    }

    public static Internal.EnumLiteMap<h2> internalGetValueMap() {
        return f22221b;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return b.f22224a;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f22223a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static h2 valueOf(int i10) {
        return forNumber(i10);
    }
}
