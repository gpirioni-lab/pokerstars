package androidx.camera.camera2.internal;

import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.camera2.internal.t;
import androidx.concurrent.futures.c;

public final /* synthetic */ class f implements t.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ long f1721a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ c.a f1722b;

    public /* synthetic */ f(long j10, c.a aVar) {
        this.f1721a = j10;
        this.f1722b = aVar;
    }

    public final boolean a(TotalCaptureResult totalCaptureResult) {
        return t.W(this.f1721a, this.f1722b, totalCaptureResult);
    }
}
