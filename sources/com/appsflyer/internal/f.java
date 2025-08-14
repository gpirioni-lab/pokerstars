package com.appsflyer.internal;

import android.content.Context;
import android.content.Intent;

public final /* synthetic */ class f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AFa1bSDK f8775a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f8776b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Intent f8777c;

    public /* synthetic */ f(AFa1bSDK aFa1bSDK, Context context, Intent intent) {
        this.f8775a = aFa1bSDK;
        this.f8776b = context;
        this.f8777c = intent;
    }

    public final void run() {
        this.f8775a.AFInAppEventType(this.f8776b, this.f8777c);
    }
}
