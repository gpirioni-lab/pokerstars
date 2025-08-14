package com.google.android.exoplayer2.offline;

import com.google.android.exoplayer2.offline.DownloadHelper;

public final /* synthetic */ class h implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DownloadHelper f16811a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DownloadHelper.Callback f16812b;

    public /* synthetic */ h(DownloadHelper downloadHelper, DownloadHelper.Callback callback) {
        this.f16811a = downloadHelper;
        this.f16812b = callback;
    }

    public final void run() {
        this.f16811a.lambda$prepare$3(this.f16812b);
    }
}
