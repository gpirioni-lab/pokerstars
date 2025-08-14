package androidx.camera.core.impl;

import android.util.Pair;
import android.util.Size;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.e;
import androidx.camera.core.impl.u0;
import java.util.List;

@RequiresApi
public interface n1 extends l2 {

    /* renamed from: g  reason: collision with root package name */
    public static final u0.a<Integer> f2328g = u0.a.a("camerax.core.imageOutput.targetAspectRatio", e.class);

    /* renamed from: h  reason: collision with root package name */
    public static final u0.a<Integer> f2329h;

    /* renamed from: i  reason: collision with root package name */
    public static final u0.a<Integer> f2330i;

    /* renamed from: j  reason: collision with root package name */
    public static final u0.a<Size> f2331j = u0.a.a("camerax.core.imageOutput.targetResolution", Size.class);

    /* renamed from: k  reason: collision with root package name */
    public static final u0.a<Size> f2332k = u0.a.a("camerax.core.imageOutput.defaultResolution", Size.class);

    /* renamed from: l  reason: collision with root package name */
    public static final u0.a<Size> f2333l = u0.a.a("camerax.core.imageOutput.maxResolution", Size.class);

    /* renamed from: m  reason: collision with root package name */
    public static final u0.a<List<Pair<Integer, Size[]>>> f2334m = u0.a.a("camerax.core.imageOutput.supportedResolutions", List.class);

    static {
        Class cls = Integer.TYPE;
        f2329h = u0.a.a("camerax.core.imageOutput.targetRotation", cls);
        f2330i = u0.a.a("camerax.core.imageOutput.appTargetRotation", cls);
    }

    @Nullable
    Size A(@Nullable Size size);

    @Nullable
    Size f(@Nullable Size size);

    @Nullable
    List<Pair<Integer, Size[]>> h(@Nullable List<Pair<Integer, Size[]>> list);

    int q(int i10);

    boolean u();

    int w();

    int x(int i10);

    @Nullable
    Size y(@Nullable Size size);
}
