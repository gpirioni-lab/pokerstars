package com.appsflyer.internal;

import java.util.TimerTask;

public final class AFd1wSDK extends TimerTask {
    private final Thread AFInAppEventType;

    public AFd1wSDK(Thread thread) {
        this.AFInAppEventType = thread;
    }

    public final void run() {
        this.AFInAppEventType.interrupt();
    }
}
