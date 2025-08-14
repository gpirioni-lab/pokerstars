package com.google.android.exoplayer2.offline;

import com.google.android.exoplayer2.scheduler.RequirementsWatcher;

public final /* synthetic */ class k implements RequirementsWatcher.Listener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DownloadManager f16815a;

    public /* synthetic */ k(DownloadManager downloadManager) {
        this.f16815a = downloadManager;
    }

    public final void onRequirementsStateChanged(RequirementsWatcher requirementsWatcher, int i10) {
        this.f16815a.onRequirementsStateChanged(requirementsWatcher, i10);
    }
}
