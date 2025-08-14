package com.google.android.exoplayer2;

import com.google.android.exoplayer2.source.MediaSource;

public final /* synthetic */ class k2 implements MediaSource.MediaSourceCaller {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MediaSourceList f16739a;

    public /* synthetic */ k2(MediaSourceList mediaSourceList) {
        this.f16739a = mediaSourceList;
    }

    public final void onSourceInfoRefreshed(MediaSource mediaSource, Timeline timeline) {
        this.f16739a.lambda$prepareChildSource$0(mediaSource, timeline);
    }
}
