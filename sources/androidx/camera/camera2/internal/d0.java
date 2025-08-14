package androidx.camera.camera2.internal;

import android.graphics.SurfaceTexture;
import android.view.Surface;

public final /* synthetic */ class d0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Surface f1691a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SurfaceTexture f1692b;

    public /* synthetic */ d0(Surface surface, SurfaceTexture surfaceTexture) {
        this.f1691a = surface;
        this.f1692b = surfaceTexture;
    }

    public final void run() {
        g0.O(this.f1691a, this.f1692b);
    }
}
