package com.google.android.exoplayer2;

import com.google.android.exoplayer2.source.MediaSource;
import com.google.common.collect.ImmutableList;

public final /* synthetic */ class j2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MediaPeriodQueue f16725a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ImmutableList.Builder f16726b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ MediaSource.MediaPeriodId f16727c;

    public /* synthetic */ j2(MediaPeriodQueue mediaPeriodQueue, ImmutableList.Builder builder, MediaSource.MediaPeriodId mediaPeriodId) {
        this.f16725a = mediaPeriodQueue;
        this.f16726b = builder;
        this.f16727c = mediaPeriodId;
    }

    public final void run() {
        this.f16725a.lambda$notifyQueueUpdate$0(this.f16726b, this.f16727c);
    }
}
