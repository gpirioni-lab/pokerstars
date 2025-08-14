package com.google.android.exoplayer2.offline;

import com.google.android.exoplayer2.upstream.cache.CacheWriter;

public final /* synthetic */ class p implements CacheWriter.ProgressListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ProgressiveDownloader f16819a;

    public /* synthetic */ p(ProgressiveDownloader progressiveDownloader) {
        this.f16819a = progressiveDownloader;
    }

    public final void onProgress(long j10, long j11, long j12) {
        this.f16819a.onProgress(j10, j11, j12);
    }
}
