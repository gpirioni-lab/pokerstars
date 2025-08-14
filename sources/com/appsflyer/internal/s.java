package com.appsflyer.internal;

import android.hardware.SensorEvent;

public final /* synthetic */ class s implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AFf1fSDK f8792a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SensorEvent f8793b;

    public /* synthetic */ s(AFf1fSDK aFf1fSDK, SensorEvent sensorEvent) {
        this.f8792a = aFf1fSDK;
        this.f8793b = sensorEvent;
    }

    public final void run() {
        this.f8792a.AFKeystoreWrapper(this.f8793b);
    }
}
