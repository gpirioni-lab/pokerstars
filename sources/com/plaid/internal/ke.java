package com.plaid.internal;

import android.webkit.JavascriptInterface;
import androidx.lifecycle.v0;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import ln.o0;
import ln.y1;
import org.jetbrains.annotations.NotNull;

public final class ke {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final s1 f22650a;

    public ke(@NotNull s1 s1Var) {
        this.f22650a = s1Var;
    }

    @JavascriptInterface
    public final void onRecaptchaComplete(@NotNull String str) {
        s1 s1Var = this.f22650a;
        s1Var.getClass();
        y1 unused = k.d(v0.a(s1Var), (CoroutineContext) null, (o0) null, new t1(s1Var, str, (d<? super t1>) null), 3, (Object) null);
    }
}
