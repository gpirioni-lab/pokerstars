package n0;

import android.hardware.camera2.CameraDevice;
import n0.g0;

public final /* synthetic */ class k0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g0.b f12461a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraDevice f12462b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f12463c;

    public /* synthetic */ k0(g0.b bVar, CameraDevice cameraDevice, int i10) {
        this.f12461a = bVar;
        this.f12462b = cameraDevice;
        this.f12463c = i10;
    }

    public final void run() {
        this.f12461a.g(this.f12462b, this.f12463c);
    }
}
