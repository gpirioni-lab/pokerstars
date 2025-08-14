package com.plaid.internal;

import com.google.protobuf.Internal;

public enum v2 implements Internal.EnumLite {
    USER_INPUT_PROMPT_DISPLAY_MODE_UNKNOWN(0),
    USER_INPUT_PROMPT_DISPLAY_MODE_SINGLE_PROMPTS(1),
    USER_INPUT_PROMPT_DISPLAY_MODE_FORM_LIST(2),
    UNRECOGNIZED(-1);
    
    public static final int USER_INPUT_PROMPT_DISPLAY_MODE_FORM_LIST_VALUE = 2;
    public static final int USER_INPUT_PROMPT_DISPLAY_MODE_SINGLE_PROMPTS_VALUE = 1;
    public static final int USER_INPUT_PROMPT_DISPLAY_MODE_UNKNOWN_VALUE = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final Internal.EnumLiteMap<v2> f23417b = null;

    /* renamed from: a  reason: collision with root package name */
    public final int f23419a;

    public class a implements Internal.EnumLiteMap<v2> {
        public Internal.EnumLite findValueByNumber(int i10) {
            return v2.forNumber(i10);
        }
    }

    public static final class b implements Internal.EnumVerifier {

        /* renamed from: a  reason: collision with root package name */
        public static final Internal.EnumVerifier f23420a = null;

        static {
            f23420a = new b();
        }

        public boolean isInRange(int i10) {
            return v2.forNumber(i10) != null;
        }
    }

    /* access modifiers changed from: public */
    static {
        f23417b = new a();
    }

    /* access modifiers changed from: public */
    v2(int i10) {
        this.f23419a = i10;
    }

    public static v2 forNumber(int i10) {
        if (i10 == 0) {
            return USER_INPUT_PROMPT_DISPLAY_MODE_UNKNOWN;
        }
        if (i10 == 1) {
            return USER_INPUT_PROMPT_DISPLAY_MODE_SINGLE_PROMPTS;
        }
        if (i10 != 2) {
            return null;
        }
        return USER_INPUT_PROMPT_DISPLAY_MODE_FORM_LIST;
    }

    public static Internal.EnumLiteMap<v2> internalGetValueMap() {
        return f23417b;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return b.f23420a;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f23419a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static v2 valueOf(int i10) {
        return forNumber(i10);
    }
}
