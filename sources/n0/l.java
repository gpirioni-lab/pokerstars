package n0;

import android.hardware.camera2.CameraCaptureSession;
import n0.k;

public final /* synthetic */ class l implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k.b f12464a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraCaptureSession f12465b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f12466c;

    public /* synthetic */ l(k.b bVar, CameraCaptureSession cameraCaptureSession, int i10) {
        this.f12464a = bVar;
        this.f12465b = cameraCaptureSession;
        this.f12466c = i10;
    }

    public final void run() {
        this.f12464a.l(this.f12465b, this.f12466c);
    }
}
