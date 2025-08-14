package com.pokerstars.casinog.fragments;

import androidx.fragment.app.Fragment;
import com.pokerstars.mf.g3;
import com.pokerstars.mpbba.api.Navigator;

public final /* synthetic */ class c5 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Fragment f23897a;

    public /* synthetic */ c5(Fragment fragment) {
        this.f23897a = fragment;
    }

    public final void run() {
        g3.z(this.f23897a, g3.m(), Navigator.AnimationType.FADE_IN_OUT, (Navigator.OnCompletedListener) null);
    }
}
