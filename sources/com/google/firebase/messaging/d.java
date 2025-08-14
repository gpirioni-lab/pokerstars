package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;

public final /* synthetic */ class d implements Continuation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f17855a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Intent f17856b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f17857c;

    public /* synthetic */ d(Context context, Intent intent, boolean z10) {
        this.f17855a = context;
        this.f17856b = intent;
        this.f17857c = z10;
    }

    public final Object then(Task task) {
        return FcmBroadcastProcessor.lambda$startMessagingService$2(this.f17855a, this.f17856b, this.f17857c, task);
    }
}
