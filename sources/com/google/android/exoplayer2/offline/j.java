package com.google.android.exoplayer2.offline;

import android.os.Handler;
import android.os.Message;

public final /* synthetic */ class j implements Handler.Callback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DownloadManager f16814a;

    public /* synthetic */ j(DownloadManager downloadManager) {
        this.f16814a = downloadManager;
    }

    public final boolean handleMessage(Message message) {
        return this.f16814a.handleMainMessage(message);
    }
}
