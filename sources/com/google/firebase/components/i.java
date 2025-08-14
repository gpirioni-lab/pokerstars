package com.google.firebase.components;

import com.google.firebase.inject.Provider;

public final /* synthetic */ class i implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OptionalProvider f17731a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Provider f17732b;

    public /* synthetic */ i(OptionalProvider optionalProvider, Provider provider) {
        this.f17731a = optionalProvider;
        this.f17732b = provider;
    }

    public final void run() {
        this.f17731a.set(this.f17732b);
    }
}
