package com.pokerstars.casinog.fragments;

import android.webkit.ValueCallback;
import com.pokerstars.casinog.fragments.yc;
import com.pokerstars.mf.MfRAMService;

public final /* synthetic */ class bd implements ValueCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ yc.d f23887a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MfRAMService f23888b;

    public /* synthetic */ bd(yc.d dVar, MfRAMService mfRAMService) {
        this.f23887a = dVar;
        this.f23888b = mfRAMService;
    }

    public final void onReceiveValue(Object obj) {
        this.f23887a.O(this.f23888b, (String) obj);
    }
}
