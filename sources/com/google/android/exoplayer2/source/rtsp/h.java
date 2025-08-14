package com.google.android.exoplayer2.source.rtsp;

import com.google.android.exoplayer2.source.rtsp.RtpDataLoadable;
import com.google.android.exoplayer2.source.rtsp.RtspMediaPeriod;

public final /* synthetic */ class h implements RtpDataLoadable.EventListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RtspMediaPeriod.RtpLoadInfo f16934a;

    public /* synthetic */ h(RtspMediaPeriod.RtpLoadInfo rtpLoadInfo) {
        this.f16934a = rtpLoadInfo;
    }

    public final void onTransportReady(String str, RtpDataChannel rtpDataChannel) {
        this.f16934a.lambda$new$0(str, rtpDataChannel);
    }
}
