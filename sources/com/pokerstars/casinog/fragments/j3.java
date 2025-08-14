package com.pokerstars.casinog.fragments;

import android.widget.FrameLayout;
import com.pokerstars.casinog.views.MfWebView;

public final /* synthetic */ class j3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ l3 f24166a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FrameLayout f24167b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ MfWebView f24168c;

    public /* synthetic */ j3(l3 l3Var, FrameLayout frameLayout, MfWebView mfWebView) {
        this.f24166a = l3Var;
        this.f24167b = frameLayout;
        this.f24168c = mfWebView;
    }

    public final void run() {
        this.f24166a.M0(this.f24167b, this.f24168c);
    }
}
