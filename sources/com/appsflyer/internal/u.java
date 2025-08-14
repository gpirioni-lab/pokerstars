package com.appsflyer.internal;

import android.content.Context;
import com.android.installreferrer.api.InstallReferrerClient;
import com.appsflyer.internal.AFf1lSDK;

public final /* synthetic */ class u implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AFf1lSDK.AnonymousClass4 f8794a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ InstallReferrerClient f8795b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Context f8796c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f8797d;

    public /* synthetic */ u(AFf1lSDK.AnonymousClass4 r12, InstallReferrerClient installReferrerClient, Context context, int i10) {
        this.f8794a = r12;
        this.f8795b = installReferrerClient;
        this.f8796c = context;
        this.f8797d = i10;
    }

    public final void run() {
        this.f8794a.lambda$onInstallReferrerSetupFinished$0(this.f8795b, this.f8796c, this.f8797d);
    }
}
