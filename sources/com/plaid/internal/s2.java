package com.plaid.internal;

import com.google.protobuf.Internal;

public enum s2 implements Internal.EnumLite {
    TEXT_ALIGNMENT_UNKNOWN(0),
    TEXT_ALIGNMENT_LEFT(1),
    TEXT_ALIGNMENT_CENTER(2),
    TEXT_ALIGNMENT_RIGHT(3),
    TEXT_ALIGNMENT_JUSTIFIED(4),
    UNRECOGNIZED(-1);
    
    public static final int TEXT_ALIGNMENT_CENTER_VALUE = 2;
    public static final int TEXT_ALIGNMENT_JUSTIFIED_VALUE = 4;
    public static final int TEXT_ALIGNMENT_LEFT_VALUE = 1;
    public static final int TEXT_ALIGNMENT_RIGHT_VALUE = 3;
    public static final int TEXT_ALIGNMENT_UNKNOWN_VALUE = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final Internal.EnumLiteMap<s2> f23250b = null;

    /* renamed from: a  reason: collision with root package name */
    public final int f23252a;

    public class a implements Internal.EnumLiteMap<s2> {
        public Internal.EnumLite findValueByNumber(int i10) {
            return s2.forNumber(i10);
        }
    }

    public static final class b implements Internal.EnumVerifier {

        /* renamed from: a  reason: collision with root package name */
        public static final Internal.EnumVerifier f23253a = null;

        static {
            f23253a = new b();
        }

        public boolean isInRange(int i10) {
            return s2.forNumber(i10) != null;
        }
    }

    /* access modifiers changed from: public */
    static {
        f23250b = new a();
    }

    /* access modifiers changed from: public */
    s2(int i10) {
        this.f23252a = i10;
    }

    public static s2 forNumber(int i10) {
        if (i10 == 0) {
            return TEXT_ALIGNMENT_UNKNOWN;
        }
        if (i10 == 1) {
            return TEXT_ALIGNMENT_LEFT;
        }
        if (i10 == 2) {
            return TEXT_ALIGNMENT_CENTER;
        }
        if (i10 == 3) {
            return TEXT_ALIGNMENT_RIGHT;
        }
        if (i10 != 4) {
            return null;
        }
        return TEXT_ALIGNMENT_JUSTIFIED;
    }

    public static Internal.EnumLiteMap<s2> internalGetValueMap() {
        return f23250b;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return b.f23253a;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f23252a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static s2 valueOf(int i10) {
        return forNumber(i10);
    }
}
