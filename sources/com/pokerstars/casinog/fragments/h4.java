package com.pokerstars.casinog.fragments;

import java.math.BigInteger;

public final /* synthetic */ class h4 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i5 f24094a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BigInteger f24095b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f24096c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ long f24097d;

    public /* synthetic */ h4(i5 i5Var, BigInteger bigInteger, long j10, long j11) {
        this.f24094a = i5Var;
        this.f24095b = bigInteger;
        this.f24096c = j10;
        this.f24097d = j11;
    }

    public final void run() {
        this.f24094a.F0(this.f24095b, this.f24096c, this.f24097d);
    }
}
