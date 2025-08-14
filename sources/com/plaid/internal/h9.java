package com.plaid.internal;

import org.jetbrains.annotations.NotNull;

public enum h9 {
    ASSERT,
    DEBUG,
    ERROR,
    INFO,
    VERBOSE,
    WARN;
    
    @NotNull
    public static final a Companion = null;

    public static final class a {

        /* renamed from: com.plaid.internal.h9$a$a  reason: collision with other inner class name */
        public /* synthetic */ class C0328a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f22247a = null;

            static {
                int[] iArr = new int[h9.values().length];
                iArr[h9.ASSERT.ordinal()] = 1;
                iArr[h9.DEBUG.ordinal()] = 2;
                iArr[h9.ERROR.ordinal()] = 3;
                iArr[h9.INFO.ordinal()] = 4;
                iArr[h9.VERBOSE.ordinal()] = 5;
                iArr[h9.WARN.ordinal()] = 6;
                f22247a = iArr;
            }
        }
    }

    /* access modifiers changed from: public */
    static {
        Companion = new a();
    }
}
