package com.geocomply.internal;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

public interface BaseFinalStageWorker {
    ExecutorService BuildConfig();

    ExecutorService CancelReason();

    Executor values();
}
