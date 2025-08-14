package androidx.camera.camera2.internal;

import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.camera2.internal.t;

public final /* synthetic */ class u implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ t.b f2050a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TotalCaptureResult f2051b;

    public /* synthetic */ u(t.b bVar, TotalCaptureResult totalCaptureResult) {
        this.f2050a = bVar;
        this.f2051b = totalCaptureResult;
    }

    public final void run() {
        this.f2050a.c(this.f2051b);
    }
}
