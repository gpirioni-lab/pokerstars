package com.plaid.internal;

import com.google.protobuf.Internal;

public enum n2 implements Internal.EnumLite {
    SELECTION_LIST_BEHAVIOR_UNKNOWN(0),
    SELECTION_LIST_BEHAVIOR_SINGLE_SELECT(1),
    SELECTION_LIST_BEHAVIOR_SINGLE_SELECT_IMMEDIATE(2),
    SELECTION_LIST_BEHAVIOR_MULTI_SELECT(3),
    SELECTION_LIST_BEHAVIOR_MULTI_SELECT_NO_RESPONSES_REQUIRED(4),
    SELECTION_LIST_BEHAVIOR_NO_SELECTION(5),
    UNRECOGNIZED(-1);
    
    public static final int SELECTION_LIST_BEHAVIOR_MULTI_SELECT_NO_RESPONSES_REQUIRED_VALUE = 4;
    public static final int SELECTION_LIST_BEHAVIOR_MULTI_SELECT_VALUE = 3;
    public static final int SELECTION_LIST_BEHAVIOR_NO_SELECTION_VALUE = 5;
    public static final int SELECTION_LIST_BEHAVIOR_SINGLE_SELECT_IMMEDIATE_VALUE = 2;
    public static final int SELECTION_LIST_BEHAVIOR_SINGLE_SELECT_VALUE = 1;
    public static final int SELECTION_LIST_BEHAVIOR_UNKNOWN_VALUE = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final Internal.EnumLiteMap<n2> f22876b = null;

    /* renamed from: a  reason: collision with root package name */
    public final int f22878a;

    public class a implements Internal.EnumLiteMap<n2> {
        public Internal.EnumLite findValueByNumber(int i10) {
            return n2.forNumber(i10);
        }
    }

    public static final class b implements Internal.EnumVerifier {

        /* renamed from: a  reason: collision with root package name */
        public static final Internal.EnumVerifier f22879a = null;

        static {
            f22879a = new b();
        }

        public boolean isInRange(int i10) {
            return n2.forNumber(i10) != null;
        }
    }

    /* access modifiers changed from: public */
    static {
        f22876b = new a();
    }

    /* access modifiers changed from: public */
    n2(int i10) {
        this.f22878a = i10;
    }

    public static n2 forNumber(int i10) {
        if (i10 == 0) {
            return SELECTION_LIST_BEHAVIOR_UNKNOWN;
        }
        if (i10 == 1) {
            return SELECTION_LIST_BEHAVIOR_SINGLE_SELECT;
        }
        if (i10 == 2) {
            return SELECTION_LIST_BEHAVIOR_SINGLE_SELECT_IMMEDIATE;
        }
        if (i10 == 3) {
            return SELECTION_LIST_BEHAVIOR_MULTI_SELECT;
        }
        if (i10 == 4) {
            return SELECTION_LIST_BEHAVIOR_MULTI_SELECT_NO_RESPONSES_REQUIRED;
        }
        if (i10 != 5) {
            return null;
        }
        return SELECTION_LIST_BEHAVIOR_NO_SELECTION;
    }

    public static Internal.EnumLiteMap<n2> internalGetValueMap() {
        return f22876b;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return b.f22879a;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f22878a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static n2 valueOf(int i10) {
        return forNumber(i10);
    }
}
