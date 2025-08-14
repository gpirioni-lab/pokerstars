package androidx.camera.core.impl;

import android.util.Size;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.google.common.util.concurrent.ListenableFuture;
import u0.f;

@RequiresApi
public final class q1 extends z0 {

    /* renamed from: m  reason: collision with root package name */
    private final Surface f2372m;

    public q1(@NonNull Surface surface, @NonNull Size size, int i10) {
        super(size, i10);
        this.f2372m = surface;
    }

    @NonNull
    public ListenableFuture<Surface> n() {
        return f.h(this.f2372m);
    }

    public q1(@NonNull Surface surface) {
        this.f2372m = surface;
    }
}
