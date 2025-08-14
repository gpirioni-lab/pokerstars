package androidx.camera.video.internal.encoder;

import androidx.camera.video.internal.encoder.f0;
import androidx.concurrent.futures.c;

public final /* synthetic */ class p0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f0.d f3030a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ c.a f3031b;

    public /* synthetic */ p0(f0.d dVar, c.a aVar) {
        this.f3030a = dVar;
        this.f3031b = aVar;
    }

    public final void run() {
        this.f3030a.s(this.f3031b);
    }
}
