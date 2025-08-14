package com.google.android.exoplayer2.source.rtsp;

public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RtpDataLoadable f16927a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f16928b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ RtpDataChannel f16929c;

    public /* synthetic */ b(RtpDataLoadable rtpDataLoadable, String str, RtpDataChannel rtpDataChannel) {
        this.f16927a = rtpDataLoadable;
        this.f16928b = str;
        this.f16929c = rtpDataChannel;
    }

    public final void run() {
        this.f16927a.lambda$load$0(this.f16928b, this.f16929c);
    }
}
