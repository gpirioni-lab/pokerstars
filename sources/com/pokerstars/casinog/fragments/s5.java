package com.pokerstars.casinog.fragments;

import com.google.gson.JsonObject;
import com.pokerstars.casinog.fragments.r5;

public final /* synthetic */ class s5 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r5.b f24472a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ JsonObject f24473b;

    public /* synthetic */ s5(r5.b bVar, JsonObject jsonObject) {
        this.f24472a = bVar;
        this.f24473b = jsonObject;
    }

    public final void run() {
        r5.b.F(this.f24472a, this.f24473b);
    }
}
