package androidx.camera.video.internal.encoder;

import android.media.MediaFormat;

public final /* synthetic */ class x0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m f3059a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MediaFormat f3060b;

    public /* synthetic */ x0(m mVar, MediaFormat mediaFormat) {
        this.f3059a = mVar;
        this.f3060b = mediaFormat;
    }

    public final void run() {
        this.f3059a.a(new b1(this.f3060b));
    }
}
