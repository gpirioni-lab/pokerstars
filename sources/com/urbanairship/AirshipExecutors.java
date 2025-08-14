package com.urbanairship;

import androidx.annotation.NonNull;
import com.urbanairship.util.AirshipThreadFactory;
import com.urbanairship.util.SerialExecutor;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class AirshipExecutors {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private static final ExecutorService f36212a = Executors.newCachedThreadPool(AirshipThreadFactory.DEFAULT_THREAD_FACTORY);

    @NonNull
    public static Executor newSerialExecutor() {
        return new SerialExecutor(f36212a);
    }

    @NonNull
    public static ExecutorService threadPoolExecutor() {
        return f36212a;
    }
}
