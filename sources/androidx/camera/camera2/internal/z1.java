package androidx.camera.camera2.internal;

import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.camera2.internal.t;
import androidx.concurrent.futures.c;

public final /* synthetic */ class z1 implements t.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2111a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ c.a f2112b;

    public /* synthetic */ z1(int i10, c.a aVar) {
        this.f2111a = i10;
        this.f2112b = aVar;
    }

    public final boolean a(TotalCaptureResult totalCaptureResult) {
        return c2.g(this.f2111a, this.f2112b, totalCaptureResult);
    }
}
