package androidx.camera.video.internal.encoder;

import androidx.camera.video.internal.encoder.f0;
import androidx.concurrent.futures.c;

public final /* synthetic */ class n0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f0.d f3024a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ c.a f3025b;

    public /* synthetic */ n0(f0.d dVar, c.a aVar) {
        this.f3024a = dVar;
        this.f3025b = aVar;
    }

    public final void run() {
        this.f3024a.w(this.f3025b);
    }
}
