package q0;

import android.hardware.camera2.CameraDevice;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import o0.k;
import q0.v;
import u0.a;

public final /* synthetic */ class u implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v.b f13765a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraDevice f13766b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ k f13767c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ List f13768d;

    public /* synthetic */ u(v.b bVar, CameraDevice cameraDevice, k kVar, List list) {
        this.f13765a = bVar;
        this.f13766b = cameraDevice;
        this.f13767c = kVar;
        this.f13768d = list;
    }

    public final ListenableFuture apply(Object obj) {
        return this.f13765a.a(this.f13766b, this.f13767c, this.f13768d);
    }
}
