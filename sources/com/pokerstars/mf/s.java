package com.pokerstars.mf;

import androidx.biometric.BiometricPrompt;

public final /* synthetic */ class s implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ t f31628a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.s f31629b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ BiometricPrompt.a f31630c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ BiometricPrompt.c f31631d;

    public /* synthetic */ s(t tVar, androidx.fragment.app.s sVar, BiometricPrompt.a aVar, BiometricPrompt.c cVar) {
        this.f31628a = tVar;
        this.f31629b = sVar;
        this.f31630c = aVar;
        this.f31631d = cVar;
    }

    public final void run() {
        t.J(this.f31628a, this.f31629b, this.f31630c, this.f31631d);
    }
}
