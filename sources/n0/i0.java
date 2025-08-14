package n0;

import android.hardware.camera2.CameraDevice;
import n0.g0;

public final /* synthetic */ class i0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g0.b f12448a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraDevice f12449b;

    public /* synthetic */ i0(g0.b bVar, CameraDevice cameraDevice) {
        this.f12448a = bVar;
        this.f12449b = cameraDevice;
    }

    public final void run() {
        this.f12448a.f(this.f12449b);
    }
}
