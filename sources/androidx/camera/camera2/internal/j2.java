package androidx.camera.camera2.internal;

import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.e2;
import androidx.camera.core.impl.a2;
import androidx.camera.core.impl.b3;
import androidx.camera.core.impl.c3;
import androidx.camera.core.impl.k1;
import androidx.camera.core.impl.k2;
import androidx.camera.core.impl.n2;
import androidx.camera.core.impl.q0;
import androidx.camera.core.impl.q1;
import androidx.camera.core.impl.u0;
import androidx.camera.core.impl.z0;
import androidx.camera.core.p3;
import androidx.camera.core.v;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import n0.f0;
import q0.p;
import u0.c;
import u0.f;
import v0.i;
import v0.m;

@RequiresApi
class j2 {

    /* renamed from: a  reason: collision with root package name */
    private z0 f1841a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final n2 f1842b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final b f1843c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private final p f1844d = new p();

    class a implements c<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Surface f1845a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ SurfaceTexture f1846b;

        a(Surface surface, SurfaceTexture surfaceTexture) {
            this.f1845a = surface;
            this.f1846b = surfaceTexture;
        }

        /* renamed from: a */
        public void onSuccess(@Nullable Void voidR) {
            this.f1845a.release();
            this.f1846b.release();
        }

        public void onFailure(@NonNull Throwable th2) {
            throw new IllegalStateException("Future should never fail. Did it get completed by GC?", th2);
        }
    }

    private static class b implements c3<p3> {
        @NonNull
        private final u0 A;

        b() {
            a2 L = a2.L();
            L.o(c3.f2274p, new f1());
            this.A = L;
        }

        public /* synthetic */ Range B(Range range) {
            return b3.g(this, range);
        }

        public /* synthetic */ v D(v vVar) {
            return b3.a(this, vVar);
        }

        public /* synthetic */ p3.b E(p3.b bVar) {
            return m.a(this, bVar);
        }

        public /* synthetic */ n2.d F(n2.d dVar) {
            return b3.e(this, dVar);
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

        public /* synthetic */ int i() {
            return k1.a(this);
        }

        public /* synthetic */ n2 j(n2 n2Var) {
            return b3.d(this, n2Var);
        }

        public /* synthetic */ void l(String str, u0.b bVar) {
            k2.b(this, str, bVar);
        }

        public /* synthetic */ Object m(u0.a aVar, u0.c cVar) {
            return k2.h(this, aVar, cVar);
        }

        public /* synthetic */ q0.b n(q0.b bVar) {
            return b3.b(this, bVar);
        }

        public /* synthetic */ q0 p(q0 q0Var) {
            return b3.c(this, q0Var);
        }

        public /* synthetic */ String r(String str) {
            return i.a(this, str);
        }

        public /* synthetic */ Set t(u0.a aVar) {
            return k2.d(this, aVar);
        }

        public /* synthetic */ int v(int i10) {
            return b3.f(this, i10);
        }

        public /* synthetic */ boolean z(boolean z10) {
            return b3.h(this, z10);
        }
    }

    j2(@NonNull f0 f0Var, @NonNull y1 y1Var) {
        b bVar = new b();
        this.f1843c = bVar;
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        Size d10 = d(f0Var, y1Var);
        e2.a("MeteringRepeating", "MeteringSession SurfaceTexture size: " + d10);
        surfaceTexture.setDefaultBufferSize(d10.getWidth(), d10.getHeight());
        Surface surface = new Surface(surfaceTexture);
        n2.b o10 = n2.b.o(bVar);
        o10.t(1);
        q1 q1Var = new q1(surface);
        this.f1841a = q1Var;
        f.b(q1Var.i(), new a(surface, surfaceTexture), t0.a.a());
        o10.k(this.f1841a);
        this.f1842b = o10.m();
    }

    @NonNull
    private Size d(@NonNull f0 f0Var, @NonNull y1 y1Var) {
        Size[] sizeArr;
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) f0Var.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap == null) {
            e2.c("MeteringRepeating", "Can not retrieve SCALER_STREAM_CONFIGURATION_MAP.");
            return new Size(0, 0);
        }
        if (Build.VERSION.SDK_INT < 23) {
            sizeArr = streamConfigurationMap.getOutputSizes(SurfaceTexture.class);
        } else {
            sizeArr = streamConfigurationMap.getOutputSizes(34);
        }
        if (sizeArr == null) {
            e2.c("MeteringRepeating", "Can not get output size list.");
            return new Size(0, 0);
        }
        Size[] a10 = this.f1844d.a(sizeArr);
        List asList = Arrays.asList(a10);
        Collections.sort(asList, new i2());
        Size d10 = y1Var.d();
        long min = Math.min(((long) d10.getWidth()) * ((long) d10.getHeight()), 307200);
        Size size = null;
        int length = a10.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                break;
            }
            Size size2 = a10[i10];
            int i11 = ((((long) size2.getWidth()) * ((long) size2.getHeight())) > min ? 1 : ((((long) size2.getWidth()) * ((long) size2.getHeight())) == min ? 0 : -1));
            if (i11 == 0) {
                return size2;
            }
            if (i11 <= 0) {
                i10++;
                size = size2;
            } else if (size != null) {
                return size;
            }
        }
        return (Size) asList.get(0);
    }

    /* access modifiers changed from: package-private */
    public void b() {
        e2.a("MeteringRepeating", "MeteringRepeating clear!");
        z0 z0Var = this.f1841a;
        if (z0Var != null) {
            z0Var.c();
        }
        this.f1841a = null;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public String c() {
        return "MeteringRepeating";
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public n2 e() {
        return this.f1842b;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public c3<?> f() {
        return this.f1843c;
    }
}
