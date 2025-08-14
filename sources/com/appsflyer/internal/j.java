package com.appsflyer.internal;

import android.app.Activity;

public final /* synthetic */ class j implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AFb1jSDK f8783a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Activity f8784b;

    public /* synthetic */ j(AFb1jSDK aFb1jSDK, Activity activity) {
        this.f8783a = aFb1jSDK;
        this.f8784b = activity;
    }

    public final void run() {
        AFb1jSDK.AFKeystoreWrapper(this.f8783a, this.f8784b);
    }
}
