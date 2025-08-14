package a1;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import androidx.camera.core.o3;
import androidx.core.util.a;

public final /* synthetic */ class j implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f69a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SurfaceTexture f70b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Surface f71c;

    public /* synthetic */ j(k kVar, SurfaceTexture surfaceTexture, Surface surface) {
        this.f69a = kVar;
        this.f70b = surfaceTexture;
        this.f71c = surface;
    }

    public final void accept(Object obj) {
        this.f69a.n(this.f70b, this.f71c, (o3.f) obj);
    }
}
