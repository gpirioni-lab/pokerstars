package com.google.android.exoplayer2.offline;

import java.io.IOException;

public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DownloadHelper f16808a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ IOException f16809b;

    public /* synthetic */ c(DownloadHelper downloadHelper, IOException iOException) {
        this.f16808a = downloadHelper;
        this.f16809b = iOException;
    }

    public final void run() {
        this.f16808a.lambda$onMediaPreparationFailed$5(this.f16809b);
    }
}
