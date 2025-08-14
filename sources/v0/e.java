package v0;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import androidx.camera.core.o3;
import androidx.core.util.a;

public final /* synthetic */ class e implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Surface f15694a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SurfaceTexture f15695b;

    public /* synthetic */ e(Surface surface, SurfaceTexture surfaceTexture) {
        this.f15694a = surface;
        this.f15695b = surfaceTexture;
    }

    public final void accept(Object obj) {
        f.F(this.f15694a, this.f15695b, (o3.f) obj);
    }
}
