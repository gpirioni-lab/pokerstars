package com.plaid.internal;

import androidx.lifecycle.e0;
import kotlin.jvm.functions.Function1;

public final class k7<T> implements e0<T> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function1 f22631a;

    public k7(Function1 function1) {
        this.f22631a = function1;
    }

    public final void onChanged(T t10) {
        this.f22631a.invoke(t10);
    }
}
