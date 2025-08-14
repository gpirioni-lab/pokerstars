package com.google.android.play.integrity.internal;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;

public final /* synthetic */ class m implements OnCompleteListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v f17587a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f17588b;

    public /* synthetic */ m(v vVar, TaskCompletionSource taskCompletionSource) {
        this.f17587a = vVar;
        this.f17588b = taskCompletionSource;
    }

    public final void onComplete(Task task) {
        this.f17587a.q(this.f17588b, task);
    }
}
