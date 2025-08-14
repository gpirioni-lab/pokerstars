package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import java.util.concurrent.Callable;

public final /* synthetic */ class c implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f17852a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Intent f17853b;

    public /* synthetic */ c(Context context, Intent intent) {
        this.f17852a = context;
        this.f17853b = intent;
    }

    public final Object call() {
        return Integer.valueOf(ServiceStarter.getInstance().startMessagingService(this.f17852a, this.f17853b));
    }
}
