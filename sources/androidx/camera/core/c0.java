package androidx.camera.core;

import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.a2;
import androidx.camera.core.impl.d3;
import androidx.camera.core.impl.f0;
import androidx.camera.core.impl.f2;
import androidx.camera.core.impl.g0;
import androidx.camera.core.impl.k2;
import androidx.camera.core.impl.u0;
import androidx.camera.core.impl.z1;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import v0.i;
import v0.j;

@RequiresApi
public final class c0 implements j<b0> {
    static final u0.a<g0.a> B = u0.a.a("camerax.core.appConfig.cameraFactoryProvider", g0.a.class);
    static final u0.a<f0.a> C = u0.a.a("camerax.core.appConfig.deviceSurfaceManagerProvider", f0.a.class);
    static final u0.a<d3.c> D = u0.a.a("camerax.core.appConfig.useCaseConfigFactoryProvider", d3.c.class);
    static final u0.a<Executor> E = u0.a.a("camerax.core.appConfig.cameraExecutor", Executor.class);
    static final u0.a<Handler> F = u0.a.a("camerax.core.appConfig.schedulerHandler", Handler.class);
    static final u0.a<Integer> G = u0.a.a("camerax.core.appConfig.minimumLoggingLevel", Integer.TYPE);
    static final u0.a<v> H = u0.a.a("camerax.core.appConfig.availableCamerasLimiter", v.class);
    private final f2 A;

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final a2 f2169a;

        public a() {
            this(a2.L());
        }

        @NonNull
        private z1 b() {
            return this.f2169a;
        }

        @NonNull
        public c0 a() {
            return new c0(f2.J(this.f2169a));
        }

        @NonNull
        public a c(@NonNull g0.a aVar) {
            b().o(c0.B, aVar);
            return this;
        }

        @NonNull
        public a d(@NonNull f0.a aVar) {
            b().o(c0.C, aVar);
            return this;
        }

        @NonNull
        public a e(@NonNull Class<b0> cls) {
            b().o(j.f15714x, cls);
            if (b().d(j.f15713w, null) == null) {
                f(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        @NonNull
        public a f(@NonNull String str) {
            b().o(j.f15713w, str);
            return this;
        }

        @NonNull
        public a g(@NonNull d3.c cVar) {
            b().o(c0.D, cVar);
            return this;
        }

        private a(a2 a2Var) {
            Class<b0> cls = b0.class;
            this.f2169a = a2Var;
            Class cls2 = (Class) a2Var.d(j.f15714x, null);
            if (cls2 == null || cls2.equals(cls)) {
                e(cls);
                return;
            }
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls2);
        }
    }

    public interface b {
        @NonNull
        c0 getCameraXConfig();
    }

    c0(f2 f2Var) {
        this.A = f2Var;
    }

    @Nullable
    public v H(@Nullable v vVar) {
        return (v) this.A.d(H, vVar);
    }

    @Nullable
    public Executor I(@Nullable Executor executor) {
        return (Executor) this.A.d(E, executor);
    }

    @Nullable
    public g0.a J(@Nullable g0.a aVar) {
        return (g0.a) this.A.d(B, aVar);
    }

    @Nullable
    public f0.a K(@Nullable f0.a aVar) {
        return (f0.a) this.A.d(C, aVar);
    }

    @Nullable
    public Handler L(@Nullable Handler handler) {
        return (Handler) this.A.d(F, handler);
    }

    @Nullable
    public d3.c M(@Nullable d3.c cVar) {
        return (d3.c) this.A.d(D, cVar);
    }

    public /* synthetic */ Object a(u0.a aVar) {
        return k2.f(this, aVar);
    }

    public /* synthetic */ boolean b(u0.a aVar) {
        return k2.a(this, aVar);
    }

    public /* synthetic */ Set c() {
        return k2.e(this);
    }

    public /* synthetic */ Object d(u0.a aVar, Object obj) {
        return k2.g(this, aVar, obj);
    }

    public /* synthetic */ u0.c e(u0.a aVar) {
        return k2.c(this, aVar);
    }

    @NonNull
    public u0 getConfig() {
        return this.A;
    }

    public /* synthetic */ void l(String str, u0.b bVar) {
        k2.b(this, str, bVar);
    }

    public /* synthetic */ Object m(u0.a aVar, u0.c cVar) {
        return k2.h(this, aVar, cVar);
    }

    public /* synthetic */ String r(String str) {
        return i.a(this, str);
    }

    public /* synthetic */ Set t(u0.a aVar) {
        return k2.d(this, aVar);
    }
}
