package com.google.android.exoplayer2.source.rtsp;

import com.google.android.exoplayer2.source.rtsp.RtspClient;
import java.util.List;

public final /* synthetic */ class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RtspClient.MessageListener f16930a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f16931b;

    public /* synthetic */ d(RtspClient.MessageListener messageListener, List list) {
        this.f16930a = messageListener;
        this.f16931b = list;
    }

    public final void run() {
        this.f16930a.lambda$onRtspMessageReceived$0(this.f16931b);
    }
}
