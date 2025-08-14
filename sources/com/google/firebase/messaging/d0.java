package com.google.firebase.messaging;

import android.content.Context;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;

public final /* synthetic */ class d0 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f17858a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ScheduledExecutorService f17859b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ FirebaseMessaging f17860c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Metadata f17861d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ GmsRpc f17862e;

    public /* synthetic */ d0(Context context, ScheduledExecutorService scheduledExecutorService, FirebaseMessaging firebaseMessaging, Metadata metadata, GmsRpc gmsRpc) {
        this.f17858a = context;
        this.f17859b = scheduledExecutorService;
        this.f17860c = firebaseMessaging;
        this.f17861d = metadata;
        this.f17862e = gmsRpc;
    }

    public final Object call() {
        return TopicsSubscriber.lambda$createInstance$0(this.f17858a, this.f17859b, this.f17860c, this.f17861d, this.f17862e);
    }
}
