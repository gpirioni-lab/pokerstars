package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.extractor.SeekMap;

public final /* synthetic */ class x implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ProgressiveMediaPeriod f16951a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SeekMap f16952b;

    public /* synthetic */ x(ProgressiveMediaPeriod progressiveMediaPeriod, SeekMap seekMap) {
        this.f16951a = progressiveMediaPeriod;
        this.f16952b = seekMap;
    }

    public final void run() {
        this.f16951a.lambda$seekMap$1(this.f16952b);
    }
}
