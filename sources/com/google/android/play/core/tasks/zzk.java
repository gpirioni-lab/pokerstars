package com.google.android.play.core.tasks;

import java.util.concurrent.Executor;

final class zzk implements Executor {
    zzk() {
    }

    public final void execute(Runnable runnable) {
        runnable.run();
    }
}
