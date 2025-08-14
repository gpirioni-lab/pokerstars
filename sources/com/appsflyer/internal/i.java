package com.appsflyer.internal;

import android.app.Activity;

public final /* synthetic */ class i implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AFb1jSDK f8781a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Activity f8782b;

    public /* synthetic */ i(AFb1jSDK aFb1jSDK, Activity activity) {
        this.f8781a = aFb1jSDK;
        this.f8782b = activity;
    }

    public final void run() {
        AFb1jSDK.AFInAppEventType(this.f8781a, this.f8782b);
    }
}
