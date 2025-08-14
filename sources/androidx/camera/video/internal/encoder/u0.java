package androidx.camera.video.internal.encoder;

import android.media.MediaCodec;
import androidx.camera.video.internal.encoder.f0;

public final /* synthetic */ class u0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f0.f f3047a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MediaCodec.BufferInfo f3048b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ MediaCodec f3049c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f3050d;

    public /* synthetic */ u0(f0.f fVar, MediaCodec.BufferInfo bufferInfo, MediaCodec mediaCodec, int i10) {
        this.f3047a = fVar;
        this.f3048b = bufferInfo;
        this.f3049c = mediaCodec;
        this.f3050d = i10;
    }

    public final void run() {
        this.f3047a.m(this.f3048b, this.f3049c, this.f3050d);
    }
}
