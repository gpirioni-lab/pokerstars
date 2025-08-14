package androidx.camera.core;

import android.os.Handler;
import android.os.Looper;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.n;
import androidx.camera.core.impl.p1;
import androidx.camera.core.impl.q2;
import androidx.camera.core.impl.r0;
import androidx.camera.core.impl.s0;
import androidx.camera.core.impl.z0;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ScheduledExecutorService;
import u0.c;
import u0.d;
import u0.f;

@RequiresApi
final class x2 extends z0 {

    /* renamed from: m  reason: collision with root package name */
    final Object f2821m = new Object();

    /* renamed from: n  reason: collision with root package name */
    private final p1.a f2822n;

    /* renamed from: o  reason: collision with root package name */
    boolean f2823o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    private final Size f2824p;

    /* renamed from: q  reason: collision with root package name */
    private final h2 f2825q;

    /* renamed from: r  reason: collision with root package name */
    private final Surface f2826r;

    /* renamed from: s  reason: collision with root package name */
    private final Handler f2827s;

    /* renamed from: t  reason: collision with root package name */
    final s0 f2828t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    final r0 f2829u;

    /* renamed from: v  reason: collision with root package name */
    private final n f2830v;

    /* renamed from: w  reason: collision with root package name */
    private final z0 f2831w;

    /* renamed from: x  reason: collision with root package name */
    private String f2832x;

    class a implements c<Surface> {
        a() {
        }

        /* renamed from: a */
        public void onSuccess(@Nullable Surface surface) {
            synchronized (x2.this.f2821m) {
                x2.this.f2829u.a(surface, 1);
            }
        }

        public void onFailure(@NonNull Throwable th2) {
            e2.d("ProcessingSurfaceTextur", "Failed to extract Listenable<Surface>.", th2);
        }
    }

    x2(int i10, int i11, int i12, @Nullable Handler handler, @NonNull s0 s0Var, @NonNull r0 r0Var, @NonNull z0 z0Var, @NonNull String str) {
        super(new Size(i10, i11), i12);
        u2 u2Var = new u2(this);
        this.f2822n = u2Var;
        this.f2823o = false;
        Size size = new Size(i10, i11);
        this.f2824p = size;
        if (handler != null) {
            this.f2827s = handler;
        } else {
            Looper myLooper = Looper.myLooper();
            if (myLooper != null) {
                this.f2827s = new Handler(myLooper);
            } else {
                throw new IllegalStateException("Creating a ProcessingSurface requires a non-null Handler, or be created  on a thread with a Looper.");
            }
        }
        ScheduledExecutorService e10 = t0.a.e(this.f2827s);
        h2 h2Var = new h2(i10, i11, i12, 2);
        this.f2825q = h2Var;
        h2Var.f(u2Var, e10);
        this.f2826r = h2Var.getSurface();
        this.f2830v = h2Var.m();
        this.f2829u = r0Var;
        r0Var.c(size);
        this.f2828t = s0Var;
        this.f2831w = z0Var;
        this.f2832x = str;
        f.b(z0Var.h(), new a(), t0.a.a());
        i().addListener(new v2(this), t0.a.a());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u(p1 p1Var) {
        synchronized (this.f2821m) {
            t(p1Var);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Surface v(Surface surface) {
        return this.f2826r;
    }

    /* access modifiers changed from: private */
    public void w() {
        synchronized (this.f2821m) {
            if (!this.f2823o) {
                this.f2825q.d();
                this.f2825q.close();
                this.f2826r.release();
                this.f2831w.c();
                this.f2823o = true;
            }
        }
    }

    @NonNull
    public ListenableFuture<Surface> n() {
        return d.a(this.f2831w.h()).d(new w2(this), t0.a.a());
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public n s() {
        n nVar;
        synchronized (this.f2821m) {
            if (!this.f2823o) {
                nVar = this.f2830v;
            } else {
                throw new IllegalStateException("ProcessingSurface already released!");
            }
        }
        return nVar;
    }

    /* access modifiers changed from: package-private */
    public void t(p1 p1Var) {
        if (!this.f2823o) {
            v1 v1Var = null;
            try {
                v1Var = p1Var.g();
            } catch (IllegalStateException e10) {
                e2.d("ProcessingSurfaceTextur", "Failed to acquire next image.", e10);
            }
            if (v1Var != null) {
                s1 G0 = v1Var.G0();
                if (G0 == null) {
                    v1Var.close();
                    return;
                }
                Integer num = (Integer) G0.b().c(this.f2832x);
                if (num == null) {
                    v1Var.close();
                } else if (this.f2828t.getId() != num.intValue()) {
                    e2.l("ProcessingSurfaceTextur", "ImageProxyBundle does not contain this id: " + num);
                    v1Var.close();
                } else {
                    q2 q2Var = new q2(v1Var, this.f2832x);
                    try {
                        j();
                        this.f2829u.d(q2Var);
                        q2Var.c();
                        d();
                    } catch (z0.a unused) {
                        e2.a("ProcessingSurfaceTextur", "The ProcessingSurface has been closed. Don't process the incoming image.");
                        q2Var.c();
                    }
                }
            }
        }
    }
}
