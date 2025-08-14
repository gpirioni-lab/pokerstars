package com.google.firebase.crashlytics.internal;

import com.google.firebase.crashlytics.internal.model.StaticSessionData;
import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;

public final /* synthetic */ class b implements Deferred.DeferredHandler {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f17796a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f17797b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f17798c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ StaticSessionData f17799d;

    public /* synthetic */ b(String str, String str2, long j10, StaticSessionData staticSessionData) {
        this.f17796a = str;
        this.f17797b = str2;
        this.f17798c = j10;
        this.f17799d = staticSessionData;
    }

    public final void handle(Provider provider) {
        ((CrashlyticsNativeComponent) provider.get()).prepareNativeSession(this.f17796a, this.f17797b, this.f17798c, this.f17799d);
    }
}
