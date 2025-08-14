package n0;

import android.hardware.camera2.CameraDevice;
import n0.g0;

public final /* synthetic */ class h0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g0.b f12446a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraDevice f12447b;

    public /* synthetic */ h0(g0.b bVar, CameraDevice cameraDevice) {
        this.f12446a = bVar;
        this.f12447b = cameraDevice;
    }

    public final void run() {
        this.f12446a.e(this.f12447b);
    }
}
