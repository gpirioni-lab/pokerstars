package com.google.firebase.heartbeatinfo;

import android.content.Context;
import com.google.firebase.inject.Provider;

public final /* synthetic */ class d implements Provider {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f17832a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f17833b;

    public /* synthetic */ d(Context context, String str) {
        this.f17832a = context;
        this.f17833b = str;
    }

    public final Object get() {
        return DefaultHeartBeatController.lambda$new$2(this.f17832a, this.f17833b);
    }
}
