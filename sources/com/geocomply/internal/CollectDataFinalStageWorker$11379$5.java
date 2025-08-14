package com.geocomply.internal;

import java.util.concurrent.FutureTask;

public final class CollectDataFinalStageWorker$11379$5 implements Runnable {
    private /* synthetic */ FutureTask BuildConfig;

    public CollectDataFinalStageWorker$11379$5(FutureTask futureTask) {
        this.BuildConfig = futureTask;
    }

    public final void run() {
        this.BuildConfig.run();
    }
}
