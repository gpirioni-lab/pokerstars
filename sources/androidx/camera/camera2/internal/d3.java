package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraDevice;
import android.os.Handler;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.r2;
import androidx.camera.core.impl.j2;
import androidx.camera.core.impl.z0;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import o0.k;
import q0.g;
import q0.h;
import q0.v;

@RequiresApi
final class d3 {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final b f1698a;

    static class a {

        /* renamed from: a  reason: collision with root package name */
        private final Executor f1699a;

        /* renamed from: b  reason: collision with root package name */
        private final ScheduledExecutorService f1700b;

        /* renamed from: c  reason: collision with root package name */
        private final Handler f1701c;

        /* renamed from: d  reason: collision with root package name */
        private final w1 f1702d;

        /* renamed from: e  reason: collision with root package name */
        private final j2 f1703e;

        /* renamed from: f  reason: collision with root package name */
        private final j2 f1704f;

        /* renamed from: g  reason: collision with root package name */
        private final boolean f1705g;

        a(@NonNull Executor executor, @NonNull ScheduledExecutorService scheduledExecutorService, @NonNull Handler handler, @NonNull w1 w1Var, @NonNull j2 j2Var, @NonNull j2 j2Var2) {
            boolean z10;
            this.f1699a = executor;
            this.f1700b = scheduledExecutorService;
            this.f1701c = handler;
            this.f1702d = w1Var;
            this.f1703e = j2Var;
            this.f1704f = j2Var2;
            if (new h(j2Var, j2Var2).b() || new v(j2Var).i() || new g(j2Var2).d()) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.f1705g = z10;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: androidx.camera.camera2.internal.c3} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: androidx.camera.camera2.internal.x2} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: androidx.camera.camera2.internal.c3} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: androidx.camera.camera2.internal.c3} */
        /* access modifiers changed from: package-private */
        /* JADX WARNING: Multi-variable type inference failed */
        @androidx.annotation.NonNull
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public androidx.camera.camera2.internal.d3 a() {
            /*
                r9 = this;
                androidx.camera.camera2.internal.d3 r0 = new androidx.camera.camera2.internal.d3
                boolean r1 = r9.f1705g
                if (r1 == 0) goto L_0x0019
                androidx.camera.camera2.internal.c3 r1 = new androidx.camera.camera2.internal.c3
                androidx.camera.core.impl.j2 r3 = r9.f1703e
                androidx.camera.core.impl.j2 r4 = r9.f1704f
                androidx.camera.camera2.internal.w1 r5 = r9.f1702d
                java.util.concurrent.Executor r6 = r9.f1699a
                java.util.concurrent.ScheduledExecutorService r7 = r9.f1700b
                android.os.Handler r8 = r9.f1701c
                r2 = r1
                r2.<init>(r3, r4, r5, r6, r7, r8)
                goto L_0x0026
            L_0x0019:
                androidx.camera.camera2.internal.x2 r1 = new androidx.camera.camera2.internal.x2
                androidx.camera.camera2.internal.w1 r2 = r9.f1702d
                java.util.concurrent.Executor r3 = r9.f1699a
                java.util.concurrent.ScheduledExecutorService r4 = r9.f1700b
                android.os.Handler r5 = r9.f1701c
                r1.<init>(r2, r3, r4, r5)
            L_0x0026:
                r0.<init>(r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.internal.d3.a.a():androidx.camera.camera2.internal.d3");
        }
    }

    interface b {
        @NonNull
        Executor b();

        @NonNull
        k h(int i10, @NonNull List<o0.b> list, @NonNull r2.a aVar);

        @NonNull
        ListenableFuture<List<Surface>> i(@NonNull List<z0> list, long j10);

        @NonNull
        ListenableFuture<Void> j(@NonNull CameraDevice cameraDevice, @NonNull k kVar, @NonNull List<z0> list);

        boolean stop();
    }

    d3(@NonNull b bVar) {
        this.f1698a = bVar;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public k a(int i10, @NonNull List<o0.b> list, @NonNull r2.a aVar) {
        return this.f1698a.h(i10, list, aVar);
    }

    @NonNull
    public Executor b() {
        return this.f1698a.b();
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public ListenableFuture<Void> c(@NonNull CameraDevice cameraDevice, @NonNull k kVar, @NonNull List<z0> list) {
        return this.f1698a.j(cameraDevice, kVar, list);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public ListenableFuture<List<Surface>> d(@NonNull List<z0> list, long j10) {
        return this.f1698a.i(list, j10);
    }

    /* access modifiers changed from: package-private */
    public boolean e() {
        return this.f1698a.stop();
    }
}
