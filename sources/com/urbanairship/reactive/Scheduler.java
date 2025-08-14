package com.urbanairship.reactive;

import androidx.annotation.NonNull;

public interface Scheduler {
    @NonNull
    Subscription schedule(long j10, @NonNull Runnable runnable);

    @NonNull
    Subscription schedule(@NonNull Runnable runnable);
}
