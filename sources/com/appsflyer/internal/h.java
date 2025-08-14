package com.appsflyer.internal;

import android.app.Activity;

public final /* synthetic */ class h implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AFb1jSDK f8779a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Activity f8780b;

    public /* synthetic */ h(AFb1jSDK aFb1jSDK, Activity activity) {
        this.f8779a = aFb1jSDK;
        this.f8780b = activity;
    }

    public final void run() {
        AFb1jSDK.values(this.f8779a, this.f8780b);
    }
}
