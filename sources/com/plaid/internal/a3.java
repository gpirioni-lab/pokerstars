package com.plaid.internal;

import com.google.protobuf.Internal;

public enum a3 implements Internal.EnumLite {
    CLIENT_TYPE_UNKNOWN(0),
    CLIENT_TYPE_ANDROID(1),
    CLIENT_TYPE_IOS(2),
    CLIENT_TYPE_WEB(3),
    CLIENT_TYPE_REACTNATIVEANDROID(4),
    CLIENT_TYPE_REACTNATIVEIOS(5),
    CLIENT_TYPE_LINK_WEB_SDK(6),
    UNRECOGNIZED(-1);
    
    public static final int CLIENT_TYPE_ANDROID_VALUE = 1;
    public static final int CLIENT_TYPE_IOS_VALUE = 2;
    public static final int CLIENT_TYPE_LINK_WEB_SDK_VALUE = 6;
    public static final int CLIENT_TYPE_REACTNATIVEANDROID_VALUE = 4;
    public static final int CLIENT_TYPE_REACTNATIVEIOS_VALUE = 5;
    public static final int CLIENT_TYPE_UNKNOWN_VALUE = 0;
    public static final int CLIENT_TYPE_WEB_VALUE = 3;

    /* renamed from: b  reason: collision with root package name */
    public static final Internal.EnumLiteMap<a3> f21466b = null;

    /* renamed from: a  reason: collision with root package name */
    public final int f21468a;

    public class a implements Internal.EnumLiteMap<a3> {
        public Internal.EnumLite findValueByNumber(int i10) {
            return a3.forNumber(i10);
        }
    }

    public static final class b implements Internal.EnumVerifier {

        /* renamed from: a  reason: collision with root package name */
        public static final Internal.EnumVerifier f21469a = null;

        static {
            f21469a = new b();
        }

        public boolean isInRange(int i10) {
            return a3.forNumber(i10) != null;
        }
    }

    /* access modifiers changed from: public */
    static {
        f21466b = new a();
    }

    /* access modifiers changed from: public */
    a3(int i10) {
        this.f21468a = i10;
    }

    public static a3 forNumber(int i10) {
        switch (i10) {
            case 0:
                return CLIENT_TYPE_UNKNOWN;
            case 1:
                return CLIENT_TYPE_ANDROID;
            case 2:
                return CLIENT_TYPE_IOS;
            case 3:
                return CLIENT_TYPE_WEB;
            case 4:
                return CLIENT_TYPE_REACTNATIVEANDROID;
            case 5:
                return CLIENT_TYPE_REACTNATIVEIOS;
            case 6:
                return CLIENT_TYPE_LINK_WEB_SDK;
            default:
                return null;
        }
    }

    public static Internal.EnumLiteMap<a3> internalGetValueMap() {
        return f21466b;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return b.f21469a;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f21468a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static a3 valueOf(int i10) {
        return forNumber(i10);
    }
}
