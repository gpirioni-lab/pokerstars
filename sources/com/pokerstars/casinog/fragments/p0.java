package com.pokerstars.casinog.fragments;

import ae.c1;
import androidx.recyclerview.widget.RecyclerView;

public final /* synthetic */ class p0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RecyclerView f24331a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ y0 f24332b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ c1 f24333c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f24334d;

    public /* synthetic */ p0(RecyclerView recyclerView, y0 y0Var, c1 c1Var, int i10) {
        this.f24331a = recyclerView;
        this.f24332b = y0Var;
        this.f24333c = c1Var;
        this.f24334d = i10;
    }

    public final void run() {
        y0.f1(this.f24331a, this.f24332b, this.f24333c, this.f24334d);
    }
}
