package com.google.android.exoplayer2.offline;

import com.google.android.exoplayer2.offline.DownloadService;

public final /* synthetic */ class o implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DownloadService.ForegroundNotificationUpdater f16818a;

    public /* synthetic */ o(DownloadService.ForegroundNotificationUpdater foregroundNotificationUpdater) {
        this.f16818a = foregroundNotificationUpdater;
    }

    public final void run() {
        this.f16818a.update();
    }
}
