package com.plaid.internal;

import com.google.protobuf.Internal;

public enum m2 implements Internal.EnumLite {
    SEARCH_BEHAVIOR_UNKNOWN(0),
    SEARCH_BEHAVIOR_FILTER_INITIAL_ITEMS(1),
    SEARCH_BEHAVIOR_PANE_SEARCH_API(2),
    SEARCH_BEHAVIOR_WORKFLOW_SEARCH_ENDPOINT(3),
    UNRECOGNIZED(-1);
    
    public static final int SEARCH_BEHAVIOR_FILTER_INITIAL_ITEMS_VALUE = 1;
    public static final int SEARCH_BEHAVIOR_PANE_SEARCH_API_VALUE = 2;
    public static final int SEARCH_BEHAVIOR_UNKNOWN_VALUE = 0;
    public static final int SEARCH_BEHAVIOR_WORKFLOW_SEARCH_ENDPOINT_VALUE = 3;

    /* renamed from: b  reason: collision with root package name */
    public static final Internal.EnumLiteMap<m2> f22798b = null;

    /* renamed from: a  reason: collision with root package name */
    public final int f22800a;

    public class a implements Internal.EnumLiteMap<m2> {
        public Internal.EnumLite findValueByNumber(int i10) {
            return m2.forNumber(i10);
        }
    }

    public static final class b implements Internal.EnumVerifier {

        /* renamed from: a  reason: collision with root package name */
        public static final Internal.EnumVerifier f22801a = null;

        static {
            f22801a = new b();
        }

        public boolean isInRange(int i10) {
            return m2.forNumber(i10) != null;
        }
    }

    /* access modifiers changed from: public */
    static {
        f22798b = new a();
    }

    /* access modifiers changed from: public */
    m2(int i10) {
        this.f22800a = i10;
    }

    public static m2 forNumber(int i10) {
        if (i10 == 0) {
            return SEARCH_BEHAVIOR_UNKNOWN;
        }
        if (i10 == 1) {
            return SEARCH_BEHAVIOR_FILTER_INITIAL_ITEMS;
        }
        if (i10 == 2) {
            return SEARCH_BEHAVIOR_PANE_SEARCH_API;
        }
        if (i10 != 3) {
            return null;
        }
        return SEARCH_BEHAVIOR_WORKFLOW_SEARCH_ENDPOINT;
    }

    public static Internal.EnumLiteMap<m2> internalGetValueMap() {
        return f22798b;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return b.f22801a;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f22800a;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static m2 valueOf(int i10) {
        return forNumber(i10);
    }
}
