package com.pokerstars.mpbba.impl.utils;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import kotlin.jvm.functions.Function1;

public final /* synthetic */ class n implements OnCompleteListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function1 f32063a;

    public /* synthetic */ n(Function1 function1) {
        this.f32063a = function1;
    }

    public final void onComplete(Task task) {
        GooglePayApi.checkAvailability$lambda$1(this.f32063a, task);
    }
}
