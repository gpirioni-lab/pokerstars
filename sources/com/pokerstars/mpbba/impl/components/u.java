package com.pokerstars.mpbba.impl.components;

import android.content.DialogInterface;

public final /* synthetic */ class u implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MessageBoxFragmentImpl f32021a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f32022b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f32023c;

    public /* synthetic */ u(MessageBoxFragmentImpl messageBoxFragmentImpl, Runnable runnable, String str) {
        this.f32021a = messageBoxFragmentImpl;
        this.f32022b = runnable;
        this.f32023c = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f32021a.lambda$getAlertScreenOnClickListener$0(this.f32022b, this.f32023c, dialogInterface, i10);
    }
}
