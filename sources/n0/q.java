package n0;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import n0.k;

public final /* synthetic */ class q implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k.b f12484a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraCaptureSession f12485b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ CaptureRequest f12486c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ long f12487d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ long f12488e;

    public /* synthetic */ q(k.b bVar, CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j10, long j11) {
        this.f12484a = bVar;
        this.f12485b = cameraCaptureSession;
        this.f12486c = captureRequest;
        this.f12487d = j10;
        this.f12488e = j11;
    }

    public final void run() {
        this.f12484a.n(this.f12485b, this.f12486c, this.f12487d, this.f12488e);
    }
}
