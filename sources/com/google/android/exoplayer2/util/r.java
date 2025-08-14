package com.google.android.exoplayer2.util;

import java.util.concurrent.ThreadFactory;

public final /* synthetic */ class r implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f17049a;

    public /* synthetic */ r(String str) {
        this.f17049a = str;
    }

    public final Thread newThread(Runnable runnable) {
        return Util.lambda$newSingleThreadScheduledExecutor$4(this.f17049a, runnable);
    }
}
