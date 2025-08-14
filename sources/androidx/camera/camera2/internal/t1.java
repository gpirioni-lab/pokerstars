package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.r2;
import androidx.camera.core.e2;
import androidx.camera.core.impl.a2;
import androidx.camera.core.impl.f2;
import androidx.camera.core.impl.n;
import androidx.camera.core.impl.n2;
import androidx.camera.core.impl.q0;
import androidx.camera.core.impl.u0;
import androidx.camera.core.impl.z0;
import androidx.concurrent.futures.c;
import androidx.core.util.i;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import q0.o;
import q0.r;

@RequiresApi
final class t1 implements u1 {

    /* renamed from: a  reason: collision with root package name */
    final Object f2014a;

    /* renamed from: b  reason: collision with root package name */
    private final List<q0> f2015b;

    /* renamed from: c  reason: collision with root package name */
    private final CameraCaptureSession.CaptureCallback f2016c;

    /* renamed from: d  reason: collision with root package name */
    private final f f2017d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    d3 f2018e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    r2 f2019f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    n2 f2020g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    u0 f2021h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    m0.c f2022i;

    /* renamed from: j  reason: collision with root package name */
    private final Map<z0, Surface> f2023j;

    /* renamed from: k  reason: collision with root package name */
    List<z0> f2024k;

    /* renamed from: l  reason: collision with root package name */
    e f2025l;

    /* renamed from: m  reason: collision with root package name */
    ListenableFuture<Void> f2026m;

    /* renamed from: n  reason: collision with root package name */
    c.a<Void> f2027n;

    /* renamed from: o  reason: collision with root package name */
    final o f2028o;

    /* renamed from: p  reason: collision with root package name */
    final r f2029p;

    class a extends CameraCaptureSession.CaptureCallback {
        a() {
        }

        public void onCaptureCompleted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull TotalCaptureResult totalCaptureResult) {
        }
    }

    class b implements u0.c<Void> {
        b() {
        }

        /* renamed from: a */
        public void onSuccess(@Nullable Void voidR) {
        }

        public void onFailure(@NonNull Throwable th2) {
            synchronized (t1.this.f2014a) {
                t1.this.f2018e.e();
                int i10 = d.f2033a[t1.this.f2025l.ordinal()];
                if (i10 == 4 || i10 == 6 || i10 == 7) {
                    if (!(th2 instanceof CancellationException)) {
                        e2.m("CaptureSession", "Opening session with fail " + t1.this.f2025l, th2);
                        t1.this.l();
                    }
                }
            }
        }
    }

    class c extends CameraCaptureSession.CaptureCallback {
        c() {
        }

        public void onCaptureCompleted(@NonNull CameraCaptureSession cameraCaptureSession, @NonNull CaptureRequest captureRequest, @NonNull TotalCaptureResult totalCaptureResult) {
            synchronized (t1.this.f2014a) {
                n2 n2Var = t1.this.f2020g;
                if (n2Var != null) {
                    q0 h10 = n2Var.h();
                    e2.a("CaptureSession", "Submit FLASH_MODE_OFF request");
                    t1 t1Var = t1.this;
                    t1Var.a(Collections.singletonList(t1Var.f2029p.a(h10)));
                }
            }
        }
    }

    static /* synthetic */ class d {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f2033a;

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
                androidx.camera.camera2.internal.t1$e[] r0 = androidx.camera.camera2.internal.t1.e.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f2033a = r0
                androidx.camera.camera2.internal.t1$e r1 = androidx.camera.camera2.internal.t1.e.UNINITIALIZED     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f2033a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.camera.camera2.internal.t1$e r1 = androidx.camera.camera2.internal.t1.e.INITIALIZED     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f2033a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.camera.camera2.internal.t1$e r1 = androidx.camera.camera2.internal.t1.e.GET_SURFACE     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f2033a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.camera.camera2.internal.t1$e r1 = androidx.camera.camera2.internal.t1.e.OPENING     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f2033a     // Catch:{ NoSuchFieldError -> 0x003e }
                androidx.camera.camera2.internal.t1$e r1 = androidx.camera.camera2.internal.t1.e.OPENED     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f2033a     // Catch:{ NoSuchFieldError -> 0x0049 }
                androidx.camera.camera2.internal.t1$e r1 = androidx.camera.camera2.internal.t1.e.CLOSED     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f2033a     // Catch:{ NoSuchFieldError -> 0x0054 }
                androidx.camera.camera2.internal.t1$e r1 = androidx.camera.camera2.internal.t1.e.RELEASING     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f2033a     // Catch:{ NoSuchFieldError -> 0x0060 }
                androidx.camera.camera2.internal.t1$e r1 = androidx.camera.camera2.internal.t1.e.RELEASED     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.internal.t1.d.<clinit>():void");
        }
    }

    enum e {
        UNINITIALIZED,
        INITIALIZED,
        GET_SURFACE,
        OPENING,
        OPENED,
        CLOSED,
        RELEASING,
        RELEASED
    }

    final class f extends r2.a {
        f() {
        }

        public void q(@NonNull r2 r2Var) {
            synchronized (t1.this.f2014a) {
                switch (d.f2033a[t1.this.f2025l.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 5:
                        throw new IllegalStateException("onConfigureFailed() should not be possible in state: " + t1.this.f2025l);
                    case 4:
                    case 6:
                    case 7:
                        t1.this.l();
                        break;
                    case 8:
                        e2.a("CaptureSession", "ConfigureFailed callback after change to RELEASED state");
                        break;
                }
                e2.c("CaptureSession", "CameraCaptureSession.onConfigureFailed() " + t1.this.f2025l);
            }
        }

        public void r(@NonNull r2 r2Var) {
            synchronized (t1.this.f2014a) {
                switch (d.f2033a[t1.this.f2025l.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 5:
                    case 8:
                        throw new IllegalStateException("onConfigured() should not be possible in state: " + t1.this.f2025l);
                    case 4:
                        t1 t1Var = t1.this;
                        t1Var.f2025l = e.OPENED;
                        t1Var.f2019f = r2Var;
                        if (t1Var.f2020g != null) {
                            List<q0> c10 = t1Var.f2022i.d().c();
                            if (!c10.isEmpty()) {
                                t1 t1Var2 = t1.this;
                                t1Var2.o(t1Var2.w(c10));
                            }
                        }
                        e2.a("CaptureSession", "Attempting to send capture request onConfigured");
                        t1 t1Var3 = t1.this;
                        t1Var3.q(t1Var3.f2020g);
                        t1.this.p();
                        break;
                    case 6:
                        t1.this.f2019f = r2Var;
                        break;
                    case 7:
                        r2Var.close();
                        break;
                }
                e2.a("CaptureSession", "CameraCaptureSession.onConfigured() mState=" + t1.this.f2025l);
            }
        }

        public void s(@NonNull r2 r2Var) {
            synchronized (t1.this.f2014a) {
                if (d.f2033a[t1.this.f2025l.ordinal()] != 1) {
                    e2.a("CaptureSession", "CameraCaptureSession.onReady() " + t1.this.f2025l);
                } else {
                    throw new IllegalStateException("onReady() should not be possible in state: " + t1.this.f2025l);
                }
            }
        }

        public void t(@NonNull r2 r2Var) {
            synchronized (t1.this.f2014a) {
                if (t1.this.f2025l != e.UNINITIALIZED) {
                    e2.a("CaptureSession", "onSessionFinished()");
                    t1.this.l();
                } else {
                    throw new IllegalStateException("onSessionFinished() should not be possible in state: " + t1.this.f2025l);
                }
            }
        }
    }

    t1() {
        this.f2014a = new Object();
        this.f2015b = new ArrayList();
        this.f2016c = new a();
        this.f2021h = f2.I();
        this.f2022i = m0.c.e();
        this.f2023j = new HashMap();
        this.f2024k = Collections.emptyList();
        this.f2025l = e.UNINITIALIZED;
        this.f2028o = new o();
        this.f2029p = new r();
        this.f2025l = e.INITIALIZED;
        this.f2017d = new f();
    }

    private CameraCaptureSession.CaptureCallback k(List<n> list, CameraCaptureSession.CaptureCallback... captureCallbackArr) {
        ArrayList arrayList = new ArrayList(list.size() + captureCallbackArr.length);
        for (n a10 : list) {
            arrayList.add(p1.a(a10));
        }
        Collections.addAll(arrayList, captureCallbackArr);
        return k0.a(arrayList);
    }

    @NonNull
    private o0.b m(@NonNull n2.e eVar, @NonNull Map<z0, Surface> map, @Nullable String str) {
        Surface surface = map.get(eVar.d());
        i.h(surface, "Surface in OutputConfig not found in configuredSurfaceMap.");
        o0.b bVar = new o0.b(eVar.e(), surface);
        if (str != null) {
            bVar.e(str);
        } else {
            bVar.e(eVar.b());
        }
        if (!eVar.c().isEmpty()) {
            bVar.b();
            for (z0 z0Var : eVar.c()) {
                Surface surface2 = map.get(z0Var);
                i.h(surface2, "Surface in OutputConfig not found in configuredSurfaceMap.");
                bVar.a(surface2);
            }
        }
        return bVar;
    }

    @NonNull
    private List<o0.b> n(@NonNull List<o0.b> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (o0.b next : list) {
            if (!arrayList.contains(next.d())) {
                arrayList.add(next.d());
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r(CameraCaptureSession cameraCaptureSession, int i10, boolean z10) {
        synchronized (this.f2014a) {
            if (this.f2025l == e.OPENED) {
                q(this.f2020g);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object t(c.a aVar) throws Exception {
        boolean z10;
        String str;
        synchronized (this.f2014a) {
            if (this.f2027n == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            i.j(z10, "Release completer expected to be null");
            this.f2027n = aVar;
            str = "Release[session=" + this + "]";
        }
        return str;
    }

    @NonNull
    private static u0 u(List<q0> list) {
        a2 L = a2.L();
        for (q0 d10 : list) {
            u0 d11 = d10.d();
            for (u0.a next : d11.c()) {
                Object d12 = d11.d(next, null);
                if (L.b(next)) {
                    Object d13 = L.d(next, null);
                    if (!Objects.equals(d13, d12)) {
                        e2.a("CaptureSession", "Detect conflicting option " + next.c() + " : " + d12 + " != " + d13);
                    }
                } else {
                    L.o(next, d12);
                }
            }
        }
        return L;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0132, code lost:
        r11 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0138, code lost:
        return u0.f.f(r11);
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    @androidx.annotation.NonNull
    /* renamed from: v */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.google.common.util.concurrent.ListenableFuture<java.lang.Void> s(@androidx.annotation.NonNull java.util.List<android.view.Surface> r11, @androidx.annotation.NonNull androidx.camera.core.impl.n2 r12, @androidx.annotation.NonNull android.hardware.camera2.CameraDevice r13) {
        /*
            r10 = this;
            java.lang.Object r0 = r10.f2014a
            monitor-enter(r0)
            int[] r1 = androidx.camera.camera2.internal.t1.d.f2033a     // Catch:{ all -> 0x0157 }
            androidx.camera.camera2.internal.t1$e r2 = r10.f2025l     // Catch:{ all -> 0x0157 }
            int r2 = r2.ordinal()     // Catch:{ all -> 0x0157 }
            r1 = r1[r2]     // Catch:{ all -> 0x0157 }
            r2 = 1
            if (r1 == r2) goto L_0x0139
            r3 = 2
            if (r1 == r3) goto L_0x0139
            r4 = 3
            r5 = 5
            if (r1 == r4) goto L_0x0037
            if (r1 == r5) goto L_0x0139
            java.util.concurrent.CancellationException r11 = new java.util.concurrent.CancellationException     // Catch:{ all -> 0x0157 }
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch:{ all -> 0x0157 }
            r12.<init>()     // Catch:{ all -> 0x0157 }
            java.lang.String r13 = "openCaptureSession() not execute in state: "
            r12.append(r13)     // Catch:{ all -> 0x0157 }
            androidx.camera.camera2.internal.t1$e r13 = r10.f2025l     // Catch:{ all -> 0x0157 }
            r12.append(r13)     // Catch:{ all -> 0x0157 }
            java.lang.String r12 = r12.toString()     // Catch:{ all -> 0x0157 }
            r11.<init>(r12)     // Catch:{ all -> 0x0157 }
            com.google.common.util.concurrent.ListenableFuture r11 = u0.f.f(r11)     // Catch:{ all -> 0x0157 }
            monitor-exit(r0)     // Catch:{ all -> 0x0157 }
            return r11
        L_0x0037:
            java.util.Map<androidx.camera.core.impl.z0, android.view.Surface> r1 = r10.f2023j     // Catch:{ all -> 0x0157 }
            r1.clear()     // Catch:{ all -> 0x0157 }
            r1 = 0
            r4 = 0
        L_0x003e:
            int r6 = r11.size()     // Catch:{ all -> 0x0157 }
            if (r4 >= r6) goto L_0x005a
            java.util.Map<androidx.camera.core.impl.z0, android.view.Surface> r6 = r10.f2023j     // Catch:{ all -> 0x0157 }
            java.util.List<androidx.camera.core.impl.z0> r7 = r10.f2024k     // Catch:{ all -> 0x0157 }
            java.lang.Object r7 = r7.get(r4)     // Catch:{ all -> 0x0157 }
            androidx.camera.core.impl.z0 r7 = (androidx.camera.core.impl.z0) r7     // Catch:{ all -> 0x0157 }
            java.lang.Object r8 = r11.get(r4)     // Catch:{ all -> 0x0157 }
            android.view.Surface r8 = (android.view.Surface) r8     // Catch:{ all -> 0x0157 }
            r6.put(r7, r8)     // Catch:{ all -> 0x0157 }
            int r4 = r4 + 1
            goto L_0x003e
        L_0x005a:
            androidx.camera.camera2.internal.t1$e r11 = androidx.camera.camera2.internal.t1.e.OPENING     // Catch:{ all -> 0x0157 }
            r10.f2025l = r11     // Catch:{ all -> 0x0157 }
            java.lang.String r11 = "CaptureSession"
            java.lang.String r4 = "Opening capture session."
            androidx.camera.core.e2.a(r11, r4)     // Catch:{ all -> 0x0157 }
            androidx.camera.camera2.internal.r2$a[] r11 = new androidx.camera.camera2.internal.r2.a[r3]     // Catch:{ all -> 0x0157 }
            androidx.camera.camera2.internal.t1$f r3 = r10.f2017d     // Catch:{ all -> 0x0157 }
            r11[r1] = r3     // Catch:{ all -> 0x0157 }
            androidx.camera.camera2.internal.e3$a r3 = new androidx.camera.camera2.internal.e3$a     // Catch:{ all -> 0x0157 }
            java.util.List r4 = r12.i()     // Catch:{ all -> 0x0157 }
            r3.<init>((java.util.List<android.hardware.camera2.CameraCaptureSession.StateCallback>) r4)     // Catch:{ all -> 0x0157 }
            r11[r2] = r3     // Catch:{ all -> 0x0157 }
            androidx.camera.camera2.internal.r2$a r11 = androidx.camera.camera2.internal.e3.v(r11)     // Catch:{ all -> 0x0157 }
            m0.a r2 = new m0.a     // Catch:{ all -> 0x0157 }
            androidx.camera.core.impl.u0 r3 = r12.d()     // Catch:{ all -> 0x0157 }
            r2.<init>(r3)     // Catch:{ all -> 0x0157 }
            m0.c r3 = m0.c.e()     // Catch:{ all -> 0x0157 }
            m0.c r3 = r2.I(r3)     // Catch:{ all -> 0x0157 }
            r10.f2022i = r3     // Catch:{ all -> 0x0157 }
            m0.c$a r3 = r3.d()     // Catch:{ all -> 0x0157 }
            java.util.List r3 = r3.d()     // Catch:{ all -> 0x0157 }
            androidx.camera.core.impl.q0 r4 = r12.h()     // Catch:{ all -> 0x0157 }
            androidx.camera.core.impl.q0$a r4 = androidx.camera.core.impl.q0.a.k(r4)     // Catch:{ all -> 0x0157 }
            java.util.Iterator r3 = r3.iterator()     // Catch:{ all -> 0x0157 }
        L_0x00a1:
            boolean r6 = r3.hasNext()     // Catch:{ all -> 0x0157 }
            if (r6 == 0) goto L_0x00b5
            java.lang.Object r6 = r3.next()     // Catch:{ all -> 0x0157 }
            androidx.camera.core.impl.q0 r6 = (androidx.camera.core.impl.q0) r6     // Catch:{ all -> 0x0157 }
            androidx.camera.core.impl.u0 r6 = r6.d()     // Catch:{ all -> 0x0157 }
            r4.e(r6)     // Catch:{ all -> 0x0157 }
            goto L_0x00a1
        L_0x00b5:
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch:{ all -> 0x0157 }
            r3.<init>()     // Catch:{ all -> 0x0157 }
            r6 = 0
            java.lang.String r2 = r2.N(r6)     // Catch:{ all -> 0x0157 }
            java.util.List r6 = r12.f()     // Catch:{ all -> 0x0157 }
            java.util.Iterator r6 = r6.iterator()     // Catch:{ all -> 0x0157 }
        L_0x00c7:
            boolean r7 = r6.hasNext()     // Catch:{ all -> 0x0157 }
            if (r7 == 0) goto L_0x00fa
            java.lang.Object r7 = r6.next()     // Catch:{ all -> 0x0157 }
            androidx.camera.core.impl.n2$e r7 = (androidx.camera.core.impl.n2.e) r7     // Catch:{ all -> 0x0157 }
            java.util.Map<androidx.camera.core.impl.z0, android.view.Surface> r8 = r10.f2023j     // Catch:{ all -> 0x0157 }
            o0.b r7 = r10.m(r7, r8, r2)     // Catch:{ all -> 0x0157 }
            androidx.camera.core.impl.u0 r8 = r12.d()     // Catch:{ all -> 0x0157 }
            androidx.camera.core.impl.u0$a<java.lang.Long> r9 = m0.a.C     // Catch:{ all -> 0x0157 }
            boolean r8 = r8.b(r9)     // Catch:{ all -> 0x0157 }
            if (r8 == 0) goto L_0x00f6
            androidx.camera.core.impl.u0 r8 = r12.d()     // Catch:{ all -> 0x0157 }
            java.lang.Object r8 = r8.a(r9)     // Catch:{ all -> 0x0157 }
            java.lang.Long r8 = (java.lang.Long) r8     // Catch:{ all -> 0x0157 }
            long r8 = r8.longValue()     // Catch:{ all -> 0x0157 }
            r7.f(r8)     // Catch:{ all -> 0x0157 }
        L_0x00f6:
            r3.add(r7)     // Catch:{ all -> 0x0157 }
            goto L_0x00c7
        L_0x00fa:
            java.util.List r2 = r10.n(r3)     // Catch:{ all -> 0x0157 }
            androidx.camera.camera2.internal.d3 r3 = r10.f2018e     // Catch:{ all -> 0x0157 }
            o0.k r11 = r3.a(r1, r2, r11)     // Catch:{ all -> 0x0157 }
            int r1 = r12.l()     // Catch:{ all -> 0x0157 }
            if (r1 != r5) goto L_0x011b
            android.hardware.camera2.params.InputConfiguration r1 = r12.e()     // Catch:{ all -> 0x0157 }
            if (r1 == 0) goto L_0x011b
            android.hardware.camera2.params.InputConfiguration r12 = r12.e()     // Catch:{ all -> 0x0157 }
            o0.a r12 = o0.a.b(r12)     // Catch:{ all -> 0x0157 }
            r11.f(r12)     // Catch:{ all -> 0x0157 }
        L_0x011b:
            androidx.camera.core.impl.q0 r12 = r4.h()     // Catch:{ CameraAccessException -> 0x0132 }
            android.hardware.camera2.CaptureRequest r12 = androidx.camera.camera2.internal.c1.c(r12, r13)     // Catch:{ CameraAccessException -> 0x0132 }
            if (r12 == 0) goto L_0x0128
            r11.g(r12)     // Catch:{ CameraAccessException -> 0x0132 }
        L_0x0128:
            androidx.camera.camera2.internal.d3 r12 = r10.f2018e     // Catch:{ all -> 0x0157 }
            java.util.List<androidx.camera.core.impl.z0> r1 = r10.f2024k     // Catch:{ all -> 0x0157 }
            com.google.common.util.concurrent.ListenableFuture r11 = r12.c(r13, r11, r1)     // Catch:{ all -> 0x0157 }
            monitor-exit(r0)     // Catch:{ all -> 0x0157 }
            return r11
        L_0x0132:
            r11 = move-exception
            com.google.common.util.concurrent.ListenableFuture r11 = u0.f.f(r11)     // Catch:{ all -> 0x0157 }
            monitor-exit(r0)     // Catch:{ all -> 0x0157 }
            return r11
        L_0x0139:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0157 }
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch:{ all -> 0x0157 }
            r12.<init>()     // Catch:{ all -> 0x0157 }
            java.lang.String r13 = "openCaptureSession() should not be possible in state: "
            r12.append(r13)     // Catch:{ all -> 0x0157 }
            androidx.camera.camera2.internal.t1$e r13 = r10.f2025l     // Catch:{ all -> 0x0157 }
            r12.append(r13)     // Catch:{ all -> 0x0157 }
            java.lang.String r12 = r12.toString()     // Catch:{ all -> 0x0157 }
            r11.<init>(r12)     // Catch:{ all -> 0x0157 }
            com.google.common.util.concurrent.ListenableFuture r11 = u0.f.f(r11)     // Catch:{ all -> 0x0157 }
            monitor-exit(r0)     // Catch:{ all -> 0x0157 }
            return r11
        L_0x0157:
            r11 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0157 }
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.internal.t1.s(java.util.List, androidx.camera.core.impl.n2, android.hardware.camera2.CameraDevice):com.google.common.util.concurrent.ListenableFuture");
    }

    public void a(@NonNull List<q0> list) {
        synchronized (this.f2014a) {
            switch (d.f2033a[this.f2025l.ordinal()]) {
                case 1:
                    throw new IllegalStateException("issueCaptureRequests() should not be possible in state: " + this.f2025l);
                case 2:
                case 3:
                case 4:
                    this.f2015b.addAll(list);
                    break;
                case 5:
                    this.f2015b.addAll(list);
                    p();
                    break;
                case 6:
                case 7:
                case 8:
                    throw new IllegalStateException("Cannot issue capture request on a closed/released session.");
            }
        }
    }

    public void b() {
        ArrayList<q0> arrayList;
        synchronized (this.f2014a) {
            if (!this.f2015b.isEmpty()) {
                arrayList = new ArrayList<>(this.f2015b);
                this.f2015b.clear();
            } else {
                arrayList = null;
            }
        }
        if (arrayList != null) {
            for (q0 b10 : arrayList) {
                for (n a10 : b10.b()) {
                    a10.a();
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0029, code lost:
        r3.f2022i.d().a();
        r3.f2025l = androidx.camera.camera2.internal.t1.e.RELEASING;
        r4 = r3.f2018e;
        androidx.core.util.i.h(r4, "The Opener shouldn't null in state:" + r3.f2025l);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0054, code lost:
        if (r3.f2018e.e() == false) goto L_0x005a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0056, code lost:
        l();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x005c, code lost:
        if (r3.f2026m != null) goto L_0x0069;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x005e, code lost:
        r3.f2026m = androidx.concurrent.futures.c.a(new androidx.camera.camera2.internal.s1(r3));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0069, code lost:
        r4 = r3.f2026m;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x006c, code lost:
        return r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x008a, code lost:
        r3.f2025l = androidx.camera.camera2.internal.t1.e.RELEASED;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00ae, code lost:
        return u0.f.h(null);
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.google.common.util.concurrent.ListenableFuture<java.lang.Void> c(boolean r4) {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f2014a
            monitor-enter(r0)
            int[] r1 = androidx.camera.camera2.internal.t1.d.f2033a     // Catch:{ all -> 0x00af }
            androidx.camera.camera2.internal.t1$e r2 = r3.f2025l     // Catch:{ all -> 0x00af }
            int r2 = r2.ordinal()     // Catch:{ all -> 0x00af }
            r1 = r1[r2]     // Catch:{ all -> 0x00af }
            switch(r1) {
                case 1: goto L_0x008f;
                case 2: goto L_0x008a;
                case 3: goto L_0x006d;
                case 4: goto L_0x0029;
                case 5: goto L_0x0012;
                case 6: goto L_0x0012;
                case 7: goto L_0x005a;
                default: goto L_0x0010;
            }     // Catch:{ all -> 0x00af }
        L_0x0010:
            goto L_0x00a8
        L_0x0012:
            androidx.camera.camera2.internal.r2 r1 = r3.f2019f     // Catch:{ all -> 0x00af }
            if (r1 == 0) goto L_0x0029
            if (r4 == 0) goto L_0x0024
            r1.e()     // Catch:{ CameraAccessException -> 0x001c }
            goto L_0x0024
        L_0x001c:
            r4 = move-exception
            java.lang.String r1 = "CaptureSession"
            java.lang.String r2 = "Unable to abort captures."
            androidx.camera.core.e2.d(r1, r2, r4)     // Catch:{ all -> 0x00af }
        L_0x0024:
            androidx.camera.camera2.internal.r2 r4 = r3.f2019f     // Catch:{ all -> 0x00af }
            r4.close()     // Catch:{ all -> 0x00af }
        L_0x0029:
            m0.c r4 = r3.f2022i     // Catch:{ all -> 0x00af }
            m0.c$a r4 = r4.d()     // Catch:{ all -> 0x00af }
            r4.a()     // Catch:{ all -> 0x00af }
            androidx.camera.camera2.internal.t1$e r4 = androidx.camera.camera2.internal.t1.e.RELEASING     // Catch:{ all -> 0x00af }
            r3.f2025l = r4     // Catch:{ all -> 0x00af }
            androidx.camera.camera2.internal.d3 r4 = r3.f2018e     // Catch:{ all -> 0x00af }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x00af }
            r1.<init>()     // Catch:{ all -> 0x00af }
            java.lang.String r2 = "The Opener shouldn't null in state:"
            r1.append(r2)     // Catch:{ all -> 0x00af }
            androidx.camera.camera2.internal.t1$e r2 = r3.f2025l     // Catch:{ all -> 0x00af }
            r1.append(r2)     // Catch:{ all -> 0x00af }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x00af }
            androidx.core.util.i.h(r4, r1)     // Catch:{ all -> 0x00af }
            androidx.camera.camera2.internal.d3 r4 = r3.f2018e     // Catch:{ all -> 0x00af }
            boolean r4 = r4.e()     // Catch:{ all -> 0x00af }
            if (r4 == 0) goto L_0x005a
            r3.l()     // Catch:{ all -> 0x00af }
            goto L_0x00a8
        L_0x005a:
            com.google.common.util.concurrent.ListenableFuture<java.lang.Void> r4 = r3.f2026m     // Catch:{ all -> 0x00af }
            if (r4 != 0) goto L_0x0069
            androidx.camera.camera2.internal.s1 r4 = new androidx.camera.camera2.internal.s1     // Catch:{ all -> 0x00af }
            r4.<init>(r3)     // Catch:{ all -> 0x00af }
            com.google.common.util.concurrent.ListenableFuture r4 = androidx.concurrent.futures.c.a(r4)     // Catch:{ all -> 0x00af }
            r3.f2026m = r4     // Catch:{ all -> 0x00af }
        L_0x0069:
            com.google.common.util.concurrent.ListenableFuture<java.lang.Void> r4 = r3.f2026m     // Catch:{ all -> 0x00af }
            monitor-exit(r0)     // Catch:{ all -> 0x00af }
            return r4
        L_0x006d:
            androidx.camera.camera2.internal.d3 r4 = r3.f2018e     // Catch:{ all -> 0x00af }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x00af }
            r1.<init>()     // Catch:{ all -> 0x00af }
            java.lang.String r2 = "The Opener shouldn't null in state:"
            r1.append(r2)     // Catch:{ all -> 0x00af }
            androidx.camera.camera2.internal.t1$e r2 = r3.f2025l     // Catch:{ all -> 0x00af }
            r1.append(r2)     // Catch:{ all -> 0x00af }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x00af }
            androidx.core.util.i.h(r4, r1)     // Catch:{ all -> 0x00af }
            androidx.camera.camera2.internal.d3 r4 = r3.f2018e     // Catch:{ all -> 0x00af }
            r4.e()     // Catch:{ all -> 0x00af }
        L_0x008a:
            androidx.camera.camera2.internal.t1$e r4 = androidx.camera.camera2.internal.t1.e.RELEASED     // Catch:{ all -> 0x00af }
            r3.f2025l = r4     // Catch:{ all -> 0x00af }
            goto L_0x00a8
        L_0x008f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch:{ all -> 0x00af }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x00af }
            r1.<init>()     // Catch:{ all -> 0x00af }
            java.lang.String r2 = "release() should not be possible in state: "
            r1.append(r2)     // Catch:{ all -> 0x00af }
            androidx.camera.camera2.internal.t1$e r2 = r3.f2025l     // Catch:{ all -> 0x00af }
            r1.append(r2)     // Catch:{ all -> 0x00af }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x00af }
            r4.<init>(r1)     // Catch:{ all -> 0x00af }
            throw r4     // Catch:{ all -> 0x00af }
        L_0x00a8:
            monitor-exit(r0)     // Catch:{ all -> 0x00af }
            r4 = 0
            com.google.common.util.concurrent.ListenableFuture r4 = u0.f.h(r4)
            return r4
        L_0x00af:
            r4 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x00af }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.internal.t1.c(boolean):com.google.common.util.concurrent.ListenableFuture");
    }

    public void close() {
        synchronized (this.f2014a) {
            int i10 = d.f2033a[this.f2025l.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            if (i10 == 5) {
                                if (this.f2020g != null) {
                                    List<q0> b10 = this.f2022i.d().b();
                                    if (!b10.isEmpty()) {
                                        try {
                                            a(w(b10));
                                        } catch (IllegalStateException e10) {
                                            e2.d("CaptureSession", "Unable to issue the request before close the capture session", e10);
                                        }
                                    }
                                }
                            }
                        }
                        d3 d3Var = this.f2018e;
                        i.h(d3Var, "The Opener shouldn't null in state:" + this.f2025l);
                        this.f2018e.e();
                        this.f2025l = e.CLOSED;
                        this.f2020g = null;
                    } else {
                        d3 d3Var2 = this.f2018e;
                        i.h(d3Var2, "The Opener shouldn't null in state:" + this.f2025l);
                        this.f2018e.e();
                    }
                }
                this.f2025l = e.RELEASED;
            } else {
                throw new IllegalStateException("close() should not be possible in state: " + this.f2025l);
            }
        }
    }

    @NonNull
    public List<q0> d() {
        List<q0> unmodifiableList;
        synchronized (this.f2014a) {
            unmodifiableList = Collections.unmodifiableList(this.f2015b);
        }
        return unmodifiableList;
    }

    @Nullable
    public n2 e() {
        n2 n2Var;
        synchronized (this.f2014a) {
            n2Var = this.f2020g;
        }
        return n2Var;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0062, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void f(@androidx.annotation.Nullable androidx.camera.core.impl.n2 r4) {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f2014a
            monitor-enter(r0)
            int[] r1 = androidx.camera.camera2.internal.t1.d.f2033a     // Catch:{ all -> 0x0063 }
            androidx.camera.camera2.internal.t1$e r2 = r3.f2025l     // Catch:{ all -> 0x0063 }
            int r2 = r2.ordinal()     // Catch:{ all -> 0x0063 }
            r1 = r1[r2]     // Catch:{ all -> 0x0063 }
            switch(r1) {
                case 1: goto L_0x0048;
                case 2: goto L_0x0045;
                case 3: goto L_0x0045;
                case 4: goto L_0x0045;
                case 5: goto L_0x0019;
                case 6: goto L_0x0011;
                case 7: goto L_0x0011;
                case 8: goto L_0x0011;
                default: goto L_0x0010;
            }     // Catch:{ all -> 0x0063 }
        L_0x0010:
            goto L_0x0061
        L_0x0011:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0063 }
            java.lang.String r1 = "Session configuration cannot be set on a closed/released session."
            r4.<init>(r1)     // Catch:{ all -> 0x0063 }
            throw r4     // Catch:{ all -> 0x0063 }
        L_0x0019:
            r3.f2020g = r4     // Catch:{ all -> 0x0063 }
            if (r4 != 0) goto L_0x001f
            monitor-exit(r0)     // Catch:{ all -> 0x0063 }
            return
        L_0x001f:
            java.util.Map<androidx.camera.core.impl.z0, android.view.Surface> r1 = r3.f2023j     // Catch:{ all -> 0x0063 }
            java.util.Set r1 = r1.keySet()     // Catch:{ all -> 0x0063 }
            java.util.List r4 = r4.k()     // Catch:{ all -> 0x0063 }
            boolean r4 = r1.containsAll(r4)     // Catch:{ all -> 0x0063 }
            if (r4 != 0) goto L_0x0038
            java.lang.String r4 = "CaptureSession"
            java.lang.String r1 = "Does not have the proper configured lists"
            androidx.camera.core.e2.c(r4, r1)     // Catch:{ all -> 0x0063 }
            monitor-exit(r0)     // Catch:{ all -> 0x0063 }
            return
        L_0x0038:
            java.lang.String r4 = "CaptureSession"
            java.lang.String r1 = "Attempting to submit CaptureRequest after setting"
            androidx.camera.core.e2.a(r4, r1)     // Catch:{ all -> 0x0063 }
            androidx.camera.core.impl.n2 r4 = r3.f2020g     // Catch:{ all -> 0x0063 }
            r3.q(r4)     // Catch:{ all -> 0x0063 }
            goto L_0x0061
        L_0x0045:
            r3.f2020g = r4     // Catch:{ all -> 0x0063 }
            goto L_0x0061
        L_0x0048:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0063 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x0063 }
            r1.<init>()     // Catch:{ all -> 0x0063 }
            java.lang.String r2 = "setSessionConfig() should not be possible in state: "
            r1.append(r2)     // Catch:{ all -> 0x0063 }
            androidx.camera.camera2.internal.t1$e r2 = r3.f2025l     // Catch:{ all -> 0x0063 }
            r1.append(r2)     // Catch:{ all -> 0x0063 }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x0063 }
            r4.<init>(r1)     // Catch:{ all -> 0x0063 }
            throw r4     // Catch:{ all -> 0x0063 }
        L_0x0061:
            monitor-exit(r0)     // Catch:{ all -> 0x0063 }
            return
        L_0x0063:
            r4 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0063 }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.internal.t1.f(androidx.camera.core.impl.n2):void");
    }

    @NonNull
    public ListenableFuture<Void> g(@NonNull n2 n2Var, @NonNull CameraDevice cameraDevice, @NonNull d3 d3Var) {
        synchronized (this.f2014a) {
            if (d.f2033a[this.f2025l.ordinal()] != 2) {
                e2.c("CaptureSession", "Open not allowed in state: " + this.f2025l);
                ListenableFuture<Void> f10 = u0.f.f(new IllegalStateException("open() should not allow the state: " + this.f2025l));
                return f10;
            }
            this.f2025l = e.GET_SURFACE;
            ArrayList arrayList = new ArrayList(n2Var.k());
            this.f2024k = arrayList;
            this.f2018e = d3Var;
            u0.d<T> e10 = u0.d.a(d3Var.d(arrayList, 5000)).e(new r1(this, n2Var, cameraDevice), this.f2018e.b());
            u0.f.b(e10, new b(), this.f2018e.b());
            ListenableFuture<Void> j10 = u0.f.j(e10);
            return j10;
        }
    }

    /* access modifiers changed from: package-private */
    public void l() {
        e eVar = this.f2025l;
        e eVar2 = e.RELEASED;
        if (eVar == eVar2) {
            e2.a("CaptureSession", "Skipping finishClose due to being state RELEASED.");
            return;
        }
        this.f2025l = eVar2;
        this.f2019f = null;
        c.a<Void> aVar = this.f2027n;
        if (aVar != null) {
            aVar.c(null);
            this.f2027n = null;
        }
    }

    /* access modifiers changed from: package-private */
    public int o(List<q0> list) {
        boolean z10;
        synchronized (this.f2014a) {
            if (list.isEmpty()) {
                return -1;
            }
            try {
                h1 h1Var = new h1();
                ArrayList arrayList = new ArrayList();
                e2.a("CaptureSession", "Issuing capture request.");
                boolean z11 = false;
                for (q0 next : list) {
                    if (next.e().isEmpty()) {
                        e2.a("CaptureSession", "Skipping issuing empty capture request.");
                    } else {
                        Iterator<z0> it = next.e().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z10 = true;
                                break;
                            }
                            z0 next2 = it.next();
                            if (!this.f2023j.containsKey(next2)) {
                                e2.a("CaptureSession", "Skipping capture request with invalid surface: " + next2);
                                z10 = false;
                                break;
                            }
                        }
                        if (z10) {
                            if (next.g() == 2) {
                                z11 = true;
                            }
                            q0.a k10 = q0.a.k(next);
                            if (next.g() == 5 && next.c() != null) {
                                k10.o(next.c());
                            }
                            n2 n2Var = this.f2020g;
                            if (n2Var != null) {
                                k10.e(n2Var.h().d());
                            }
                            k10.e(this.f2021h);
                            k10.e(next.d());
                            CaptureRequest b10 = c1.b(k10.h(), this.f2019f.f(), this.f2023j);
                            if (b10 == null) {
                                e2.a("CaptureSession", "Skipping issuing request without surface.");
                                return -1;
                            }
                            ArrayList arrayList2 = new ArrayList();
                            for (n b11 : next.b()) {
                                p1.b(b11, arrayList2);
                            }
                            h1Var.a(b10, arrayList2);
                            arrayList.add(b10);
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    if (this.f2028o.a(arrayList, z11)) {
                        this.f2019f.m();
                        h1Var.c(new q1(this));
                    }
                    if (this.f2029p.b(arrayList, z11)) {
                        h1Var.a((CaptureRequest) arrayList.get(arrayList.size() - 1), Collections.singletonList(new c()));
                    }
                    int k11 = this.f2019f.k(arrayList, h1Var);
                    return k11;
                }
                e2.a("CaptureSession", "Skipping issuing burst request due to no valid request elements");
            } catch (CameraAccessException e10) {
                e2.c("CaptureSession", "Unable to access camera: " + e10.getMessage());
                Thread.dumpStack();
            }
        }
        return -1;
    }

    /* access modifiers changed from: package-private */
    public void p() {
        if (!this.f2015b.isEmpty()) {
            try {
                o(this.f2015b);
            } finally {
                this.f2015b.clear();
            }
        }
    }

    /* access modifiers changed from: package-private */
    public int q(@Nullable n2 n2Var) {
        synchronized (this.f2014a) {
            if (n2Var == null) {
                e2.a("CaptureSession", "Skipping issueRepeatingCaptureRequests for no configuration case.");
                return -1;
            }
            q0 h10 = n2Var.h();
            if (h10.e().isEmpty()) {
                e2.a("CaptureSession", "Skipping issueRepeatingCaptureRequests for no surface.");
                try {
                    this.f2019f.m();
                } catch (CameraAccessException e10) {
                    e2.c("CaptureSession", "Unable to access camera: " + e10.getMessage());
                    Thread.dumpStack();
                }
            } else {
                try {
                    e2.a("CaptureSession", "Issuing request for session.");
                    q0.a k10 = q0.a.k(h10);
                    u0 u10 = u(this.f2022i.d().e());
                    this.f2021h = u10;
                    k10.e(u10);
                    CaptureRequest b10 = c1.b(k10.h(), this.f2019f.f(), this.f2023j);
                    if (b10 == null) {
                        e2.a("CaptureSession", "Skipping issuing empty request for session.");
                        return -1;
                    }
                    int g10 = this.f2019f.g(b10, k(h10.b(), this.f2016c));
                    return g10;
                } catch (CameraAccessException e11) {
                    e2.c("CaptureSession", "Unable to access camera: " + e11.getMessage());
                    Thread.dumpStack();
                    return -1;
                }
            }
        }
        return -1;
    }

    /* access modifiers changed from: package-private */
    public List<q0> w(List<q0> list) {
        ArrayList arrayList = new ArrayList();
        for (q0 k10 : list) {
            q0.a k11 = q0.a.k(k10);
            k11.q(1);
            for (z0 f10 : this.f2020g.h().e()) {
                k11.f(f10);
            }
            arrayList.add(k11.h());
        }
        return arrayList;
    }
}
