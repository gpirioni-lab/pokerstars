package com.plaid.internal;

import com.google.protobuf.Internal;

public enum w2 implements Internal.EnumLite {
    WEBVIEW_FALLBACK_BACKGROUND_DEFAULT(0),
    WEBVIEW_FALLBACK_BACKGROUND_LIGHT(1),
    WEBVIEW_FALLBACK_BACKGROUND_DARK(2),
    WEBVIEW_FALLBACK_BACKGROUND_TRANSPARENT(3),
    UNRECOGNIZED(-1);
    
    public static final int WEBVIEW_FALLBACK_BACKGROUND_DARK_VALUE = 2;
    public static final int WEBVIEW_FALLBACK_BACKGROUND_DEFAULT_VALUE = 0;
    public static final int WEBVIEW_FALLBACK_BACKGROUND_LIGHT_VALUE = 1;
    public static final int WEBVIEW_FALLBACK_BACKGROUND_TRANSPARENT_VALUE = 3;

    /* renamed from: b  reason: collision with root package name */
    public static final Internal.EnumLiteMap<w2> f23512b = null;

    /* renamed from: a  reason: collision with root package name */
    public final int f23514a;

    public class a implements Internal.EnumLiteMap<w2> {
        public Internal.EnumLite findValueByNumber(int i10) {
            return w2.forNumber(i10);
        }
    }

    public static final class b implements Internal.EnumVerifier {

        /* renamed from: a  reason: collision with root package name */
        public static final Internal.EnumVerifier f23515a = null;

        static {
            f23515a = new b();
        }

        public boolean isInRange(int i10) {
            return w2.forNumber(i10) != null;
        }
    }

    /* access modifiers changed from: public */
    static {
        f23512b = new a();
    }

    /* access modifiers changed from: public */
    w2(int i10) {
        this.f23514a = i10;
    }

    public static w2 forNumber(int i10) {
        if (i10 == 0) {
            return WEBVIEW_FALLBACK_BACKGROUND_DEFAULT;
        }
        if (i10 == 1) {
            return WEBVIEW_FALLBACK_BACKGROUND_LIGHT;
        }
        if (i10 == 2) {
            return WEBVIEW_FALLBACK_BACKGROUND_DARK;
        }
        if (i10 != 3) {
            return null;
        }
        return WEBVIEW_FALLBACK_BACKGROUND_TRANSPARENT;
    }

    public static Internal.EnumLiteMap<w2> internalGetValueMap() {
        return f23512b;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return b.f23515a;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f23514a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static w2 valueOf(int i10) {
        return forNumber(i10);
    }
}
