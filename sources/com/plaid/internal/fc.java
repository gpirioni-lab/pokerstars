package com.plaid.internal;

import com.plaid.link.configuration.PlaidEnvironment;

public final /* synthetic */ class fc {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int[] f22162a;

    static {
        int[] iArr = new int[PlaidEnvironment.values().length];
        iArr[PlaidEnvironment.PRODUCTION.ordinal()] = 1;
        iArr[PlaidEnvironment.DEVELOPMENT.ordinal()] = 2;
        iArr[PlaidEnvironment.SANDBOX.ordinal()] = 3;
        f22162a = iArr;
    }
}
