package com.google.firebase.crashlytics.ndk;

import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;

public final /* synthetic */ class a implements ComponentFactory {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CrashlyticsNdkRegistrar f17823a;

    public /* synthetic */ a(CrashlyticsNdkRegistrar crashlyticsNdkRegistrar) {
        this.f17823a = crashlyticsNdkRegistrar;
    }

    public final Object create(ComponentContainer componentContainer) {
        return this.f17823a.buildCrashlyticsNdk(componentContainer);
    }
}
