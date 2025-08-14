package n0;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import n0.k;

public final /* synthetic */ class r implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k.b f12489a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraCaptureSession f12490b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ CaptureRequest f12491c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ CaptureFailure f12492d;

    public /* synthetic */ r(k.b bVar, CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
        this.f12489a = bVar;
        this.f12490b = cameraCaptureSession;
        this.f12491c = captureRequest;
        this.f12492d = captureFailure;
    }

    public final void run() {
        this.f12489a.j(this.f12490b, this.f12491c, this.f12492d);
    }
}
