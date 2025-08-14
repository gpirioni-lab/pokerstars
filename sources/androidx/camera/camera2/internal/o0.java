package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.camera.camera2.internal.t;
import androidx.camera.core.e2;
import androidx.camera.core.impl.j2;
import androidx.camera.core.impl.n;
import androidx.camera.core.impl.p;
import androidx.camera.core.impl.q;
import androidx.camera.core.impl.q0;
import androidx.camera.core.impl.r;
import androidx.camera.core.impl.s;
import androidx.camera.core.impl.t;
import androidx.camera.core.impl.w;
import androidx.camera.core.impl.x;
import androidx.camera.core.r1;
import androidx.camera.core.v1;
import androidx.concurrent.futures.c;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import m0.a;
import n0.f0;
import q0.l;

@RequiresApi
class o0 {

    /* renamed from: g  reason: collision with root package name */
    private static final Set<s> f1885g = Collections.unmodifiableSet(EnumSet.of(s.PASSIVE_FOCUSED, s.PASSIVE_NOT_FOCUSED, s.LOCKED_FOCUSED, s.LOCKED_NOT_FOCUSED));

    /* renamed from: h  reason: collision with root package name */
    private static final Set<t> f1886h = Collections.unmodifiableSet(EnumSet.of(t.CONVERGED, t.UNKNOWN));

    /* renamed from: i  reason: collision with root package name */
    private static final Set<q> f1887i;

    /* renamed from: j  reason: collision with root package name */
    private static final Set<q> f1888j;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final t f1889a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final q0.s f1890b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final j2 f1891c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private final Executor f1892d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f1893e;

    /* renamed from: f  reason: collision with root package name */
    private int f1894f = 1;

    static class a implements d {

        /* renamed from: a  reason: collision with root package name */
        private final t f1895a;

        /* renamed from: b  reason: collision with root package name */
        private final l f1896b;

        /* renamed from: c  reason: collision with root package name */
        private final int f1897c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f1898d = false;

        a(@NonNull t tVar, int i10, @NonNull l lVar) {
            this.f1895a = tVar;
            this.f1897c = i10;
            this.f1896b = lVar;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ Object f(c.a aVar) throws Exception {
            this.f1895a.z().q(aVar);
            this.f1896b.b();
            return "AePreCapture";
        }

        @NonNull
        public ListenableFuture<Boolean> a(@Nullable TotalCaptureResult totalCaptureResult) {
            if (!o0.b(this.f1897c, totalCaptureResult)) {
                return u0.f.h(Boolean.FALSE);
            }
            e2.a("Camera2CapturePipeline", "Trigger AE");
            this.f1898d = true;
            return u0.d.a(androidx.concurrent.futures.c.a(new m0(this))).d(new n0(), t0.a.a());
        }

        public boolean b() {
            return this.f1897c == 0;
        }

        public void c() {
            if (this.f1898d) {
                e2.a("Camera2CapturePipeline", "cancel TriggerAePreCapture");
                this.f1895a.z().c(false, true);
                this.f1896b.a();
            }
        }
    }

    static class b implements d {

        /* renamed from: a  reason: collision with root package name */
        private final t f1899a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f1900b = false;

        b(@NonNull t tVar) {
            this.f1899a = tVar;
        }

        @NonNull
        public ListenableFuture<Boolean> a(@Nullable TotalCaptureResult totalCaptureResult) {
            Integer num;
            ListenableFuture<Boolean> h10 = u0.f.h(Boolean.TRUE);
            if (totalCaptureResult == null || (num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_MODE)) == null) {
                return h10;
            }
            int intValue = num.intValue();
            if (intValue == 1 || intValue == 2) {
                e2.a("Camera2CapturePipeline", "TriggerAf? AF mode auto");
                Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE);
                if (num2 != null && num2.intValue() == 0) {
                    e2.a("Camera2CapturePipeline", "Trigger AF");
                    this.f1900b = true;
                    this.f1899a.z().r((c.a<w>) null, false);
                }
            }
            return h10;
        }

        public boolean b() {
            return true;
        }

        public void c() {
            if (this.f1900b) {
                e2.a("Camera2CapturePipeline", "cancel TriggerAF");
                this.f1899a.z().c(true, false);
            }
        }
    }

    @VisibleForTesting
    static class c {

        /* renamed from: i  reason: collision with root package name */
        private static final long f1901i;

        /* renamed from: j  reason: collision with root package name */
        private static final long f1902j;

        /* renamed from: a  reason: collision with root package name */
        private final int f1903a;

        /* renamed from: b  reason: collision with root package name */
        private final Executor f1904b;

        /* renamed from: c  reason: collision with root package name */
        private final t f1905c;

        /* renamed from: d  reason: collision with root package name */
        private final l f1906d;

        /* renamed from: e  reason: collision with root package name */
        private final boolean f1907e;

        /* renamed from: f  reason: collision with root package name */
        private long f1908f = f1901i;

        /* renamed from: g  reason: collision with root package name */
        final List<d> f1909g = new ArrayList();

        /* renamed from: h  reason: collision with root package name */
        private final d f1910h = new a();

        class a implements d {
            a() {
            }

            @NonNull
            public ListenableFuture<Boolean> a(@Nullable TotalCaptureResult totalCaptureResult) {
                ArrayList arrayList = new ArrayList();
                for (d a10 : c.this.f1909g) {
                    arrayList.add(a10.a(totalCaptureResult));
                }
                return u0.f.o(u0.f.c(arrayList), new v0(), t0.a.a());
            }

            public boolean b() {
                for (d b10 : c.this.f1909g) {
                    if (b10.b()) {
                        return true;
                    }
                }
                return false;
            }

            public void c() {
                for (d c10 : c.this.f1909g) {
                    c10.c();
                }
            }
        }

        class b extends n {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ c.a f1912a;

            b(c.a aVar) {
                this.f1912a = aVar;
            }

            public void a() {
                this.f1912a.f(new r1(3, "Capture request is cancelled because camera is closed", (Throwable) null));
            }

            public void b(@NonNull w wVar) {
                this.f1912a.c(null);
            }

            public void c(@NonNull p pVar) {
                this.f1912a.f(new r1(2, "Capture request failed with reason " + pVar.a(), (Throwable) null));
            }
        }

        static {
            TimeUnit timeUnit = TimeUnit.SECONDS;
            f1901i = timeUnit.toNanos(1);
            f1902j = timeUnit.toNanos(5);
        }

        c(int i10, @NonNull Executor executor, @NonNull t tVar, boolean z10, @NonNull l lVar) {
            this.f1903a = i10;
            this.f1904b = executor;
            this.f1905c = tVar;
            this.f1907e = z10;
            this.f1906d = lVar;
        }

        private void g(@NonNull q0.a aVar) {
            a.C0162a aVar2 = new a.C0162a();
            aVar2.e(CaptureRequest.CONTROL_AE_MODE, 3);
            aVar.e(aVar2.c());
        }

        private void h(@NonNull q0.a aVar, @NonNull q0 q0Var) {
            int i10;
            if (this.f1903a == 3 && !this.f1907e) {
                i10 = 4;
            } else if (q0Var.g() == -1 || q0Var.g() == 5) {
                i10 = 2;
            } else {
                i10 = -1;
            }
            if (i10 != -1) {
                aVar.q(i10);
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ ListenableFuture j(int i10, TotalCaptureResult totalCaptureResult) throws Exception {
            if (o0.b(i10, totalCaptureResult)) {
                o(f1902j);
            }
            return this.f1910h.a(totalCaptureResult);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ ListenableFuture l(Boolean bool) throws Exception {
            if (Boolean.TRUE.equals(bool)) {
                return o0.f(this.f1908f, this.f1905c, new u0());
            }
            return u0.f.h(null);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ ListenableFuture m(List list, int i10, TotalCaptureResult totalCaptureResult) throws Exception {
            return p(list, i10);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ Object n(q0.a aVar, c.a aVar2) throws Exception {
            aVar.c(new b(aVar2));
            return "submitStillCapture";
        }

        private void o(long j10) {
            this.f1908f = j10;
        }

        /* access modifiers changed from: package-private */
        public void f(@NonNull d dVar) {
            this.f1909g.add(dVar);
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public ListenableFuture<List<Void>> i(@NonNull List<q0> list, int i10) {
            ListenableFuture listenableFuture;
            ListenableFuture h10 = u0.f.h(null);
            if (!this.f1909g.isEmpty()) {
                if (this.f1910h.b()) {
                    listenableFuture = o0.f(0, this.f1905c, (e.a) null);
                } else {
                    listenableFuture = u0.f.h(null);
                }
                h10 = u0.d.a(listenableFuture).e(new p0(this, i10), this.f1904b).e(new q0(this), this.f1904b);
            }
            u0.d e10 = u0.d.a(h10).e(new r0(this, list, i10), this.f1904b);
            d dVar = this.f1910h;
            Objects.requireNonNull(dVar);
            e10.addListener(new s0(dVar), this.f1904b);
            return e10;
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public ListenableFuture<List<Void>> p(@NonNull List<q0> list, int i10) {
            boolean z10;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (q0 next : list) {
                q0.a k10 = q0.a.k(next);
                w wVar = null;
                if (next.g() == 5 && !this.f1905c.I().g() && !this.f1905c.I().b()) {
                    v1 e10 = this.f1905c.I().e();
                    if (e10 == null || !this.f1905c.I().f(e10)) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    if (z10) {
                        wVar = x.a(e10.G0());
                    }
                }
                if (wVar != null) {
                    k10.o(wVar);
                } else {
                    h(k10, next);
                }
                if (this.f1906d.c(i10)) {
                    g(k10);
                }
                arrayList.add(androidx.concurrent.futures.c.a(new t0(this, k10)));
                arrayList2.add(k10.h());
            }
            this.f1905c.f0(arrayList2);
            return u0.f.c(arrayList);
        }
    }

    interface d {
        @NonNull
        ListenableFuture<Boolean> a(@Nullable TotalCaptureResult totalCaptureResult);

        boolean b();

        void c();
    }

    static class e implements t.c {

        /* renamed from: a  reason: collision with root package name */
        private c.a<TotalCaptureResult> f1914a;

        /* renamed from: b  reason: collision with root package name */
        private final ListenableFuture<TotalCaptureResult> f1915b = androidx.concurrent.futures.c.a(new w0(this));

        /* renamed from: c  reason: collision with root package name */
        private final long f1916c;

        /* renamed from: d  reason: collision with root package name */
        private final a f1917d;

        /* renamed from: e  reason: collision with root package name */
        private volatile Long f1918e = null;

        interface a {
            boolean a(@NonNull TotalCaptureResult totalCaptureResult);
        }

        e(long j10, @Nullable a aVar) {
            this.f1916c = j10;
            this.f1917d = aVar;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ Object d(c.a aVar) throws Exception {
            this.f1914a = aVar;
            return "waitFor3AResult";
        }

        public boolean a(@NonNull TotalCaptureResult totalCaptureResult) {
            Long l10 = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP);
            if (l10 != null && this.f1918e == null) {
                this.f1918e = l10;
            }
            Long l11 = this.f1918e;
            if (0 == this.f1916c || l11 == null || l10 == null || l10.longValue() - l11.longValue() <= this.f1916c) {
                a aVar = this.f1917d;
                if (aVar != null && !aVar.a(totalCaptureResult)) {
                    return false;
                }
                this.f1914a.c(totalCaptureResult);
                return true;
            }
            this.f1914a.c(null);
            e2.a("Camera2CapturePipeline", "Wait for capture result timeout, current:" + l10 + " first: " + l11);
            return true;
        }

        @NonNull
        public ListenableFuture<TotalCaptureResult> c() {
            return this.f1915b;
        }
    }

    static class f implements d {

        /* renamed from: e  reason: collision with root package name */
        private static final long f1919e = TimeUnit.SECONDS.toNanos(2);

        /* renamed from: a  reason: collision with root package name */
        private final t f1920a;

        /* renamed from: b  reason: collision with root package name */
        private final int f1921b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f1922c = false;

        /* renamed from: d  reason: collision with root package name */
        private final Executor f1923d;

        f(@NonNull t tVar, int i10, @NonNull Executor executor) {
            this.f1920a = tVar;
            this.f1921b = i10;
            this.f1923d = executor;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ Object h(c.a aVar) throws Exception {
            this.f1920a.F().g(aVar, true);
            return "TorchOn";
        }

        /* access modifiers changed from: private */
        public /* synthetic */ ListenableFuture j(Void voidR) throws Exception {
            return o0.f(f1919e, this.f1920a, new x0());
        }

        @NonNull
        public ListenableFuture<Boolean> a(@Nullable TotalCaptureResult totalCaptureResult) {
            if (o0.b(this.f1921b, totalCaptureResult)) {
                if (this.f1920a.N()) {
                    e2.a("Camera2CapturePipeline", "Torch already on, not turn on");
                } else {
                    e2.a("Camera2CapturePipeline", "Turn on torch");
                    this.f1922c = true;
                    return u0.d.a(androidx.concurrent.futures.c.a(new y0(this))).e(new z0(this), this.f1923d).d(new a1(), t0.a.a());
                }
            }
            return u0.f.h(Boolean.FALSE);
        }

        public boolean b() {
            return this.f1921b == 0;
        }

        public void c() {
            if (this.f1922c) {
                this.f1920a.F().g((c.a<Void>) null, false);
                e2.a("Camera2CapturePipeline", "Turn off torch");
            }
        }
    }

    static {
        q qVar = q.CONVERGED;
        q qVar2 = q.FLASH_REQUIRED;
        q qVar3 = q.UNKNOWN;
        Set<q> unmodifiableSet = Collections.unmodifiableSet(EnumSet.of(qVar, qVar2, qVar3));
        f1887i = unmodifiableSet;
        EnumSet<q> copyOf = EnumSet.copyOf(unmodifiableSet);
        copyOf.remove(qVar2);
        copyOf.remove(qVar3);
        f1888j = Collections.unmodifiableSet(copyOf);
    }

    o0(@NonNull t tVar, @NonNull f0 f0Var, @NonNull j2 j2Var, @NonNull Executor executor) {
        boolean z10 = true;
        this.f1889a = tVar;
        Integer num = (Integer) f0Var.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        this.f1893e = (num == null || num.intValue() != 2) ? false : z10;
        this.f1892d = executor;
        this.f1891c = j2Var;
        this.f1890b = new q0.s(j2Var);
    }

    /* access modifiers changed from: package-private */
    public static boolean a(@Nullable TotalCaptureResult totalCaptureResult, boolean z10) {
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        if (totalCaptureResult == null) {
            return false;
        }
        e eVar = new e(totalCaptureResult);
        if (eVar.h() == r.OFF || eVar.h() == r.UNKNOWN || f1885g.contains(eVar.e())) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_MODE)).intValue() == 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (!z10 ? z12 || f1887i.contains(eVar.g()) : z12 || f1888j.contains(eVar.g())) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AWB_MODE)).intValue() == 0) {
            z14 = true;
        } else {
            z14 = false;
        }
        if (z14 || f1886h.contains(eVar.f())) {
            z15 = true;
        } else {
            z15 = false;
        }
        e2.a("Camera2CapturePipeline", "checkCaptureResult, AE=" + eVar.g() + " AF =" + eVar.e() + " AWB=" + eVar.f());
        if (!z11 || !z13 || !z15) {
            return false;
        }
        return true;
    }

    static boolean b(int i10, @Nullable TotalCaptureResult totalCaptureResult) {
        Integer num;
        if (i10 == 0) {
            if (totalCaptureResult != null) {
                num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_STATE);
            } else {
                num = null;
            }
            if (num == null || num.intValue() != 4) {
                return false;
            }
            return true;
        } else if (i10 == 1) {
            return true;
        } else {
            if (i10 == 2) {
                return false;
            }
            throw new AssertionError(i10);
        }
    }

    private boolean c(int i10) {
        return this.f1890b.a() || this.f1894f == 3 || i10 == 1;
    }

    @NonNull
    static ListenableFuture<TotalCaptureResult> f(long j10, @NonNull t tVar, @Nullable e.a aVar) {
        e eVar = new e(j10, aVar);
        tVar.t(eVar);
        return eVar.c();
    }

    public void d(int i10) {
        this.f1894f = i10;
    }

    @NonNull
    public ListenableFuture<List<Void>> e(@NonNull List<q0> list, int i10, int i11, int i12) {
        l lVar = new l(this.f1891c);
        c cVar = new c(this.f1894f, this.f1892d, this.f1889a, this.f1893e, lVar);
        if (i10 == 0) {
            cVar.f(new b(this.f1889a));
        }
        if (c(i12)) {
            cVar.f(new f(this.f1889a, i11, this.f1892d));
        } else {
            cVar.f(new a(this.f1889a, i11, lVar));
        }
        return u0.f.j(cVar.i(list, i11));
    }
}
