package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraDevice;
import androidx.camera.core.impl.n2;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import u0.a;

public final /* synthetic */ class r1 implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ t1 f1976a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ n2 f1977b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ CameraDevice f1978c;

    public /* synthetic */ r1(t1 t1Var, n2 n2Var, CameraDevice cameraDevice) {
        this.f1976a = t1Var;
        this.f1977b = n2Var;
        this.f1978c = cameraDevice;
    }

    public final ListenableFuture apply(Object obj) {
        return this.f1976a.s(this.f1977b, this.f1978c, (List) obj);
    }
}
