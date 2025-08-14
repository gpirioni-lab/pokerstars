package androidx.camera.video.internal.encoder;

import android.view.Surface;
import androidx.camera.video.internal.encoder.k;

public final /* synthetic */ class d1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k.c.a f2932a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Surface f2933b;

    public /* synthetic */ d1(k.c.a aVar, Surface surface) {
        this.f2932a = aVar;
        this.f2933b = surface;
    }

    public final void run() {
        this.f2932a.a(this.f2933b);
    }
}
