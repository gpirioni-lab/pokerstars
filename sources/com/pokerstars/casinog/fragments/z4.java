package com.pokerstars.casinog.fragments;

import com.pokerstars.mpbba.api.components.WebComponentsEnums;
import java.math.BigInteger;

public final /* synthetic */ class z4 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i5 f24808a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WebComponentsEnums.WebBonusesMode f24809b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ BigInteger f24810c;

    public /* synthetic */ z4(i5 i5Var, WebComponentsEnums.WebBonusesMode webBonusesMode, BigInteger bigInteger) {
        this.f24808a = i5Var;
        this.f24809b = webBonusesMode;
        this.f24810c = bigInteger;
    }

    public final void run() {
        this.f24808a.b1(this.f24809b, this.f24810c);
    }
}
