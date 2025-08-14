package com.google.android.play.core.tasks;

public class RuntimeExecutionException extends zzj {
    public RuntimeExecutionException(Throwable th2) {
        super(th2);
    }

    public final int getErrorCode() {
        return -100;
    }
}
