package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import android.media.MediaCodec$OnFrameRenderedListener;
import com.google.android.exoplayer2.mediacodec.MediaCodecAdapter;

public final /* synthetic */ class d implements MediaCodec$OnFrameRenderedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AsynchronousMediaCodecAdapter f16768a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MediaCodecAdapter.OnFrameRenderedListener f16769b;

    public /* synthetic */ d(AsynchronousMediaCodecAdapter asynchronousMediaCodecAdapter, MediaCodecAdapter.OnFrameRenderedListener onFrameRenderedListener) {
        this.f16768a = asynchronousMediaCodecAdapter;
        this.f16769b = onFrameRenderedListener;
    }

    public final void onFrameRendered(MediaCodec mediaCodec, long j10, long j11) {
        this.f16768a.lambda$setOnFrameRenderedListener$0(this.f16769b, mediaCodec, j10, j11);
    }
}
