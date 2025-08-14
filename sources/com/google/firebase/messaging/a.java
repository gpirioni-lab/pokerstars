package com.google.firebase.messaging;

import android.content.Intent;
import com.google.android.gms.tasks.TaskCompletionSource;

public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EnhancedIntentService f17842a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Intent f17843b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f17844c;

    public /* synthetic */ a(EnhancedIntentService enhancedIntentService, Intent intent, TaskCompletionSource taskCompletionSource) {
        this.f17842a = enhancedIntentService;
        this.f17843b = intent;
        this.f17844c = taskCompletionSource;
    }

    public final void run() {
        this.f17842a.lambda$processIntent$0(this.f17843b, this.f17844c);
    }
}
