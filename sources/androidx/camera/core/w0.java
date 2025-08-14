package androidx.camera.core;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.camera.core.impl.p1;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import u0.c;

@RequiresApi
final class w0 extends u0 {

    /* renamed from: t  reason: collision with root package name */
    final Executor f2811t;

    /* renamed from: u  reason: collision with root package name */
    private final Object f2812u = new Object();
    @VisibleForTesting
    @Nullable

    /* renamed from: v  reason: collision with root package name */
    v1 f2813v;
    @Nullable

    /* renamed from: w  reason: collision with root package name */
    private b f2814w;

    class a implements c<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f2815a;

        a(b bVar) {
            this.f2815a = bVar;
        }

        /* renamed from: a */
        public void onSuccess(Void voidR) {
        }

        public void onFailure(@NonNull Throwable th2) {
            this.f2815a.close();
        }
    }

    static class b extends m0 {

        /* renamed from: d  reason: collision with root package name */
        final WeakReference<w0> f2817d;

        b(@NonNull v1 v1Var, @NonNull w0 w0Var) {
            super(v1Var);
            this.f2817d = new WeakReference<>(w0Var);
            a(new x0(this));
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void p(v1 v1Var) {
            w0 w0Var = this.f2817d.get();
            if (w0Var != null) {
                w0Var.f2811t.execute(new y0(w0Var));
            }
        }
    }

    w0(Executor executor) {
        this.f2811t = executor;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public v1 d(@NonNull p1 p1Var) {
        return p1Var.b();
    }

    /* access modifiers changed from: package-private */
    public void g() {
        synchronized (this.f2812u) {
            v1 v1Var = this.f2813v;
            if (v1Var != null) {
                v1Var.close();
                this.f2813v = null;
            }
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0034, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void o(@androidx.annotation.NonNull androidx.camera.core.v1 r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.f2812u
            monitor-enter(r0)
            boolean r1 = r6.f2779s     // Catch:{ all -> 0x004e }
            if (r1 != 0) goto L_0x000c
            r7.close()     // Catch:{ all -> 0x004e }
            monitor-exit(r0)     // Catch:{ all -> 0x004e }
            return
        L_0x000c:
            androidx.camera.core.w0$b r1 = r6.f2814w     // Catch:{ all -> 0x004e }
            if (r1 == 0) goto L_0x0035
            androidx.camera.core.s1 r1 = r7.G0()     // Catch:{ all -> 0x004e }
            long r1 = r1.getTimestamp()     // Catch:{ all -> 0x004e }
            androidx.camera.core.w0$b r3 = r6.f2814w     // Catch:{ all -> 0x004e }
            androidx.camera.core.s1 r3 = r3.G0()     // Catch:{ all -> 0x004e }
            long r3 = r3.getTimestamp()     // Catch:{ all -> 0x004e }
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 > 0) goto L_0x002a
            r7.close()     // Catch:{ all -> 0x004e }
            goto L_0x0033
        L_0x002a:
            androidx.camera.core.v1 r1 = r6.f2813v     // Catch:{ all -> 0x004e }
            if (r1 == 0) goto L_0x0031
            r1.close()     // Catch:{ all -> 0x004e }
        L_0x0031:
            r6.f2813v = r7     // Catch:{ all -> 0x004e }
        L_0x0033:
            monitor-exit(r0)     // Catch:{ all -> 0x004e }
            return
        L_0x0035:
            androidx.camera.core.w0$b r1 = new androidx.camera.core.w0$b     // Catch:{ all -> 0x004e }
            r1.<init>(r7, r6)     // Catch:{ all -> 0x004e }
            r6.f2814w = r1     // Catch:{ all -> 0x004e }
            com.google.common.util.concurrent.ListenableFuture r7 = r6.e(r1)     // Catch:{ all -> 0x004e }
            androidx.camera.core.w0$a r2 = new androidx.camera.core.w0$a     // Catch:{ all -> 0x004e }
            r2.<init>(r1)     // Catch:{ all -> 0x004e }
            java.util.concurrent.Executor r1 = t0.a.a()     // Catch:{ all -> 0x004e }
            u0.f.b(r7, r2, r1)     // Catch:{ all -> 0x004e }
            monitor-exit(r0)     // Catch:{ all -> 0x004e }
            return
        L_0x004e:
            r7 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x004e }
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.w0.o(androidx.camera.core.v1):void");
    }

    /* access modifiers changed from: package-private */
    public void z() {
        synchronized (this.f2812u) {
            this.f2814w = null;
            v1 v1Var = this.f2813v;
            if (v1Var != null) {
                this.f2813v = null;
                o(v1Var);
            }
        }
    }
}
