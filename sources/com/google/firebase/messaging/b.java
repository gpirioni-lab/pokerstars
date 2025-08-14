package com.google.firebase.messaging;

import android.content.Intent;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

public final /* synthetic */ class b implements OnCompleteListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EnhancedIntentService f17848a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Intent f17849b;

    public /* synthetic */ b(EnhancedIntentService enhancedIntentService, Intent intent) {
        this.f17848a = enhancedIntentService;
        this.f17849b = intent;
    }

    public final void onComplete(Task task) {
        this.f17848a.lambda$onStartCommand$1(this.f17849b, task);
    }
}
