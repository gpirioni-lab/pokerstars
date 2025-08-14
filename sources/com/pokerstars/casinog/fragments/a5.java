package com.pokerstars.casinog.fragments;

import com.pokerstars.mpbba.api.components.WebComponentsEnums;
import java.math.BigInteger;

public final /* synthetic */ class a5 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i5 f23850a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WebComponentsEnums.WebBonusesMode f23851b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ BigInteger f23852c;

    public /* synthetic */ a5(i5 i5Var, WebComponentsEnums.WebBonusesMode webBonusesMode, BigInteger bigInteger) {
        this.f23850a = i5Var;
        this.f23851b = webBonusesMode;
        this.f23852c = bigInteger;
    }

    public final void run() {
        this.f23850a.c1(this.f23851b, this.f23852c);
    }
}
