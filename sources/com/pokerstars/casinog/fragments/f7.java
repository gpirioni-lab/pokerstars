package com.pokerstars.casinog.fragments;

import android.content.DialogInterface;

public final /* synthetic */ class f7 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Runnable f24017a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ j7 f24018b;

    public /* synthetic */ f7(Runnable runnable, j7 j7Var) {
        this.f24017a = runnable;
        this.f24018b = j7Var;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        j7.i1(this.f24017a, this.f24018b, dialogInterface, i10);
    }
}
