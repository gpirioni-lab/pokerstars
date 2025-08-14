package com.google.firebase.crashlytics.ndk;

import com.google.firebase.crashlytics.internal.model.StaticSessionData;
import com.google.firebase.crashlytics.ndk.FirebaseCrashlyticsNdk;

public final /* synthetic */ class b implements FirebaseCrashlyticsNdk.SignalHandlerInstaller {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FirebaseCrashlyticsNdk f17824a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f17825b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f17826c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ long f17827d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ StaticSessionData f17828e;

    public /* synthetic */ b(FirebaseCrashlyticsNdk firebaseCrashlyticsNdk, String str, String str2, long j10, StaticSessionData staticSessionData) {
        this.f17824a = firebaseCrashlyticsNdk;
        this.f17825b = str;
        this.f17826c = str2;
        this.f17827d = j10;
        this.f17828e = staticSessionData;
    }

    public final void installHandler() {
        this.f17824a.lambda$prepareNativeSession$0(this.f17825b, this.f17826c, this.f17827d, this.f17828e);
    }
}
