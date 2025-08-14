package com.pokerstars.casinog.fragments;

import com.pokerstars.mpbba.api.components.WebComponentsEnums;
import java.math.BigInteger;

public final /* synthetic */ class l4 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WebComponentsEnums.WebBonusesMode f24241a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BigInteger f24242b;

    public /* synthetic */ l4(WebComponentsEnums.WebBonusesMode webBonusesMode, BigInteger bigInteger) {
        this.f24241a = webBonusesMode;
        this.f24242b = bigInteger;
    }

    public final void run() {
        i5.o0(this.f24241a, this.f24242b);
    }
}
