package androidx.camera.view;

import android.view.Surface;
import androidx.camera.core.o3;
import com.google.common.util.concurrent.ListenableFuture;

public final /* synthetic */ class v implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ z f3151a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Surface f3152b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ListenableFuture f3153c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ o3 f3154d;

    public /* synthetic */ v(z zVar, Surface surface, ListenableFuture listenableFuture, o3 o3Var) {
        this.f3151a = zVar;
        this.f3152b = surface;
        this.f3153c = listenableFuture;
        this.f3154d = o3Var;
    }

    public final void run() {
        this.f3151a.r(this.f3152b, this.f3153c, this.f3154d);
    }
}
