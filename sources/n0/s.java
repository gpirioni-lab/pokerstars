package n0;

import android.hardware.camera2.CameraCaptureSession;
import n0.k;

public final /* synthetic */ class s implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k.c f12493a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraCaptureSession f12494b;

    public /* synthetic */ s(k.c cVar, CameraCaptureSession cameraCaptureSession) {
        this.f12493a = cVar;
        this.f12494b = cameraCaptureSession;
    }

    public final void run() {
        this.f12493a.l(this.f12494b);
    }
}
