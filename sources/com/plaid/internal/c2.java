package com.plaid.internal;

import com.google.protobuf.Internal;

public enum c2 implements Internal.EnumLite {
    CONTENT_JUSTIFY_UNKNOWN(0),
    CONTENT_JUSTIFY_CENTER(1),
    CONTENT_JUSTIFY_SPACE_BETWEEN(2),
    CONTENT_JUSTIFY_SPACE_AROUND(3),
    CONTENT_JUSTIFY_SPACE_EVENLY(4),
    CONTENT_JUSTIFY_START(5),
    UNRECOGNIZED(-1);
    
    public static final int CONTENT_JUSTIFY_CENTER_VALUE = 1;
    public static final int CONTENT_JUSTIFY_SPACE_AROUND_VALUE = 3;
    public static final int CONTENT_JUSTIFY_SPACE_BETWEEN_VALUE = 2;
    public static final int CONTENT_JUSTIFY_SPACE_EVENLY_VALUE = 4;
    public static final int CONTENT_JUSTIFY_START_VALUE = 5;
    public static final int CONTENT_JUSTIFY_UNKNOWN_VALUE = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final Internal.EnumLiteMap<c2> f21570b = null;

    /* renamed from: a  reason: collision with root package name */
    public final int f21572a;

    public class a implements Internal.EnumLiteMap<c2> {
        public Internal.EnumLite findValueByNumber(int i10) {
            return c2.forNumber(i10);
        }
    }

    public static final class b implements Internal.EnumVerifier {

        /* renamed from: a  reason: collision with root package name */
        public static final Internal.EnumVerifier f21573a = null;

        static {
            f21573a = new b();
        }

        public boolean isInRange(int i10) {
            return c2.forNumber(i10) != null;
        }
    }

    /* access modifiers changed from: public */
    static {
        f21570b = new a();
    }

    /* access modifiers changed from: public */
    c2(int i10) {
        this.f21572a = i10;
    }

    public static c2 forNumber(int i10) {
        if (i10 == 0) {
            return CONTENT_JUSTIFY_UNKNOWN;
        }
        if (i10 == 1) {
            return CONTENT_JUSTIFY_CENTER;
        }
        if (i10 == 2) {
            return CONTENT_JUSTIFY_SPACE_BETWEEN;
        }
        if (i10 == 3) {
            return CONTENT_JUSTIFY_SPACE_AROUND;
        }
        if (i10 == 4) {
            return CONTENT_JUSTIFY_SPACE_EVENLY;
        }
        if (i10 != 5) {
            return null;
        }
        return CONTENT_JUSTIFY_START;
    }

    public static Internal.EnumLiteMap<c2> internalGetValueMap() {
        return f21570b;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return b.f21573a;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f21572a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static c2 valueOf(int i10) {
        return forNumber(i10);
    }
}
