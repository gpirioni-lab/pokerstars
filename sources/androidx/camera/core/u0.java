package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.ImageWriter;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.camera.core.impl.p1;
import androidx.camera.core.impl.utils.r;
import androidx.camera.core.impl.v2;
import androidx.camera.core.r0;
import androidx.concurrent.futures.c;
import androidx.core.os.o;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import w0.a;

@RequiresApi
abstract class u0 implements p1.a {

    /* renamed from: a  reason: collision with root package name */
    private r0.a f2761a;

    /* renamed from: b  reason: collision with root package name */
    private volatile int f2762b;

    /* renamed from: c  reason: collision with root package name */
    private volatile int f2763c;

    /* renamed from: d  reason: collision with root package name */
    private volatile int f2764d = 1;

    /* renamed from: e  reason: collision with root package name */
    private volatile boolean f2765e;

    /* renamed from: f  reason: collision with root package name */
    private volatile boolean f2766f;

    /* renamed from: g  reason: collision with root package name */
    private Executor f2767g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private a3 f2768h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private ImageWriter f2769i;

    /* renamed from: j  reason: collision with root package name */
    private Rect f2770j = new Rect();

    /* renamed from: k  reason: collision with root package name */
    private Rect f2771k = new Rect();

    /* renamed from: l  reason: collision with root package name */
    private Matrix f2772l = new Matrix();

    /* renamed from: m  reason: collision with root package name */
    private Matrix f2773m = new Matrix();
    @VisibleForTesting
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    ByteBuffer f2774n;
    @VisibleForTesting
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    ByteBuffer f2775o;
    @VisibleForTesting
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    ByteBuffer f2776p;
    @VisibleForTesting
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    ByteBuffer f2777q;

    /* renamed from: r  reason: collision with root package name */
    private final Object f2778r = new Object();

    /* renamed from: s  reason: collision with root package name */
    protected boolean f2779s = true;

    u0() {
    }

    private void h(@NonNull v1 v1Var) {
        if (this.f2764d == 1) {
            if (this.f2775o == null) {
                this.f2775o = ByteBuffer.allocateDirect(v1Var.getWidth() * v1Var.getHeight());
            }
            this.f2775o.position(0);
            if (this.f2776p == null) {
                this.f2776p = ByteBuffer.allocateDirect((v1Var.getWidth() * v1Var.getHeight()) / 4);
            }
            this.f2776p.position(0);
            if (this.f2777q == null) {
                this.f2777q = ByteBuffer.allocateDirect((v1Var.getWidth() * v1Var.getHeight()) / 4);
            }
            this.f2777q.position(0);
        } else if (this.f2764d == 2 && this.f2774n == null) {
            this.f2774n = ByteBuffer.allocateDirect(v1Var.getWidth() * v1Var.getHeight() * 4);
        }
    }

    @NonNull
    private static a3 i(int i10, int i11, int i12, int i13, int i14) {
        boolean z10;
        int i15;
        if (i12 == 90 || i12 == 270) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i15 = i11;
        } else {
            i15 = i10;
        }
        if (!z10) {
            i10 = i11;
        }
        return new a3(x1.a(i15, i10, i13, i14));
    }

    @VisibleForTesting
    @NonNull
    static Matrix k(int i10, int i11, int i12, int i13, int i14) {
        Matrix matrix = new Matrix();
        if (i14 > 0) {
            matrix.setRectToRect(new RectF(0.0f, 0.0f, (float) i10, (float) i11), r.f2463a, Matrix.ScaleToFit.FILL);
            matrix.postRotate((float) i14);
            matrix.postConcat(r.b(new RectF(0.0f, 0.0f, (float) i12, (float) i13)));
        }
        return matrix;
    }

    @NonNull
    static Rect l(@NonNull Rect rect, @NonNull Matrix matrix) {
        RectF rectF = new RectF(rect);
        matrix.mapRect(rectF);
        Rect rect2 = new Rect();
        rectF.round(rect2);
        return rect2;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m(v1 v1Var, Matrix matrix, v1 v1Var2, Rect rect, r0.a aVar, c.a aVar2) {
        int i10;
        if (this.f2779s) {
            v2 b10 = v1Var.G0().b();
            long timestamp = v1Var.G0().getTimestamp();
            if (this.f2765e) {
                i10 = 0;
            } else {
                i10 = this.f2762b;
            }
            b3 b3Var = new b3(v1Var2, c2.e(b10, timestamp, i10, matrix));
            if (!rect.isEmpty()) {
                b3Var.U(rect);
            }
            aVar.b(b3Var);
            aVar2.c(null);
            return;
        }
        aVar2.f(new o("ImageAnalysis is detached"));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object n(Executor executor, v1 v1Var, Matrix matrix, v1 v1Var2, Rect rect, r0.a aVar, c.a aVar2) throws Exception {
        Executor executor2 = executor;
        executor.execute(new t0(this, v1Var, matrix, v1Var2, rect, aVar, aVar2));
        return "analyzeImage";
    }

    private void p(int i10, int i11, int i12, int i13) {
        Matrix k10 = k(i10, i11, i12, i13, this.f2762b);
        this.f2771k = l(this.f2770j, k10);
        this.f2773m.setConcat(this.f2772l, k10);
    }

    private void q(@NonNull v1 v1Var, int i10) {
        a3 a3Var = this.f2768h;
        if (a3Var != null) {
            a3Var.l();
            this.f2768h = i(v1Var.getWidth(), v1Var.getHeight(), i10, this.f2768h.c(), this.f2768h.e());
            if (Build.VERSION.SDK_INT >= 23 && this.f2764d == 1) {
                ImageWriter imageWriter = this.f2769i;
                if (imageWriter != null) {
                    a.a(imageWriter);
                }
                this.f2769i = a.c(this.f2768h.getSurface(), this.f2768h.e());
            }
        }
    }

    public void a(@NonNull p1 p1Var) {
        try {
            v1 d10 = d(p1Var);
            if (d10 != null) {
                o(d10);
            }
        } catch (IllegalStateException e10) {
            e2.d("ImageAnalysisAnalyzer", "Failed to acquire image.", e10);
        }
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public abstract v1 d(@NonNull p1 p1Var);

    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:698)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0071  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0074  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0076  */
    com.google.common.util.concurrent.ListenableFuture<java.lang.Void> e(@androidx.annotation.NonNull androidx.camera.core.v1 r17) {
        /*
            r16 = this;
            r9 = r16
            r0 = r17
            boolean r1 = r9.f2765e
            r8 = 0
            if (r1 == 0) goto L_0x000d
            int r1 = r9.f2762b
            r10 = r1
            goto L_0x000e
        L_0x000d:
            r10 = 0
        L_0x000e:
            java.lang.Object r1 = r9.f2778r
            monitor-enter(r1)
            java.util.concurrent.Executor r11 = r9.f2767g     // Catch:{ all -> 0x00c8 }
            androidx.camera.core.r0$a r12 = r9.f2761a     // Catch:{ all -> 0x00c8 }
            boolean r2 = r9.f2765e     // Catch:{ all -> 0x00c8 }
            r13 = 1
            if (r2 == 0) goto L_0x0020
            int r2 = r9.f2763c     // Catch:{ all -> 0x00c8 }
            if (r10 == r2) goto L_0x0020
            r14 = 1
            goto L_0x0021
        L_0x0020:
            r14 = 0
        L_0x0021:
            if (r14 == 0) goto L_0x0026
            r9.q(r0, r10)     // Catch:{ all -> 0x00c8 }
        L_0x0026:
            boolean r2 = r9.f2765e     // Catch:{ all -> 0x00c8 }
            if (r2 == 0) goto L_0x002d
            r16.h(r17)     // Catch:{ all -> 0x00c8 }
        L_0x002d:
            androidx.camera.core.a3 r2 = r9.f2768h     // Catch:{ all -> 0x00c8 }
            android.media.ImageWriter r3 = r9.f2769i     // Catch:{ all -> 0x00c8 }
            java.nio.ByteBuffer r4 = r9.f2774n     // Catch:{ all -> 0x00c8 }
            java.nio.ByteBuffer r5 = r9.f2775o     // Catch:{ all -> 0x00c8 }
            java.nio.ByteBuffer r6 = r9.f2776p     // Catch:{ all -> 0x00c8 }
            java.nio.ByteBuffer r7 = r9.f2777q     // Catch:{ all -> 0x00c8 }
            monitor-exit(r1)     // Catch:{ all -> 0x00c8 }
            if (r12 == 0) goto L_0x00bc
            if (r11 == 0) goto L_0x00bc
            boolean r1 = r9.f2779s
            if (r1 == 0) goto L_0x00bc
            if (r2 == 0) goto L_0x006e
            int r15 = r9.f2764d
            r1 = 2
            if (r15 != r1) goto L_0x0050
            boolean r1 = r9.f2766f
            androidx.camera.core.v1 r1 = androidx.camera.core.ImageProcessingUtil.f(r0, r2, r4, r10, r1)
            goto L_0x006f
        L_0x0050:
            int r1 = r9.f2764d
            if (r1 != r13) goto L_0x006e
            boolean r1 = r9.f2766f
            if (r1 == 0) goto L_0x005b
            androidx.camera.core.ImageProcessingUtil.c(r17)
        L_0x005b:
            if (r3 == 0) goto L_0x006e
            if (r5 == 0) goto L_0x006e
            if (r6 == 0) goto L_0x006e
            if (r7 == 0) goto L_0x006e
            r1 = r17
            r4 = r5
            r5 = r6
            r6 = r7
            r7 = r10
            androidx.camera.core.v1 r1 = androidx.camera.core.ImageProcessingUtil.l(r1, r2, r3, r4, r5, r6, r7)
            goto L_0x006f
        L_0x006e:
            r1 = 0
        L_0x006f:
            if (r1 != 0) goto L_0x0072
            r8 = 1
        L_0x0072:
            if (r8 == 0) goto L_0x0076
            r6 = r0
            goto L_0x0077
        L_0x0076:
            r6 = r1
        L_0x0077:
            android.graphics.Rect r7 = new android.graphics.Rect
            r7.<init>()
            android.graphics.Matrix r5 = new android.graphics.Matrix
            r5.<init>()
            java.lang.Object r1 = r9.f2778r
            monitor-enter(r1)
            if (r14 == 0) goto L_0x009b
            if (r8 != 0) goto L_0x009b
            int r2 = r17.getWidth()     // Catch:{ all -> 0x00b9 }
            int r3 = r17.getHeight()     // Catch:{ all -> 0x00b9 }
            int r4 = r6.getWidth()     // Catch:{ all -> 0x00b9 }
            int r8 = r6.getHeight()     // Catch:{ all -> 0x00b9 }
            r9.p(r2, r3, r4, r8)     // Catch:{ all -> 0x00b9 }
        L_0x009b:
            r9.f2763c = r10     // Catch:{ all -> 0x00b9 }
            android.graphics.Rect r2 = r9.f2771k     // Catch:{ all -> 0x00b9 }
            r7.set(r2)     // Catch:{ all -> 0x00b9 }
            android.graphics.Matrix r2 = r9.f2773m     // Catch:{ all -> 0x00b9 }
            r5.set(r2)     // Catch:{ all -> 0x00b9 }
            monitor-exit(r1)     // Catch:{ all -> 0x00b9 }
            androidx.camera.core.s0 r10 = new androidx.camera.core.s0
            r1 = r10
            r2 = r16
            r3 = r11
            r4 = r17
            r8 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            com.google.common.util.concurrent.ListenableFuture r0 = androidx.concurrent.futures.c.a(r10)
            goto L_0x00c7
        L_0x00b9:
            r0 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x00b9 }
            throw r0
        L_0x00bc:
            androidx.core.os.o r0 = new androidx.core.os.o
            java.lang.String r1 = "No analyzer or executor currently set."
            r0.<init>(r1)
            com.google.common.util.concurrent.ListenableFuture r0 = u0.f.f(r0)
        L_0x00c7:
            return r0
        L_0x00c8:
            r0 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x00c8 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.u0.e(androidx.camera.core.v1):com.google.common.util.concurrent.ListenableFuture");
    }

    /* access modifiers changed from: package-private */
    public void f() {
        this.f2779s = true;
    }

    /* access modifiers changed from: package-private */
    public abstract void g();

    /* access modifiers changed from: package-private */
    public void j() {
        this.f2779s = false;
        g();
    }

    /* access modifiers changed from: package-private */
    public abstract void o(@NonNull v1 v1Var);

    /* access modifiers changed from: package-private */
    public void r(@Nullable Executor executor, @Nullable r0.a aVar) {
        if (aVar == null) {
            g();
        }
        synchronized (this.f2778r) {
            this.f2761a = aVar;
            this.f2767g = executor;
        }
    }

    /* access modifiers changed from: package-private */
    public void s(boolean z10) {
        this.f2766f = z10;
    }

    /* access modifiers changed from: package-private */
    public void t(int i10) {
        this.f2764d = i10;
    }

    /* access modifiers changed from: package-private */
    public void u(boolean z10) {
        this.f2765e = z10;
    }

    /* access modifiers changed from: package-private */
    public void v(@NonNull a3 a3Var) {
        synchronized (this.f2778r) {
            this.f2768h = a3Var;
        }
    }

    /* access modifiers changed from: package-private */
    public void w(int i10) {
        this.f2762b = i10;
    }

    /* access modifiers changed from: package-private */
    public void x(@NonNull Matrix matrix) {
        synchronized (this.f2778r) {
            this.f2772l = matrix;
            this.f2773m = new Matrix(this.f2772l);
        }
    }

    /* access modifiers changed from: package-private */
    public void y(@NonNull Rect rect) {
        synchronized (this.f2778r) {
            this.f2770j = rect;
            this.f2771k = new Rect(this.f2770j);
        }
    }
}
