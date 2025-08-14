package com.pokerstars.mf;

import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYRWebTokenType;
import kotlin.jvm.functions.Function0;

public final /* synthetic */ class i6 implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PYRWebTokenType f31230a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Error f31231b;

    public /* synthetic */ i6(PYRWebTokenType pYRWebTokenType, Error error) {
        this.f31230a = pYRWebTokenType;
        this.f31231b = error;
    }

    public final Object invoke() {
        return String.format("onWebTokenError - token: %s, error: %s", new Object[]{this.f31230a.name(), this.f31231b.getErrStr()});
    }
}
