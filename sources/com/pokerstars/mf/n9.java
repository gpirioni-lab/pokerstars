package com.pokerstars.mf;

import android.view.View;
import android.view.ViewGroup;

public final /* synthetic */ class n9 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ o9 f31421a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ViewGroup f31422b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ View f31423c;

    public /* synthetic */ n9(o9 o9Var, ViewGroup viewGroup, View view) {
        this.f31421a = o9Var;
        this.f31422b = viewGroup;
        this.f31423c = view;
    }

    public final void run() {
        this.f31421a.s(this.f31422b, this.f31423c);
    }
}
