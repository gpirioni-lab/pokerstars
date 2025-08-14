package androidx.camera.video.internal.encoder;

import androidx.camera.core.impl.d2;
import androidx.camera.video.internal.encoder.f0;
import java.util.concurrent.Executor;

public final /* synthetic */ class k0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f0.d f3016a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ d2.a f3017b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Executor f3018c;

    public /* synthetic */ k0(f0.d dVar, d2.a aVar, Executor executor) {
        this.f3016a = dVar;
        this.f3017b = aVar;
        this.f3018c = executor;
    }

    public final void run() {
        this.f3016a.v(this.f3017b, this.f3018c);
    }
}
