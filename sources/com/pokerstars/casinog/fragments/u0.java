package com.pokerstars.casinog.fragments;

import ae.c1;
import androidx.recyclerview.widget.RecyclerView;

public final /* synthetic */ class u0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ y0 f24556a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RecyclerView f24557b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ c1 f24558c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f24559d;

    public /* synthetic */ u0(y0 y0Var, RecyclerView recyclerView, c1 c1Var, int i10) {
        this.f24556a = y0Var;
        this.f24557b = recyclerView;
        this.f24558c = c1Var;
        this.f24559d = i10;
    }

    public final void run() {
        y0.g1(this.f24556a, this.f24557b, this.f24558c, this.f24559d);
    }
}
