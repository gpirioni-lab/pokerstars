package n0;

import android.hardware.camera2.CameraDevice;
import n0.g0;

public final /* synthetic */ class j0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g0.b f12454a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraDevice f12455b;

    public /* synthetic */ j0(g0.b bVar, CameraDevice cameraDevice) {
        this.f12454a = bVar;
        this.f12455b = cameraDevice;
    }

    public final void run() {
        this.f12454a.h(this.f12455b);
    }
}
