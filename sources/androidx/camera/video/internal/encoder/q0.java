package androidx.camera.video.internal.encoder;

import androidx.camera.video.internal.encoder.f0;
import com.google.common.util.concurrent.ListenableFuture;

public final /* synthetic */ class q0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f0.d f3034a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ListenableFuture f3035b;

    public /* synthetic */ q0(f0.d dVar, ListenableFuture listenableFuture) {
        this.f3034a = dVar;
        this.f3035b = listenableFuture;
    }

    public final void run() {
        this.f3034a.q(this.f3035b);
    }
}
