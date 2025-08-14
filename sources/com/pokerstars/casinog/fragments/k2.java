package com.pokerstars.casinog.fragments;

import android.app.Activity;
import android.location.Location;

public final /* synthetic */ class k2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n2 f24207a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Activity f24208b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Location f24209c;

    public /* synthetic */ k2(n2 n2Var, Activity activity, Location location) {
        this.f24207a = n2Var;
        this.f24208b = activity;
        this.f24209c = location;
    }

    public final void run() {
        this.f24207a.k1(this.f24208b, this.f24209c);
    }
}
