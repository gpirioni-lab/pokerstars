package n0;

import android.hardware.camera2.CameraCaptureSession;
import n0.k;

public final /* synthetic */ class x implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k.c f12511a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraCaptureSession f12512b;

    public /* synthetic */ x(k.c cVar, CameraCaptureSession cameraCaptureSession) {
        this.f12511a = cVar;
        this.f12512b = cameraCaptureSession;
    }

    public final void run() {
        this.f12511a.m(this.f12512b);
    }
}
