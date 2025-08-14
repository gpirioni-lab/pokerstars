package com.google.android.exoplayer2.source.rtsp;

import com.google.android.exoplayer2.source.rtsp.RtspMessageChannel;
import java.util.List;

public final /* synthetic */ class j implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RtspMessageChannel.Sender f16935a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ byte[] f16936b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ List f16937c;

    public /* synthetic */ j(RtspMessageChannel.Sender sender, byte[] bArr, List list) {
        this.f16935a = sender;
        this.f16936b = bArr;
        this.f16937c = list;
    }

    public final void run() {
        this.f16935a.lambda$send$0(this.f16936b, this.f16937c);
    }
}
