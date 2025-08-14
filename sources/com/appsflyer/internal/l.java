package com.appsflyer.internal;

public final /* synthetic */ class l implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AFc1wSDK f8785a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Throwable f8786b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f8787c;

    public /* synthetic */ l(AFc1wSDK aFc1wSDK, Throwable th2, String str) {
        this.f8785a = aFc1wSDK;
        this.f8786b = th2;
        this.f8787c = str;
    }

    public final void run() {
        AFc1wSDK.values(this.f8785a, this.f8786b, this.f8787c);
    }
}
