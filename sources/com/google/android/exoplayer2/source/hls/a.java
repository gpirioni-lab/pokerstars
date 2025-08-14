package com.google.android.exoplayer2.source.hls;

import com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper;

public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ HlsSampleStreamWrapper.Callback f16903a;

    public /* synthetic */ a(HlsSampleStreamWrapper.Callback callback) {
        this.f16903a = callback;
    }

    public final void run() {
        this.f16903a.onPrepared();
    }
}
