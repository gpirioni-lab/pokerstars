package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.d3;
import androidx.camera.camera2.internal.r2;
import androidx.camera.core.e2;
import androidx.camera.core.impl.e1;
import androidx.camera.core.impl.z0;
import androidx.concurrent.futures.c;
import androidx.core.util.i;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import n0.g0;
import n0.k;
import u0.d;
import u0.f;

@RequiresApi
class x2 extends r2.a implements r2, d3.b {

    /* renamed from: a  reason: collision with root package name */
    final Object f2080a = new Object();
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    final w1 f2081b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    final Handler f2082c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    final Executor f2083d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    private final ScheduledExecutorService f2084e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    r2.a f2085f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    k f2086g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    ListenableFuture<Void> f2087h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    c.a<Void> f2088i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private ListenableFuture<List<Surface>> f2089j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private List<z0> f2090k = null;

    /* renamed from: l  reason: collision with root package name */
    private boolean f2091l = false;

    /* renamed from: m  reason: collision with root package name */
    private boolean f2092m = false;

    /* renamed from: n  reason: collision with root package name */
    private boolean f2093n = false;

    class a implements u0.c<Void> {
        a() {
        }

        /* renamed from: a */
        public void onSuccess(@Nullable Void voidR) {
        }

        public void onFailure(@NonNull Throwable th2) {
            x2.this.d();
            x2 x2Var = x2.this;
            x2Var.f2081b.j(x2Var);
        }
    }

    class b extends CameraCaptureSession.StateCallback {
        b() {
        }

        public void onActive(@NonNull CameraCaptureSession cameraCaptureSession) {
            x2.this.A(cameraCaptureSession);
            x2 x2Var = x2.this;
            x2Var.a(x2Var);
        }

        @RequiresApi
        public void onCaptureQueueEmpty(@NonNull CameraCaptureSession cameraCaptureSession) {
            x2.this.A(cameraCaptureSession);
            x2 x2Var = x2.this;
            x2Var.o(x2Var);
        }

        public void onClosed(@NonNull CameraCaptureSession cameraCaptureSession) {
            x2.this.A(cameraCaptureSession);
            x2 x2Var = x2.this;
            x2Var.p(x2Var);
        }

        public void onConfigureFailed(@NonNull CameraCaptureSession cameraCaptureSession) {
            c.a<Void> aVar;
            try {
                x2.this.A(cameraCaptureSession);
                x2 x2Var = x2.this;
                x2Var.q(x2Var);
                synchronized (x2.this.f2080a) {
                    i.h(x2.this.f2088i, "OpenCaptureSession completer should not null");
                    x2 x2Var2 = x2.this;
                    aVar = x2Var2.f2088i;
                    x2Var2.f2088i = null;
                }
                aVar.f(new IllegalStateException("onConfigureFailed"));
            } catch (Throwable th2) {
                synchronized (x2.this.f2080a) {
                    i.h(x2.this.f2088i, "OpenCaptureSession completer should not null");
                    x2 x2Var3 = x2.this;
                    c.a<Void> aVar2 = x2Var3.f2088i;
                    x2Var3.f2088i = null;
                    aVar2.f(new IllegalStateException("onConfigureFailed"));
                    throw th2;
                }
            }
        }

        public void onConfigured(@NonNull CameraCaptureSession cameraCaptureSession) {
            c.a<Void> aVar;
            try {
                x2.this.A(cameraCaptureSession);
                x2 x2Var = x2.this;
                x2Var.r(x2Var);
                synchronized (x2.this.f2080a) {
                    i.h(x2.this.f2088i, "OpenCaptureSession completer should not null");
                    x2 x2Var2 = x2.this;
                    aVar = x2Var2.f2088i;
                    x2Var2.f2088i = null;
                }
                aVar.c(null);
            } catch (Throwable th2) {
                synchronized (x2.this.f2080a) {
                    i.h(x2.this.f2088i, "OpenCaptureSession completer should not null");
                    x2 x2Var3 = x2.this;
                    c.a<Void> aVar2 = x2Var3.f2088i;
                    x2Var3.f2088i = null;
                    aVar2.c(null);
                    throw th2;
                }
            }
        }

        public void onReady(@NonNull CameraCaptureSession cameraCaptureSession) {
            x2.this.A(cameraCaptureSession);
            x2 x2Var = x2.this;
            x2Var.s(x2Var);
        }

        @RequiresApi
        public void onSurfacePrepared(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull Surface surface) {
            x2.this.A(cameraCaptureSession);
            x2 x2Var = x2.this;
            x2Var.u(x2Var, surface);
        }
    }

    x2(@NonNull w1 w1Var, @NonNull Executor executor, @NonNull ScheduledExecutorService scheduledExecutorService, @NonNull Handler handler) {
        this.f2081b = w1Var;
        this.f2082c = handler;
        this.f2083d = executor;
        this.f2084e = scheduledExecutorService;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D() {
        t(this);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E(r2 r2Var) {
        this.f2081b.h(this);
        t(r2Var);
        Objects.requireNonNull(this.f2085f);
        this.f2085f.p(r2Var);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F(r2 r2Var) {
        Objects.requireNonNull(this.f2085f);
        this.f2085f.t(r2Var);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object G(List list, g0 g0Var, o0.k kVar, c.a aVar) throws Exception {
        boolean z10;
        String str;
        synchronized (this.f2080a) {
            B(list);
            if (this.f2088i == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            i.j(z10, "The openCaptureSessionCompleter can only set once!");
            this.f2088i = aVar;
            g0Var.a(kVar);
            str = "openCaptureSession[session=" + this + "]";
        }
        return str;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ListenableFuture H(List list, List list2) throws Exception {
        e2.a("SyncCaptureSessionBase", "[" + this + "] getSurface...done");
        if (list2.contains((Object) null)) {
            return f.f(new z0.a("Surface closed", (z0) list.get(list2.indexOf((Object) null))));
        }
        if (list2.isEmpty()) {
            return f.f(new IllegalArgumentException("Unable to open capture session without surfaces"));
        }
        return f.h(list2);
    }

    /* access modifiers changed from: package-private */
    public void A(@NonNull CameraCaptureSession cameraCaptureSession) {
        if (this.f2086g == null) {
            this.f2086g = k.d(cameraCaptureSession, this.f2082c);
        }
    }

    /* access modifiers changed from: package-private */
    public void B(@NonNull List<z0> list) throws z0.a {
        synchronized (this.f2080a) {
            I();
            e1.f(list);
            this.f2090k = list;
        }
    }

    /* access modifiers changed from: package-private */
    public boolean C() {
        boolean z10;
        synchronized (this.f2080a) {
            if (this.f2087h != null) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    /* access modifiers changed from: package-private */
    public void I() {
        synchronized (this.f2080a) {
            List<z0> list = this.f2090k;
            if (list != null) {
                e1.e(list);
                this.f2090k = null;
            }
        }
    }

    public void a(@NonNull r2 r2Var) {
        Objects.requireNonNull(this.f2085f);
        this.f2085f.a(r2Var);
    }

    @NonNull
    public Executor b() {
        return this.f2083d;
    }

    @NonNull
    public r2.a c() {
        return this;
    }

    public void close() {
        i.h(this.f2086g, "Need to call openCaptureSession before using this API.");
        this.f2081b.i(this);
        this.f2086g.c().close();
        b().execute(new v2(this));
    }

    public void d() {
        I();
    }

    public void e() throws CameraAccessException {
        i.h(this.f2086g, "Need to call openCaptureSession before using this API.");
        this.f2086g.c().abortCaptures();
    }

    @NonNull
    public CameraDevice f() {
        i.g(this.f2086g);
        return this.f2086g.c().getDevice();
    }

    public int g(@NonNull CaptureRequest captureRequest, @NonNull CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        i.h(this.f2086g, "Need to call openCaptureSession before using this API.");
        return this.f2086g.b(captureRequest, b(), captureCallback);
    }

    @NonNull
    public o0.k h(int i10, @NonNull List<o0.b> list, @NonNull r2.a aVar) {
        this.f2085f = aVar;
        return new o0.k(i10, list, b(), new b());
    }

    @NonNull
    public ListenableFuture<List<Surface>> i(@NonNull List<z0> list, long j10) {
        synchronized (this.f2080a) {
            if (this.f2092m) {
                ListenableFuture<List<Surface>> f10 = f.f(new CancellationException("Opener is disabled"));
                return f10;
            }
            d<T> e10 = d.a(e1.k(list, false, j10, b(), this.f2084e)).e(new s2(this, list), b());
            this.f2089j = e10;
            ListenableFuture<List<Surface>> j11 = f.j(e10);
            return j11;
        }
    }

    @NonNull
    public ListenableFuture<Void> j(@NonNull CameraDevice cameraDevice, @NonNull o0.k kVar, @NonNull List<z0> list) {
        synchronized (this.f2080a) {
            if (this.f2092m) {
                ListenableFuture<Void> f10 = f.f(new CancellationException("Opener is disabled"));
                return f10;
            }
            this.f2081b.l(this);
            ListenableFuture<Void> a10 = c.a(new t2(this, list, g0.b(cameraDevice, this.f2082c), kVar));
            this.f2087h = a10;
            f.b(a10, new a(), t0.a.a());
            ListenableFuture<Void> j10 = f.j(this.f2087h);
            return j10;
        }
    }

    public int k(@NonNull List<CaptureRequest> list, @NonNull CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        i.h(this.f2086g, "Need to call openCaptureSession before using this API.");
        return this.f2086g.a(list, b(), captureCallback);
    }

    @NonNull
    public k l() {
        i.g(this.f2086g);
        return this.f2086g;
    }

    public void m() throws CameraAccessException {
        i.h(this.f2086g, "Need to call openCaptureSession before using this API.");
        this.f2086g.c().stopRepeating();
    }

    @NonNull
    public ListenableFuture<Void> n() {
        return f.h(null);
    }

    @RequiresApi
    public void o(@NonNull r2 r2Var) {
        Objects.requireNonNull(this.f2085f);
        this.f2085f.o(r2Var);
    }

    public void p(@NonNull r2 r2Var) {
        ListenableFuture<Void> listenableFuture;
        synchronized (this.f2080a) {
            if (!this.f2091l) {
                this.f2091l = true;
                i.h(this.f2087h, "Need to call openCaptureSession before using this API.");
                listenableFuture = this.f2087h;
            } else {
                listenableFuture = null;
            }
        }
        d();
        if (listenableFuture != null) {
            listenableFuture.addListener(new u2(this, r2Var), t0.a.a());
        }
    }

    public void q(@NonNull r2 r2Var) {
        Objects.requireNonNull(this.f2085f);
        d();
        this.f2081b.j(this);
        this.f2085f.q(r2Var);
    }

    public void r(@NonNull r2 r2Var) {
        Objects.requireNonNull(this.f2085f);
        this.f2081b.k(this);
        this.f2085f.r(r2Var);
    }

    public void s(@NonNull r2 r2Var) {
        Objects.requireNonNull(this.f2085f);
        this.f2085f.s(r2Var);
    }

    public boolean stop() {
        boolean z10;
        ListenableFuture<List<Surface>> listenableFuture = null;
        try {
            synchronized (this.f2080a) {
                if (!this.f2092m) {
                    ListenableFuture<List<Surface>> listenableFuture2 = this.f2089j;
                    if (listenableFuture2 != null) {
                        listenableFuture = listenableFuture2;
                    }
                    this.f2092m = true;
                }
                if (!C()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
            if (listenableFuture != null) {
                listenableFuture.cancel(true);
            }
            return z10;
        } catch (Throwable th2) {
            if (listenableFuture != null) {
                listenableFuture.cancel(true);
            }
            throw th2;
        }
    }

    /* access modifiers changed from: package-private */
    public void t(@NonNull r2 r2Var) {
        ListenableFuture<Void> listenableFuture;
        synchronized (this.f2080a) {
            if (!this.f2093n) {
                this.f2093n = true;
                i.h(this.f2087h, "Need to call openCaptureSession before using this API.");
                listenableFuture = this.f2087h;
            } else {
                listenableFuture = null;
            }
        }
        if (listenableFuture != null) {
            listenableFuture.addListener(new w2(this, r2Var), t0.a.a());
        }
    }

    @RequiresApi
    public void u(@NonNull r2 r2Var, @NonNull Surface surface) {
        Objects.requireNonNull(this.f2085f);
        this.f2085f.u(r2Var, surface);
    }
}
