package n0;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.view.Surface;
import n0.k;

public final /* synthetic */ class m implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k.b f12467a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraCaptureSession f12468b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ CaptureRequest f12469c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Surface f12470d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ long f12471e;

    public /* synthetic */ m(k.b bVar, CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, Surface surface, long j10) {
        this.f12467a = bVar;
        this.f12468b = cameraCaptureSession;
        this.f12469c = captureRequest;
        this.f12470d = surface;
        this.f12471e = j10;
    }

    public final void run() {
        this.f12467a.h(this.f12468b, this.f12469c, this.f12470d, this.f12471e);
    }
}
