package com.pokerstars.mpbba.impl;

public final /* synthetic */ class k implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PlatformApplicationImpl f32037a;

    public /* synthetic */ k(PlatformApplicationImpl platformApplicationImpl) {
        this.f32037a = platformApplicationImpl;
    }

    public final void run() {
        this.f32037a.onNavigatorRestart();
    }
}
