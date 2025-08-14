package androidx.camera.camera2.internal;

import android.annotation.SuppressLint;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Rational;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.d3;
import androidx.camera.core.e2;
import androidx.camera.core.impl.a3;
import androidx.camera.core.impl.c3;
import androidx.camera.core.impl.d0;
import androidx.camera.core.impl.d2;
import androidx.camera.core.impl.e0;
import androidx.camera.core.impl.h0;
import androidx.camera.core.impl.i0;
import androidx.camera.core.impl.j0;
import androidx.camera.core.impl.m0;
import androidx.camera.core.impl.n2;
import androidx.camera.core.impl.o2;
import androidx.camera.core.impl.q0;
import androidx.camera.core.impl.q1;
import androidx.camera.core.impl.u0;
import androidx.camera.core.impl.x1;
import androidx.camera.core.impl.z;
import androidx.camera.core.impl.z0;
import androidx.camera.core.n;
import androidx.camera.core.p3;
import androidx.camera.core.t;
import androidx.camera.core.w;
import androidx.camera.core.x;
import androidx.concurrent.futures.c;
import androidx.core.util.i;
import com.google.auto.value.AutoValue;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import n0.j;
import n0.x0;
import p0.l;

@RequiresApi
final class g0 implements j0 {
    boolean A;
    @NonNull
    private final y1 B;

    /* renamed from: a  reason: collision with root package name */
    private final a3 f1758a;

    /* renamed from: b  reason: collision with root package name */
    private final x0 f1759b;

    /* renamed from: c  reason: collision with root package name */
    private final Executor f1760c;

    /* renamed from: d  reason: collision with root package name */
    private final ScheduledExecutorService f1761d;

    /* renamed from: e  reason: collision with root package name */
    volatile f f1762e = f.INITIALIZED;

    /* renamed from: f  reason: collision with root package name */
    private final x1<j0.a> f1763f;

    /* renamed from: g  reason: collision with root package name */
    private final l1 f1764g;

    /* renamed from: h  reason: collision with root package name */
    private final t f1765h;

    /* renamed from: i  reason: collision with root package name */
    private final g f1766i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    final j0 f1767j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    CameraDevice f1768k;

    /* renamed from: l  reason: collision with root package name */
    int f1769l;

    /* renamed from: m  reason: collision with root package name */
    u1 f1770m;

    /* renamed from: n  reason: collision with root package name */
    final AtomicInteger f1771n;

    /* renamed from: o  reason: collision with root package name */
    c.a<Void> f1772o;

    /* renamed from: p  reason: collision with root package name */
    final Map<u1, ListenableFuture<Void>> f1773p;

    /* renamed from: q  reason: collision with root package name */
    private final d f1774q;

    /* renamed from: r  reason: collision with root package name */
    private final m0 f1775r;

    /* renamed from: s  reason: collision with root package name */
    final Set<t1> f1776s;

    /* renamed from: t  reason: collision with root package name */
    private j2 f1777t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    private final w1 f1778u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    private final d3.a f1779v;

    /* renamed from: w  reason: collision with root package name */
    private final Set<String> f1780w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    private z f1781x;

    /* renamed from: y  reason: collision with root package name */
    final Object f1782y;
    @Nullable

    /* renamed from: z  reason: collision with root package name */
    private o2 f1783z;

    class a implements u0.c<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ u1 f1784a;

        a(u1 u1Var) {
            this.f1784a = u1Var;
        }

        /* renamed from: a */
        public void onSuccess(@Nullable Void voidR) {
            CameraDevice cameraDevice;
            g0.this.f1773p.remove(this.f1784a);
            int i10 = c.f1787a[g0.this.f1762e.ordinal()];
            if (i10 != 3) {
                if (i10 != 6) {
                    if (i10 != 7) {
                        return;
                    }
                } else if (g0.this.f1769l == 0) {
                    return;
                }
            }
            if (g0.this.M() && (cameraDevice = g0.this.f1768k) != null) {
                n0.a.a(cameraDevice);
                g0.this.f1768k = null;
            }
        }

        public void onFailure(@NonNull Throwable th2) {
        }
    }

    class b implements u0.c<Void> {
        b() {
        }

        /* renamed from: a */
        public void onSuccess(@Nullable Void voidR) {
        }

        public void onFailure(@NonNull Throwable th2) {
            if (th2 instanceof z0.a) {
                n2 H = g0.this.H(((z0.a) th2).a());
                if (H != null) {
                    g0.this.d0(H);
                }
            } else if (th2 instanceof CancellationException) {
                g0.this.F("Unable to configure camera cancelled");
            } else {
                f fVar = g0.this.f1762e;
                f fVar2 = f.OPENED;
                if (fVar == fVar2) {
                    g0.this.j0(fVar2, w.a.b(4, th2));
                }
                if (th2 instanceof CameraAccessException) {
                    g0 g0Var = g0.this;
                    g0Var.F("Unable to configure camera due to " + th2.getMessage());
                } else if (th2 instanceof TimeoutException) {
                    e2.c("Camera2CameraImpl", "Unable to configure camera " + g0.this.f1767j.a() + ", timeout!");
                }
            }
        }
    }

    static /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f1787a;

        /* JADX WARNING: Can't wrap try/catch for region: R(18:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|18) */
        /* JADX WARNING: Code restructure failed: missing block: B:19:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                androidx.camera.camera2.internal.g0$f[] r0 = androidx.camera.camera2.internal.g0.f.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f1787a = r0
                androidx.camera.camera2.internal.g0$f r1 = androidx.camera.camera2.internal.g0.f.INITIALIZED     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f1787a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.camera.camera2.internal.g0$f r1 = androidx.camera.camera2.internal.g0.f.PENDING_OPEN     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f1787a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.camera.camera2.internal.g0$f r1 = androidx.camera.camera2.internal.g0.f.CLOSING     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f1787a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.camera.camera2.internal.g0$f r1 = androidx.camera.camera2.internal.g0.f.OPENED     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f1787a     // Catch:{ NoSuchFieldError -> 0x003e }
                androidx.camera.camera2.internal.g0$f r1 = androidx.camera.camera2.internal.g0.f.OPENING     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f1787a     // Catch:{ NoSuchFieldError -> 0x0049 }
                androidx.camera.camera2.internal.g0$f r1 = androidx.camera.camera2.internal.g0.f.REOPENING     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f1787a     // Catch:{ NoSuchFieldError -> 0x0054 }
                androidx.camera.camera2.internal.g0$f r1 = androidx.camera.camera2.internal.g0.f.RELEASING     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f1787a     // Catch:{ NoSuchFieldError -> 0x0060 }
                androidx.camera.camera2.internal.g0$f r1 = androidx.camera.camera2.internal.g0.f.RELEASED     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.internal.g0.c.<clinit>():void");
        }
    }

    final class d extends CameraManager.AvailabilityCallback implements m0.b {

        /* renamed from: a  reason: collision with root package name */
        private final String f1788a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f1789b = true;

        d(String str) {
            this.f1788a = str;
        }

        public void a() {
            if (g0.this.f1762e == f.PENDING_OPEN) {
                g0.this.q0(false);
            }
        }

        /* access modifiers changed from: package-private */
        public boolean b() {
            return this.f1789b;
        }

        public void onCameraAvailable(@NonNull String str) {
            if (this.f1788a.equals(str)) {
                this.f1789b = true;
                if (g0.this.f1762e == f.PENDING_OPEN) {
                    g0.this.q0(false);
                }
            }
        }

        public void onCameraUnavailable(@NonNull String str) {
            if (this.f1788a.equals(str)) {
                this.f1789b = false;
            }
        }
    }

    final class e implements e0.c {
        e() {
        }

        public void a() {
            g0.this.r0();
        }

        public void b(@NonNull List<q0> list) {
            g0.this.l0((List) i.g(list));
        }
    }

    enum f {
        INITIALIZED,
        PENDING_OPEN,
        OPENING,
        OPENED,
        CLOSING,
        REOPENING,
        RELEASING,
        RELEASED
    }

    @RequiresApi
    final class g extends CameraDevice.StateCallback {

        /* renamed from: a  reason: collision with root package name */
        private final Executor f1792a;

        /* renamed from: b  reason: collision with root package name */
        private final ScheduledExecutorService f1793b;

        /* renamed from: c  reason: collision with root package name */
        private b f1794c;

        /* renamed from: d  reason: collision with root package name */
        ScheduledFuture<?> f1795d;
        @NonNull

        /* renamed from: e  reason: collision with root package name */
        private final a f1796e = new a();

        class a {

            /* renamed from: a  reason: collision with root package name */
            private long f1798a = -1;

            a() {
            }

            /* access modifiers changed from: package-private */
            public boolean a() {
                boolean z10;
                if (b() >= ((long) d())) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    return true;
                }
                e();
                return false;
            }

            /* access modifiers changed from: package-private */
            public long b() {
                long uptimeMillis = SystemClock.uptimeMillis();
                if (this.f1798a == -1) {
                    this.f1798a = uptimeMillis;
                }
                return uptimeMillis - this.f1798a;
            }

            /* access modifiers changed from: package-private */
            public int c() {
                if (!g.this.f()) {
                    return 700;
                }
                long b10 = b();
                if (b10 <= 120000) {
                    return 1000;
                }
                if (b10 <= 300000) {
                    return 2000;
                }
                return 4000;
            }

            /* access modifiers changed from: package-private */
            public int d() {
                return !g.this.f() ? 10000 : 1800000;
            }

            /* access modifiers changed from: package-private */
            public void e() {
                this.f1798a = -1;
            }
        }

        class b implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            private Executor f1800a;

            /* renamed from: b  reason: collision with root package name */
            private boolean f1801b = false;

            b(@NonNull Executor executor) {
                this.f1800a = executor;
            }

            /* access modifiers changed from: private */
            public /* synthetic */ void c() {
                boolean z10;
                if (!this.f1801b) {
                    if (g0.this.f1762e == f.REOPENING) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    i.i(z10);
                    if (g.this.f()) {
                        g0.this.p0(true);
                    } else {
                        g0.this.q0(true);
                    }
                }
            }

            /* access modifiers changed from: package-private */
            public void b() {
                this.f1801b = true;
            }

            public void run() {
                this.f1800a.execute(new h0(this));
            }
        }

        g(@NonNull Executor executor, @NonNull ScheduledExecutorService scheduledExecutorService) {
            this.f1792a = executor;
            this.f1793b = scheduledExecutorService;
        }

        private void b(@NonNull CameraDevice cameraDevice, int i10) {
            boolean z10;
            int i11;
            if (g0.this.f1762e == f.OPENING || g0.this.f1762e == f.OPENED || g0.this.f1762e == f.REOPENING) {
                z10 = true;
            } else {
                z10 = false;
            }
            i.j(z10, "Attempt to handle open error from non open state: " + g0.this.f1762e);
            if (i10 == 1 || i10 == 2 || i10 == 4) {
                e2.a("Camera2CameraImpl", String.format("Attempt to reopen camera[%s] after error[%s]", new Object[]{cameraDevice.getId(), g0.J(i10)}));
                c(i10);
                return;
            }
            e2.c("Camera2CameraImpl", "Error observed on open (or opening) camera device " + cameraDevice.getId() + ": " + g0.J(i10) + " closing camera.");
            if (i10 == 3) {
                i11 = 5;
            } else {
                i11 = 6;
            }
            g0.this.j0(f.CLOSING, w.a.a(i11));
            g0.this.B(false);
        }

        private void c(int i10) {
            boolean z10;
            int i11 = 1;
            if (g0.this.f1769l != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            i.j(z10, "Can only reopen camera device after error if the camera device is actually in an error state.");
            if (i10 == 1) {
                i11 = 2;
            } else if (i10 != 2) {
                i11 = 3;
            }
            g0.this.j0(f.REOPENING, w.a.a(i11));
            g0.this.B(false);
        }

        /* access modifiers changed from: package-private */
        public boolean a() {
            if (this.f1795d == null) {
                return false;
            }
            g0 g0Var = g0.this;
            g0Var.F("Cancelling scheduled re-open: " + this.f1794c);
            this.f1794c.b();
            this.f1794c = null;
            this.f1795d.cancel(false);
            this.f1795d = null;
            return true;
        }

        /* access modifiers changed from: package-private */
        public void d() {
            this.f1796e.e();
        }

        /* access modifiers changed from: package-private */
        public void e() {
            boolean z10;
            boolean z11 = true;
            if (this.f1794c == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            i.i(z10);
            if (this.f1795d != null) {
                z11 = false;
            }
            i.i(z11);
            if (this.f1796e.a()) {
                this.f1794c = new b(this.f1792a);
                g0 g0Var = g0.this;
                g0Var.F("Attempting camera re-open in " + this.f1796e.c() + "ms: " + this.f1794c + " activeResuming = " + g0.this.A);
                this.f1795d = this.f1793b.schedule(this.f1794c, (long) this.f1796e.c(), TimeUnit.MILLISECONDS);
                return;
            }
            e2.c("Camera2CameraImpl", "Camera reopening attempted for " + this.f1796e.d() + "ms without success.");
            g0.this.k0(f.PENDING_OPEN, (w.a) null, false);
        }

        /* access modifiers changed from: package-private */
        /* JADX WARNING: Code restructure failed: missing block: B:2:0x0007, code lost:
            r0 = r0.f1769l;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean f() {
            /*
                r3 = this;
                androidx.camera.camera2.internal.g0 r0 = androidx.camera.camera2.internal.g0.this
                boolean r1 = r0.A
                r2 = 1
                if (r1 == 0) goto L_0x000f
                int r0 = r0.f1769l
                if (r0 == r2) goto L_0x0010
                r1 = 2
                if (r0 != r1) goto L_0x000f
                goto L_0x0010
            L_0x000f:
                r2 = 0
            L_0x0010:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.internal.g0.g.f():boolean");
        }

        public void onClosed(@NonNull CameraDevice cameraDevice) {
            boolean z10;
            g0.this.F("CameraDevice.onClosed()");
            if (g0.this.f1768k == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            i.j(z10, "Unexpected onClose callback on camera device: " + cameraDevice);
            int i10 = c.f1787a[g0.this.f1762e.ordinal()];
            if (i10 != 3) {
                if (i10 == 6) {
                    g0 g0Var = g0.this;
                    if (g0Var.f1769l != 0) {
                        g0Var.F("Camera closed due to error: " + g0.J(g0.this.f1769l));
                        e();
                        return;
                    }
                    g0Var.q0(false);
                    return;
                } else if (i10 != 7) {
                    throw new IllegalStateException("Camera closed while in state: " + g0.this.f1762e);
                }
            }
            i.i(g0.this.M());
            g0.this.I();
        }

        public void onDisconnected(@NonNull CameraDevice cameraDevice) {
            g0.this.F("CameraDevice.onDisconnected()");
            onError(cameraDevice, 1);
        }

        public void onError(@NonNull CameraDevice cameraDevice, int i10) {
            g0 g0Var = g0.this;
            g0Var.f1768k = cameraDevice;
            g0Var.f1769l = i10;
            int i11 = c.f1787a[g0Var.f1762e.ordinal()];
            if (i11 != 3) {
                if (i11 == 4 || i11 == 5 || i11 == 6) {
                    e2.a("Camera2CameraImpl", String.format("CameraDevice.onError(): %s failed with %s while in %s state. Will attempt recovering from error.", new Object[]{cameraDevice.getId(), g0.J(i10), g0.this.f1762e.name()}));
                    b(cameraDevice, i10);
                    return;
                } else if (i11 != 7) {
                    throw new IllegalStateException("onError() should not be possible from state: " + g0.this.f1762e);
                }
            }
            e2.c("Camera2CameraImpl", String.format("CameraDevice.onError(): %s failed with %s while in %s state. Will finish closing camera.", new Object[]{cameraDevice.getId(), g0.J(i10), g0.this.f1762e.name()}));
            g0.this.B(false);
        }

        public void onOpened(@NonNull CameraDevice cameraDevice) {
            g0.this.F("CameraDevice.onOpened()");
            g0 g0Var = g0.this;
            g0Var.f1768k = cameraDevice;
            g0Var.f1769l = 0;
            d();
            int i10 = c.f1787a[g0.this.f1762e.ordinal()];
            if (i10 != 3) {
                if (i10 == 5 || i10 == 6) {
                    g0.this.i0(f.OPENED);
                    g0.this.b0();
                    return;
                } else if (i10 != 7) {
                    throw new IllegalStateException("onOpened() should not be possible from state: " + g0.this.f1762e);
                }
            }
            i.i(g0.this.M());
            g0.this.f1768k.close();
            g0.this.f1768k = null;
        }
    }

    @AutoValue
    static abstract class h {
        h() {
        }

        @NonNull
        static h a(@NonNull String str, @NonNull Class<?> cls, @NonNull n2 n2Var, @NonNull c3<?> c3Var, @Nullable Size size) {
            return new b(str, cls, n2Var, c3Var, size);
        }

        @NonNull
        static h b(@NonNull p3 p3Var) {
            return a(g0.K(p3Var), p3Var.getClass(), p3Var.m(), p3Var.g(), p3Var.c());
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public abstract n2 c();

        /* access modifiers changed from: package-private */
        @Nullable
        public abstract Size d();

        /* access modifiers changed from: package-private */
        @NonNull
        public abstract c3<?> e();

        /* access modifiers changed from: package-private */
        @NonNull
        public abstract String f();

        /* access modifiers changed from: package-private */
        @NonNull
        public abstract Class<?> g();
    }

    g0(@NonNull x0 x0Var, @NonNull String str, @NonNull j0 j0Var, @NonNull m0 m0Var, @NonNull Executor executor, @NonNull Handler handler, @NonNull y1 y1Var) throws x {
        x0 x0Var2 = x0Var;
        String str2 = str;
        j0 j0Var2 = j0Var;
        m0 m0Var2 = m0Var;
        x1<j0.a> x1Var = new x1<>();
        this.f1763f = x1Var;
        this.f1769l = 0;
        this.f1771n = new AtomicInteger(0);
        this.f1773p = new LinkedHashMap();
        this.f1776s = new HashSet();
        this.f1780w = new HashSet();
        this.f1781x = d0.a();
        this.f1782y = new Object();
        this.A = false;
        this.f1759b = x0Var2;
        this.f1775r = m0Var2;
        ScheduledExecutorService e10 = t0.a.e(handler);
        this.f1761d = e10;
        Executor f10 = t0.a.f(executor);
        this.f1760c = f10;
        this.f1766i = new g(f10, e10);
        this.f1758a = new a3(str2);
        x1Var.m(j0.a.CLOSED);
        l1 l1Var = new l1(m0Var2);
        this.f1764g = l1Var;
        w1 w1Var = new w1(f10);
        this.f1778u = w1Var;
        this.B = y1Var;
        this.f1770m = X();
        try {
            t tVar = new t(x0Var.c(str), e10, f10, new e(), j0Var.e());
            this.f1765h = tVar;
            this.f1767j = j0Var2;
            j0Var2.n(tVar);
            j0Var2.q(l1Var.a());
            this.f1779v = new d3.a(f10, e10, handler, w1Var, j0Var.e(), l.b());
            d dVar = new d(str2);
            this.f1774q = dVar;
            m0Var2.e(this, f10, dVar);
            x0Var2.f(f10, dVar);
        } catch (j e11) {
            throw m1.a(e11);
        }
    }

    private boolean A(q0.a aVar) {
        if (!aVar.l().isEmpty()) {
            e2.l("Camera2CameraImpl", "The capture config builder already has surface inside.");
            return false;
        }
        for (n2 h10 : this.f1758a.e()) {
            List<z0> e10 = h10.h().e();
            if (!e10.isEmpty()) {
                for (z0 f10 : e10) {
                    aVar.f(f10);
                }
            }
        }
        if (!aVar.l().isEmpty()) {
            return true;
        }
        e2.l("Camera2CameraImpl", "Unable to find a repeating surface to attach to CaptureConfig");
        return false;
    }

    private void C() {
        F("Closing camera.");
        int i10 = c.f1787a[this.f1762e.ordinal()];
        boolean z10 = false;
        if (i10 == 2) {
            if (this.f1768k == null) {
                z10 = true;
            }
            i.i(z10);
            i0(f.INITIALIZED);
        } else if (i10 == 4) {
            i0(f.CLOSING);
            B(false);
        } else if (i10 == 5 || i10 == 6) {
            boolean a10 = this.f1766i.a();
            i0(f.CLOSING);
            if (a10) {
                i.i(M());
                I();
            }
        } else {
            F("close() ignored due to being in state: " + this.f1762e);
        }
    }

    private void D(boolean z10) {
        t1 t1Var = new t1();
        this.f1776s.add(t1Var);
        h0(z10);
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(640, 480);
        Surface surface = new Surface(surfaceTexture);
        d0 d0Var = new d0(surface, surfaceTexture);
        n2.b bVar = new n2.b();
        q1 q1Var = new q1(surface);
        bVar.h(q1Var);
        bVar.t(1);
        F("Start configAndClose.");
        t1Var.g(bVar.m(), (CameraDevice) i.g(this.f1768k), this.f1779v.a()).addListener(new e0(this, t1Var, q1Var, d0Var), this.f1760c);
    }

    private CameraDevice.StateCallback E() {
        ArrayList arrayList = new ArrayList(this.f1758a.f().c().b());
        arrayList.add(this.f1778u.c());
        arrayList.add(this.f1766i);
        return j1.a(arrayList);
    }

    private void G(@NonNull String str, @Nullable Throwable th2) {
        e2.b("Camera2CameraImpl", String.format("{%s} %s", new Object[]{toString(), str}), th2);
    }

    static String J(int i10) {
        return i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 5 ? "UNKNOWN ERROR" : "ERROR_CAMERA_SERVICE" : "ERROR_CAMERA_DEVICE" : "ERROR_CAMERA_DISABLED" : "ERROR_MAX_CAMERAS_IN_USE" : "ERROR_CAMERA_IN_USE" : "ERROR_NONE";
    }

    @NonNull
    static String K(@NonNull p3 p3Var) {
        return p3Var.j() + p3Var.hashCode();
    }

    private boolean L() {
        if (((j0) j()).m() == 2) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N(List list) {
        try {
            n0(list);
        } finally {
            this.f1765h.v();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void O(Surface surface, SurfaceTexture surfaceTexture) {
        surface.release();
        surfaceTexture.release();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R(String str, n2 n2Var, c3 c3Var) {
        F("Use case " + str + " ACTIVE");
        this.f1758a.q(str, n2Var, c3Var);
        this.f1758a.u(str, n2Var, c3Var);
        r0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S(String str) {
        F("Use case " + str + " INACTIVE");
        this.f1758a.t(str);
        r0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T(String str, n2 n2Var, c3 c3Var) {
        F("Use case " + str + " RESET");
        this.f1758a.u(str, n2Var, c3Var);
        h0(false);
        r0();
        if (this.f1762e == f.OPENED) {
            b0();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U(String str, n2 n2Var, c3 c3Var) {
        F("Use case " + str + " UPDATED");
        this.f1758a.u(str, n2Var, c3Var);
        r0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W(boolean z10) {
        this.A = z10;
        if (z10 && this.f1762e == f.PENDING_OPEN) {
            p0(false);
        }
    }

    @NonNull
    private u1 X() {
        synchronized (this.f1782y) {
            if (this.f1783z == null) {
                t1 t1Var = new t1();
                return t1Var;
            }
            o2 o2Var = new o2(this.f1783z, this.f1767j, this.f1760c, this.f1761d);
            return o2Var;
        }
    }

    private void Y(List<p3> list) {
        for (p3 next : list) {
            String K = K(next);
            if (!this.f1780w.contains(K)) {
                this.f1780w.add(K);
                next.D();
            }
        }
    }

    private void Z(List<p3> list) {
        for (p3 next : list) {
            String K = K(next);
            if (this.f1780w.contains(K)) {
                next.E();
                this.f1780w.remove(K);
            }
        }
    }

    @SuppressLint({"MissingPermission"})
    private void a0(boolean z10) {
        if (!z10) {
            this.f1766i.d();
        }
        this.f1766i.a();
        F("Opening camera.");
        i0(f.OPENING);
        try {
            this.f1759b.e(this.f1767j.a(), this.f1760c, E());
        } catch (j e10) {
            F("Unable to open camera due to " + e10.getMessage());
            if (e10.d() == 10001) {
                j0(f.INITIALIZED, w.a.b(7, e10));
            }
        } catch (SecurityException e11) {
            F("Unable to open camera due to " + e11.getMessage());
            i0(f.REOPENING);
            this.f1766i.e();
        }
    }

    private void c0() {
        int i10 = c.f1787a[this.f1762e.ordinal()];
        boolean z10 = false;
        if (i10 == 1 || i10 == 2) {
            p0(false);
        } else if (i10 != 3) {
            F("open() ignored due to being in state: " + this.f1762e);
        } else {
            i0(f.REOPENING);
            if (!M() && this.f1769l == 0) {
                if (this.f1768k != null) {
                    z10 = true;
                }
                i.j(z10, "Camera Device should be open if session close is not complete");
                i0(f.OPENED);
                b0();
            }
        }
    }

    private void g0() {
        if (this.f1777t != null) {
            a3 a3Var = this.f1758a;
            a3Var.s(this.f1777t.c() + this.f1777t.hashCode());
            a3 a3Var2 = this.f1758a;
            a3Var2.t(this.f1777t.c() + this.f1777t.hashCode());
            this.f1777t.b();
            this.f1777t = null;
        }
    }

    @NonNull
    private Collection<h> m0(@NonNull Collection<p3> collection) {
        ArrayList arrayList = new ArrayList();
        for (p3 b10 : collection) {
            arrayList.add(h.b(b10));
        }
        return arrayList;
    }

    private void n0(@NonNull Collection<h> collection) {
        Size d10;
        boolean isEmpty = this.f1758a.g().isEmpty();
        ArrayList arrayList = new ArrayList();
        Rational rational = null;
        for (h next : collection) {
            if (!this.f1758a.l(next.f())) {
                this.f1758a.r(next.f(), next.c(), next.e());
                arrayList.add(next.f());
                if (next.g() == androidx.camera.core.n2.class && (d10 = next.d()) != null) {
                    rational = new Rational(d10.getWidth(), d10.getHeight());
                }
            }
        }
        if (!arrayList.isEmpty()) {
            F("Use cases [" + TextUtils.join(", ", arrayList) + "] now ATTACHED");
            if (isEmpty) {
                this.f1765h.b0(true);
                this.f1765h.J();
            }
            z();
            s0();
            r0();
            h0(false);
            if (this.f1762e == f.OPENED) {
                b0();
            } else {
                c0();
            }
            if (rational != null) {
                this.f1765h.c0(rational);
            }
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: o0 */
    public void Q(@NonNull Collection<h> collection) {
        ArrayList arrayList = new ArrayList();
        boolean z10 = false;
        for (h next : collection) {
            if (this.f1758a.l(next.f())) {
                this.f1758a.p(next.f());
                arrayList.add(next.f());
                if (next.g() == androidx.camera.core.n2.class) {
                    z10 = true;
                }
            }
        }
        if (!arrayList.isEmpty()) {
            F("Use cases [" + TextUtils.join(", ", arrayList) + "] now DETACHED for camera");
            if (z10) {
                this.f1765h.c0((Rational) null);
            }
            z();
            if (this.f1758a.h().isEmpty()) {
                this.f1765h.e0(false);
            } else {
                s0();
            }
            if (this.f1758a.g().isEmpty()) {
                this.f1765h.v();
                h0(false);
                this.f1765h.b0(false);
                this.f1770m = X();
                C();
                return;
            }
            r0();
            h0(false);
            if (this.f1762e == f.OPENED) {
                b0();
            }
        }
    }

    private void s0() {
        boolean z10 = false;
        for (c3<?> z11 : this.f1758a.h()) {
            z10 |= z11.z(false);
        }
        this.f1765h.e0(z10);
    }

    private void y() {
        if (this.f1777t != null) {
            a3 a3Var = this.f1758a;
            a3Var.r(this.f1777t.c() + this.f1777t.hashCode(), this.f1777t.e(), this.f1777t.f());
            a3 a3Var2 = this.f1758a;
            a3Var2.q(this.f1777t.c() + this.f1777t.hashCode(), this.f1777t.e(), this.f1777t.f());
        }
    }

    private void z() {
        n2 c10 = this.f1758a.f().c();
        q0 h10 = c10.h();
        int size = h10.e().size();
        int size2 = c10.k().size();
        if (c10.k().isEmpty()) {
            return;
        }
        if (h10.e().isEmpty()) {
            if (this.f1777t == null) {
                this.f1777t = new j2(this.f1767j.k(), this.B);
            }
            y();
        } else if (size2 == 1 && size == 1) {
            g0();
        } else if (size >= 2) {
            g0();
        } else {
            e2.a("Camera2CameraImpl", "mMeteringRepeating is ATTACHED, SessionConfig Surfaces: " + size2 + ", CaptureConfig Surfaces: " + size);
        }
    }

    /* access modifiers changed from: package-private */
    public void B(boolean z10) {
        boolean z11;
        if (this.f1762e == f.CLOSING || this.f1762e == f.RELEASING || (this.f1762e == f.REOPENING && this.f1769l != 0)) {
            z11 = true;
        } else {
            z11 = false;
        }
        i.j(z11, "closeCamera should only be called in a CLOSING, RELEASING or REOPENING (with error) state. Current state: " + this.f1762e + " (error: " + J(this.f1769l) + ")");
        int i10 = Build.VERSION.SDK_INT;
        if (i10 <= 23 || i10 >= 29 || !L() || this.f1769l != 0) {
            h0(z10);
        } else {
            D(z10);
        }
        this.f1770m.b();
    }

    /* access modifiers changed from: package-private */
    public void F(@NonNull String str) {
        G(str, (Throwable) null);
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public n2 H(@NonNull z0 z0Var) {
        for (n2 next : this.f1758a.g()) {
            if (next.k().contains(z0Var)) {
                return next;
            }
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public void I() {
        boolean z10;
        if (this.f1762e == f.RELEASING || this.f1762e == f.CLOSING) {
            z10 = true;
        } else {
            z10 = false;
        }
        i.i(z10);
        i.i(this.f1773p.isEmpty());
        this.f1768k = null;
        if (this.f1762e == f.CLOSING) {
            i0(f.INITIALIZED);
            return;
        }
        this.f1759b.g(this.f1774q);
        i0(f.RELEASED);
        c.a<Void> aVar = this.f1772o;
        if (aVar != null) {
            aVar.c(null);
            this.f1772o = null;
        }
    }

    /* access modifiers changed from: package-private */
    public boolean M() {
        return this.f1773p.isEmpty() && this.f1776s.isEmpty();
    }

    public /* synthetic */ t a() {
        return i0.b(this);
    }

    public /* synthetic */ n b() {
        return i0.a(this);
    }

    /* access modifiers changed from: package-private */
    public void b0() {
        boolean z10;
        if (this.f1762e == f.OPENED) {
            z10 = true;
        } else {
            z10 = false;
        }
        i.i(z10);
        n2.g f10 = this.f1758a.f();
        if (!f10.f()) {
            F("Unable to create capture session due to conflicting configurations");
            return;
        }
        u0 d10 = f10.c().d();
        u0.a<Long> aVar = m0.a.C;
        if (!d10.b(aVar)) {
            f10.b(aVar, Long.valueOf(p2.a(this.f1758a.h(), this.f1758a.g())));
        }
        u0.f.b(this.f1770m.g(f10.c(), (CameraDevice) i.g(this.f1768k), this.f1779v.a()), new b(), this.f1760c);
    }

    public void c(@NonNull p3 p3Var) {
        i.g(p3Var);
        this.f1760c.execute(new y(this, K(p3Var), p3Var.m(), p3Var.g()));
    }

    public void d(@NonNull p3 p3Var) {
        i.g(p3Var);
        this.f1760c.execute(new a0(this, K(p3Var), p3Var.m(), p3Var.g()));
    }

    /* access modifiers changed from: package-private */
    public void d0(@NonNull n2 n2Var) {
        ScheduledExecutorService d10 = t0.a.d();
        List<n2.c> c10 = n2Var.c();
        if (!c10.isEmpty()) {
            G("Posting surface closed", new Throwable());
            d10.execute(new z(c10.get(0), n2Var));
        }
    }

    @NonNull
    public e0 e() {
        return this.f1765h;
    }

    /* access modifiers changed from: package-private */
    /* renamed from: e0 */
    public void P(@NonNull t1 t1Var, @NonNull z0 z0Var, @NonNull Runnable runnable) {
        this.f1776s.remove(t1Var);
        ListenableFuture<Void> f02 = f0(t1Var, false);
        z0Var.c();
        u0.f.n(Arrays.asList(new ListenableFuture[]{f02, z0Var.i()})).addListener(runnable, t0.a.a());
    }

    @NonNull
    public z f() {
        return this.f1781x;
    }

    /* access modifiers changed from: package-private */
    public ListenableFuture<Void> f0(@NonNull u1 u1Var, boolean z10) {
        u1Var.close();
        ListenableFuture<Void> c10 = u1Var.c(z10);
        F("Releasing session in state " + this.f1762e.name());
        this.f1773p.put(u1Var, c10);
        u0.f.b(c10, new a(u1Var), t0.a.a());
        return c10;
    }

    public void g(boolean z10) {
        this.f1760c.execute(new x(this, z10));
    }

    public void h(@NonNull Collection<p3> collection) {
        ArrayList arrayList = new ArrayList(collection);
        if (!arrayList.isEmpty()) {
            this.f1765h.J();
            Y(new ArrayList(arrayList));
            try {
                this.f1760c.execute(new c0(this, new ArrayList(m0(arrayList))));
            } catch (RejectedExecutionException e10) {
                G("Unable to attach use cases.", e10);
                this.f1765h.v();
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void h0(boolean z10) {
        boolean z11;
        if (this.f1770m != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        i.i(z11);
        F("Resetting Capture Session");
        u1 u1Var = this.f1770m;
        n2 e10 = u1Var.e();
        List<q0> d10 = u1Var.d();
        u1 X = X();
        this.f1770m = X;
        X.f(e10);
        this.f1770m.a(d10);
        f0(u1Var, z10);
    }

    public void i(@NonNull Collection<p3> collection) {
        ArrayList arrayList = new ArrayList(collection);
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(m0(arrayList));
            Z(new ArrayList(arrayList));
            this.f1760c.execute(new b0(this, arrayList2));
        }
    }

    /* access modifiers changed from: package-private */
    public void i0(@NonNull f fVar) {
        j0(fVar, (w.a) null);
    }

    @NonNull
    public h0 j() {
        return this.f1767j;
    }

    /* access modifiers changed from: package-private */
    public void j0(@NonNull f fVar, @Nullable w.a aVar) {
        k0(fVar, aVar, true);
    }

    public void k(@NonNull p3 p3Var) {
        i.g(p3Var);
        this.f1760c.execute(new f0(this, K(p3Var), p3Var.m(), p3Var.g()));
    }

    /* access modifiers changed from: package-private */
    public void k0(@NonNull f fVar, @Nullable w.a aVar, boolean z10) {
        j0.a aVar2;
        F("Transitioning camera internal state: " + this.f1762e + " --> " + fVar);
        this.f1762e = fVar;
        switch (c.f1787a[fVar.ordinal()]) {
            case 1:
                aVar2 = j0.a.CLOSED;
                break;
            case 2:
                aVar2 = j0.a.PENDING_OPEN;
                break;
            case 3:
                aVar2 = j0.a.CLOSING;
                break;
            case 4:
                aVar2 = j0.a.OPEN;
                break;
            case 5:
            case 6:
                aVar2 = j0.a.OPENING;
                break;
            case 7:
                aVar2 = j0.a.RELEASING;
                break;
            case 8:
                aVar2 = j0.a.RELEASED;
                break;
            default:
                throw new IllegalStateException("Unknown state: " + fVar);
        }
        this.f1775r.c(this, aVar2, z10);
        this.f1763f.m(aVar2);
        this.f1764g.c(aVar2, aVar);
    }

    public void l(@Nullable z zVar) {
        if (zVar == null) {
            zVar = d0.a();
        }
        o2 G = zVar.G((o2) null);
        this.f1781x = zVar;
        synchronized (this.f1782y) {
            this.f1783z = G;
        }
    }

    /* access modifiers changed from: package-private */
    public void l0(@NonNull List<q0> list) {
        ArrayList arrayList = new ArrayList();
        for (q0 next : list) {
            q0.a k10 = q0.a.k(next);
            if (next.g() == 5 && next.c() != null) {
                k10.o(next.c());
            }
            if (!next.e().isEmpty() || !next.h() || A(k10)) {
                arrayList.add(k10.h());
            }
        }
        F("Issue capture request");
        this.f1770m.a(arrayList);
    }

    @NonNull
    public d2<j0.a> m() {
        return this.f1763f;
    }

    public void n(@NonNull p3 p3Var) {
        i.g(p3Var);
        this.f1760c.execute(new w(this, K(p3Var)));
    }

    /* access modifiers changed from: package-private */
    public void p0(boolean z10) {
        F("Attempting to force open the camera.");
        if (!this.f1775r.f(this)) {
            F("No cameras available. Waiting for available camera before opening camera.");
            i0(f.PENDING_OPEN);
            return;
        }
        a0(z10);
    }

    /* access modifiers changed from: package-private */
    public void q0(boolean z10) {
        boolean z11;
        F("Attempting to open the camera.");
        if (!this.f1774q.b() || !this.f1775r.f(this)) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (!z11) {
            F("No cameras available. Waiting for available camera before opening camera.");
            i0(f.PENDING_OPEN);
            return;
        }
        a0(z10);
    }

    /* access modifiers changed from: package-private */
    public void r0() {
        n2.g d10 = this.f1758a.d();
        if (d10.f()) {
            this.f1765h.d0(d10.c().l());
            d10.a(this.f1765h.A());
            this.f1770m.f(d10.c());
            return;
        }
        this.f1765h.a0();
        this.f1770m.f(this.f1765h.A());
    }

    @NonNull
    public String toString() {
        return String.format(Locale.US, "Camera@%x[id=%s]", new Object[]{Integer.valueOf(hashCode()), this.f1767j.a()});
    }
}
