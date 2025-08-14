package androidx.camera.camera2.internal;

import android.graphics.Rect;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.util.ArrayMap;
import android.util.Rational;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.camera.core.e2;
import androidx.camera.core.impl.e0;
import androidx.camera.core.impl.j2;
import androidx.camera.core.impl.n;
import androidx.camera.core.impl.n2;
import androidx.camera.core.impl.p;
import androidx.camera.core.impl.q0;
import androidx.camera.core.impl.u0;
import androidx.camera.core.impl.v2;
import androidx.camera.core.impl.w;
import androidx.camera.core.n;
import androidx.concurrent.futures.c;
import androidx.core.util.i;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicLong;
import m0.a;
import n0.f0;
import r0.g;
import r0.j;
import u0.d;
import u0.f;

@RequiresApi
public class t implements e0 {
    @VisibleForTesting

    /* renamed from: b  reason: collision with root package name */
    final b f1985b;

    /* renamed from: c  reason: collision with root package name */
    final Executor f1986c;

    /* renamed from: d  reason: collision with root package name */
    private final Object f1987d = new Object();

    /* renamed from: e  reason: collision with root package name */
    private final f0 f1988e;

    /* renamed from: f  reason: collision with root package name */
    private final e0.c f1989f;

    /* renamed from: g  reason: collision with root package name */
    private final n2.b f1990g;

    /* renamed from: h  reason: collision with root package name */
    private final f2 f1991h;

    /* renamed from: i  reason: collision with root package name */
    private final j3 f1992i;

    /* renamed from: j  reason: collision with root package name */
    private final i3 f1993j;

    /* renamed from: k  reason: collision with root package name */
    private final c2 f1994k;
    @VisibleForTesting

    /* renamed from: l  reason: collision with root package name */
    l3 f1995l;

    /* renamed from: m  reason: collision with root package name */
    private final g f1996m;

    /* renamed from: n  reason: collision with root package name */
    private final o0 f1997n;

    /* renamed from: o  reason: collision with root package name */
    private int f1998o;

    /* renamed from: p  reason: collision with root package name */
    private volatile boolean f1999p;

    /* renamed from: q  reason: collision with root package name */
    private volatile int f2000q;

    /* renamed from: r  reason: collision with root package name */
    private final q0.a f2001r;

    /* renamed from: s  reason: collision with root package name */
    private final q0.b f2002s;

    /* renamed from: t  reason: collision with root package name */
    private final AtomicLong f2003t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    private volatile ListenableFuture<Void> f2004u;

    /* renamed from: v  reason: collision with root package name */
    private int f2005v;

    /* renamed from: w  reason: collision with root package name */
    private long f2006w;

    /* renamed from: x  reason: collision with root package name */
    private final a f2007x;

    @RequiresApi
    static final class a extends n {

        /* renamed from: a  reason: collision with root package name */
        Set<n> f2008a = new HashSet();

        /* renamed from: b  reason: collision with root package name */
        Map<n, Executor> f2009b = new ArrayMap();

        a() {
        }

        public void a() {
            for (n next : this.f2008a) {
                try {
                    this.f2009b.get(next).execute(new r(next));
                } catch (RejectedExecutionException e10) {
                    e2.d("Camera2CameraControlImp", "Executor rejected to invoke onCaptureCancelled.", e10);
                }
            }
        }

        public void b(@NonNull w wVar) {
            for (n next : this.f2008a) {
                try {
                    this.f2009b.get(next).execute(new s(next, wVar));
                } catch (RejectedExecutionException e10) {
                    e2.d("Camera2CameraControlImp", "Executor rejected to invoke onCaptureCompleted.", e10);
                }
            }
        }

        public void c(@NonNull p pVar) {
            for (n next : this.f2008a) {
                try {
                    this.f2009b.get(next).execute(new q(next, pVar));
                } catch (RejectedExecutionException e10) {
                    e2.d("Camera2CameraControlImp", "Executor rejected to invoke onCaptureFailed.", e10);
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void g(@NonNull Executor executor, @NonNull n nVar) {
            this.f2008a.add(nVar);
            this.f2009b.put(nVar, executor);
        }

        /* access modifiers changed from: package-private */
        public void k(@NonNull n nVar) {
            this.f2008a.remove(nVar);
            this.f2009b.remove(nVar);
        }
    }

    static final class b extends CameraCaptureSession.CaptureCallback {

        /* renamed from: a  reason: collision with root package name */
        final Set<c> f2010a = new HashSet();

        /* renamed from: b  reason: collision with root package name */
        private final Executor f2011b;

        b(@NonNull Executor executor) {
            this.f2011b = executor;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void c(TotalCaptureResult totalCaptureResult) {
            HashSet hashSet = new HashSet();
            for (c next : this.f2010a) {
                if (next.a(totalCaptureResult)) {
                    hashSet.add(next);
                }
            }
            if (!hashSet.isEmpty()) {
                this.f2010a.removeAll(hashSet);
            }
        }

        /* access modifiers changed from: package-private */
        public void b(@NonNull c cVar) {
            this.f2010a.add(cVar);
        }

        /* access modifiers changed from: package-private */
        public void d(@NonNull c cVar) {
            this.f2010a.remove(cVar);
        }

        public void onCaptureCompleted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull TotalCaptureResult totalCaptureResult) {
            this.f2011b.execute(new u(this, totalCaptureResult));
        }
    }

    public interface c {
        boolean a(@NonNull TotalCaptureResult totalCaptureResult);
    }

    t(@NonNull f0 f0Var, @NonNull ScheduledExecutorService scheduledExecutorService, @NonNull Executor executor, @NonNull e0.c cVar, @NonNull j2 j2Var) {
        n2.b bVar = new n2.b();
        this.f1990g = bVar;
        this.f1998o = 0;
        this.f1999p = false;
        this.f2000q = 2;
        this.f2003t = new AtomicLong(0);
        this.f2004u = f.h(null);
        this.f2005v = 1;
        this.f2006w = 0;
        a aVar = new a();
        this.f2007x = aVar;
        this.f1988e = f0Var;
        this.f1989f = cVar;
        this.f1986c = executor;
        b bVar2 = new b(executor);
        this.f1985b = bVar2;
        bVar.t(this.f2005v);
        bVar.i(o1.d(bVar2));
        bVar.i(aVar);
        this.f1994k = new c2(this, f0Var, executor);
        this.f1991h = new f2(this, scheduledExecutorService, executor, j2Var);
        this.f1992i = new j3(this, f0Var, executor);
        this.f1993j = new i3(this, f0Var, executor);
        if (Build.VERSION.SDK_INT >= 23) {
            this.f1995l = new t3(f0Var);
        } else {
            this.f1995l = new u3();
        }
        this.f2001r = new q0.a(j2Var);
        this.f2002s = new q0.b(j2Var);
        this.f1996m = new g(this, executor);
        this.f1997n = new o0(this, f0Var, j2Var, executor);
        executor.execute(new m(this));
    }

    private int E(int i10) {
        int[] iArr = (int[]) this.f1988e.a(CameraCharacteristics.CONTROL_AWB_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        if (L(i10, iArr)) {
            return i10;
        }
        if (L(1, iArr)) {
            return 1;
        }
        return 0;
    }

    private boolean K() {
        return G() > 0;
    }

    private boolean L(int i10, int[] iArr) {
        for (int i11 : iArr) {
            if (i10 == i11) {
                return true;
            }
        }
        return false;
    }

    static boolean M(@NonNull TotalCaptureResult totalCaptureResult, long j10) {
        Long l10;
        if (totalCaptureResult.getRequest() == null) {
            return false;
        }
        Object tag = totalCaptureResult.getRequest().getTag();
        if (!(tag instanceof v2) || (l10 = (Long) ((v2) tag).c("CameraControlSessionUpdateId")) == null || l10.longValue() < j10) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void O() {
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P(Executor executor, n nVar) {
        this.f2007x.g(executor, nVar);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void Q() {
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R() {
        t(this.f1996m.l());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S(n nVar) {
        this.f2007x.k(nVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ListenableFuture T(List list, int i10, int i11, int i12, Void voidR) throws Exception {
        return this.f1997n.e(list, i10, i11, i12);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U(c.a aVar) {
        f.k(j0(i0()), aVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object V(c.a aVar) throws Exception {
        this.f1986c.execute(new o(this, aVar));
        return "updateSessionConfigAsync";
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean W(long j10, c.a aVar, TotalCaptureResult totalCaptureResult) {
        if (!M(totalCaptureResult, j10)) {
            return false;
        }
        aVar.c(null);
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object X(long j10, c.a aVar) throws Exception {
        t(new f(j10, aVar));
        return "waitForSessionUpdateId:" + j10;
    }

    @NonNull
    private ListenableFuture<Void> j0(long j10) {
        return androidx.concurrent.futures.c.a(new g(this, j10));
    }

    @NonNull
    public n2 A() {
        this.f1990g.t(this.f2005v);
        this.f1990g.r(B());
        Object K = this.f1996m.k().K((Object) null);
        if (K != null && (K instanceof Integer)) {
            this.f1990g.l("Camera2CameraControl", K);
        }
        this.f1990g.l("CameraControlSessionUpdateId", Long.valueOf(this.f2006w));
        return this.f1990g.m();
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0070 A[LOOP:0: B:10:0x006a->B:12:0x0070, LOOP_END] */
    @androidx.annotation.VisibleForTesting
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public androidx.camera.core.impl.u0 B() {
        /*
            r7 = this;
            m0.a$a r0 = new m0.a$a
            r0.<init>()
            android.hardware.camera2.CaptureRequest$Key r1 = android.hardware.camera2.CaptureRequest.CONTROL_MODE
            r2 = 1
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            r0.e(r1, r3)
            androidx.camera.camera2.internal.f2 r1 = r7.f1991h
            r1.b(r0)
            q0.a r1 = r7.f2001r
            r1.a(r0)
            androidx.camera.camera2.internal.j3 r1 = r7.f1992i
            r1.a(r0)
            boolean r1 = r7.f1999p
            r3 = 2
            if (r1 == 0) goto L_0x002d
            android.hardware.camera2.CaptureRequest$Key r1 = android.hardware.camera2.CaptureRequest.FLASH_MODE
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r0.e(r1, r3)
            goto L_0x0033
        L_0x002d:
            int r1 = r7.f2000q
            if (r1 == 0) goto L_0x0037
            if (r1 == r2) goto L_0x0035
        L_0x0033:
            r1 = 1
            goto L_0x003d
        L_0x0035:
            r1 = 3
            goto L_0x003d
        L_0x0037:
            q0.b r1 = r7.f2002s
            int r1 = r1.a(r3)
        L_0x003d:
            android.hardware.camera2.CaptureRequest$Key r3 = android.hardware.camera2.CaptureRequest.CONTROL_AE_MODE
            int r1 = r7.C(r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.e(r3, r1)
            android.hardware.camera2.CaptureRequest$Key r1 = android.hardware.camera2.CaptureRequest.CONTROL_AWB_MODE
            int r2 = r7.E(r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.e(r1, r2)
            androidx.camera.camera2.internal.c2 r1 = r7.f1994k
            r1.k(r0)
            r0.g r1 = r7.f1996m
            m0.a r1 = r1.k()
            java.util.Set r2 = r1.c()
            java.util.Iterator r2 = r2.iterator()
        L_0x006a:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0084
            java.lang.Object r3 = r2.next()
            androidx.camera.core.impl.u0$a r3 = (androidx.camera.core.impl.u0.a) r3
            androidx.camera.core.impl.z1 r4 = r0.a()
            androidx.camera.core.impl.u0$c r5 = androidx.camera.core.impl.u0.c.ALWAYS_OVERRIDE
            java.lang.Object r6 = r1.a(r3)
            r4.k(r3, r5, r6)
            goto L_0x006a
        L_0x0084:
            m0.a r0 = r0.c()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.internal.t.B():androidx.camera.core.impl.u0");
    }

    /* access modifiers changed from: package-private */
    public int C(int i10) {
        int[] iArr = (int[]) this.f1988e.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        if (L(i10, iArr)) {
            return i10;
        }
        if (L(1, iArr)) {
            return 1;
        }
        return 0;
    }

    /* access modifiers changed from: package-private */
    public int D(int i10) {
        int[] iArr = (int[]) this.f1988e.a(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        if (L(i10, iArr)) {
            return i10;
        }
        if (L(4, iArr)) {
            return 4;
        }
        if (L(1, iArr)) {
            return 1;
        }
        return 0;
    }

    @NonNull
    public i3 F() {
        return this.f1993j;
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public int G() {
        int i10;
        synchronized (this.f1987d) {
            i10 = this.f1998o;
        }
        return i10;
    }

    @NonNull
    public j3 H() {
        return this.f1992i;
    }

    @NonNull
    public l3 I() {
        return this.f1995l;
    }

    /* access modifiers changed from: package-private */
    public void J() {
        synchronized (this.f1987d) {
            this.f1998o++;
        }
    }

    /* access modifiers changed from: package-private */
    public boolean N() {
        return this.f1999p;
    }

    /* access modifiers changed from: package-private */
    public void Y(@NonNull c cVar) {
        this.f1985b.d(cVar);
    }

    /* access modifiers changed from: package-private */
    public void Z(@NonNull n nVar) {
        this.f1986c.execute(new h(this, nVar));
    }

    public void a(@NonNull n2.b bVar) {
        this.f1995l.a(bVar);
    }

    /* access modifiers changed from: package-private */
    public void a0() {
        d0(1);
    }

    @NonNull
    public ListenableFuture<List<Void>> b(@NonNull List<q0> list, int i10, int i11) {
        if (!K()) {
            e2.l("Camera2CameraControlImp", "Camera is not active.");
            return f.f(new n.a("Camera is not active."));
        }
        return d.a(f.j(this.f2004u)).e(new l(this, list, i10, y(), i11), this.f1986c);
    }

    /* access modifiers changed from: package-private */
    public void b0(boolean z10) {
        this.f1991h.m(z10);
        this.f1992i.f(z10);
        this.f1993j.j(z10);
        this.f1994k.j(z10);
        this.f1996m.s(z10);
    }

    @NonNull
    public Rect c() {
        return (Rect) i.g((Rect) this.f1988e.a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE));
    }

    public void c0(@Nullable Rational rational) {
        this.f1991h.n(rational);
    }

    public void d(int i10) {
        if (!K()) {
            e2.l("Camera2CameraControlImp", "Camera is not active.");
            return;
        }
        this.f2000q = i10;
        l3 l3Var = this.f1995l;
        boolean z10 = true;
        if (!(this.f2000q == 1 || this.f2000q == 0)) {
            z10 = false;
        }
        l3Var.c(z10);
        this.f2004u = h0();
    }

    /* access modifiers changed from: package-private */
    public void d0(int i10) {
        this.f2005v = i10;
        this.f1991h.o(i10);
        this.f1997n.d(this.f2005v);
    }

    @NonNull
    public ListenableFuture<Void> e(boolean z10) {
        if (!K()) {
            return f.f(new n.a("Camera is not active."));
        }
        return f.j(this.f1993j.d(z10));
    }

    public void e0(boolean z10) {
        this.f1995l.d(z10);
    }

    @NonNull
    public u0 f() {
        return this.f1996m.k();
    }

    /* access modifiers changed from: package-private */
    public void f0(List<q0> list) {
        this.f1989f.b(list);
    }

    public void g(@NonNull u0 u0Var) {
        this.f1996m.g(j.a.e(u0Var).d()).addListener(new n(), t0.a.a());
    }

    public void g0() {
        this.f1986c.execute(new p(this));
    }

    @NonNull
    public ListenableFuture<Integer> h(int i10) {
        if (!K()) {
            return f.f(new n.a("Camera is not active."));
        }
        return this.f1994k.l(i10);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public ListenableFuture<Void> h0() {
        return f.j(androidx.concurrent.futures.c.a(new i(this)));
    }

    public void i() {
        this.f1996m.i().addListener(new j(), t0.a.a());
    }

    /* access modifiers changed from: package-private */
    public long i0() {
        this.f2006w = this.f2003t.getAndIncrement();
        this.f1989f.a();
        return this.f2006w;
    }

    /* access modifiers changed from: package-private */
    public void t(@NonNull c cVar) {
        this.f1985b.b(cVar);
    }

    /* access modifiers changed from: package-private */
    public void u(@NonNull Executor executor, @NonNull androidx.camera.core.impl.n nVar) {
        this.f1986c.execute(new k(this, executor, nVar));
    }

    /* access modifiers changed from: package-private */
    public void v() {
        synchronized (this.f1987d) {
            int i10 = this.f1998o;
            if (i10 != 0) {
                this.f1998o = i10 - 1;
            } else {
                throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void w(boolean z10) {
        this.f1999p = z10;
        if (!z10) {
            q0.a aVar = new q0.a();
            aVar.q(this.f2005v);
            aVar.r(true);
            a.C0162a aVar2 = new a.C0162a();
            aVar2.e(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(C(1)));
            aVar2.e(CaptureRequest.FLASH_MODE, 0);
            aVar.e(aVar2.c());
            f0(Collections.singletonList(aVar.h()));
        }
        i0();
    }

    @NonNull
    public c2 x() {
        return this.f1994k;
    }

    public int y() {
        return this.f2000q;
    }

    @NonNull
    public f2 z() {
        return this.f1991h;
    }
}
