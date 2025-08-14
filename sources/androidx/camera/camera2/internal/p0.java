package androidx.camera.camera2.internal;

import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.camera2.internal.o0;
import com.google.common.util.concurrent.ListenableFuture;
import u0.a;

public final /* synthetic */ class p0 implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ o0.c f1948a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f1949b;

    public /* synthetic */ p0(o0.c cVar, int i10) {
        this.f1948a = cVar;
        this.f1949b = i10;
    }

    public final ListenableFuture apply(Object obj) {
        return this.f1948a.j(this.f1949b, (TotalCaptureResult) obj);
    }
}
