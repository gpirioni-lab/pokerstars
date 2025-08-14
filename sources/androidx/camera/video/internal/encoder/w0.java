package androidx.camera.video.internal.encoder;

import android.media.MediaFormat;
import androidx.camera.video.internal.encoder.f0;

public final /* synthetic */ class w0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f0.f f3056a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MediaFormat f3057b;

    public /* synthetic */ w0(f0.f fVar, MediaFormat mediaFormat) {
        this.f3056a = fVar;
        this.f3057b = mediaFormat;
    }

    public final void run() {
        this.f3056a.p(this.f3057b);
    }
}
