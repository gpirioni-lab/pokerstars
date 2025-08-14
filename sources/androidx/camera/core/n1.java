package androidx.camera.core;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.util.Log;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.camera.core.b2;
import androidx.camera.core.impl.a2;
import androidx.camera.core.impl.c3;
import androidx.camera.core.impl.d3;
import androidx.camera.core.impl.f2;
import androidx.camera.core.impl.i1;
import androidx.camera.core.impl.j0;
import androidx.camera.core.impl.l1;
import androidx.camera.core.impl.n2;
import androidx.camera.core.impl.o2;
import androidx.camera.core.impl.p0;
import androidx.camera.core.impl.p1;
import androidx.camera.core.impl.q0;
import androidx.camera.core.impl.r0;
import androidx.camera.core.impl.s0;
import androidx.camera.core.impl.t0;
import androidx.camera.core.impl.u0;
import androidx.camera.core.impl.utils.q;
import androidx.camera.core.impl.utils.r;
import androidx.camera.core.impl.z0;
import androidx.camera.core.impl.z1;
import androidx.camera.core.m0;
import androidx.concurrent.futures.c;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import s0.l0;

@RequiresApi
public final class n1 extends p3 {
    public static final i L = new i();
    static final y0.a M = new y0.a();
    n2.b A;
    a3 B;
    r2 C;
    private ListenableFuture<Void> D = u0.f.h(null);
    private androidx.camera.core.impl.n E;
    private z0 F;
    private k G;
    final Executor H;
    private s0.p I;
    private l0 J;
    private final s0.o K = new g();

    /* renamed from: m  reason: collision with root package name */
    boolean f2550m = false;

    /* renamed from: n  reason: collision with root package name */
    private final p1.a f2551n = new z0();
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    final Executor f2552o;

    /* renamed from: p  reason: collision with root package name */
    private final int f2553p;

    /* renamed from: q  reason: collision with root package name */
    private final AtomicReference<Integer> f2554q = new AtomicReference<>((Object) null);

    /* renamed from: r  reason: collision with root package name */
    private final int f2555r;

    /* renamed from: s  reason: collision with root package name */
    private int f2556s = -1;

    /* renamed from: t  reason: collision with root package name */
    private Rational f2557t = null;

    /* renamed from: u  reason: collision with root package name */
    private ExecutorService f2558u;

    /* renamed from: v  reason: collision with root package name */
    private q0 f2559v;

    /* renamed from: w  reason: collision with root package name */
    private p0 f2560w;

    /* renamed from: x  reason: collision with root package name */
    private int f2561x;

    /* renamed from: y  reason: collision with root package name */
    private r0 f2562y;

    /* renamed from: z  reason: collision with root package name */
    private boolean f2563z = false;

    class a extends androidx.camera.core.impl.n {
        a() {
        }
    }

    class b extends androidx.camera.core.impl.n {
        b() {
        }
    }

    class c implements b2.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ n f2566a;

        c(n nVar) {
            this.f2566a = nVar;
        }

        public void a(@NonNull b2.c cVar, @NonNull String str, @Nullable Throwable th2) {
            int i10;
            if (cVar == b2.c.FILE_IO_FAILED) {
                i10 = 1;
            } else {
                i10 = 0;
            }
            this.f2566a.onError(new r1(i10, str, th2));
        }

        public void onImageSaved(@NonNull p pVar) {
            this.f2566a.onImageSaved(pVar);
        }
    }

    class d extends m {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ o f2568a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f2569b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Executor f2570c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ b2.b f2571d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ n f2572e;

        d(o oVar, int i10, Executor executor, b2.b bVar, n nVar) {
            this.f2568a = oVar;
            this.f2569b = i10;
            this.f2570c = executor;
            this.f2571d = bVar;
            this.f2572e = nVar;
        }

        public void a(@NonNull v1 v1Var) {
            n1.this.f2552o.execute(new b2(v1Var, this.f2568a, v1Var.G0().c(), this.f2569b, this.f2570c, n1.this.H, this.f2571d));
        }

        public void b(@NonNull r1 r1Var) {
            this.f2572e.onError(r1Var);
        }
    }

    class e implements u0.c<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c.a f2574a;

        e(c.a aVar) {
            this.f2574a = aVar;
        }

        /* renamed from: a */
        public void onSuccess(Void voidR) {
            n1.this.N0();
        }

        public void onFailure(@NonNull Throwable th2) {
            n1.this.N0();
            this.f2574a.f(th2);
        }
    }

    class f implements ThreadFactory {

        /* renamed from: a  reason: collision with root package name */
        private final AtomicInteger f2576a = new AtomicInteger(0);

        f() {
        }

        public Thread newThread(@NonNull Runnable runnable) {
            return new Thread(runnable, "CameraX-image_capture_" + this.f2576a.getAndIncrement());
        }
    }

    class g implements s0.o {
        g() {
        }

        @NonNull
        public ListenableFuture<Void> a(@NonNull List<q0> list) {
            return n1.this.I0(list);
        }

        public void b() {
            n1.this.D0();
        }

        public void c() {
            n1.this.N0();
        }
    }

    public static final class h implements c3.a<n1, i1, h> {

        /* renamed from: a  reason: collision with root package name */
        private final a2 f2579a;

        public h() {
            this(a2.L());
        }

        @NonNull
        public static h d(@NonNull u0 u0Var) {
            return new h(a2.M(u0Var));
        }

        @NonNull
        public z1 a() {
            return this.f2579a;
        }

        @NonNull
        public n1 c() {
            Integer num;
            boolean z10;
            if (a().d(androidx.camera.core.impl.n1.f2328g, null) == null || a().d(androidx.camera.core.impl.n1.f2331j, null) == null) {
                Integer num2 = (Integer) a().d(i1.F, null);
                boolean z11 = false;
                if (num2 != null) {
                    if (a().d(i1.E, null) == null) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    androidx.core.util.i.b(z10, "Cannot set buffer format with CaptureProcessor defined.");
                    a().o(l1.f2318f, num2);
                } else if (a().d(i1.E, null) != null) {
                    a().o(l1.f2318f, 35);
                } else {
                    a().o(l1.f2318f, 256);
                }
                n1 n1Var = new n1(b());
                Size size = (Size) a().d(androidx.camera.core.impl.n1.f2331j, null);
                if (size != null) {
                    n1Var.G0(new Rational(size.getWidth(), size.getHeight()));
                }
                Integer num3 = (Integer) a().d(i1.G, 2);
                androidx.core.util.i.h(num3, "Maximum outstanding image count must be at least 1");
                if (num3.intValue() >= 1) {
                    z11 = true;
                }
                androidx.core.util.i.b(z11, "Maximum outstanding image count must be at least 1");
                androidx.core.util.i.h((Executor) a().d(v0.h.f15712v, t0.a.c()), "The IO executor can't be null");
                z1 a10 = a();
                u0.a<Integer> aVar = i1.C;
                if (!a10.b(aVar) || ((num = (Integer) a().a(aVar)) != null && (num.intValue() == 0 || num.intValue() == 1 || num.intValue() == 2))) {
                    return n1Var;
                }
                throw new IllegalArgumentException("The flash mode is not allowed to set: " + num);
            }
            throw new IllegalArgumentException("Cannot use both setTargetResolution and setTargetAspectRatio on the same config.");
        }

        @NonNull
        /* renamed from: e */
        public i1 b() {
            return new i1(f2.J(this.f2579a));
        }

        @NonNull
        public h f(int i10) {
            a().o(c3.f2276r, Integer.valueOf(i10));
            return this;
        }

        @NonNull
        public h g(int i10) {
            a().o(androidx.camera.core.impl.n1.f2328g, Integer.valueOf(i10));
            return this;
        }

        @NonNull
        public h h(@NonNull Class<n1> cls) {
            a().o(v0.j.f15714x, cls);
            if (a().d(v0.j.f15713w, null) == null) {
                i(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        @NonNull
        public h i(@NonNull String str) {
            a().o(v0.j.f15713w, str);
            return this;
        }

        @NonNull
        public h j(@NonNull Size size) {
            a().o(androidx.camera.core.impl.n1.f2331j, size);
            return this;
        }

        private h(a2 a2Var) {
            Class<n1> cls = n1.class;
            this.f2579a = a2Var;
            Class cls2 = (Class) a2Var.d(v0.j.f15714x, null);
            if (cls2 == null || cls2.equals(cls)) {
                h(cls);
                return;
            }
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls2);
        }
    }

    public static final class i {

        /* renamed from: a  reason: collision with root package name */
        private static final i1 f2580a = new h().f(4).g(0).b();

        @NonNull
        public i1 a() {
            return f2580a;
        }
    }

    @VisibleForTesting
    static class j {

        /* renamed from: a  reason: collision with root package name */
        final int f2581a;

        /* renamed from: b  reason: collision with root package name */
        final int f2582b;

        /* renamed from: c  reason: collision with root package name */
        private final Rational f2583c;
        @NonNull

        /* renamed from: d  reason: collision with root package name */
        private final Executor f2584d;
        @NonNull

        /* renamed from: e  reason: collision with root package name */
        private final m f2585e;

        /* renamed from: f  reason: collision with root package name */
        AtomicBoolean f2586f = new AtomicBoolean(false);

        /* renamed from: g  reason: collision with root package name */
        private final Rect f2587g;
        @NonNull

        /* renamed from: h  reason: collision with root package name */
        private final Matrix f2588h;

        j(int i10, int i11, Rational rational, @Nullable Rect rect, @NonNull Matrix matrix, @NonNull Executor executor, @NonNull m mVar) {
            boolean z10 = false;
            this.f2581a = i10;
            this.f2582b = i11;
            if (rational != null) {
                androidx.core.util.i.b(!rational.isZero(), "Target ratio cannot be zero");
                androidx.core.util.i.b(rational.floatValue() > 0.0f ? true : z10, "Target ratio must be positive");
            }
            this.f2583c = rational;
            this.f2587g = rect;
            this.f2588h = matrix;
            this.f2584d = executor;
            this.f2585e = mVar;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void d(v1 v1Var) {
            this.f2585e.a(v1Var);
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void e(int i10, String str, Throwable th2) {
            this.f2585e.b(new r1(i10, str, th2));
        }

        /* access modifiers changed from: package-private */
        public void c(v1 v1Var) {
            int i10;
            Size size;
            if (!this.f2586f.compareAndSet(false, true)) {
                v1Var.close();
                return;
            }
            if (n1.M.b(v1Var)) {
                try {
                    ByteBuffer c10 = v1Var.m0()[0].c();
                    c10.rewind();
                    byte[] bArr = new byte[c10.capacity()];
                    c10.get(bArr);
                    androidx.camera.core.impl.utils.i k10 = androidx.camera.core.impl.utils.i.k(new ByteArrayInputStream(bArr));
                    c10.rewind();
                    size = new Size(k10.u(), k10.p());
                    i10 = k10.s();
                } catch (IOException e10) {
                    f(1, "Unable to parse JPEG exif", e10);
                    v1Var.close();
                    return;
                }
            } else {
                size = new Size(v1Var.getWidth(), v1Var.getHeight());
                i10 = this.f2581a;
            }
            b3 b3Var = new b3(v1Var, size, c2.e(v1Var.G0().b(), v1Var.G0().getTimestamp(), i10, this.f2588h));
            b3Var.U(n1.b0(this.f2587g, this.f2583c, this.f2581a, size, i10));
            try {
                this.f2584d.execute(new p1(this, b3Var));
            } catch (RejectedExecutionException unused) {
                e2.c("ImageCapture", "Unable to post to the supplied executor.");
                v1Var.close();
            }
        }

        /* access modifiers changed from: package-private */
        public void f(int i10, String str, Throwable th2) {
            if (this.f2586f.compareAndSet(false, true)) {
                try {
                    this.f2584d.execute(new o1(this, i10, str, th2));
                } catch (RejectedExecutionException unused) {
                    e2.c("ImageCapture", "Unable to post to the supplied executor.");
                }
            }
        }
    }

    @VisibleForTesting
    static class k implements m0.a {

        /* renamed from: a  reason: collision with root package name */
        private final Deque<j> f2589a = new ArrayDeque();

        /* renamed from: b  reason: collision with root package name */
        j f2590b = null;

        /* renamed from: c  reason: collision with root package name */
        ListenableFuture<v1> f2591c = null;

        /* renamed from: d  reason: collision with root package name */
        int f2592d = 0;

        /* renamed from: e  reason: collision with root package name */
        private final b f2593e;

        /* renamed from: f  reason: collision with root package name */
        private final int f2594f;
        @Nullable

        /* renamed from: g  reason: collision with root package name */
        private final c f2595g;

        /* renamed from: h  reason: collision with root package name */
        final Object f2596h = new Object();

        class a implements u0.c<v1> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ j f2597a;

            a(j jVar) {
                this.f2597a = jVar;
            }

            /* renamed from: a */
            public void onSuccess(@Nullable v1 v1Var) {
                synchronized (k.this.f2596h) {
                    androidx.core.util.i.g(v1Var);
                    d3 d3Var = new d3(v1Var);
                    d3Var.a(k.this);
                    k.this.f2592d++;
                    this.f2597a.c(d3Var);
                    k kVar = k.this;
                    kVar.f2590b = null;
                    kVar.f2591c = null;
                    kVar.c();
                }
            }

            public void onFailure(@NonNull Throwable th2) {
                String str;
                synchronized (k.this.f2596h) {
                    if (!(th2 instanceof CancellationException)) {
                        j jVar = this.f2597a;
                        int i02 = n1.i0(th2);
                        if (th2 != null) {
                            str = th2.getMessage();
                        } else {
                            str = "Unknown error";
                        }
                        jVar.f(i02, str, th2);
                    }
                    k kVar = k.this;
                    kVar.f2590b = null;
                    kVar.f2591c = null;
                    kVar.c();
                }
            }
        }

        interface b {
            @NonNull
            ListenableFuture<v1> a(@NonNull j jVar);
        }

        interface c {
            void a(@NonNull j jVar);
        }

        k(int i10, @NonNull b bVar, @Nullable c cVar) {
            this.f2594f = i10;
            this.f2593e = bVar;
            this.f2595g = cVar;
        }

        public void a(@NonNull v1 v1Var) {
            synchronized (this.f2596h) {
                this.f2592d--;
                t0.a.d().execute(new q1(this));
            }
        }

        public void b(@NonNull Throwable th2) {
            j jVar;
            ListenableFuture<v1> listenableFuture;
            ArrayList<j> arrayList;
            synchronized (this.f2596h) {
                jVar = this.f2590b;
                this.f2590b = null;
                listenableFuture = this.f2591c;
                this.f2591c = null;
                arrayList = new ArrayList<>(this.f2589a);
                this.f2589a.clear();
            }
            if (!(jVar == null || listenableFuture == null)) {
                jVar.f(n1.i0(th2), th2.getMessage(), th2);
                listenableFuture.cancel(true);
            }
            for (j f10 : arrayList) {
                f10.f(n1.i0(th2), th2.getMessage(), th2);
            }
        }

        /* access modifiers changed from: package-private */
        public void c() {
            synchronized (this.f2596h) {
                if (this.f2590b == null) {
                    if (this.f2592d >= this.f2594f) {
                        e2.l("ImageCapture", "Too many acquire images. Close image to be able to process next.");
                        return;
                    }
                    j poll = this.f2589a.poll();
                    if (poll != null) {
                        this.f2590b = poll;
                        c cVar = this.f2595g;
                        if (cVar != null) {
                            cVar.a(poll);
                        }
                        ListenableFuture<v1> a10 = this.f2593e.a(poll);
                        this.f2591c = a10;
                        u0.f.b(a10, new a(poll), t0.a.d());
                    }
                }
            }
        }

        @NonNull
        public List<j> d() {
            ArrayList arrayList;
            ListenableFuture<v1> listenableFuture;
            synchronized (this.f2596h) {
                arrayList = new ArrayList(this.f2589a);
                this.f2589a.clear();
                j jVar = this.f2590b;
                this.f2590b = null;
                if (!(jVar == null || (listenableFuture = this.f2591c) == null || !listenableFuture.cancel(true))) {
                    arrayList.add(0, jVar);
                }
            }
            return arrayList;
        }

        public void e(@NonNull j jVar) {
            int i10;
            synchronized (this.f2596h) {
                this.f2589a.offer(jVar);
                Locale locale = Locale.US;
                Object[] objArr = new Object[2];
                if (this.f2590b != null) {
                    i10 = 1;
                } else {
                    i10 = 0;
                }
                objArr[0] = Integer.valueOf(i10);
                objArr[1] = Integer.valueOf(this.f2589a.size());
                e2.a("ImageCapture", String.format(locale, "Send image capture request [current, pending] = [%d, %d]", objArr));
                c();
            }
        }
    }

    public static final class l {

        /* renamed from: a  reason: collision with root package name */
        private boolean f2599a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f2600b = false;

        /* renamed from: c  reason: collision with root package name */
        private boolean f2601c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private Location f2602d;

        @Nullable
        public Location a() {
            return this.f2602d;
        }

        public boolean b() {
            return this.f2599a;
        }

        public boolean c() {
            return this.f2601c;
        }
    }

    public static abstract class m {
        public abstract void a(@NonNull v1 v1Var);

        public abstract void b(@NonNull r1 r1Var);
    }

    public interface n {
        void onError(@NonNull r1 r1Var);

        void onImageSaved(@NonNull p pVar);
    }

    public static final class o {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private final File f2603a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private final ContentResolver f2604b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private final Uri f2605c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private final ContentValues f2606d;
        @Nullable

        /* renamed from: e  reason: collision with root package name */
        private final OutputStream f2607e;
        @NonNull

        /* renamed from: f  reason: collision with root package name */
        private final l f2608f;

        public static final class a {
            @Nullable

            /* renamed from: a  reason: collision with root package name */
            private File f2609a;
            @Nullable

            /* renamed from: b  reason: collision with root package name */
            private ContentResolver f2610b;
            @Nullable

            /* renamed from: c  reason: collision with root package name */
            private Uri f2611c;
            @Nullable

            /* renamed from: d  reason: collision with root package name */
            private ContentValues f2612d;
            @Nullable

            /* renamed from: e  reason: collision with root package name */
            private OutputStream f2613e;
            @Nullable

            /* renamed from: f  reason: collision with root package name */
            private l f2614f;

            public a(@NonNull File file) {
                this.f2609a = file;
            }

            @NonNull
            public o a() {
                return new o(this.f2609a, this.f2610b, this.f2611c, this.f2612d, this.f2613e, this.f2614f);
            }
        }

        o(@Nullable File file, @Nullable ContentResolver contentResolver, @Nullable Uri uri, @Nullable ContentValues contentValues, @Nullable OutputStream outputStream, @Nullable l lVar) {
            this.f2603a = file;
            this.f2604b = contentResolver;
            this.f2605c = uri;
            this.f2606d = contentValues;
            this.f2607e = outputStream;
            this.f2608f = lVar == null ? new l() : lVar;
        }

        @Nullable
        public ContentResolver a() {
            return this.f2604b;
        }

        @Nullable
        public ContentValues b() {
            return this.f2606d;
        }

        @Nullable
        public File c() {
            return this.f2603a;
        }

        @NonNull
        public l d() {
            return this.f2608f;
        }

        @Nullable
        public OutputStream e() {
            return this.f2607e;
        }

        @Nullable
        public Uri f() {
            return this.f2605c;
        }
    }

    public static class p {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private final Uri f2615a;

        public p(@Nullable Uri uri) {
            this.f2615a = uri;
        }
    }

    n1(@NonNull i1 i1Var) {
        super(i1Var);
        i1 i1Var2 = (i1) g();
        if (i1Var2.b(i1.B)) {
            this.f2553p = i1Var2.I();
        } else {
            this.f2553p = 1;
        }
        this.f2555r = i1Var2.L(0);
        Executor executor = (Executor) androidx.core.util.i.g(i1Var2.N(t0.a.c()));
        this.f2552o = executor;
        this.H = t0.a.f(executor);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void A0(c.a aVar, p1 p1Var) {
        try {
            v1 b10 = p1Var.b();
            if (b10 == null) {
                aVar.f(new IllegalStateException("Unable to acquire image"));
            } else if (!aVar.c(b10)) {
                b10.close();
            }
        } catch (IllegalStateException e10) {
            aVar.f(e10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object C0(j jVar, c.a aVar) throws Exception {
        this.B.f(new b1(aVar), t0.a.d());
        D0();
        ListenableFuture<Void> q02 = q0(jVar);
        u0.f.b(q02, new e(aVar), this.f2558u);
        aVar.a(new c1(q02), t0.a.a());
        return "takePictureInternal";
    }

    private void E0(@NonNull Executor executor, @NonNull m mVar, boolean z10) {
        j0 d10 = d();
        if (d10 == null) {
            executor.execute(new k1(this, mVar));
            return;
        }
        k kVar = this.G;
        if (kVar == null) {
            executor.execute(new l1(mVar));
        } else {
            kVar.e(new j(k(d10), k0(d10, z10), this.f2557t, p(), l(), executor, mVar));
        }
    }

    private void F0(@NonNull Executor executor, @Nullable m mVar, @Nullable n nVar) {
        r1 r1Var = new r1(4, "Not bound to a valid Camera [" + this + "]", (Throwable) null);
        if (mVar != null) {
            mVar.b(r1Var);
        } else if (nVar != null) {
            nVar.onError(r1Var);
        } else {
            throw new IllegalArgumentException("Must have either in-memory or on-disk callback.");
        }
    }

    /* access modifiers changed from: private */
    @NonNull
    public ListenableFuture<v1> K0(@NonNull j jVar) {
        return androidx.concurrent.futures.c.a(new m1(this, jVar));
    }

    private void L0(@NonNull Executor executor, @Nullable m mVar, @Nullable n nVar, @Nullable o oVar) {
        q.a();
        Log.d("ImageCapture", "takePictureWithNode");
        j0 d10 = d();
        if (d10 == null) {
            F0(executor, mVar, nVar);
            return;
        }
        this.J.i(s0.p0.q(executor, mVar, nVar, oVar, m0(), l(), k(d10), l0(), g0(), this.A.p()));
    }

    private void M0() {
        synchronized (this.f2554q) {
            if (this.f2554q.get() == null) {
                e().d(j0());
            }
        }
    }

    private void Y() {
        if (this.G != null) {
            this.G.b(new m("Camera is closed."));
        }
    }

    private void a0() {
        Log.d("ImageCapture", "clearPipelineWithNode");
        q.a();
        this.I.a();
        this.I = null;
        this.J.d();
        this.J = null;
    }

    @NonNull
    static Rect b0(@Nullable Rect rect, @Nullable Rational rational, int i10, @NonNull Size size, int i11) {
        if (rect != null) {
            return z0.b.b(rect, i10, size, i11);
        }
        if (rational != null) {
            if (i11 % com.plaid.internal.f.SDK_ASSET_HEADER_NOT_LISTED_ERROR_VALUE != 0) {
                rational = new Rational(rational.getDenominator(), rational.getNumerator());
            }
            if (z0.b.g(size, rational)) {
                Rect a10 = z0.b.a(size, rational);
                Objects.requireNonNull(a10);
                Rect rect2 = a10;
                return a10;
            }
        }
        return new Rect(0, 0, size.getWidth(), size.getHeight());
    }

    private n2.b d0(@NonNull String str, @NonNull i1 i1Var, @NonNull Size size) {
        boolean z10;
        q.a();
        boolean z11 = false;
        Log.d("ImageCapture", String.format("createPipelineWithNode(cameraId: %s, resolution: %s)", new Object[]{str, size}));
        if (this.I == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        androidx.core.util.i.i(z10);
        this.I = new s0.p(i1Var, size);
        if (this.J == null) {
            z11 = true;
        }
        androidx.core.util.i.i(z11);
        this.J = new l0(this.K, this.I);
        n2.b f10 = this.I.f();
        if (Build.VERSION.SDK_INT >= 23 && g0() == 2) {
            e().a(f10);
        }
        f10.f(new j1(this, str));
        return f10;
    }

    static boolean e0(@NonNull z1 z1Var) {
        Boolean bool = Boolean.TRUE;
        u0.a<Boolean> aVar = i1.I;
        Boolean bool2 = Boolean.FALSE;
        boolean z10 = false;
        if (bool.equals(z1Var.d(aVar, bool2))) {
            boolean z11 = true;
            int i10 = Build.VERSION.SDK_INT;
            if (i10 < 26) {
                e2.l("ImageCapture", "Software JPEG only supported on API 26+, but current API level is " + i10);
                z11 = false;
            }
            Integer num = (Integer) z1Var.d(i1.F, null);
            if (num == null || num.intValue() == 256) {
                z10 = z11;
            } else {
                e2.l("ImageCapture", "Software JPEG cannot be used with non-JPEG output buffer format.");
            }
            if (!z10) {
                e2.l("ImageCapture", "Unable to support software JPEG. Disabling.");
                z1Var.o(aVar, bool2);
            }
        }
        return z10;
    }

    private p0 f0(p0 p0Var) {
        List<s0> a10 = this.f2560w.a();
        if (a10 == null || a10.isEmpty()) {
            return p0Var;
        }
        return d0.a(a10);
    }

    private int h0(@NonNull i1 i1Var) {
        List<s0> a10;
        p0 H2 = i1Var.H((p0) null);
        if (H2 == null || (a10 = H2.a()) == null) {
            return 1;
        }
        return a10.size();
    }

    static int i0(Throwable th2) {
        if (th2 instanceof m) {
            return 3;
        }
        if (th2 instanceof r1) {
            return ((r1) th2).a();
        }
        return 0;
    }

    private int k0(@NonNull j0 j0Var, boolean z10) {
        if (!z10) {
            return l0();
        }
        int k10 = k(j0Var);
        Size c10 = c();
        Objects.requireNonNull(c10);
        Size size = c10;
        Rect b02 = b0(p(), this.f2557t, k10, c10, k10);
        if (!z0.b.m(c10.getWidth(), c10.getHeight(), b02.width(), b02.height())) {
            return l0();
        }
        if (this.f2553p == 0) {
            return 100;
        }
        return 95;
    }

    private int l0() {
        i1 i1Var = (i1) g();
        if (i1Var.b(i1.K)) {
            return i1Var.O();
        }
        int i10 = this.f2553p;
        if (i10 == 0) {
            return 100;
        }
        if (i10 == 1 || i10 == 2) {
            return 95;
        }
        throw new IllegalStateException("CaptureMode " + this.f2553p + " is invalid");
    }

    @NonNull
    private Rect m0() {
        Rect p10 = p();
        Size c10 = c();
        Objects.requireNonNull(c10);
        Size size = c10;
        if (p10 != null) {
            return p10;
        }
        if (!z0.b.f(this.f2557t)) {
            return new Rect(0, 0, c10.getWidth(), c10.getHeight());
        }
        j0 d10 = d();
        Objects.requireNonNull(d10);
        int k10 = k(d10);
        Rational rational = new Rational(this.f2557t.getDenominator(), this.f2557t.getNumerator());
        if (!r.f(k10)) {
            rational = this.f2557t;
        }
        Rect a10 = z0.b.a(c10, rational);
        Objects.requireNonNull(a10);
        Rect rect = a10;
        return a10;
    }

    private static boolean n0(List<Pair<Integer, Size[]>> list, int i10) {
        if (list == null) {
            return false;
        }
        for (Pair<Integer, Size[]> pair : list) {
            if (((Integer) pair.first).equals(Integer.valueOf(i10))) {
                return true;
            }
        }
        return false;
    }

    private boolean o0() {
        q.a();
        i1 i1Var = (i1) g();
        if (i1Var.M() != null || p0() || this.f2562y != null || h0(i1Var) > 1) {
            return false;
        }
        Integer num = (Integer) i1Var.d(l1.f2318f, 256);
        Objects.requireNonNull(num);
        if (num.intValue() != 256) {
            return false;
        }
        return this.f2550m;
    }

    private boolean p0() {
        if (d() == null || d().f().G((o2) null) == null) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void r0(v0.q qVar, j jVar) {
        if (Build.VERSION.SDK_INT >= 26) {
            qVar.g(jVar.f2582b);
            qVar.h(jVar.f2581a);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s0(String str, i1 i1Var, Size size, n2 n2Var, n2.f fVar) {
        List<j> list;
        k kVar = this.G;
        if (kVar != null) {
            list = kVar.d();
        } else {
            list = Collections.emptyList();
        }
        Z();
        if (q(str)) {
            this.A = c0(str, i1Var, size);
            if (this.G != null) {
                for (j e10 : list) {
                    this.G.e(e10);
                }
            }
            J(this.A.m());
            u();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t0(String str, n2 n2Var, n2.f fVar) {
        if (q(str)) {
            this.J.j();
            J(this.A.m());
            u();
            this.J.k();
            return;
        }
        a0();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void u0(j jVar, String str, Throwable th2) {
        e2.c("ImageCapture", "Processing image failed! " + str);
        jVar.f(2, str, th2);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void v0(p1 p1Var) {
        v1 b10;
        try {
            b10 = p1Var.b();
            Log.d("ImageCapture", "Discarding ImageProxy which was inadvertently acquired: " + b10);
            if (b10 != null) {
                b10.close();
                return;
            }
            return;
        } catch (IllegalStateException e10) {
            Log.e("ImageCapture", "Failed to acquire latest image.", e10);
            return;
        } catch (Throwable th2) {
            th.addSuppressed(th2);
        }
        throw th;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w0(m mVar) {
        mVar.b(new r1(4, "Not bound to a valid Camera [" + this + "]", (Throwable) null));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Void y0(List list) {
        return null;
    }

    public void B() {
        ListenableFuture<Void> listenableFuture = this.D;
        Y();
        Z();
        this.f2563z = false;
        ExecutorService executorService = this.f2558u;
        Objects.requireNonNull(executorService);
        listenableFuture.addListener(new h1(executorService), t0.a.a());
    }

    /* JADX WARNING: type inference failed for: r9v0, types: [androidx.camera.core.impl.c3$a, androidx.camera.core.l0, androidx.camera.core.impl.c3$a<?, ?, ?>] */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Unknown variable types count: 1 */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public androidx.camera.core.impl.c3<?> C(@androidx.annotation.NonNull androidx.camera.core.impl.h0 r8, @androidx.annotation.NonNull androidx.camera.core.impl.c3.a<?, ?, ?> r9) {
        /*
            r7 = this;
            androidx.camera.core.impl.c3 r0 = r9.b()
            androidx.camera.core.impl.u0$a<androidx.camera.core.impl.r0> r1 = androidx.camera.core.impl.i1.E
            r2 = 0
            java.lang.Object r0 = r0.d(r1, r2)
            java.lang.String r3 = "ImageCapture"
            if (r0 == 0) goto L_0x0026
            int r0 = android.os.Build.VERSION.SDK_INT
            r4 = 29
            if (r0 < r4) goto L_0x0026
            java.lang.String r8 = "Requesting software JPEG due to a CaptureProcessor is set."
            androidx.camera.core.e2.e(r3, r8)
            androidx.camera.core.impl.z1 r8 = r9.a()
            androidx.camera.core.impl.u0$a<java.lang.Boolean> r0 = androidx.camera.core.impl.i1.I
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            r8.o(r0, r3)
            goto L_0x0058
        L_0x0026:
            androidx.camera.core.impl.j2 r8 = r8.e()
            java.lang.Class<x0.e> r0 = x0.e.class
            boolean r8 = r8.a(r0)
            if (r8 == 0) goto L_0x0058
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            androidx.camera.core.impl.z1 r0 = r9.a()
            androidx.camera.core.impl.u0$a<java.lang.Boolean> r4 = androidx.camera.core.impl.i1.I
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            java.lang.Object r0 = r0.d(r4, r5)
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L_0x004c
            java.lang.String r8 = "Device quirk suggests software JPEG encoder, but it has been explicitly disabled."
            androidx.camera.core.e2.l(r3, r8)
            goto L_0x0058
        L_0x004c:
            java.lang.String r8 = "Requesting software JPEG due to device quirk."
            androidx.camera.core.e2.e(r3, r8)
            androidx.camera.core.impl.z1 r8 = r9.a()
            r8.o(r4, r5)
        L_0x0058:
            androidx.camera.core.impl.z1 r8 = r9.a()
            boolean r8 = e0(r8)
            androidx.camera.core.impl.z1 r0 = r9.a()
            androidx.camera.core.impl.u0$a<java.lang.Integer> r3 = androidx.camera.core.impl.i1.F
            java.lang.Object r0 = r0.d(r3, r2)
            java.lang.Integer r0 = (java.lang.Integer) r0
            r3 = 0
            r4 = 1
            r5 = 35
            if (r0 == 0) goto L_0x0099
            androidx.camera.core.impl.z1 r6 = r9.a()
            java.lang.Object r1 = r6.d(r1, r2)
            if (r1 != 0) goto L_0x007e
            r1 = 1
            goto L_0x007f
        L_0x007e:
            r1 = 0
        L_0x007f:
            java.lang.String r2 = "Cannot set buffer format with CaptureProcessor defined."
            androidx.core.util.i.b(r1, r2)
            androidx.camera.core.impl.z1 r1 = r9.a()
            androidx.camera.core.impl.u0$a<java.lang.Integer> r2 = androidx.camera.core.impl.l1.f2318f
            if (r8 == 0) goto L_0x008d
            goto L_0x0091
        L_0x008d:
            int r5 = r0.intValue()
        L_0x0091:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r5)
            r1.o(r2, r8)
            goto L_0x00f9
        L_0x0099:
            androidx.camera.core.impl.z1 r0 = r9.a()
            java.lang.Object r0 = r0.d(r1, r2)
            if (r0 != 0) goto L_0x00ec
            if (r8 == 0) goto L_0x00a6
            goto L_0x00ec
        L_0x00a6:
            androidx.camera.core.impl.z1 r8 = r9.a()
            androidx.camera.core.impl.u0$a<java.util.List<android.util.Pair<java.lang.Integer, android.util.Size[]>>> r0 = androidx.camera.core.impl.n1.f2334m
            java.lang.Object r8 = r8.d(r0, r2)
            java.util.List r8 = (java.util.List) r8
            r0 = 256(0x100, float:3.59E-43)
            if (r8 != 0) goto L_0x00c4
            androidx.camera.core.impl.z1 r8 = r9.a()
            androidx.camera.core.impl.u0$a<java.lang.Integer> r1 = androidx.camera.core.impl.l1.f2318f
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r8.o(r1, r0)
            goto L_0x00f9
        L_0x00c4:
            boolean r1 = n0(r8, r0)
            if (r1 == 0) goto L_0x00d8
            androidx.camera.core.impl.z1 r8 = r9.a()
            androidx.camera.core.impl.u0$a<java.lang.Integer> r1 = androidx.camera.core.impl.l1.f2318f
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r8.o(r1, r0)
            goto L_0x00f9
        L_0x00d8:
            boolean r8 = n0(r8, r5)
            if (r8 == 0) goto L_0x00f9
            androidx.camera.core.impl.z1 r8 = r9.a()
            androidx.camera.core.impl.u0$a<java.lang.Integer> r0 = androidx.camera.core.impl.l1.f2318f
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            r8.o(r0, r1)
            goto L_0x00f9
        L_0x00ec:
            androidx.camera.core.impl.z1 r8 = r9.a()
            androidx.camera.core.impl.u0$a<java.lang.Integer> r0 = androidx.camera.core.impl.l1.f2318f
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            r8.o(r0, r1)
        L_0x00f9:
            androidx.camera.core.impl.z1 r8 = r9.a()
            androidx.camera.core.impl.u0$a<java.lang.Integer> r0 = androidx.camera.core.impl.i1.G
            r1 = 2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object r8 = r8.d(r0, r1)
            java.lang.Integer r8 = (java.lang.Integer) r8
            java.lang.String r0 = "Maximum outstanding image count must be at least 1"
            androidx.core.util.i.h(r8, r0)
            int r8 = r8.intValue()
            if (r8 < r4) goto L_0x0116
            r3 = 1
        L_0x0116:
            androidx.core.util.i.b(r3, r0)
            androidx.camera.core.impl.c3 r8 = r9.b()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.n1.C(androidx.camera.core.impl.h0, androidx.camera.core.impl.c3$a):androidx.camera.core.impl.c3");
    }

    /* access modifiers changed from: package-private */
    public void D0() {
        synchronized (this.f2554q) {
            if (this.f2554q.get() == null) {
                this.f2554q.set(Integer.valueOf(j0()));
            }
        }
    }

    public void E() {
        Y();
    }

    /* access modifiers changed from: protected */
    @NonNull
    public Size F(@NonNull Size size) {
        n2.b c02 = c0(f(), (i1) g(), size);
        this.A = c02;
        J(c02.m());
        s();
        return size;
    }

    public void G0(@NonNull Rational rational) {
        this.f2557t = rational;
    }

    public void H0(int i10) {
        if (i10 == 0 || i10 == 1 || i10 == 2) {
            synchronized (this.f2554q) {
                this.f2556s = i10;
                M0();
            }
            return;
        }
        throw new IllegalArgumentException("Invalid flash mode: " + i10);
    }

    /* access modifiers changed from: package-private */
    public ListenableFuture<Void> I0(@NonNull List<q0> list) {
        q.a();
        return u0.f.o(e().b(list, this.f2553p, this.f2555r), new a1(), t0.a.a());
    }

    /* renamed from: J0 */
    public void z0(@NonNull o oVar, @NonNull Executor executor, @NonNull n nVar) {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            t0.a.d().execute(new i1(this, oVar, executor, nVar));
        } else if (o0()) {
            L0(executor, (m) null, nVar, oVar);
        } else {
            o oVar2 = oVar;
            E0(t0.a.d(), new d(oVar2, l0(), executor, new c(nVar), nVar), true);
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x001e, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void N0() {
        /*
            r3 = this;
            java.util.concurrent.atomic.AtomicReference<java.lang.Integer> r0 = r3.f2554q
            monitor-enter(r0)
            java.util.concurrent.atomic.AtomicReference<java.lang.Integer> r1 = r3.f2554q     // Catch:{ all -> 0x001f }
            r2 = 0
            java.lang.Object r1 = r1.getAndSet(r2)     // Catch:{ all -> 0x001f }
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch:{ all -> 0x001f }
            if (r1 != 0) goto L_0x0010
            monitor-exit(r0)     // Catch:{ all -> 0x001f }
            return
        L_0x0010:
            int r1 = r1.intValue()     // Catch:{ all -> 0x001f }
            int r2 = r3.j0()     // Catch:{ all -> 0x001f }
            if (r1 == r2) goto L_0x001d
            r3.M0()     // Catch:{ all -> 0x001f }
        L_0x001d:
            monitor-exit(r0)     // Catch:{ all -> 0x001f }
            return
        L_0x001f:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x001f }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.n1.N0():void");
    }

    /* access modifiers changed from: package-private */
    public void Z() {
        q.a();
        if (o0()) {
            a0();
            return;
        }
        k kVar = this.G;
        if (kVar != null) {
            kVar.b(new CancellationException("Request is canceled."));
            this.G = null;
        }
        z0 z0Var = this.F;
        this.F = null;
        this.B = null;
        this.C = null;
        this.D = u0.f.h(null);
        if (z0Var != null) {
            z0Var.c();
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x01be  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x01d1  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x01d3  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x01ec  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x021b  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0220  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public androidx.camera.core.impl.n2.b c0(@androidx.annotation.NonNull java.lang.String r15, @androidx.annotation.NonNull androidx.camera.core.impl.i1 r16, @androidx.annotation.NonNull android.util.Size r17) {
        /*
            r14 = this;
            r0 = r14
            androidx.camera.core.impl.utils.q.a()
            boolean r1 = r14.o0()
            if (r1 == 0) goto L_0x000f
            androidx.camera.core.impl.n2$b r1 = r14.d0(r15, r16, r17)
            return r1
        L_0x000f:
            androidx.camera.core.impl.n2$b r1 = androidx.camera.core.impl.n2.b.o(r16)
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 23
            r4 = 2
            if (r2 < r3) goto L_0x0027
            int r3 = r14.g0()
            if (r3 != r4) goto L_0x0027
            androidx.camera.core.impl.e0 r3 = r14.e()
            r3.a(r1)
        L_0x0027:
            androidx.camera.core.w1 r3 = r16.M()
            r5 = 0
            if (r3 == 0) goto L_0x0055
            androidx.camera.core.a3 r2 = new androidx.camera.core.a3
            androidx.camera.core.w1 r6 = r16.M()
            int r7 = r17.getWidth()
            int r8 = r17.getHeight()
            int r9 = r14.i()
            r10 = 2
            r11 = 0
            androidx.camera.core.impl.p1 r3 = r6.a(r7, r8, r9, r10, r11)
            r2.<init>(r3)
            r0.B = r2
            androidx.camera.core.n1$a r2 = new androidx.camera.core.n1$a
            r2.<init>()
            r0.E = r2
            goto L_0x0134
        L_0x0055:
            boolean r3 = r14.p0()
            r6 = 26
            r7 = 256(0x100, float:3.59E-43)
            if (r3 == 0) goto L_0x010d
            int r3 = r14.i()
            if (r3 != r7) goto L_0x007c
            androidx.camera.core.d r2 = new androidx.camera.core.d
            int r3 = r17.getWidth()
            int r6 = r17.getHeight()
            int r7 = r14.i()
            android.media.ImageReader r3 = android.media.ImageReader.newInstance(r3, r6, r7, r4)
            r2.<init>(r3)
            r3 = r5
            goto L_0x00da
        L_0x007c:
            int r3 = r14.i()
            r8 = 35
            if (r3 != r8) goto L_0x00f2
            if (r2 < r6) goto L_0x00ea
            v0.q r2 = new v0.q
            int r3 = r14.l0()
            r2.<init>(r3, r4)
            androidx.camera.core.j2 r3 = new androidx.camera.core.j2
            int r6 = r17.getWidth()
            int r9 = r17.getHeight()
            android.media.ImageReader r6 = android.media.ImageReader.newInstance(r6, r9, r8, r4)
            r3.<init>(r6)
            androidx.camera.core.impl.p0 r6 = androidx.camera.core.d0.c()
            androidx.camera.core.r2$e r8 = new androidx.camera.core.r2$e
            r8.<init>(r3, r6, r2)
            java.util.concurrent.ExecutorService r9 = r0.f2558u
            androidx.camera.core.r2$e r8 = r8.c(r9)
            androidx.camera.core.r2$e r7 = r8.b(r7)
            androidx.camera.core.r2 r7 = r7.a()
            androidx.camera.core.impl.c2 r8 = androidx.camera.core.impl.c2.f()
            java.lang.String r9 = r7.n()
            java.util.List r6 = r6.a()
            r10 = 0
            java.lang.Object r6 = r6.get(r10)
            androidx.camera.core.impl.s0 r6 = (androidx.camera.core.impl.s0) r6
            int r6 = r6.getId()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r8.h(r9, r6)
            r3.m(r8)
            r3 = r2
            r2 = r7
        L_0x00da:
            androidx.camera.core.n1$b r6 = new androidx.camera.core.n1$b
            r6.<init>()
            r0.E = r6
            androidx.camera.core.a3 r6 = new androidx.camera.core.a3
            r6.<init>(r2)
            r0.B = r6
            goto L_0x01ba
        L_0x00ea:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Does not support API level < 26"
            r1.<init>(r2)
            throw r1
        L_0x00f2:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Unsupported image format:"
            r2.append(r3)
            int r3 = r14.i()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x010d:
            androidx.camera.core.impl.r0 r3 = r0.f2562y
            if (r3 != 0) goto L_0x0137
            boolean r8 = r0.f2563z
            if (r8 == 0) goto L_0x0116
            goto L_0x0137
        L_0x0116:
            androidx.camera.core.h2 r2 = new androidx.camera.core.h2
            int r3 = r17.getWidth()
            int r6 = r17.getHeight()
            int r7 = r14.i()
            r2.<init>(r3, r6, r7, r4)
            androidx.camera.core.impl.n r3 = r2.m()
            r0.E = r3
            androidx.camera.core.a3 r3 = new androidx.camera.core.a3
            r3.<init>(r2)
            r0.B = r3
        L_0x0134:
            r3 = r5
            goto L_0x01ba
        L_0x0137:
            int r9 = r14.i()
            int r8 = r14.i()
            boolean r10 = r0.f2563z
            if (r10 == 0) goto L_0x0180
            if (r2 < r6) goto L_0x0178
            java.lang.String r2 = "ImageCapture"
            java.lang.String r3 = "Using software JPEG encoder."
            androidx.camera.core.e2.e(r2, r3)
            androidx.camera.core.impl.r0 r2 = r0.f2562y
            if (r2 == 0) goto L_0x0167
            v0.q r2 = new v0.q
            int r3 = r14.l0()
            int r6 = r0.f2561x
            r2.<init>(r3, r6)
            androidx.camera.core.j0 r3 = new androidx.camera.core.j0
            androidx.camera.core.impl.r0 r6 = r0.f2562y
            int r8 = r0.f2561x
            java.util.concurrent.ExecutorService r10 = r0.f2558u
            r3.<init>(r6, r8, r2, r10)
            goto L_0x0173
        L_0x0167:
            v0.q r2 = new v0.q
            int r3 = r14.l0()
            int r6 = r0.f2561x
            r2.<init>(r3, r6)
            r3 = r2
        L_0x0173:
            r12 = r3
            r3 = r2
            r2 = 256(0x100, float:3.59E-43)
            goto L_0x0183
        L_0x0178:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Software JPEG only supported on API 26+"
            r1.<init>(r2)
            throw r1
        L_0x0180:
            r12 = r3
            r3 = r5
            r2 = r8
        L_0x0183:
            androidx.camera.core.r2$e r13 = new androidx.camera.core.r2$e
            int r7 = r17.getWidth()
            int r8 = r17.getHeight()
            int r10 = r0.f2561x
            androidx.camera.core.impl.p0 r6 = androidx.camera.core.d0.c()
            androidx.camera.core.impl.p0 r11 = r14.f0(r6)
            r6 = r13
            r6.<init>(r7, r8, r9, r10, r11, r12)
            java.util.concurrent.ExecutorService r6 = r0.f2558u
            androidx.camera.core.r2$e r6 = r13.c(r6)
            androidx.camera.core.r2$e r2 = r6.b(r2)
            androidx.camera.core.r2 r2 = r2.a()
            r0.C = r2
            androidx.camera.core.impl.n r2 = r2.l()
            r0.E = r2
            androidx.camera.core.a3 r2 = new androidx.camera.core.a3
            androidx.camera.core.r2 r6 = r0.C
            r2.<init>(r6)
            r0.B = r2
        L_0x01ba:
            androidx.camera.core.n1$k r2 = r0.G
            if (r2 == 0) goto L_0x01c8
            java.util.concurrent.CancellationException r6 = new java.util.concurrent.CancellationException
            java.lang.String r7 = "Request is canceled."
            r6.<init>(r7)
            r2.b(r6)
        L_0x01c8:
            androidx.camera.core.n1$k r2 = new androidx.camera.core.n1$k
            androidx.camera.core.e1 r6 = new androidx.camera.core.e1
            r6.<init>(r14)
            if (r3 != 0) goto L_0x01d3
            r7 = r5
            goto L_0x01d8
        L_0x01d3:
            androidx.camera.core.f1 r7 = new androidx.camera.core.f1
            r7.<init>(r3)
        L_0x01d8:
            r2.<init>(r4, r6, r7)
            r0.G = r2
            androidx.camera.core.a3 r2 = r0.B
            androidx.camera.core.impl.p1$a r3 = r0.f2551n
            java.util.concurrent.ScheduledExecutorService r4 = t0.a.d()
            r2.f(r3, r4)
            androidx.camera.core.impl.z0 r2 = r0.F
            if (r2 == 0) goto L_0x01ef
            r2.c()
        L_0x01ef:
            androidx.camera.core.impl.q1 r2 = new androidx.camera.core.impl.q1
            androidx.camera.core.a3 r3 = r0.B
            android.view.Surface r3 = r3.getSurface()
            java.util.Objects.requireNonNull(r3)
            r4 = r3
            android.view.Surface r4 = (android.view.Surface) r4
            android.util.Size r4 = new android.util.Size
            androidx.camera.core.a3 r6 = r0.B
            int r6 = r6.getWidth()
            androidx.camera.core.a3 r7 = r0.B
            int r7 = r7.getHeight()
            r4.<init>(r6, r7)
            int r6 = r14.i()
            r2.<init>(r3, r4, r6)
            r0.F = r2
            androidx.camera.core.r2 r2 = r0.C
            if (r2 == 0) goto L_0x0220
            com.google.common.util.concurrent.ListenableFuture r2 = r2.m()
            goto L_0x0224
        L_0x0220:
            com.google.common.util.concurrent.ListenableFuture r2 = u0.f.h(r5)
        L_0x0224:
            r0.D = r2
            androidx.camera.core.impl.z0 r2 = r0.F
            com.google.common.util.concurrent.ListenableFuture r2 = r2.i()
            androidx.camera.core.a3 r3 = r0.B
            java.util.Objects.requireNonNull(r3)
            androidx.camera.camera2.internal.q3 r4 = new androidx.camera.camera2.internal.q3
            r4.<init>(r3)
            java.util.concurrent.ScheduledExecutorService r3 = t0.a.d()
            r2.addListener(r4, r3)
            androidx.camera.core.impl.z0 r2 = r0.F
            r1.h(r2)
            androidx.camera.core.g1 r2 = new androidx.camera.core.g1
            r3 = r15
            r4 = r16
            r5 = r17
            r2.<init>(r14, r15, r4, r5)
            r1.f(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.n1.c0(java.lang.String, androidx.camera.core.impl.i1, android.util.Size):androidx.camera.core.impl.n2$b");
    }

    public int g0() {
        return this.f2553p;
    }

    @Nullable
    public c3<?> h(boolean z10, @NonNull d3 d3Var) {
        u0 a10 = d3Var.a(d3.b.IMAGE_CAPTURE, g0());
        if (z10) {
            a10 = t0.b(a10, L.a());
        }
        if (a10 == null) {
            return null;
        }
        return o(a10).b();
    }

    public int j0() {
        int i10;
        synchronized (this.f2554q) {
            i10 = this.f2556s;
            if (i10 == -1) {
                i10 = ((i1) g()).K(2);
            }
        }
        return i10;
    }

    @NonNull
    public c3.a<?, ?, ?> o(@NonNull u0 u0Var) {
        return h.d(u0Var);
    }

    /* access modifiers changed from: package-private */
    public ListenableFuture<Void> q0(@NonNull j jVar) {
        String str;
        p0 p0Var;
        e2.a("ImageCapture", "issueTakePicture");
        ArrayList arrayList = new ArrayList();
        if (this.C != null) {
            p0Var = f0(d0.c());
            if (p0Var == null) {
                return u0.f.f(new IllegalArgumentException("ImageCapture cannot set empty CaptureBundle."));
            }
            List<s0> a10 = p0Var.a();
            if (a10 == null) {
                return u0.f.f(new IllegalArgumentException("ImageCapture has CaptureBundle with null capture stages"));
            }
            if (this.f2562y == null && a10.size() > 1) {
                return u0.f.f(new IllegalArgumentException("No CaptureProcessor can be found to process the images captured for multiple CaptureStages."));
            }
            if (a10.size() > this.f2561x) {
                return u0.f.f(new IllegalArgumentException("ImageCapture has CaptureStages > Max CaptureStage size"));
            }
            this.C.s(p0Var);
            this.C.t(t0.a.a(), new d1(jVar));
            str = this.C.n();
        } else {
            p0Var = f0(d0.c());
            if (p0Var == null) {
                return u0.f.f(new IllegalArgumentException("ImageCapture cannot set empty CaptureBundle."));
            }
            List<s0> a11 = p0Var.a();
            if (a11 == null) {
                return u0.f.f(new IllegalArgumentException("ImageCapture has CaptureBundle with null capture stages"));
            }
            if (a11.size() > 1) {
                return u0.f.f(new IllegalArgumentException("ImageCapture have no CaptureProcess set with CaptureBundle size > 1."));
            }
            str = null;
        }
        for (s0 next : p0Var.a()) {
            q0.a aVar = new q0.a();
            aVar.q(this.f2559v.g());
            aVar.e(this.f2559v.d());
            aVar.a(this.A.p());
            aVar.f(this.F);
            if (i() == 256) {
                if (M.a()) {
                    aVar.d(q0.f2356h, Integer.valueOf(jVar.f2581a));
                }
                aVar.d(q0.f2357i, Integer.valueOf(jVar.f2582b));
            }
            aVar.e(next.a().d());
            if (str != null) {
                aVar.g(str, Integer.valueOf(next.getId()));
            }
            aVar.c(this.E);
            arrayList.add(aVar.h());
        }
        return I0(arrayList);
    }

    @NonNull
    public String toString() {
        return "ImageCapture:" + j();
    }

    public void y() {
        i1 i1Var = (i1) g();
        this.f2559v = q0.a.j(i1Var).h();
        this.f2562y = i1Var.J((r0) null);
        this.f2561x = i1Var.P(2);
        this.f2560w = i1Var.H(d0.c());
        this.f2563z = i1Var.R();
        androidx.core.util.i.h(d(), "Attached camera cannot be null");
        this.f2558u = Executors.newFixedThreadPool(1, new f());
    }

    /* access modifiers changed from: protected */
    public void z() {
        M0();
    }
}
