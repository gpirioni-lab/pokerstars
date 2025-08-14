package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.e2;
import androidx.camera.core.impl.e1;
import androidx.camera.core.impl.g2;
import androidx.camera.core.impl.n;
import androidx.camera.core.impl.n2;
import androidx.camera.core.impl.o2;
import androidx.camera.core.impl.p2;
import androidx.camera.core.impl.q0;
import androidx.camera.core.impl.u0;
import androidx.camera.core.impl.z0;
import androidx.camera.core.n1;
import androidx.camera.core.r0;
import androidx.core.util.i;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import m0.a;
import r0.j;
import u0.f;

@RequiresApi
final class o2 implements u1 {

    /* renamed from: q  reason: collision with root package name */
    private static List<z0> f1925q = new ArrayList();

    /* renamed from: r  reason: collision with root package name */
    private static int f1926r = 0;

    /* renamed from: a  reason: collision with root package name */
    private final androidx.camera.core.impl.o2 f1927a;

    /* renamed from: b  reason: collision with root package name */
    private final j0 f1928b;

    /* renamed from: c  reason: collision with root package name */
    final Executor f1929c;

    /* renamed from: d  reason: collision with root package name */
    private final ScheduledExecutorService f1930d;

    /* renamed from: e  reason: collision with root package name */
    private final t1 f1931e = new t1();

    /* renamed from: f  reason: collision with root package name */
    private List<z0> f1932f = new ArrayList();
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private n2 f1933g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private e1 f1934h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private n2 f1935i;

    /* renamed from: j  reason: collision with root package name */
    private d f1936j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private volatile q0 f1937k = null;

    /* renamed from: l  reason: collision with root package name */
    volatile boolean f1938l = false;

    /* renamed from: m  reason: collision with root package name */
    private final e f1939m;

    /* renamed from: n  reason: collision with root package name */
    private j f1940n = new j.a().d();

    /* renamed from: o  reason: collision with root package name */
    private j f1941o = new j.a().d();

    /* renamed from: p  reason: collision with root package name */
    private int f1942p = 0;

    class a implements u0.c<Void> {
        a() {
        }

        /* renamed from: a */
        public void onSuccess(@Nullable Void voidR) {
        }

        public void onFailure(@NonNull Throwable th2) {
            e2.d("ProcessingCaptureSession", "open session failed ", th2);
            o2.this.close();
        }
    }

    class b implements o2.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ q0 f1944a;

        b(q0 q0Var) {
            this.f1944a = q0Var;
        }
    }

    static /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f1946a;

        /* JADX WARNING: Can't wrap try/catch for region: R(12:0|1|2|3|4|5|6|7|8|9|10|12) */
        /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                androidx.camera.camera2.internal.o2$d[] r0 = androidx.camera.camera2.internal.o2.d.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f1946a = r0
                androidx.camera.camera2.internal.o2$d r1 = androidx.camera.camera2.internal.o2.d.UNINITIALIZED     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f1946a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.camera.camera2.internal.o2$d r1 = androidx.camera.camera2.internal.o2.d.SESSION_INITIALIZED     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f1946a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.camera.camera2.internal.o2$d r1 = androidx.camera.camera2.internal.o2.d.ON_CAPTURE_SESSION_STARTED     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f1946a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.camera.camera2.internal.o2$d r1 = androidx.camera.camera2.internal.o2.d.ON_CAPTURE_SESSION_ENDED     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f1946a     // Catch:{ NoSuchFieldError -> 0x003e }
                androidx.camera.camera2.internal.o2$d r1 = androidx.camera.camera2.internal.o2.d.CLOSED     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.internal.o2.c.<clinit>():void");
        }
    }

    private enum d {
        UNINITIALIZED,
        SESSION_INITIALIZED,
        ON_CAPTURE_SESSION_STARTED,
        ON_CAPTURE_SESSION_ENDED,
        CLOSED
    }

    private static class e implements o2.a {
        e() {
        }
    }

    o2(@NonNull androidx.camera.core.impl.o2 o2Var, @NonNull j0 j0Var, @NonNull Executor executor, @NonNull ScheduledExecutorService scheduledExecutorService) {
        this.f1927a = o2Var;
        this.f1928b = j0Var;
        this.f1929c = executor;
        this.f1930d = scheduledExecutorService;
        this.f1936j = d.UNINITIALIZED;
        this.f1939m = new e();
        int i10 = f1926r;
        f1926r = i10 + 1;
        this.f1942p = i10;
        e2.a("ProcessingCaptureSession", "New ProcessingCaptureSession (id=" + this.f1942p + ")");
    }

    private static void l(@NonNull List<q0> list) {
        for (q0 b10 : list) {
            for (n a10 : b10.b()) {
                a10.a();
            }
        }
    }

    private static List<p2> m(List<z0> list) {
        ArrayList arrayList = new ArrayList();
        for (z0 next : list) {
            i.b(next instanceof p2, "Surface must be SessionProcessorSurface");
            arrayList.add((p2) next);
        }
        return arrayList;
    }

    private boolean n(@NonNull List<q0> list) {
        if (list.isEmpty()) {
            return false;
        }
        for (q0 g10 : list) {
            if (g10.g() != 2) {
                return false;
            }
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o() {
        e1.e(this.f1932f);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ListenableFuture q(n2 n2Var, CameraDevice cameraDevice, d3 d3Var, List list) throws Exception {
        e2.a("ProcessingCaptureSession", "-- getSurfaces done, start init (id=" + this.f1942p + ")");
        if (this.f1936j == d.CLOSED) {
            return f.f(new IllegalStateException("SessionProcessorCaptureSession is closed."));
        }
        g2 g2Var = null;
        if (list.contains((Object) null)) {
            return f.f(new z0.a("Surface closed", n2Var.k().get(list.indexOf((Object) null))));
        }
        try {
            e1.f(this.f1932f);
            g2 g2Var2 = null;
            g2 g2Var3 = null;
            for (int i10 = 0; i10 < n2Var.k().size(); i10++) {
                z0 z0Var = n2Var.k().get(i10);
                if (Objects.equals(z0Var.e(), androidx.camera.core.n2.class)) {
                    g2Var = g2.a(z0Var.h().get(), new Size(z0Var.f().getWidth(), z0Var.f().getHeight()), z0Var.g());
                } else if (Objects.equals(z0Var.e(), n1.class)) {
                    g2Var2 = g2.a(z0Var.h().get(), new Size(z0Var.f().getWidth(), z0Var.f().getHeight()), z0Var.g());
                } else if (Objects.equals(z0Var.e(), r0.class)) {
                    g2Var3 = g2.a(z0Var.h().get(), new Size(z0Var.f().getWidth(), z0Var.f().getHeight()), z0Var.g());
                }
            }
            this.f1936j = d.SESSION_INITIALIZED;
            e2.l("ProcessingCaptureSession", "== initSession (id=" + this.f1942p + ")");
            n2 b10 = this.f1927a.b(this.f1928b, g2Var, g2Var2, g2Var3);
            this.f1935i = b10;
            b10.k().get(0).i().addListener(new m2(this), t0.a.a());
            for (z0 next : this.f1935i.k()) {
                f1925q.add(next);
                next.i().addListener(new n2(next), this.f1929c);
            }
            n2.g gVar = new n2.g();
            gVar.a(n2Var);
            gVar.d();
            gVar.a(this.f1935i);
            i.b(gVar.f(), "Cannot transform the SessionConfig");
            ListenableFuture<Void> g10 = this.f1931e.g(gVar.c(), (CameraDevice) i.g(cameraDevice), d3Var);
            f.b(g10, new a(), this.f1929c);
            return g10;
        } catch (z0.a e10) {
            return f.f(e10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Void r(Void voidR) {
        s(this.f1931e);
        return null;
    }

    private void t(@NonNull j jVar, @NonNull j jVar2) {
        a.C0162a aVar = new a.C0162a();
        aVar.d(jVar);
        aVar.d(jVar2);
        this.f1927a.f(aVar.c());
    }

    public void a(@NonNull List<q0> list) {
        if (!list.isEmpty()) {
            if (list.size() > 1 || !n(list)) {
                l(list);
            } else if (this.f1937k != null || this.f1938l) {
                l(list);
            } else {
                q0 q0Var = list.get(0);
                e2.a("ProcessingCaptureSession", "issueCaptureRequests (id=" + this.f1942p + ") + state =" + this.f1936j);
                int i10 = c.f1946a[this.f1936j.ordinal()];
                if (i10 == 1 || i10 == 2) {
                    this.f1937k = q0Var;
                } else if (i10 == 3) {
                    this.f1938l = true;
                    j.a e10 = j.a.e(q0Var.d());
                    u0 d10 = q0Var.d();
                    u0.a<Integer> aVar = q0.f2356h;
                    if (d10.b(aVar)) {
                        e10.g(CaptureRequest.JPEG_ORIENTATION, (Integer) q0Var.d().a(aVar));
                    }
                    u0 d11 = q0Var.d();
                    u0.a<Integer> aVar2 = q0.f2357i;
                    if (d11.b(aVar2)) {
                        e10.g(CaptureRequest.JPEG_QUALITY, Byte.valueOf(((Integer) q0Var.d().a(aVar2)).byteValue()));
                    }
                    j d12 = e10.d();
                    this.f1941o = d12;
                    t(this.f1940n, d12);
                    this.f1927a.g(new b(q0Var));
                } else if (i10 == 4 || i10 == 5) {
                    e2.a("ProcessingCaptureSession", "Run issueCaptureRequests in wrong state, state = " + this.f1936j);
                    l(list);
                }
            }
        }
    }

    public void b() {
        e2.a("ProcessingCaptureSession", "cancelIssuedCaptureRequests (id=" + this.f1942p + ")");
        if (this.f1937k != null) {
            for (n a10 : this.f1937k.b()) {
                a10.a();
            }
            this.f1937k = null;
        }
    }

    @NonNull
    public ListenableFuture<Void> c(boolean z10) {
        boolean z11;
        if (this.f1936j == d.CLOSED) {
            z11 = true;
        } else {
            z11 = false;
        }
        i.j(z11, "release() can only be called in CLOSED state");
        e2.a("ProcessingCaptureSession", "release (id=" + this.f1942p + ")");
        return this.f1931e.c(z10);
    }

    public void close() {
        e2.a("ProcessingCaptureSession", "close (id=" + this.f1942p + ") state=" + this.f1936j);
        int i10 = c.f1946a[this.f1936j.ordinal()];
        if (i10 != 2) {
            if (i10 == 3) {
                this.f1927a.c();
                e1 e1Var = this.f1934h;
                if (e1Var != null) {
                    e1Var.a();
                }
                this.f1936j = d.ON_CAPTURE_SESSION_ENDED;
            } else if (i10 != 4) {
                if (i10 == 5) {
                    return;
                }
                this.f1936j = d.CLOSED;
                this.f1931e.close();
            }
        }
        this.f1927a.d();
        this.f1936j = d.CLOSED;
        this.f1931e.close();
    }

    @NonNull
    public List<q0> d() {
        if (this.f1937k == null) {
            return Collections.emptyList();
        }
        return Arrays.asList(new q0[]{this.f1937k});
    }

    @Nullable
    public n2 e() {
        return this.f1933g;
    }

    public void f(@Nullable n2 n2Var) {
        e2.a("ProcessingCaptureSession", "setSessionConfig (id=" + this.f1942p + ")");
        this.f1933g = n2Var;
        if (n2Var != null) {
            e1 e1Var = this.f1934h;
            if (e1Var != null) {
                e1Var.b(n2Var);
            }
            if (this.f1936j == d.ON_CAPTURE_SESSION_STARTED) {
                j d10 = j.a.e(n2Var.d()).d();
                this.f1940n = d10;
                t(d10, this.f1941o);
                this.f1927a.e(this.f1939m);
            }
        }
    }

    @NonNull
    public ListenableFuture<Void> g(@NonNull n2 n2Var, @NonNull CameraDevice cameraDevice, @NonNull d3 d3Var) {
        boolean z10;
        if (this.f1936j == d.UNINITIALIZED) {
            z10 = true;
        } else {
            z10 = false;
        }
        i.b(z10, "Invalid state state:" + this.f1936j);
        i.b(n2Var.k().isEmpty() ^ true, "SessionConfig contains no surfaces");
        e2.a("ProcessingCaptureSession", "open (id=" + this.f1942p + ")");
        List<z0> k10 = n2Var.k();
        this.f1932f = k10;
        return u0.d.a(e1.k(k10, false, 5000, this.f1929c, this.f1930d)).e(new k2(this, n2Var, cameraDevice, d3Var), this.f1929c).d(new l2(this), this.f1929c);
    }

    /* access modifiers changed from: package-private */
    public void s(@NonNull t1 t1Var) {
        boolean z10;
        if (this.f1936j == d.SESSION_INITIALIZED) {
            z10 = true;
        } else {
            z10 = false;
        }
        i.b(z10, "Invalid state state:" + this.f1936j);
        e1 e1Var = new e1(t1Var, m(this.f1935i.k()));
        this.f1934h = e1Var;
        this.f1927a.a(e1Var);
        this.f1936j = d.ON_CAPTURE_SESSION_STARTED;
        n2 n2Var = this.f1933g;
        if (n2Var != null) {
            f(n2Var);
        }
        if (this.f1937k != null) {
            List asList = Arrays.asList(new q0[]{this.f1937k});
            this.f1937k = null;
            a(asList);
        }
    }
}
