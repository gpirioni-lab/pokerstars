package com.plaid.internal;

import com.google.protobuf.Internal;

public enum b implements Internal.EnumLite {
    ALERT_LEVEL_DEFAULT(0),
    ALERT_LEVEL_HIGH(1),
    ALERT_LEVEL_LOW(2),
    ALERT_LEVEL_DISABLED(3),
    UNRECOGNIZED(-1);
    
    public static final int ALERT_LEVEL_DEFAULT_VALUE = 0;
    public static final int ALERT_LEVEL_DISABLED_VALUE = 3;
    public static final int ALERT_LEVEL_HIGH_VALUE = 1;
    public static final int ALERT_LEVEL_LOW_VALUE = 2;

    /* renamed from: b  reason: collision with root package name */
    public static final Internal.EnumLiteMap<b> f21516b = null;

    /* renamed from: a  reason: collision with root package name */
    public final int f21518a;

    public class a implements Internal.EnumLiteMap<b> {
        public Internal.EnumLite findValueByNumber(int i10) {
            return b.forNumber(i10);
        }
    }

    /* renamed from: com.plaid.internal.b$b  reason: collision with other inner class name */
    public static final class C0302b implements Internal.EnumVerifier {

        /* renamed from: a  reason: collision with root package name */
        public static final Internal.EnumVerifier f21519a = null;

        static {
            f21519a = new C0302b();
        }

        public boolean isInRange(int i10) {
            return b.forNumber(i10) != null;
        }
    }

    /* access modifiers changed from: public */
    static {
        f21516b = new a();
    }

    /* access modifiers changed from: public */
    b(int i10) {
        this.f21518a = i10;
    }

    public static b forNumber(int i10) {
        if (i10 == 0) {
            return ALERT_LEVEL_DEFAULT;
        }
        if (i10 == 1) {
            return ALERT_LEVEL_HIGH;
        }
        if (i10 == 2) {
            return ALERT_LEVEL_LOW;
        }
        if (i10 != 3) {
            return null;
        }
        return ALERT_LEVEL_DISABLED;
    }

    public static Internal.EnumLiteMap<b> internalGetValueMap() {
        return f21516b;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return C0302b.f21519a;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f21518a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static b valueOf(int i10) {
        return forNumber(i10);
    }
}
