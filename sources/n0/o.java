package n0;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import n0.k;

public final /* synthetic */ class o implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k.b f12476a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraCaptureSession f12477b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ CaptureRequest f12478c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ CaptureResult f12479d;

    public /* synthetic */ o(k.b bVar, CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureResult captureResult) {
        this.f12476a = bVar;
        this.f12477b = cameraCaptureSession;
        this.f12478c = captureRequest;
        this.f12479d = captureResult;
    }

    public final void run() {
        this.f12476a.k(this.f12477b, this.f12478c, this.f12479d);
    }
}
