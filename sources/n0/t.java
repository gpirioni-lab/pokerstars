package n0;

import android.hardware.camera2.CameraCaptureSession;
import n0.k;

public final /* synthetic */ class t implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k.c f12495a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraCaptureSession f12496b;

    public /* synthetic */ t(k.c cVar, CameraCaptureSession cameraCaptureSession) {
        this.f12495a = cVar;
        this.f12496b = cameraCaptureSession;
    }

    public final void run() {
        this.f12495a.j(this.f12496b);
    }
}
