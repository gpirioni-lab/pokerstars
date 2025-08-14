package androidx.camera.video.internal.encoder;

import android.media.MediaCodec;
import androidx.camera.video.internal.encoder.f0;

public final /* synthetic */ class s0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f0.f f3040a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MediaCodec.CodecException f3041b;

    public /* synthetic */ s0(f0.f fVar, MediaCodec.CodecException codecException) {
        this.f3040a = fVar;
        this.f3041b = codecException;
    }

    public final void run() {
        this.f3040a.j(this.f3041b);
    }
}
