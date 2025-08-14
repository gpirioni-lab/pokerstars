package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.MediaSource;

public final /* synthetic */ class a implements MediaSource.MediaSourceCaller {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CompositeMediaSource f16869a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f16870b;

    public /* synthetic */ a(CompositeMediaSource compositeMediaSource, Object obj) {
        this.f16869a = compositeMediaSource;
        this.f16870b = obj;
    }

    public final void onSourceInfoRefreshed(MediaSource mediaSource, Timeline timeline) {
        this.f16869a.lambda$prepareChildSource$0(this.f16870b, mediaSource, timeline);
    }
}
