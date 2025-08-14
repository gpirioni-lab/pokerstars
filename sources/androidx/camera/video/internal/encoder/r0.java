package androidx.camera.video.internal.encoder;

import androidx.camera.video.internal.encoder.f0;
import com.google.common.util.concurrent.ListenableFuture;

public final /* synthetic */ class r0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f0.d f3037a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ListenableFuture f3038b;

    public /* synthetic */ r0(f0.d dVar, ListenableFuture listenableFuture) {
        this.f3037a = dVar;
        this.f3038b = listenableFuture;
    }

    public final void run() {
        this.f3037a.r(this.f3038b);
    }
}
