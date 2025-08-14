package b1;

import a1.b0;
import a1.e0;
import a1.u;
import a1.x;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.MediaCodec;
import android.util.Pair;
import android.util.Range;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.camera.core.e2;
import androidx.camera.core.e3;
import androidx.camera.core.impl.a2;
import androidx.camera.core.impl.c3;
import androidx.camera.core.impl.d2;
import androidx.camera.core.impl.d3;
import androidx.camera.core.impl.f2;
import androidx.camera.core.impl.h0;
import androidx.camera.core.impl.j0;
import androidx.camera.core.impl.n;
import androidx.camera.core.impl.n2;
import androidx.camera.core.impl.t0;
import androidx.camera.core.impl.u0;
import androidx.camera.core.impl.utils.q;
import androidx.camera.core.impl.utils.r;
import androidx.camera.core.impl.w;
import androidx.camera.core.impl.w2;
import androidx.camera.core.impl.z0;
import androidx.camera.core.impl.z1;
import androidx.camera.core.o3;
import androidx.camera.core.p3;
import androidx.camera.video.internal.encoder.j1;
import androidx.camera.video.internal.encoder.n1;
import androidx.camera.video.internal.encoder.o1;
import androidx.camera.video.internal.encoder.p1;
import androidx.concurrent.futures.c;
import androidx.core.util.i;
import androidx.core.util.k;
import b1.l1;
import b1.z0;
import com.google.common.util.concurrent.ListenableFuture;
import f1.o;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import u0.f;
import v0.j;

@RequiresApi
public final class g1<T extends l1> extends p3 {

    /* renamed from: w  reason: collision with root package name */
    private static final e f7812w = new e();

    /* renamed from: x  reason: collision with root package name */
    private static final boolean f7813x;

    /* renamed from: y  reason: collision with root package name */
    private static final boolean f7814y;

    /* renamed from: z  reason: collision with root package name */
    private static final boolean f7815z;

    /* renamed from: m  reason: collision with root package name */
    z0 f7816m;

    /* renamed from: n  reason: collision with root package name */
    z0 f7817n = z0.f7980a;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    n2.b f7818o = new n2.b();

    /* renamed from: p  reason: collision with root package name */
    ListenableFuture<Void> f7819p = null;

    /* renamed from: q  reason: collision with root package name */
    private o3 f7820q;

    /* renamed from: r  reason: collision with root package name */
    l1.a f7821r = l1.a.INACTIVE;
    @Nullable

    /* renamed from: s  reason: collision with root package name */
    private b0 f7822s;
    @Nullable

    /* renamed from: t  reason: collision with root package name */
    private e0 f7823t;
    @Nullable

    /* renamed from: u  reason: collision with root package name */
    private o1 f7824u;

    /* renamed from: v  reason: collision with root package name */
    private final d2.a<z0> f7825v = new a();

    class a implements d2.a<z0> {
        a() {
        }

        /* renamed from: b */
        public void a(@Nullable z0 z0Var) {
            if (z0Var == null) {
                throw new IllegalArgumentException("StreamInfo can't be null");
            } else if (g1.this.f7821r != l1.a.INACTIVE) {
                e2.a("VideoCapture", "Stream info update: old: " + g1.this.f7817n + " new: " + z0Var);
                g1 g1Var = g1.this;
                z0 z0Var2 = g1Var.f7817n;
                g1Var.f7817n = z0Var;
                Set<Integer> set = z0.f7981b;
                if (!set.contains(Integer.valueOf(z0Var2.a())) && !set.contains(Integer.valueOf(z0Var.a())) && z0Var2.a() != z0Var.a()) {
                    g1 g1Var2 = g1.this;
                    g1Var2.t0(g1Var2.f(), (c1.a) g1.this.g(), (Size) i.g(g1.this.c()));
                } else if ((z0Var2.a() != -1 && z0Var.a() == -1) || (z0Var2.a() == -1 && z0Var.a() != -1)) {
                    g1 g1Var3 = g1.this;
                    g1Var3.b0(g1Var3.f7818o, z0Var);
                    g1 g1Var4 = g1.this;
                    g1Var4.J(g1Var4.f7818o.m());
                    g1.this.u();
                } else if (z0Var2.b() != z0Var.b()) {
                    g1 g1Var5 = g1.this;
                    g1Var5.b0(g1Var5.f7818o, z0Var);
                    g1 g1Var6 = g1.this;
                    g1Var6.J(g1Var6.f7818o.m());
                    g1.this.w();
                }
            }
        }

        public void onError(@NonNull Throwable th2) {
            e2.m("VideoCapture", "Receive onError from StreamState observer", th2);
        }
    }

    class b extends n {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AtomicBoolean f7827a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c.a f7828b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ n2.b f7829c;

        b(AtomicBoolean atomicBoolean, c.a aVar, n2.b bVar) {
            this.f7827a = atomicBoolean;
            this.f7828b = aVar;
            this.f7829c = bVar;
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void e(n2.b bVar) {
            bVar.q(this);
        }

        public void b(@NonNull w wVar) {
            Object c10;
            super.b(wVar);
            if (!this.f7827a.get() && (c10 = wVar.b().c("androidx.camera.video.VideoCapture.streamUpdate")) != null && ((Integer) c10).intValue() == this.f7828b.hashCode() && this.f7828b.c(null) && !this.f7827a.getAndSet(true)) {
                t0.a.d().execute(new h1(this, this.f7829c));
            }
        }
    }

    class c implements u0.c<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ListenableFuture f7831a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f7832b;

        c(ListenableFuture listenableFuture, boolean z10) {
            this.f7831a = listenableFuture;
            this.f7832b = z10;
        }

        /* renamed from: a */
        public void onSuccess(@Nullable Void voidR) {
            l1.a aVar;
            ListenableFuture<Void> listenableFuture = this.f7831a;
            g1 g1Var = g1.this;
            if (listenableFuture == g1Var.f7819p && g1Var.f7821r != l1.a.INACTIVE) {
                if (this.f7832b) {
                    aVar = l1.a.ACTIVE_STREAMING;
                } else {
                    aVar = l1.a.ACTIVE_NON_STREAMING;
                }
                g1Var.w0(aVar);
            }
        }

        public void onFailure(@NonNull Throwable th2) {
            if (!(th2 instanceof CancellationException)) {
                e2.d("VideoCapture", "Surface update completed with unexpected exception", th2);
            }
        }
    }

    @RequiresApi
    public static final class d<T extends l1> implements c3.a<g1<T>, c1.a<T>, d<T>> {

        /* renamed from: a  reason: collision with root package name */
        private final a2 f7834a;

        d(@NonNull T t10) {
            this(d(t10));
        }

        @NonNull
        private static <T extends l1> a2 d(@NonNull T t10) {
            a2 L = a2.L();
            L.o(c1.a.B, t10);
            return L;
        }

        @NonNull
        static d<? extends l1> e(@NonNull u0 u0Var) {
            return new d<>(a2.M(u0Var));
        }

        @NonNull
        public z1 a() {
            return this.f7834a;
        }

        @NonNull
        public g1<T> c() {
            return new g1<>(b());
        }

        @NonNull
        /* renamed from: f */
        public c1.a<T> b() {
            return new c1.a<>(f2.J(this.f7834a));
        }

        @NonNull
        public d<T> g(int i10) {
            a().o(c3.f2276r, Integer.valueOf(i10));
            return this;
        }

        @NonNull
        public d<T> h(@NonNull Class<g1<T>> cls) {
            a().o(j.f15714x, cls);
            if (a().d(j.f15713w, null) == null) {
                i(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        @NonNull
        public d<T> i(@NonNull String str) {
            a().o(j.f15713w, str);
            return this;
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public d<T> j(@NonNull j0.a<n1, o1> aVar) {
            a().o(c1.a.C, aVar);
            return this;
        }

        private d(@NonNull a2 a2Var) {
            Class<g1> cls = g1.class;
            this.f7834a = a2Var;
            if (a2Var.b(c1.a.B)) {
                Class cls2 = (Class) a2Var.d(j.f15714x, null);
                if (cls2 == null || cls2.equals(cls)) {
                    h(cls);
                    return;
                }
                throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls2);
            }
            throw new IllegalArgumentException("VideoOutput is required");
        }
    }

    public static final class e {

        /* renamed from: a  reason: collision with root package name */
        private static final l1 f7835a;

        /* renamed from: b  reason: collision with root package name */
        private static final c1.a<?> f7836b;

        /* renamed from: c  reason: collision with root package name */
        private static final j0.a<n1, o1> f7837c;

        /* renamed from: d  reason: collision with root package name */
        static final Range<Integer> f7838d = new Range<>(30, 30);

        static {
            i1 i1Var = new i1();
            f7835a = i1Var;
            j1 j1Var = new j1();
            f7837c = j1Var;
            f7836b = new d(i1Var).g(5).j(j1Var).b();
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ o1 c(n1 n1Var) {
            try {
                return p1.h(n1Var);
            } catch (j1 e10) {
                e2.m("VideoCapture", "Unable to find VideoEncoderInfo", e10);
                return null;
            }
        }

        @NonNull
        public c1.a<?> b() {
            return f7836b;
        }
    }

    static {
        boolean z10;
        boolean z11;
        boolean z12 = true;
        if (f1.e.a(o.class) != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        f7813x = z10;
        if (f1.e.a(f1.n.class) != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        f7814y = z11;
        if (f1.e.a(f1.i.class) == null) {
            z12 = false;
        }
        f7815z = z12;
    }

    g1(@NonNull c1.a<T> aVar) {
        super(aVar);
    }

    private static void V(@NonNull Set<Size> set, int i10, int i11, @NonNull Size size, @NonNull o1 o1Var) {
        if (i10 <= size.getWidth() && i11 <= size.getHeight()) {
            try {
                set.add(new Size(i10, o1Var.d(i10).clamp(Integer.valueOf(i11)).intValue()));
            } catch (IllegalArgumentException e10) {
                e2.m("VideoCapture", "No supportedHeights for width: " + i10, e10);
            }
            try {
                set.add(new Size(o1Var.a(i11).clamp(Integer.valueOf(i10)).intValue(), i11));
            } catch (IllegalArgumentException e11) {
                e2.m("VideoCapture", "No supportedWidths for height: " + i11, e11);
            }
        }
    }

    @NonNull
    private Rect W(@NonNull Rect rect, @NonNull Size size, @NonNull k<o1> kVar) {
        if (!n0(rect, size)) {
            return rect;
        }
        o1 o1Var = kVar.get();
        if (o1Var != null) {
            return X(rect, size, o1Var);
        }
        e2.l("VideoCapture", "Crop is needed but can't find the encoder info to adjust the cropRect");
        return rect;
    }

    @NonNull
    private static Rect X(@NonNull Rect rect, @NonNull Size size, @NonNull o1 o1Var) {
        boolean z10;
        e2.a("VideoCapture", String.format("Adjust cropRect %s by width/height alignment %d/%d and supported widths %s / supported heights %s", new Object[]{r.i(rect), Integer.valueOf(o1Var.c()), Integer.valueOf(o1Var.b()), o1Var.e(), o1Var.f()}));
        int c10 = o1Var.c();
        int b10 = o1Var.b();
        Range<Integer> e10 = o1Var.e();
        Range<Integer> f10 = o1Var.f();
        int Z = Z(rect.width(), c10, e10);
        int a02 = a0(rect.width(), c10, e10);
        int Z2 = Z(rect.height(), b10, f10);
        int a03 = a0(rect.height(), b10, f10);
        HashSet hashSet = new HashSet();
        V(hashSet, Z, Z2, size, o1Var);
        V(hashSet, Z, a03, size, o1Var);
        V(hashSet, a02, Z2, size, o1Var);
        V(hashSet, a02, a03, size, o1Var);
        if (hashSet.isEmpty()) {
            e2.l("VideoCapture", "Can't find valid cropped size");
            return rect;
        }
        ArrayList arrayList = new ArrayList(hashSet);
        e2.a("VideoCapture", "candidatesList = " + arrayList);
        Collections.sort(arrayList, new f1(rect));
        e2.a("VideoCapture", "sorted candidatesList = " + arrayList);
        Size size2 = (Size) arrayList.get(0);
        int width = size2.getWidth();
        int height = size2.getHeight();
        if (width == rect.width() && height == rect.height()) {
            e2.a("VideoCapture", "No need to adjust cropRect because crop size is valid.");
            return rect;
        }
        if (width % 2 != 0 || height % 2 != 0 || width > size.getWidth() || height > size.getHeight()) {
            z10 = false;
        } else {
            z10 = true;
        }
        i.i(z10);
        Rect rect2 = new Rect(rect);
        if (width != rect.width()) {
            int max = Math.max(0, rect.centerX() - (width / 2));
            rect2.left = max;
            int i10 = max + width;
            rect2.right = i10;
            if (i10 > size.getWidth()) {
                int width2 = size.getWidth();
                rect2.right = width2;
                rect2.left = width2 - width;
            }
        }
        if (height != rect.height()) {
            int max2 = Math.max(0, rect.centerY() - (height / 2));
            rect2.top = max2;
            int i11 = max2 + height;
            rect2.bottom = i11;
            if (i11 > size.getHeight()) {
                int height2 = size.getHeight();
                rect2.bottom = height2;
                rect2.top = height2 - height;
            }
        }
        e2.a("VideoCapture", String.format("Adjust cropRect from %s to %s", new Object[]{r.i(rect), r.i(rect2)}));
        return rect2;
    }

    private static int Y(boolean z10, int i10, int i11, @NonNull Range<Integer> range) {
        int i12 = i10 % i11;
        if (i12 != 0) {
            if (z10) {
                i10 -= i12;
            } else {
                i10 += i11 - i12;
            }
        }
        return range.clamp(Integer.valueOf(i10)).intValue();
    }

    private static int Z(int i10, int i11, @NonNull Range<Integer> range) {
        return Y(true, i10, i11, range);
    }

    private static int a0(int i10, int i11, @NonNull Range<Integer> range) {
        return Y(false, i10, i11, range);
    }

    private void c0() {
        q.a();
        z0 z0Var = this.f7816m;
        if (z0Var != null) {
            z0Var.c();
            this.f7816m = null;
        }
        this.f7820q = null;
        this.f7817n = z0.f7980a;
    }

    @Nullable
    private e0 d0() {
        if (this.f7822s == null && !f7814y && !f7815z) {
            return null;
        }
        e2.a("VideoCapture", "SurfaceEffect is enabled.");
        j0 d10 = d();
        Objects.requireNonNull(d10);
        j0 j0Var = d10;
        e3.b bVar = e3.b.APPLY_CROP_ROTATE_AND_MIRRORING;
        b0 b0Var = this.f7822s;
        if (b0Var == null) {
            b0Var = new a1.k();
        }
        return new e0(j0Var, bVar, b0Var);
    }

    @NonNull
    private n2.b e0(@NonNull String str, @NonNull c1.a<T> aVar, @NonNull Size size) {
        w2 w2Var;
        Size size2;
        c1.a<T> aVar2 = aVar;
        Size size3 = size;
        q.a();
        j0 j0Var = (j0) i.g(d());
        Range B = aVar2.B(e.f7838d);
        Objects.requireNonNull(B);
        Range range = B;
        if (this.f7823t != null) {
            q k02 = k0();
            Objects.requireNonNull(k02);
            Rect j02 = j0(size3);
            Objects.requireNonNull(j02);
            Rect rect = j02;
            w2Var = j0Var.j().h();
            Rect W = W(j02, size3, new b1(this, aVar, j0Var, w2Var, k02, size, B));
            Matrix l10 = l();
            int k10 = k(j0Var);
            j0 j0Var2 = j0Var;
            Matrix matrix = l10;
            size2 = size3;
            u uVar = new u(2, size, 34, matrix, true, W, k10, false);
            this.f7820q = this.f7823t.i(x.a(Collections.singletonList(uVar))).b().get(0).v(j0Var2, B);
            this.f7816m = uVar;
        } else {
            size2 = size3;
            o3 o3Var = new o3(size2, j0Var, false, B);
            this.f7820q = o3Var;
            this.f7816m = o3Var.k();
            w2Var = w2.UPTIME;
        }
        aVar.I().b(this.f7820q, w2Var);
        v0(size2);
        this.f7816m.o(MediaCodec.class);
        n2.b o10 = n2.b.o(aVar);
        o10.f(new c1(this, str, aVar2, size2));
        if (f7813x || f7814y || f7815z) {
            o10.t(1);
        }
        return o10;
    }

    @Nullable
    private static <T> T f0(@NonNull d2<T> d2Var, @Nullable T t10) {
        ListenableFuture<T> b10 = d2Var.b();
        if (!b10.isDone()) {
            return t10;
        }
        try {
            return b10.get();
        } catch (InterruptedException | ExecutionException e10) {
            throw new IllegalStateException(e10);
        }
    }

    @VisibleForTesting
    @NonNull
    static List<Size> g0(@NonNull List<Size> list) {
        ArrayList arrayList = new ArrayList(list.size());
        int i10 = Integer.MAX_VALUE;
        for (Size next : list) {
            int h02 = h0(next);
            if (h02 < i10) {
                arrayList.add(next);
                i10 = h02;
            }
        }
        return arrayList;
    }

    private static int h0(@NonNull Size size) {
        return size.getWidth() * size.getHeight();
    }

    @Nullable
    private Rect j0(@Nullable Size size) {
        if (p() != null) {
            return p();
        }
        if (size != null) {
            return new Rect(0, 0, size.getWidth(), size.getHeight());
        }
        return null;
    }

    @Nullable
    private q k0() {
        return (q) f0(l0().c(), (Object) null);
    }

    @Nullable
    private o1 m0(@NonNull j0.a<n1, o1> aVar, @NonNull a1 a1Var, @NonNull w2 w2Var, @NonNull q qVar, @NonNull Size size, @NonNull Range<Integer> range) {
        o1 o1Var = this.f7824u;
        if (o1Var != null) {
            return o1Var;
        }
        o1 u02 = u0(aVar, a1Var, w2Var, qVar, size, range);
        if (u02 == null) {
            return null;
        }
        o1 g10 = i1.c.g(u02, size);
        this.f7824u = g10;
        return g10;
    }

    private static boolean n0(@NonNull Rect rect, @NonNull Size size) {
        if (size.getWidth() == rect.width() && size.getHeight() == rect.height()) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int o0(Rect rect, Size size, Size size2) {
        return (Math.abs(size.getWidth() - rect.width()) + Math.abs(size.getHeight() - rect.height())) - (Math.abs(size2.getWidth() - rect.width()) + Math.abs(size2.getHeight() - rect.height()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ o1 p0(c1.a aVar, j0 j0Var, w2 w2Var, q qVar, Size size, Range range) {
        return m0(aVar.H(), a1.d(j0Var.a()), w2Var, qVar, size, range);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q0(String str, c1.a aVar, Size size, n2 n2Var, n2.f fVar) {
        t0(str, aVar, size);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void r0(AtomicBoolean atomicBoolean, n2.b bVar, n nVar) {
        i.j(q.b(), "Surface update cancellation should only occur on main thread.");
        atomicBoolean.set(true);
        bVar.q(nVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object s0(n2.b bVar, c.a aVar) throws Exception {
        bVar.l("androidx.camera.video.VideoCapture.streamUpdate", Integer.valueOf(aVar.hashCode()));
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        b bVar2 = new b(atomicBoolean, aVar, bVar);
        aVar.a(new e1(atomicBoolean, bVar, bVar2), t0.a.a());
        bVar.i(bVar2);
        return String.format("%s[0x%x]", new Object[]{"androidx.camera.video.VideoCapture.streamUpdate", Integer.valueOf(aVar.hashCode())});
    }

    @Nullable
    private static o1 u0(@NonNull j0.a<n1, o1> aVar, @NonNull a1 a1Var, @NonNull w2 w2Var, @NonNull q qVar, @NonNull Size size, @NonNull Range<Integer> range) {
        return aVar.apply(g1.i.b(g1.i.c(qVar, a1Var.b(size)), w2Var, qVar.d(), size, range));
    }

    private void v0(@Nullable Size size) {
        j0 d10 = d();
        o3 o3Var = this.f7820q;
        Rect j02 = j0(size);
        if (d10 != null && o3Var != null && j02 != null) {
            int k10 = k(d10);
            int b10 = b();
            if (this.f7823t != null) {
                i0().K(k10);
            } else {
                o3Var.y(o3.g.d(j02, k10, b10));
            }
        }
    }

    private void x0(@NonNull n2.b bVar, boolean z10) {
        ListenableFuture<Void> listenableFuture = this.f7819p;
        if (listenableFuture != null && listenableFuture.cancel(false)) {
            e2.a("VideoCapture", "A newer surface update is requested. Previous surface update cancelled.");
        }
        ListenableFuture<Void> a10 = androidx.concurrent.futures.c.a(new d1(this, bVar));
        this.f7819p = a10;
        f.b(a10, new c(a10, z10), t0.a.d());
    }

    private void y0(@NonNull h0 h0Var, @NonNull c3.a<?, ?, ?> aVar) throws IllegalArgumentException {
        boolean z10;
        q k02 = k0();
        if (k02 != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        i.b(z10, "Unable to update target resolution by null MediaSpec.");
        if (w.h(h0Var).isEmpty()) {
            e2.l("VideoCapture", "Can't find any supported quality on the device.");
            return;
        }
        w e10 = k02.d().e();
        List<v> f10 = e10.f(h0Var);
        e2.a("VideoCapture", "Found selectedQualities " + f10 + " by " + e10);
        if (!f10.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (v g10 : f10) {
                arrayList.add(w.g(h0Var, g10));
            }
            e2.a("VideoCapture", "Set supported resolutions = " + arrayList);
            List<Size> g02 = g0(arrayList);
            e2.a("VideoCapture", "supportedResolutions after filter out " + g02);
            i.j(f10.isEmpty() ^ true, "No supportedResolutions after filter out");
            aVar.a().o(androidx.camera.core.impl.n1.f2334m, Collections.singletonList(Pair.create(Integer.valueOf(i()), (Size[]) g02.toArray(new Size[0]))));
            return;
        }
        throw new IllegalArgumentException("Unable to find supported quality by QualitySelector");
    }

    @NonNull
    public static <T extends l1> g1<T> z0(@NonNull T t10) {
        return new d((l1) i.g(t10)).c();
    }

    public void B() {
        c0();
        e0 e0Var = this.f7823t;
        if (e0Var != null) {
            e0Var.f();
            this.f7823t = null;
        }
        this.f7824u = null;
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [androidx.camera.core.impl.c3$a, androidx.camera.core.impl.c3$a<?, ?, ?>] */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Unknown variable types count: 1 */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public androidx.camera.core.impl.c3<?> C(@androidx.annotation.NonNull androidx.camera.core.impl.h0 r1, @androidx.annotation.NonNull androidx.camera.core.impl.c3.a<?, ?, ?> r2) {
        /*
            r0 = this;
            r0.y0(r1, r2)
            androidx.camera.core.impl.c3 r1 = r2.b()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: b1.g1.C(androidx.camera.core.impl.h0, androidx.camera.core.impl.c3$a):androidx.camera.core.impl.c3");
    }

    public void D() {
        super.D();
        l0().d().c(t0.a.d(), this.f7825v);
        w0(l1.a.ACTIVE_NON_STREAMING);
    }

    public void E() {
        i.j(q.b(), "VideoCapture can only be detached on the main thread.");
        w0(l1.a.INACTIVE);
        l0().d().d(this.f7825v);
        ListenableFuture<Void> listenableFuture = this.f7819p;
        if (listenableFuture != null && listenableFuture.cancel(false)) {
            e2.a("VideoCapture", "VideoCapture is detached from the camera. Surface update cancelled.");
        }
    }

    /* access modifiers changed from: protected */
    @NonNull
    public Size F(@NonNull Size size) {
        Object obj;
        e2.a("VideoCapture", "suggestedResolution = " + size);
        String f10 = f();
        c1.a aVar = (c1.a) g();
        Size[] sizeArr = null;
        List h10 = aVar.h((List) null);
        if (h10 != null) {
            Iterator it = h10.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Pair pair = (Pair) it.next();
                if (((Integer) pair.first).intValue() == i() && (obj = pair.second) != null) {
                    sizeArr = (Size[]) obj;
                    break;
                }
            }
        }
        if (sizeArr != null) {
            int width = size.getWidth() * size.getHeight();
            int length = sizeArr.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    break;
                }
                Size size2 = sizeArr[i10];
                if (Objects.equals(size2, size)) {
                    break;
                } else if (size2.getWidth() * size2.getHeight() < width) {
                    e2.a("VideoCapture", "Find a higher priority resolution: " + size2);
                    size = size2;
                    break;
                } else {
                    i10++;
                }
            }
        }
        this.f7817n = (z0) f0(l0().d(), z0.f7980a);
        this.f7823t = d0();
        n2.b e02 = e0(f10, aVar, size);
        this.f7818o = e02;
        b0(e02, this.f7817n);
        J(this.f7818o.m());
        s();
        return size;
    }

    public void I(@NonNull Rect rect) {
        super.I(rect);
        v0(c());
    }

    /* access modifiers changed from: package-private */
    public void b0(@NonNull n2.b bVar, @NonNull z0 z0Var) {
        boolean z10;
        boolean z11 = true;
        if (z0Var.a() == -1) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z0Var.b() != z0.a.ACTIVE) {
            z11 = false;
        }
        if (!z10 || !z11) {
            bVar.n();
            if (!z10) {
                if (z11) {
                    bVar.k(this.f7816m);
                } else {
                    bVar.h(this.f7816m);
                }
            }
            x0(bVar, z11);
            return;
        }
        throw new IllegalStateException("Unexpected stream state, stream is error but active");
    }

    @Nullable
    public c3<?> h(boolean z10, @NonNull d3 d3Var) {
        u0 a10 = d3Var.a(d3.b.VIDEO_CAPTURE, 1);
        if (z10) {
            a10 = t0.b(a10, f7812w.b());
        }
        if (a10 == null) {
            return null;
        }
        return o(a10).b();
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    @NonNull
    public u i0() {
        i.g(this.f7823t);
        androidx.camera.core.impl.z0 z0Var = this.f7816m;
        Objects.requireNonNull(z0Var);
        return (u) z0Var;
    }

    @NonNull
    public T l0() {
        return ((c1.a) g()).I();
    }

    @NonNull
    public c3.a<?, ?, ?> o(@NonNull u0 u0Var) {
        return d.e(u0Var);
    }

    /* access modifiers changed from: package-private */
    public void t0(@NonNull String str, @NonNull c1.a<T> aVar, @NonNull Size size) {
        c0();
        if (q(str)) {
            n2.b e02 = e0(str, aVar, size);
            this.f7818o = e02;
            b0(e02, this.f7817n);
            J(this.f7818o.m());
            u();
        }
    }

    @NonNull
    public String toString() {
        return "VideoCapture:" + j();
    }

    /* access modifiers changed from: package-private */
    public void w0(@NonNull l1.a aVar) {
        if (aVar != this.f7821r) {
            this.f7821r = aVar;
            l0().e(aVar);
        }
    }
}
