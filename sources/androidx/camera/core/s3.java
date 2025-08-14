package androidx.camera.core;

import android.media.MediaCodec;

public final /* synthetic */ class s3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f2747a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MediaCodec f2748b;

    public /* synthetic */ s3(boolean z10, MediaCodec mediaCodec) {
        this.f2747a = z10;
        this.f2748b = mediaCodec;
    }

    public final void run() {
        v3.S(this.f2747a, this.f2748b);
    }
}
