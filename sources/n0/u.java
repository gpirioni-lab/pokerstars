package n0;

import android.hardware.camera2.CameraCaptureSession;
import n0.k;

public final /* synthetic */ class u implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k.c f12500a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraCaptureSession f12501b;

    public /* synthetic */ u(k.c cVar, CameraCaptureSession cameraCaptureSession) {
        this.f12500a = cVar;
        this.f12501b = cameraCaptureSession;
    }

    public final void run() {
        this.f12500a.i(this.f12501b);
    }
}
