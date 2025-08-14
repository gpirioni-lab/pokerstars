package com.pokerstars.casinog.fragments;

import com.pokerstars.casinog.fragments.pb;
import com.pokerstars.mpbba.api.Navigator;

public final /* synthetic */ class nb implements Navigator.OnCompletedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ pb.a f24294a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String[] f24295b;

    public /* synthetic */ nb(pb.a aVar, String[] strArr) {
        this.f24294a = aVar;
        this.f24295b = strArr;
    }

    public final void onCompleted(Navigator.ActionResult actionResult) {
        this.f24294a.u(this.f24295b, actionResult);
    }
}
