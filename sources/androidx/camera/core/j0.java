package androidx.camera.core;

import android.media.ImageReader;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.o1;
import androidx.camera.core.impl.p1;
import androidx.camera.core.impl.r0;
import androidx.concurrent.futures.c;
import androidx.core.util.i;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import t0.a;
import u0.f;

@RequiresApi
class j0 implements r0 {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final r0 f2505a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final r0 f2506b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final ListenableFuture<List<Void>> f2507c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    final Executor f2508d;

    /* renamed from: e  reason: collision with root package name */
    private final int f2509e;

    /* renamed from: f  reason: collision with root package name */
    private p1 f2510f = null;

    /* renamed from: g  reason: collision with root package name */
    private s1 f2511g = null;

    /* renamed from: h  reason: collision with root package name */
    private final Object f2512h = new Object();

    /* renamed from: i  reason: collision with root package name */
    private boolean f2513i = false;

    /* renamed from: j  reason: collision with root package name */
    private boolean f2514j = false;

    /* renamed from: k  reason: collision with root package name */
    c.a<Void> f2515k;

    /* renamed from: l  reason: collision with root package name */
    private ListenableFuture<Void> f2516l;

    j0(@NonNull r0 r0Var, int i10, @NonNull r0 r0Var2, @NonNull Executor executor) {
        this.f2505a = r0Var;
        this.f2506b = r0Var2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(r0Var.b());
        arrayList.add(r0Var2.b());
        this.f2507c = f.c(arrayList);
        this.f2508d = executor;
        this.f2509e = i10;
    }

    private void j() {
        boolean z10;
        boolean z11;
        c.a<Void> aVar;
        synchronized (this.f2512h) {
            z10 = this.f2513i;
            z11 = this.f2514j;
            aVar = this.f2515k;
            if (z10 && !z11) {
                this.f2510f.close();
            }
        }
        if (z10 && !z11 && aVar != null) {
            this.f2507c.addListener(new h0(aVar), a.a());
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Void l(List list) {
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object m(c.a aVar) throws Exception {
        synchronized (this.f2512h) {
            this.f2515k = aVar;
        }
        return "CaptureProcessorPipeline-close";
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o(p1 p1Var) {
        v1 g10 = p1Var.g();
        try {
            this.f2508d.execute(new i0(this, g10));
        } catch (RejectedExecutionException unused) {
            e2.c("CaptureProcessorPipeline", "The executor for post-processing might have been shutting down or terminated!");
            g10.close();
        }
    }

    public void a(@NonNull Surface surface, int i10) {
        this.f2506b.a(surface, i10);
    }

    @NonNull
    public ListenableFuture<Void> b() {
        ListenableFuture<Void> listenableFuture;
        synchronized (this.f2512h) {
            if (!this.f2513i || this.f2514j) {
                if (this.f2516l == null) {
                    this.f2516l = c.a(new g0(this));
                }
                listenableFuture = f.j(this.f2516l);
            } else {
                listenableFuture = f.o(this.f2507c, new f0(), a.a());
            }
        }
        return listenableFuture;
    }

    public void c(@NonNull Size size) {
        d dVar = new d(ImageReader.newInstance(size.getWidth(), size.getHeight(), 35, this.f2509e));
        this.f2510f = dVar;
        this.f2505a.a(dVar.getSurface(), 35);
        this.f2505a.c(size);
        this.f2506b.c(size);
        this.f2510f.f(new e0(this), a.a());
    }

    public void close() {
        synchronized (this.f2512h) {
            if (!this.f2513i) {
                this.f2513i = true;
                this.f2505a.close();
                this.f2506b.close();
                j();
            }
        }
    }

    public void d(@NonNull o1 o1Var) {
        synchronized (this.f2512h) {
            if (!this.f2513i) {
                this.f2514j = true;
                ListenableFuture<v1> b10 = o1Var.b(o1Var.a().get(0).intValue());
                i.a(b10.isDone());
                try {
                    this.f2511g = b10.get().G0();
                    this.f2505a.d(o1Var);
                } catch (InterruptedException | ExecutionException unused) {
                    throw new IllegalArgumentException("Can not successfully extract ImageProxy from the ImageProxyBundle.");
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: p */
    public void n(v1 v1Var) {
        boolean z10;
        synchronized (this.f2512h) {
            z10 = this.f2513i;
        }
        if (!z10) {
            Size size = new Size(v1Var.getWidth(), v1Var.getHeight());
            i.g(this.f2511g);
            String next = this.f2511g.b().d().iterator().next();
            int intValue = ((Integer) this.f2511g.b().c(next)).intValue();
            b3 b3Var = new b3(v1Var, size, this.f2511g);
            this.f2511g = null;
            c3 c3Var = new c3(Collections.singletonList(Integer.valueOf(intValue)), next);
            c3Var.c(b3Var);
            try {
                this.f2506b.d(c3Var);
            } catch (Exception e10) {
                e2.c("CaptureProcessorPipeline", "Post processing image failed! " + e10.getMessage());
            }
        }
        synchronized (this.f2512h) {
            this.f2514j = false;
        }
        j();
    }
}
