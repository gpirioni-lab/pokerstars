package com.pokerstars.mf;

import android.content.DialogInterface;
import com.pokerstars.mf.x8;

public final /* synthetic */ class u8 implements DialogInterface.OnDismissListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ x8 f31729a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ x8.b f31730b;

    public /* synthetic */ u8(x8 x8Var, x8.b bVar) {
        this.f31729a = x8Var;
        this.f31730b = bVar;
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        this.f31729a.n(this.f31730b, dialogInterface);
    }
}
