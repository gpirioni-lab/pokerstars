package com.google.android.exoplayer2.offline;

import android.os.Handler;
import android.os.Message;
import com.google.android.exoplayer2.offline.DownloadHelper;

public final /* synthetic */ class i implements Handler.Callback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DownloadHelper.MediaPreparer f16813a;

    public /* synthetic */ i(DownloadHelper.MediaPreparer mediaPreparer) {
        this.f16813a = mediaPreparer;
    }

    public final boolean handleMessage(Message message) {
        return this.f16813a.handleDownloadHelperCallbackMessage(message);
    }
}
