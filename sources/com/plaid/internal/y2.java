package com.plaid.internal;

import com.google.protobuf.Internal;

public enum y2 implements Internal.EnumLite {
    WEBVIEW_FALLBACK_MODE_UNKNOWN(0),
    WEBVIEW_FALLBACK_MODE_IN_PROCESS(1),
    WEBVIEW_FALLBACK_MODE_OUT_OF_PROCESS(2),
    UNRECOGNIZED(-1);
    
    public static final int WEBVIEW_FALLBACK_MODE_IN_PROCESS_VALUE = 1;
    public static final int WEBVIEW_FALLBACK_MODE_OUT_OF_PROCESS_VALUE = 2;
    public static final int WEBVIEW_FALLBACK_MODE_UNKNOWN_VALUE = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final Internal.EnumLiteMap<y2> f23640b = null;

    /* renamed from: a  reason: collision with root package name */
    public final int f23642a;

    public class a implements Internal.EnumLiteMap<y2> {
        public Internal.EnumLite findValueByNumber(int i10) {
            return y2.forNumber(i10);
        }
    }

    public static final class b implements Internal.EnumVerifier {

        /* renamed from: a  reason: collision with root package name */
        public static final Internal.EnumVerifier f23643a = null;

        static {
            f23643a = new b();
        }

        public boolean isInRange(int i10) {
            return y2.forNumber(i10) != null;
        }
    }

    /* access modifiers changed from: public */
    static {
        f23640b = new a();
    }

    /* access modifiers changed from: public */
    y2(int i10) {
        this.f23642a = i10;
    }

    public static y2 forNumber(int i10) {
        if (i10 == 0) {
            return WEBVIEW_FALLBACK_MODE_UNKNOWN;
        }
        if (i10 == 1) {
            return WEBVIEW_FALLBACK_MODE_IN_PROCESS;
        }
        if (i10 != 2) {
            return null;
        }
        return WEBVIEW_FALLBACK_MODE_OUT_OF_PROCESS;
    }

    public static Internal.EnumLiteMap<y2> internalGetValueMap() {
        return f23640b;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return b.f23643a;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f23642a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static y2 valueOf(int i10) {
        return forNumber(i10);
    }
}
