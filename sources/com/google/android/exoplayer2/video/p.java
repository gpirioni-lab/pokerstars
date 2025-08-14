package com.google.android.exoplayer2.video;

import com.google.android.exoplayer2.video.VideoRendererEventListener;

public final /* synthetic */ class p implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VideoRendererEventListener.EventDispatcher f17082a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f17083b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f17084c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ long f17085d;

    public /* synthetic */ p(VideoRendererEventListener.EventDispatcher eventDispatcher, String str, long j10, long j11) {
        this.f17082a = eventDispatcher;
        this.f17083b = str;
        this.f17084c = j10;
        this.f17085d = j11;
    }

    public final void run() {
        this.f17082a.lambda$decoderInitialized$1(this.f17083b, this.f17084c, this.f17085d);
    }
}
