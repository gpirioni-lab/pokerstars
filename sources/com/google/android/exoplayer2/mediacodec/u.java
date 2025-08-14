package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import android.media.MediaCodec$OnFrameRenderedListener;
import com.google.android.exoplayer2.mediacodec.MediaCodecAdapter;

public final /* synthetic */ class u implements MediaCodec$OnFrameRenderedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SynchronousMediaCodecAdapter f16775a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MediaCodecAdapter.OnFrameRenderedListener f16776b;

    public /* synthetic */ u(SynchronousMediaCodecAdapter synchronousMediaCodecAdapter, MediaCodecAdapter.OnFrameRenderedListener onFrameRenderedListener) {
        this.f16775a = synchronousMediaCodecAdapter;
        this.f16776b = onFrameRenderedListener;
    }

    public final void onFrameRendered(MediaCodec mediaCodec, long j10, long j11) {
        this.f16775a.lambda$setOnFrameRenderedListener$0(this.f16776b, mediaCodec, j10, j11);
    }
}
