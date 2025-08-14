package v0;

import a1.b0;
import a1.h0;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.camera.core.e2;
import androidx.camera.core.f3;
import androidx.camera.core.impl.c3;
import androidx.camera.core.impl.d0;
import androidx.camera.core.impl.d3;
import androidx.camera.core.impl.e0;
import androidx.camera.core.impl.f0;
import androidx.camera.core.impl.j0;
import androidx.camera.core.impl.u0;
import androidx.camera.core.impl.z;
import androidx.camera.core.l;
import androidx.camera.core.n;
import androidx.camera.core.n1;
import androidx.camera.core.n2;
import androidx.camera.core.o;
import androidx.camera.core.o3;
import androidx.camera.core.p3;
import androidx.camera.core.t;
import androidx.camera.core.x3;
import androidx.core.util.i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@RequiresApi
public final class f implements l {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private j0 f15696a;

    /* renamed from: b  reason: collision with root package name */
    private final LinkedHashSet<j0> f15697b;

    /* renamed from: c  reason: collision with root package name */
    private final f0 f15698c;

    /* renamed from: d  reason: collision with root package name */
    private final d3 f15699d;

    /* renamed from: e  reason: collision with root package name */
    private final b f15700e;

    /* renamed from: f  reason: collision with root package name */
    private final List<p3> f15701f = new ArrayList();
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private x3 f15702g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    private List<o> f15703h = Collections.emptyList();
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    private z f15704i = d0.a();

    /* renamed from: j  reason: collision with root package name */
    private final Object f15705j = new Object();

    /* renamed from: k  reason: collision with root package name */
    private boolean f15706k = true;

    /* renamed from: l  reason: collision with root package name */
    private u0 f15707l = null;

    /* renamed from: m  reason: collision with root package name */
    private List<p3> f15708m = new ArrayList();

    public static final class a extends Exception {
        public a(@NonNull String str) {
            super(str);
        }
    }

    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final List<String> f15709a = new ArrayList();

        b(LinkedHashSet<j0> linkedHashSet) {
            Iterator<j0> it = linkedHashSet.iterator();
            while (it.hasNext()) {
                this.f15709a.add(it.next().j().a());
            }
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f15709a.equals(((b) obj).f15709a);
            }
            return false;
        }

        public int hashCode() {
            return this.f15709a.hashCode() * 53;
        }
    }

    private static class c {

        /* renamed from: a  reason: collision with root package name */
        c3<?> f15710a;

        /* renamed from: b  reason: collision with root package name */
        c3<?> f15711b;

        c(c3<?> c3Var, c3<?> c3Var2) {
            this.f15710a = c3Var;
            this.f15711b = c3Var2;
        }
    }

    public f(@NonNull LinkedHashSet<j0> linkedHashSet, @NonNull f0 f0Var, @NonNull d3 d3Var) {
        this.f15696a = linkedHashSet.iterator().next();
        LinkedHashSet<j0> linkedHashSet2 = new LinkedHashSet<>(linkedHashSet);
        this.f15697b = linkedHashSet2;
        this.f15700e = new b(linkedHashSet2);
        this.f15698c = f0Var;
        this.f15699d = d3Var;
    }

    private boolean A() {
        boolean z10;
        synchronized (this.f15705j) {
            z10 = true;
            if (this.f15704i.s() != 1) {
                z10 = false;
            }
        }
        return z10;
    }

    private boolean B(@NonNull List<p3> list) {
        boolean z10 = false;
        boolean z11 = false;
        for (p3 next : list) {
            if (E(next)) {
                z10 = true;
            } else if (D(next)) {
                z11 = true;
            }
        }
        if (!z10 || z11) {
            return false;
        }
        return true;
    }

    private boolean C(@NonNull List<p3> list) {
        boolean z10 = false;
        boolean z11 = false;
        for (p3 next : list) {
            if (E(next)) {
                z11 = true;
            } else if (D(next)) {
                z10 = true;
            }
        }
        if (!z10 || z11) {
            return false;
        }
        return true;
    }

    private boolean D(p3 p3Var) {
        return p3Var instanceof n1;
    }

    private boolean E(p3 p3Var) {
        return p3Var instanceof n2;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void F(Surface surface, SurfaceTexture surfaceTexture, o3.f fVar) {
        surface.release();
        surfaceTexture.release();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void G(o3 o3Var) {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(o3Var.m().getWidth(), o3Var.m().getHeight());
        surfaceTexture.detachFromGLContext();
        Surface surface = new Surface(surfaceTexture);
        o3Var.w(surface, t0.a.a(), new e(surface, surfaceTexture));
    }

    private void I() {
        synchronized (this.f15705j) {
            if (this.f15707l != null) {
                this.f15696a.e().g(this.f15707l);
            }
        }
    }

    @VisibleForTesting
    static void L(@NonNull List<o> list, @NonNull Collection<p3> collection) {
        HashMap hashMap = new HashMap();
        for (o next : list) {
            hashMap.put(Integer.valueOf(next.c()), next);
        }
        for (p3 next2 : collection) {
            if (next2 instanceof n2) {
                n2 n2Var = (n2) next2;
                o oVar = (o) hashMap.get(1);
                if (oVar == null) {
                    n2Var.W((b0) null);
                } else {
                    f3 b10 = oVar.b();
                    Objects.requireNonNull(b10);
                    n2Var.W(new h0(b10, oVar.a()));
                }
            }
        }
    }

    private void M(@NonNull Map<p3, Size> map, @NonNull Collection<p3> collection) {
        boolean z10;
        synchronized (this.f15705j) {
            if (this.f15702g != null) {
                Integer c10 = this.f15696a.j().c();
                boolean z11 = true;
                if (c10 == null) {
                    e2.l("CameraUseCaseAdapter", "The lens facing is null, probably an external.");
                    z10 = true;
                } else {
                    if (c10.intValue() != 0) {
                        z11 = false;
                    }
                    z10 = z11;
                }
                Map<p3, Rect> a10 = o.a(this.f15696a.e().c(), z10, this.f15702g.a(), this.f15696a.j().j(this.f15702g.c()), this.f15702g.d(), this.f15702g.b(), map);
                for (p3 next : collection) {
                    next.I((Rect) i.g(a10.get(next)));
                    next.H(q(this.f15696a.e().c(), map.get(next)));
                }
            }
        }
    }

    private void o() {
        synchronized (this.f15705j) {
            e0 e10 = this.f15696a.e();
            this.f15707l = e10.f();
            e10.i();
        }
    }

    @NonNull
    private List<p3> p(@NonNull List<p3> list, @NonNull List<p3> list2) {
        ArrayList arrayList = new ArrayList(list2);
        boolean C = C(list);
        boolean B = B(list);
        p3 p3Var = null;
        p3 p3Var2 = null;
        for (p3 next : list2) {
            if (E(next)) {
                p3Var = next;
            } else if (D(next)) {
                p3Var2 = next;
            }
        }
        if (C && p3Var == null) {
            arrayList.add(t());
        } else if (!C && p3Var != null) {
            arrayList.remove(p3Var);
        }
        if (B && p3Var2 == null) {
            arrayList.add(s());
        } else if (!B && p3Var2 != null) {
            arrayList.remove(p3Var2);
        }
        return arrayList;
    }

    @NonNull
    private static Matrix q(@NonNull Rect rect, @NonNull Size size) {
        boolean z10;
        if (rect.width() <= 0 || rect.height() <= 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        i.b(z10, "Cannot compute viewport crop rects zero sized sensor rect.");
        RectF rectF = new RectF(rect);
        Matrix matrix = new Matrix();
        matrix.setRectToRect(new RectF(0.0f, 0.0f, (float) size.getWidth(), (float) size.getHeight()), rectF, Matrix.ScaleToFit.CENTER);
        matrix.invert(matrix);
        return matrix;
    }

    private Map<p3, Size> r(@NonNull androidx.camera.core.impl.h0 h0Var, @NonNull List<p3> list, @NonNull List<p3> list2, @NonNull Map<p3, c> map) {
        ArrayList arrayList = new ArrayList();
        String a10 = h0Var.a();
        HashMap hashMap = new HashMap();
        for (p3 next : list2) {
            arrayList.add(androidx.camera.core.impl.a.a(this.f15698c.a(a10, next.i(), next.c()), next.i(), next.c(), next.g().B((Range<Integer>) null)));
            hashMap.put(next, next.c());
        }
        if (!list.isEmpty()) {
            HashMap hashMap2 = new HashMap();
            for (p3 next2 : list) {
                c cVar = map.get(next2);
                hashMap2.put(next2.r(h0Var, cVar.f15710a, cVar.f15711b), next2);
            }
            Map<c3<?>, Size> b10 = this.f15698c.b(a10, arrayList, new ArrayList(hashMap2.keySet()));
            for (Map.Entry entry : hashMap2.entrySet()) {
                hashMap.put((p3) entry.getValue(), b10.get(entry.getKey()));
            }
        }
        return hashMap;
    }

    private n1 s() {
        return new n1.h().i("ImageCapture-Extra").c();
    }

    private n2 t() {
        n2 c10 = new n2.b().i("Preview-Extra").c();
        c10.X(new d());
        return c10;
    }

    private void u(@NonNull List<p3> list) {
        synchronized (this.f15705j) {
            if (!list.isEmpty()) {
                this.f15696a.i(list);
                for (p3 next : list) {
                    if (this.f15701f.contains(next)) {
                        next.A(this.f15696a);
                    } else {
                        e2.c("CameraUseCaseAdapter", "Attempting to detach non-attached UseCase: " + next);
                    }
                }
                this.f15701f.removeAll(list);
            }
        }
    }

    @NonNull
    public static b w(@NonNull LinkedHashSet<j0> linkedHashSet) {
        return new b(linkedHashSet);
    }

    private Map<p3, c> y(List<p3> list, d3 d3Var, d3 d3Var2) {
        HashMap hashMap = new HashMap();
        for (p3 next : list) {
            hashMap.put(next, new c(next.h(false, d3Var), next.h(true, d3Var2)));
        }
        return hashMap;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(6:5|6|7|8|9|10) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:8:0x001e */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void H(@androidx.annotation.NonNull java.util.Collection<androidx.camera.core.p3> r3) {
        /*
            r2 = this;
            java.lang.Object r0 = r2.f15705j
            monitor-enter(r0)
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch:{ all -> 0x0028 }
            r1.<init>(r3)     // Catch:{ all -> 0x0028 }
            r2.u(r1)     // Catch:{ all -> 0x0028 }
            boolean r1 = r2.A()     // Catch:{ all -> 0x0028 }
            if (r1 == 0) goto L_0x0026
            java.util.List<androidx.camera.core.p3> r1 = r2.f15708m     // Catch:{ all -> 0x0028 }
            r1.removeAll(r3)     // Catch:{ all -> 0x0028 }
            java.util.List r3 = java.util.Collections.emptyList()     // Catch:{ a -> 0x001e }
            r2.k(r3)     // Catch:{ a -> 0x001e }
            goto L_0x0026
        L_0x001e:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException     // Catch:{ all -> 0x0028 }
            java.lang.String r1 = "Failed to add extra fake Preview or ImageCapture use case!"
            r3.<init>(r1)     // Catch:{ all -> 0x0028 }
            throw r3     // Catch:{ all -> 0x0028 }
        L_0x0026:
            monitor-exit(r0)     // Catch:{ all -> 0x0028 }
            return
        L_0x0028:
            r3 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0028 }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: v0.f.H(java.util.Collection):void");
    }

    public void J(@Nullable List<o> list) {
        synchronized (this.f15705j) {
            this.f15703h = list;
        }
    }

    public void K(@Nullable x3 x3Var) {
        synchronized (this.f15705j) {
            this.f15702g = x3Var;
        }
    }

    @NonNull
    public t a() {
        return this.f15696a.j();
    }

    @NonNull
    public n b() {
        return this.f15696a.e();
    }

    public void g(boolean z10) {
        this.f15696a.g(z10);
    }

    public void k(@NonNull Collection<p3> collection) throws a {
        synchronized (this.f15705j) {
            ArrayList<p3> arrayList = new ArrayList<>();
            for (p3 next : collection) {
                if (this.f15701f.contains(next)) {
                    e2.a("CameraUseCaseAdapter", "Attempting to attach already attached UseCase");
                } else {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = new ArrayList(this.f15701f);
            List<p3> emptyList = Collections.emptyList();
            List emptyList2 = Collections.emptyList();
            if (A()) {
                arrayList2.removeAll(this.f15708m);
                arrayList2.addAll(arrayList);
                emptyList = p(arrayList2, new ArrayList(this.f15708m));
                ArrayList arrayList3 = new ArrayList(emptyList);
                arrayList3.removeAll(this.f15708m);
                arrayList.addAll(arrayList3);
                emptyList2 = new ArrayList(this.f15708m);
                emptyList2.removeAll(emptyList);
            }
            Map<p3, c> y10 = y(arrayList, this.f15704i.g(), this.f15699d);
            try {
                ArrayList arrayList4 = new ArrayList(this.f15701f);
                arrayList4.removeAll(emptyList2);
                Map<p3, Size> r10 = r(this.f15696a.j(), arrayList, arrayList4, y10);
                M(r10, collection);
                L(this.f15703h, collection);
                this.f15708m = emptyList;
                u(emptyList2);
                for (p3 p3Var : arrayList) {
                    c cVar = y10.get(p3Var);
                    p3Var.x(this.f15696a, cVar.f15710a, cVar.f15711b);
                    p3Var.K((Size) i.g(r10.get(p3Var)));
                }
                this.f15701f.addAll(arrayList);
                if (this.f15706k) {
                    this.f15696a.h(arrayList);
                }
                for (p3 v10 : arrayList) {
                    v10.v();
                }
            } catch (IllegalArgumentException e10) {
                throw new a(e10.getMessage());
            }
        }
    }

    public void l(@Nullable z zVar) {
        synchronized (this.f15705j) {
            if (zVar == null) {
                zVar = d0.a();
            }
            if (!this.f15701f.isEmpty()) {
                if (!this.f15704i.C().equals(zVar.C())) {
                    throw new IllegalStateException("Need to unbind all use cases before binding with extension enabled");
                }
            }
            this.f15704i = zVar;
            this.f15696a.l(zVar);
        }
    }

    public void n() {
        synchronized (this.f15705j) {
            if (!this.f15706k) {
                this.f15696a.h(this.f15701f);
                I();
                for (p3 v10 : this.f15701f) {
                    v10.v();
                }
                this.f15706k = true;
            }
        }
    }

    public void v() {
        synchronized (this.f15705j) {
            if (this.f15706k) {
                this.f15696a.i(new ArrayList(this.f15701f));
                o();
                this.f15706k = false;
            }
        }
    }

    @NonNull
    public b x() {
        return this.f15700e;
    }

    @NonNull
    public List<p3> z() {
        ArrayList arrayList;
        synchronized (this.f15705j) {
            arrayList = new ArrayList(this.f15701f);
        }
        return arrayList;
    }
}
