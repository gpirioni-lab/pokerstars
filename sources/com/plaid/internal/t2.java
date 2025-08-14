package com.plaid.internal;

import com.google.protobuf.Internal;

public enum t2 implements Internal.EnumLite {
    TEXT_INPUT_TYPE_UNKNOWN(0),
    TEXT_INPUT_TYPE_TEXT(1),
    TEXT_INPUT_TYPE_NUMERIC(2),
    TEXT_INPUT_TYPE_CURRENCY(3),
    TEXT_INPUT_TYPE_MICRODEPOSIT(4),
    TEXT_INPUT_TYPE_EMAIL(5),
    TEXT_INPUT_TYPE_DATE(6),
    TEXT_INPUT_TYPE_TELEPHONE(7),
    UNRECOGNIZED(-1);
    
    public static final int TEXT_INPUT_TYPE_CURRENCY_VALUE = 3;
    public static final int TEXT_INPUT_TYPE_DATE_VALUE = 6;
    public static final int TEXT_INPUT_TYPE_EMAIL_VALUE = 5;
    public static final int TEXT_INPUT_TYPE_MICRODEPOSIT_VALUE = 4;
    public static final int TEXT_INPUT_TYPE_NUMERIC_VALUE = 2;
    public static final int TEXT_INPUT_TYPE_TELEPHONE_VALUE = 7;
    public static final int TEXT_INPUT_TYPE_TEXT_VALUE = 1;
    public static final int TEXT_INPUT_TYPE_UNKNOWN_VALUE = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final Internal.EnumLiteMap<t2> f23293b = null;

    /* renamed from: a  reason: collision with root package name */
    public final int f23295a;

    public class a implements Internal.EnumLiteMap<t2> {
        public Internal.EnumLite findValueByNumber(int i10) {
            return t2.forNumber(i10);
        }
    }

    public static final class b implements Internal.EnumVerifier {

        /* renamed from: a  reason: collision with root package name */
        public static final Internal.EnumVerifier f23296a = null;

        static {
            f23296a = new b();
        }

        public boolean isInRange(int i10) {
            return t2.forNumber(i10) != null;
        }
    }

    /* access modifiers changed from: public */
    static {
        f23293b = new a();
    }

    /* access modifiers changed from: public */
    t2(int i10) {
        this.f23295a = i10;
    }

    public static t2 forNumber(int i10) {
        switch (i10) {
            case 0:
                return TEXT_INPUT_TYPE_UNKNOWN;
            case 1:
                return TEXT_INPUT_TYPE_TEXT;
            case 2:
                return TEXT_INPUT_TYPE_NUMERIC;
            case 3:
                return TEXT_INPUT_TYPE_CURRENCY;
            case 4:
                return TEXT_INPUT_TYPE_MICRODEPOSIT;
            case 5:
                return TEXT_INPUT_TYPE_EMAIL;
            case 6:
                return TEXT_INPUT_TYPE_DATE;
            case 7:
                return TEXT_INPUT_TYPE_TELEPHONE;
            default:
                return null;
        }
    }

    public static Internal.EnumLiteMap<t2> internalGetValueMap() {
        return f23293b;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return b.f23296a;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f23295a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static t2 valueOf(int i10) {
        return forNumber(i10);
    }
}
