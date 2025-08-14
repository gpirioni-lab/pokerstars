package n0;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import n0.k;

public final /* synthetic */ class p implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k.b f12480a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraCaptureSession f12481b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ CaptureRequest f12482c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ TotalCaptureResult f12483d;

    public /* synthetic */ p(k.b bVar, CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        this.f12480a = bVar;
        this.f12481b = cameraCaptureSession;
        this.f12482c = captureRequest;
        this.f12483d = totalCaptureResult;
    }

    public final void run() {
        this.f12480a.i(this.f12481b, this.f12482c, this.f12483d);
    }
}
