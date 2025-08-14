package n0;

import android.hardware.camera2.CameraCaptureSession;
import android.view.Surface;
import n0.k;

public final /* synthetic */ class y implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k.c f12519a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraCaptureSession f12520b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Surface f12521c;

    public /* synthetic */ y(k.c cVar, CameraCaptureSession cameraCaptureSession, Surface surface) {
        this.f12519a = cVar;
        this.f12520b = cameraCaptureSession;
        this.f12521c = surface;
    }

    public final void run() {
        this.f12519a.n(this.f12520b, this.f12521c);
    }
}
