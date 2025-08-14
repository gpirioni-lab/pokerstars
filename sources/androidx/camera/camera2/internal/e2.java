package androidx.camera.camera2.internal;

import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.camera2.internal.t;

public final /* synthetic */ class e2 implements t.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f2 f1716a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f1717b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f1718c;

    public /* synthetic */ e2(f2 f2Var, int i10, long j10) {
        this.f1716a = f2Var;
        this.f1717b = i10;
        this.f1718c = j10;
    }

    public final boolean a(TotalCaptureResult totalCaptureResult) {
        return this.f1716a.l(this.f1717b, this.f1718c, totalCaptureResult);
    }
}
