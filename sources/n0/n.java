package n0;

import android.hardware.camera2.CameraCaptureSession;
import n0.k;

public final /* synthetic */ class n implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k.b f12472a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraCaptureSession f12473b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f12474c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ long f12475d;

    public /* synthetic */ n(k.b bVar, CameraCaptureSession cameraCaptureSession, int i10, long j10) {
        this.f12472a = bVar;
        this.f12473b = cameraCaptureSession;
        this.f12474c = i10;
        this.f12475d = j10;
    }

    public final void run() {
        this.f12472a.m(this.f12473b, this.f12474c, this.f12475d);
    }
}
