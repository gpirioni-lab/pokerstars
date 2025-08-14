package com.google.android.play.core.tasks;

import java.util.concurrent.Executor;

public final class TaskExecutors {
    public static final Executor MAIN_THREAD = new zzl();
    static final Executor zza = new zzk();

    private TaskExecutors() {
    }
}
