package androidx.camera.camera2.internal;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.MeteringRectangle;
import android.os.Build;
import android.util.Rational;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.camera.camera2.internal.t;
import androidx.camera.core.impl.e0;
import androidx.camera.core.impl.j2;
import androidx.camera.core.impl.n;
import androidx.camera.core.impl.p;
import androidx.camera.core.impl.q0;
import androidx.camera.core.impl.w;
import androidx.camera.core.n;
import androidx.concurrent.futures.c;
import java.util.Collections;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import m0.a;
import q0.k;

@RequiresApi
class f2 {

    /* renamed from: v  reason: collision with root package name */
    private static final MeteringRectangle[] f1728v = new MeteringRectangle[0];

    /* renamed from: a  reason: collision with root package name */
    private final t f1729a;

    /* renamed from: b  reason: collision with root package name */
    final Executor f1730b;

    /* renamed from: c  reason: collision with root package name */
    private final ScheduledExecutorService f1731c;

    /* renamed from: d  reason: collision with root package name */
    private volatile boolean f1732d = false;

    /* renamed from: e  reason: collision with root package name */
    private volatile Rational f1733e = null;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    private final k f1734f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f1735g = false;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    Integer f1736h = 0;

    /* renamed from: i  reason: collision with root package name */
    private ScheduledFuture<?> f1737i;

    /* renamed from: j  reason: collision with root package name */
    private ScheduledFuture<?> f1738j;

    /* renamed from: k  reason: collision with root package name */
    long f1739k = 0;

    /* renamed from: l  reason: collision with root package name */
    boolean f1740l = false;

    /* renamed from: m  reason: collision with root package name */
    boolean f1741m = false;

    /* renamed from: n  reason: collision with root package name */
    private int f1742n = 1;

    /* renamed from: o  reason: collision with root package name */
    private t.c f1743o = null;

    /* renamed from: p  reason: collision with root package name */
    private t.c f1744p = null;

    /* renamed from: q  reason: collision with root package name */
    private MeteringRectangle[] f1745q;

    /* renamed from: r  reason: collision with root package name */
    private MeteringRectangle[] f1746r;

    /* renamed from: s  reason: collision with root package name */
    private MeteringRectangle[] f1747s;

    /* renamed from: t  reason: collision with root package name */
    c.a<Object> f1748t;

    /* renamed from: u  reason: collision with root package name */
    c.a<Void> f1749u;

    class a extends n {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c.a f1750a;

        a(c.a aVar) {
            this.f1750a = aVar;
        }

        public void a() {
            c.a aVar = this.f1750a;
            if (aVar != null) {
                aVar.f(new n.a("Camera is closed"));
            }
        }

        public void b(@NonNull w wVar) {
            c.a aVar = this.f1750a;
            if (aVar != null) {
                aVar.c(wVar);
            }
        }

        public void c(@NonNull p pVar) {
            c.a aVar = this.f1750a;
            if (aVar != null) {
                aVar.f(new e0.b(pVar));
            }
        }
    }

    class b extends androidx.camera.core.impl.n {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c.a f1752a;

        b(c.a aVar) {
            this.f1752a = aVar;
        }

        public void a() {
            c.a aVar = this.f1752a;
            if (aVar != null) {
                aVar.f(new n.a("Camera is closed"));
            }
        }

        public void b(@NonNull w wVar) {
            c.a aVar = this.f1752a;
            if (aVar != null) {
                aVar.c(null);
            }
        }

        public void c(@NonNull p pVar) {
            c.a aVar = this.f1752a;
            if (aVar != null) {
                aVar.f(new e0.b(pVar));
            }
        }
    }

    f2(@NonNull t tVar, @NonNull ScheduledExecutorService scheduledExecutorService, @NonNull Executor executor, @NonNull j2 j2Var) {
        MeteringRectangle[] meteringRectangleArr = f1728v;
        this.f1745q = meteringRectangleArr;
        this.f1746r = meteringRectangleArr;
        this.f1747s = meteringRectangleArr;
        this.f1748t = null;
        this.f1749u = null;
        this.f1729a = tVar;
        this.f1730b = executor;
        this.f1731c = scheduledExecutorService;
        this.f1734f = new k(j2Var);
    }

    private void f() {
        ScheduledFuture<?> scheduledFuture = this.f1738j;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.f1738j = null;
        }
    }

    private void g() {
        c.a<Void> aVar = this.f1749u;
        if (aVar != null) {
            aVar.c(null);
            this.f1749u = null;
        }
    }

    private void h() {
        ScheduledFuture<?> scheduledFuture = this.f1737i;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.f1737i = null;
        }
    }

    private void i(String str) {
        this.f1729a.Y(this.f1743o);
        c.a<Object> aVar = this.f1748t;
        if (aVar != null) {
            aVar.f(new n.a(str));
            this.f1748t = null;
        }
    }

    private void j(String str) {
        this.f1729a.Y(this.f1744p);
        c.a<Void> aVar = this.f1749u;
        if (aVar != null) {
            aVar.f(new n.a(str));
            this.f1749u = null;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean l(int i10, long j10, TotalCaptureResult totalCaptureResult) {
        if (((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_MODE)).intValue() != i10 || !t.M(totalCaptureResult, j10)) {
            return false;
        }
        g();
        return true;
    }

    private boolean p() {
        return this.f1745q.length > 0;
    }

    /* access modifiers changed from: package-private */
    public void b(@NonNull a.C0162a aVar) {
        int i10;
        if (this.f1735g) {
            i10 = 1;
        } else {
            i10 = k();
        }
        aVar.e(CaptureRequest.CONTROL_AF_MODE, Integer.valueOf(this.f1729a.D(i10)));
        MeteringRectangle[] meteringRectangleArr = this.f1745q;
        if (meteringRectangleArr.length != 0) {
            aVar.e(CaptureRequest.CONTROL_AF_REGIONS, meteringRectangleArr);
        }
        MeteringRectangle[] meteringRectangleArr2 = this.f1746r;
        if (meteringRectangleArr2.length != 0) {
            aVar.e(CaptureRequest.CONTROL_AE_REGIONS, meteringRectangleArr2);
        }
        MeteringRectangle[] meteringRectangleArr3 = this.f1747s;
        if (meteringRectangleArr3.length != 0) {
            aVar.e(CaptureRequest.CONTROL_AWB_REGIONS, meteringRectangleArr3);
        }
    }

    /* access modifiers changed from: package-private */
    public void c(boolean z10, boolean z11) {
        if (this.f1732d) {
            q0.a aVar = new q0.a();
            aVar.r(true);
            aVar.q(this.f1742n);
            a.C0162a aVar2 = new a.C0162a();
            if (z10) {
                aVar2.e(CaptureRequest.CONTROL_AF_TRIGGER, 2);
            }
            if (Build.VERSION.SDK_INT >= 23 && z11) {
                aVar2.e(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 2);
            }
            aVar.e(aVar2.c());
            this.f1729a.f0(Collections.singletonList(aVar.h()));
        }
    }

    /* access modifiers changed from: package-private */
    public void d(@Nullable c.a<Void> aVar) {
        j("Cancelled by another cancelFocusAndMetering()");
        i("Cancelled by cancelFocusAndMetering()");
        this.f1749u = aVar;
        h();
        f();
        if (p()) {
            c(true, false);
        }
        MeteringRectangle[] meteringRectangleArr = f1728v;
        this.f1745q = meteringRectangleArr;
        this.f1746r = meteringRectangleArr;
        this.f1747s = meteringRectangleArr;
        this.f1735g = false;
        long i02 = this.f1729a.i0();
        if (this.f1749u != null) {
            e2 e2Var = new e2(this, this.f1729a.D(k()), i02);
            this.f1744p = e2Var;
            this.f1729a.t(e2Var);
        }
    }

    /* access modifiers changed from: package-private */
    public void e() {
        d((c.a<Void>) null);
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public int k() {
        return this.f1742n != 3 ? 4 : 3;
    }

    /* access modifiers changed from: package-private */
    public void m(boolean z10) {
        if (z10 != this.f1732d) {
            this.f1732d = z10;
            if (!this.f1732d) {
                e();
            }
        }
    }

    public void n(@Nullable Rational rational) {
        this.f1733e = rational;
    }

    /* access modifiers changed from: package-private */
    public void o(int i10) {
        this.f1742n = i10;
    }

    /* access modifiers changed from: package-private */
    public void q(@Nullable c.a<Void> aVar) {
        if (this.f1732d) {
            q0.a aVar2 = new q0.a();
            aVar2.q(this.f1742n);
            aVar2.r(true);
            a.C0162a aVar3 = new a.C0162a();
            aVar3.e(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 1);
            aVar2.e(aVar3.c());
            aVar2.c(new b(aVar));
            this.f1729a.f0(Collections.singletonList(aVar2.h()));
        } else if (aVar != null) {
            aVar.f(new n.a("Camera is not active."));
        }
    }

    /* access modifiers changed from: package-private */
    public void r(@Nullable c.a<w> aVar, boolean z10) {
        if (this.f1732d) {
            q0.a aVar2 = new q0.a();
            aVar2.q(this.f1742n);
            aVar2.r(true);
            a.C0162a aVar3 = new a.C0162a();
            aVar3.e(CaptureRequest.CONTROL_AF_TRIGGER, 1);
            if (z10) {
                aVar3.e(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(this.f1729a.C(1)));
            }
            aVar2.e(aVar3.c());
            aVar2.c(new a(aVar));
            this.f1729a.f0(Collections.singletonList(aVar2.h()));
        } else if (aVar != null) {
            aVar.f(new n.a("Camera is not active."));
        }
    }
}
