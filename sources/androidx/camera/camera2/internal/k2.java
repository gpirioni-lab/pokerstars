package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraDevice;
import androidx.camera.core.impl.n2;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import u0.a;

public final /* synthetic */ class k2 implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ o2 f1860a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ n2 f1861b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ CameraDevice f1862c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ d3 f1863d;

    public /* synthetic */ k2(o2 o2Var, n2 n2Var, CameraDevice cameraDevice, d3 d3Var) {
        this.f1860a = o2Var;
        this.f1861b = n2Var;
        this.f1862c = cameraDevice;
        this.f1863d = d3Var;
    }

    public final ListenableFuture apply(Object obj) {
        return this.f1860a.q(this.f1861b, this.f1862c, this.f1863d, (List) obj);
    }
}
