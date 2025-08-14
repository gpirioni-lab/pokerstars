package n0;

import android.hardware.camera2.CameraCaptureSession;
import n0.k;

public final /* synthetic */ class w implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k.c f12507a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraCaptureSession f12508b;

    public /* synthetic */ w(k.c cVar, CameraCaptureSession cameraCaptureSession) {
        this.f12507a = cVar;
        this.f12508b = cameraCaptureSession;
    }

    public final void run() {
        this.f12507a.k(this.f12508b);
    }
}
