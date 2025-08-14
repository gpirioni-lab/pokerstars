package com.google.android.gms.internal.ads;

import java.util.concurrent.TimeoutException;

final class zzfyz extends TimeoutException {
    /* synthetic */ zzfyz(String str, zzfyy zzfyy) {
        super(str);
    }

    public final synchronized Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
