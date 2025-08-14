package androidx.camera.video.internal.encoder;

import androidx.camera.video.internal.encoder.f0;
import java.util.concurrent.Executor;

public final /* synthetic */ class z0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f0.f f3067a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Executor f3068b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ m f3069c;

    public /* synthetic */ z0(f0.f fVar, Executor executor, m mVar) {
        this.f3067a = fVar;
        this.f3068b = executor;
        this.f3069c = mVar;
    }

    public final void run() {
        this.f3067a.l(this.f3068b, this.f3069c);
    }
}
