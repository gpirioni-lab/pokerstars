package androidx.camera.core.impl;

import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.google.common.util.concurrent.ListenableFuture;
import u0.f;

@RequiresApi
public final class p2 extends z0 {

    /* renamed from: m  reason: collision with root package name */
    private final Surface f2355m;

    @NonNull
    public ListenableFuture<Surface> n() {
        return f.h(this.f2355m);
    }
}
