package com.pokerstars.mpbba.impl.components;

public final /* synthetic */ class w implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MessageBoxFragmentImpl f32025a;

    public /* synthetic */ w(MessageBoxFragmentImpl messageBoxFragmentImpl) {
        this.f32025a = messageBoxFragmentImpl;
    }

    public final void run() {
        this.f32025a.dismissAllowingStateLoss();
    }
}
