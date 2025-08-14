package com.google.android.exoplayer2.offline;

import com.google.android.exoplayer2.offline.DownloadService;

public final /* synthetic */ class n implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DownloadService.DownloadManagerHelper f16816a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DownloadService f16817b;

    public /* synthetic */ n(DownloadService.DownloadManagerHelper downloadManagerHelper, DownloadService downloadService) {
        this.f16816a = downloadManagerHelper;
        this.f16817b = downloadService;
    }

    public final void run() {
        this.f16816a.lambda$attachService$0(this.f16817b);
    }
}
