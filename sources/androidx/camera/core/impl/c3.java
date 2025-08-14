package androidx.camera.core.impl;

import android.util.Range;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.n2;
import androidx.camera.core.impl.q0;
import androidx.camera.core.impl.u0;
import androidx.camera.core.l0;
import androidx.camera.core.p3;
import androidx.camera.core.v;
import v0.j;
import v0.n;

@RequiresApi
public interface c3<T extends p3> extends j<T>, n, l1 {

    /* renamed from: n  reason: collision with root package name */
    public static final u0.a<n2> f2272n = u0.a.a("camerax.core.useCase.defaultSessionConfig", n2.class);

    /* renamed from: o  reason: collision with root package name */
    public static final u0.a<q0> f2273o = u0.a.a("camerax.core.useCase.defaultCaptureConfig", q0.class);

    /* renamed from: p  reason: collision with root package name */
    public static final u0.a<n2.d> f2274p = u0.a.a("camerax.core.useCase.sessionConfigUnpacker", n2.d.class);

    /* renamed from: q  reason: collision with root package name */
    public static final u0.a<q0.b> f2275q = u0.a.a("camerax.core.useCase.captureConfigUnpacker", q0.b.class);

    /* renamed from: r  reason: collision with root package name */
    public static final u0.a<Integer> f2276r = u0.a.a("camerax.core.useCase.surfaceOccupancyPriority", Integer.TYPE);

    /* renamed from: s  reason: collision with root package name */
    public static final u0.a<v> f2277s;

    /* renamed from: t  reason: collision with root package name */
    public static final u0.a<Range<Integer>> f2278t;

    /* renamed from: u  reason: collision with root package name */
    public static final u0.a<Boolean> f2279u = u0.a.a("camerax.core.useCase.zslDisabled", Boolean.TYPE);

    public interface a<T extends p3, C extends c3<T>, B> extends l0<T> {
        @NonNull
        C b();
    }

    static {
        Class<v> cls = v.class;
        f2277s = u0.a.a("camerax.core.useCase.cameraSelector", cls);
        f2278t = u0.a.a("camerax.core.useCase.targetFrameRate", cls);
    }

    @Nullable
    Range<Integer> B(@Nullable Range<Integer> range);

    @Nullable
    v D(@Nullable v vVar);

    @Nullable
    n2.d F(@Nullable n2.d dVar);

    @Nullable
    n2 j(@Nullable n2 n2Var);

    @Nullable
    q0.b n(@Nullable q0.b bVar);

    @Nullable
    q0 p(@Nullable q0 q0Var);

    int v(int i10);

    boolean z(boolean z10);
}
