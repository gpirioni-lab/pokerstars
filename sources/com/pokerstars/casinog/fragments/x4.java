package com.pokerstars.casinog.fragments;

import com.pokerstars.mpbba.api.components.WebComponentsEnums;
import java.math.BigInteger;

public final /* synthetic */ class x4 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i5 f24705a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WebComponentsEnums.WebBonusesMode f24706b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ BigInteger f24707c;

    public /* synthetic */ x4(i5 i5Var, WebComponentsEnums.WebBonusesMode webBonusesMode, BigInteger bigInteger) {
        this.f24705a = i5Var;
        this.f24706b = webBonusesMode;
        this.f24707c = bigInteger;
    }

    public final void run() {
        this.f24705a.n0(this.f24706b, this.f24707c);
    }
}
