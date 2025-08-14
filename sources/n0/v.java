package n0;

import android.hardware.camera2.CameraCaptureSession;
import n0.k;

public final /* synthetic */ class v implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k.c f12503a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraCaptureSession f12504b;

    public /* synthetic */ v(k.c cVar, CameraCaptureSession cameraCaptureSession) {
        this.f12503a = cVar;
        this.f12504b = cameraCaptureSession;
    }

    public final void run() {
        this.f12503a.h(this.f12504b);
    }
}
