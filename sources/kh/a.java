package kh;

import androidx.lifecycle.v;
import com.google.common.util.concurrent.ListenableFuture;
import com.sumsub.sns.core.domain.camera.CameraX;

public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ListenableFuture f39049a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraX f39050b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ v f39051c;

    public /* synthetic */ a(ListenableFuture listenableFuture, CameraX cameraX, v vVar) {
        this.f39049a = listenableFuture;
        this.f39050b = cameraX;
        this.f39051c = vVar;
    }

    public final void run() {
        CameraX.a(this.f39049a, this.f39050b, this.f39051c);
    }
}
