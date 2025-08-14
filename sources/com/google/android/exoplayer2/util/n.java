package com.google.android.exoplayer2.util;

import java.util.concurrent.ThreadFactory;

public final /* synthetic */ class n implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f17040a;

    public /* synthetic */ n(String str) {
        this.f17040a = str;
    }

    public final Thread newThread(Runnable runnable) {
        return Util.lambda$newSingleThreadExecutor$3(this.f17040a, runnable);
    }
}
