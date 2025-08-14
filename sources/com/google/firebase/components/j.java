package com.google.firebase.components;

import com.google.firebase.inject.Provider;

public final /* synthetic */ class j implements Provider {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ComponentRuntime f17733a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Component f17734b;

    public /* synthetic */ j(ComponentRuntime componentRuntime, Component component) {
        this.f17733a = componentRuntime;
        this.f17734b = component;
    }

    public final Object get() {
        return this.f17733a.lambda$discoverComponents$0(this.f17734b);
    }
}
