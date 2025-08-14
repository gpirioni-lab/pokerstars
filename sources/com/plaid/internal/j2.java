package com.plaid.internal;

import com.google.protobuf.Internal;

public enum j2 implements Internal.EnumLite {
    UI_EXPERIENCE_DEFAULT(0),
    UI_EXPERIENCE_SPINNER_ONLY(1),
    UNRECOGNIZED(-1);
    
    public static final int UI_EXPERIENCE_DEFAULT_VALUE = 0;
    public static final int UI_EXPERIENCE_SPINNER_ONLY_VALUE = 1;

    /* renamed from: b  reason: collision with root package name */
    public static final Internal.EnumLiteMap<j2> f22406b = null;

    /* renamed from: a  reason: collision with root package name */
    public final int f22408a;

    public class a implements Internal.EnumLiteMap<j2> {
        public Internal.EnumLite findValueByNumber(int i10) {
            return j2.forNumber(i10);
        }
    }

    public static final class b implements Internal.EnumVerifier {

        /* renamed from: a  reason: collision with root package name */
        public static final Internal.EnumVerifier f22409a = null;

        static {
            f22409a = new b();
        }

        public boolean isInRange(int i10) {
            return j2.forNumber(i10) != null;
        }
    }

    /* access modifiers changed from: public */
    static {
        f22406b = new a();
    }

    /* access modifiers changed from: public */
    j2(int i10) {
        this.f22408a = i10;
    }

    public static j2 forNumber(int i10) {
        if (i10 == 0) {
            return UI_EXPERIENCE_DEFAULT;
        }
        if (i10 != 1) {
            return null;
        }
        return UI_EXPERIENCE_SPINNER_ONLY;
    }

    public static Internal.EnumLiteMap<j2> internalGetValueMap() {
        return f22406b;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return b.f22409a;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f22408a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static j2 valueOf(int i10) {
        return forNumber(i10);
    }
}
