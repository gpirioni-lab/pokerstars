package com.plaid.internal;

import com.google.protobuf.Internal;

public enum i2 implements Internal.EnumLite {
    NOTE_TYPE_DEFAULT(0),
    NOTE_TYPE_INFO(1),
    NOTE_TYPE_WARNING(2),
    NOTE_TYPE_ERROR(3),
    NOTE_TYPE_SUCCESS(4),
    UNRECOGNIZED(-1);
    
    public static final int NOTE_TYPE_DEFAULT_VALUE = 0;
    public static final int NOTE_TYPE_ERROR_VALUE = 3;
    public static final int NOTE_TYPE_INFO_VALUE = 1;
    public static final int NOTE_TYPE_SUCCESS_VALUE = 4;
    public static final int NOTE_TYPE_WARNING_VALUE = 2;

    /* renamed from: b  reason: collision with root package name */
    public static final Internal.EnumLiteMap<i2> f22358b = null;

    /* renamed from: a  reason: collision with root package name */
    public final int f22360a;

    public class a implements Internal.EnumLiteMap<i2> {
        public Internal.EnumLite findValueByNumber(int i10) {
            return i2.forNumber(i10);
        }
    }

    public static final class b implements Internal.EnumVerifier {

        /* renamed from: a  reason: collision with root package name */
        public static final Internal.EnumVerifier f22361a = null;

        static {
            f22361a = new b();
        }

        public boolean isInRange(int i10) {
            return i2.forNumber(i10) != null;
        }
    }

    /* access modifiers changed from: public */
    static {
        f22358b = new a();
    }

    /* access modifiers changed from: public */
    i2(int i10) {
        this.f22360a = i10;
    }

    public static i2 forNumber(int i10) {
        if (i10 == 0) {
            return NOTE_TYPE_DEFAULT;
        }
        if (i10 == 1) {
            return NOTE_TYPE_INFO;
        }
        if (i10 == 2) {
            return NOTE_TYPE_WARNING;
        }
        if (i10 == 3) {
            return NOTE_TYPE_ERROR;
        }
        if (i10 != 4) {
            return null;
        }
        return NOTE_TYPE_SUCCESS;
    }

    public static Internal.EnumLiteMap<i2> internalGetValueMap() {
        return f22358b;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return b.f22361a;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f22360a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static i2 valueOf(int i10) {
        return forNumber(i10);
    }
}
