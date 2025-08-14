package androidx.camera.core.impl;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.InputConfiguration;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.e2;
import androidx.camera.core.impl.h;
import androidx.camera.core.impl.q0;
import androidx.camera.core.impl.u0;
import com.google.auto.value.AutoValue;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@RequiresApi
public final class n2 {

    /* renamed from: a  reason: collision with root package name */
    private final List<e> f2335a;

    /* renamed from: b  reason: collision with root package name */
    private final List<CameraDevice.StateCallback> f2336b;

    /* renamed from: c  reason: collision with root package name */
    private final List<CameraCaptureSession.StateCallback> f2337c;

    /* renamed from: d  reason: collision with root package name */
    private final List<n> f2338d;

    /* renamed from: e  reason: collision with root package name */
    private final List<c> f2339e;

    /* renamed from: f  reason: collision with root package name */
    private final q0 f2340f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private InputConfiguration f2341g;

    static class a {

        /* renamed from: a  reason: collision with root package name */
        final Set<e> f2342a = new LinkedHashSet();

        /* renamed from: b  reason: collision with root package name */
        final q0.a f2343b = new q0.a();

        /* renamed from: c  reason: collision with root package name */
        final List<CameraDevice.StateCallback> f2344c = new ArrayList();

        /* renamed from: d  reason: collision with root package name */
        final List<CameraCaptureSession.StateCallback> f2345d = new ArrayList();

        /* renamed from: e  reason: collision with root package name */
        final List<c> f2346e = new ArrayList();

        /* renamed from: f  reason: collision with root package name */
        final List<n> f2347f = new ArrayList();
        @Nullable

        /* renamed from: g  reason: collision with root package name */
        InputConfiguration f2348g;

        a() {
        }
    }

    public static class b extends a {
        @NonNull
        public static b o(@NonNull c3<?> c3Var) {
            d F = c3Var.F((d) null);
            if (F != null) {
                b bVar = new b();
                F.a(c3Var, bVar);
                return bVar;
            }
            throw new IllegalStateException("Implementation is missing option unpacker for " + c3Var.r(c3Var.toString()));
        }

        @NonNull
        public b a(@NonNull Collection<CameraDevice.StateCallback> collection) {
            for (CameraDevice.StateCallback e10 : collection) {
                e(e10);
            }
            return this;
        }

        @NonNull
        public b b(@NonNull Collection<n> collection) {
            this.f2343b.a(collection);
            return this;
        }

        @NonNull
        public b c(@NonNull List<CameraCaptureSession.StateCallback> list) {
            for (CameraCaptureSession.StateCallback j10 : list) {
                j(j10);
            }
            return this;
        }

        @NonNull
        public b d(@NonNull n nVar) {
            this.f2343b.c(nVar);
            if (!this.f2347f.contains(nVar)) {
                this.f2347f.add(nVar);
            }
            return this;
        }

        @NonNull
        public b e(@NonNull CameraDevice.StateCallback stateCallback) {
            if (this.f2344c.contains(stateCallback)) {
                return this;
            }
            this.f2344c.add(stateCallback);
            return this;
        }

        @NonNull
        public b f(@NonNull c cVar) {
            this.f2346e.add(cVar);
            return this;
        }

        @NonNull
        public b g(@NonNull u0 u0Var) {
            this.f2343b.e(u0Var);
            return this;
        }

        @NonNull
        public b h(@NonNull z0 z0Var) {
            this.f2342a.add(e.a(z0Var).a());
            return this;
        }

        @NonNull
        public b i(@NonNull n nVar) {
            this.f2343b.c(nVar);
            return this;
        }

        @NonNull
        public b j(@NonNull CameraCaptureSession.StateCallback stateCallback) {
            if (this.f2345d.contains(stateCallback)) {
                return this;
            }
            this.f2345d.add(stateCallback);
            return this;
        }

        @NonNull
        public b k(@NonNull z0 z0Var) {
            this.f2342a.add(e.a(z0Var).a());
            this.f2343b.f(z0Var);
            return this;
        }

        @NonNull
        public b l(@NonNull String str, @NonNull Object obj) {
            this.f2343b.g(str, obj);
            return this;
        }

        @NonNull
        public n2 m() {
            return new n2(new ArrayList(this.f2342a), this.f2344c, this.f2345d, this.f2347f, this.f2346e, this.f2343b.h(), this.f2348g);
        }

        @NonNull
        public b n() {
            this.f2342a.clear();
            this.f2343b.i();
            return this;
        }

        @NonNull
        public List<n> p() {
            return Collections.unmodifiableList(this.f2347f);
        }

        public boolean q(@NonNull n nVar) {
            boolean n10 = this.f2343b.n(nVar);
            boolean remove = this.f2347f.remove(nVar);
            if (n10 || remove) {
                return true;
            }
            return false;
        }

        @NonNull
        public b r(@NonNull u0 u0Var) {
            this.f2343b.p(u0Var);
            return this;
        }

        @NonNull
        public b s(@Nullable InputConfiguration inputConfiguration) {
            this.f2348g = inputConfiguration;
            return this;
        }

        @NonNull
        public b t(int i10) {
            this.f2343b.q(i10);
            return this;
        }
    }

    public interface c {
        void a(@NonNull n2 n2Var, @NonNull f fVar);
    }

    public interface d {
        void a(@NonNull c3<?> c3Var, @NonNull b bVar);
    }

    @AutoValue
    public static abstract class e {

        @AutoValue.Builder
        public static abstract class a {
            @NonNull
            public abstract e a();

            @NonNull
            public abstract a b(@Nullable String str);

            @NonNull
            public abstract a c(@NonNull List<z0> list);

            @NonNull
            public abstract a d(int i10);
        }

        @NonNull
        public static a a(@NonNull z0 z0Var) {
            return new h.b().e(z0Var).c(Collections.emptyList()).b((String) null).d(-1);
        }

        @Nullable
        public abstract String b();

        @NonNull
        public abstract List<z0> c();

        @NonNull
        public abstract z0 d();

        public abstract int e();
    }

    public enum f {
        SESSION_ERROR_SURFACE_NEEDS_RESET,
        SESSION_ERROR_UNKNOWN
    }

    public static final class g extends a {

        /* renamed from: k  reason: collision with root package name */
        private static final List<Integer> f2349k = Arrays.asList(new Integer[]{1, 5, 3});

        /* renamed from: h  reason: collision with root package name */
        private final y0.c f2350h = new y0.c();

        /* renamed from: i  reason: collision with root package name */
        private boolean f2351i = true;

        /* renamed from: j  reason: collision with root package name */
        private boolean f2352j = false;

        private List<z0> e() {
            ArrayList arrayList = new ArrayList();
            for (e next : this.f2342a) {
                arrayList.add(next.d());
                for (z0 add : next.c()) {
                    arrayList.add(add);
                }
            }
            return arrayList;
        }

        private int g(int i10, int i11) {
            List<Integer> list = f2349k;
            if (list.indexOf(Integer.valueOf(i10)) >= list.indexOf(Integer.valueOf(i11))) {
                return i10;
            }
            return i11;
        }

        public void a(@NonNull n2 n2Var) {
            q0 h10 = n2Var.h();
            if (h10.g() != -1) {
                this.f2352j = true;
                this.f2343b.q(g(h10.g(), this.f2343b.m()));
            }
            this.f2343b.b(n2Var.h().f());
            this.f2344c.addAll(n2Var.b());
            this.f2345d.addAll(n2Var.i());
            this.f2343b.a(n2Var.g());
            this.f2347f.addAll(n2Var.j());
            this.f2346e.addAll(n2Var.c());
            if (n2Var.e() != null) {
                this.f2348g = n2Var.e();
            }
            this.f2342a.addAll(n2Var.f());
            this.f2343b.l().addAll(h10.e());
            if (!e().containsAll(this.f2343b.l())) {
                e2.a("ValidatingBuilder", "Invalid configuration due to capture request surfaces are not a subset of surfaces");
                this.f2351i = false;
            }
            this.f2343b.e(h10.d());
        }

        public <T> void b(@NonNull u0.a<T> aVar, @NonNull T t10) {
            this.f2343b.d(aVar, t10);
        }

        @NonNull
        public n2 c() {
            if (this.f2351i) {
                ArrayList arrayList = new ArrayList(this.f2342a);
                this.f2350h.d(arrayList);
                return new n2(arrayList, this.f2344c, this.f2345d, this.f2347f, this.f2346e, this.f2343b.h(), this.f2348g);
            }
            throw new IllegalArgumentException("Unsupported session configuration combination");
        }

        public void d() {
            this.f2342a.clear();
            this.f2343b.i();
        }

        public boolean f() {
            return this.f2352j && this.f2351i;
        }
    }

    n2(List<e> list, List<CameraDevice.StateCallback> list2, List<CameraCaptureSession.StateCallback> list3, List<n> list4, List<c> list5, q0 q0Var, @Nullable InputConfiguration inputConfiguration) {
        this.f2335a = list;
        this.f2336b = Collections.unmodifiableList(list2);
        this.f2337c = Collections.unmodifiableList(list3);
        this.f2338d = Collections.unmodifiableList(list4);
        this.f2339e = Collections.unmodifiableList(list5);
        this.f2340f = q0Var;
        this.f2341g = inputConfiguration;
    }

    @NonNull
    public static n2 a() {
        return new n2(new ArrayList(), new ArrayList(0), new ArrayList(0), new ArrayList(0), new ArrayList(0), new q0.a().h(), (InputConfiguration) null);
    }

    @NonNull
    public List<CameraDevice.StateCallback> b() {
        return this.f2336b;
    }

    @NonNull
    public List<c> c() {
        return this.f2339e;
    }

    @NonNull
    public u0 d() {
        return this.f2340f.d();
    }

    @Nullable
    public InputConfiguration e() {
        return this.f2341g;
    }

    @NonNull
    public List<e> f() {
        return this.f2335a;
    }

    @NonNull
    public List<n> g() {
        return this.f2340f.b();
    }

    @NonNull
    public q0 h() {
        return this.f2340f;
    }

    @NonNull
    public List<CameraCaptureSession.StateCallback> i() {
        return this.f2337c;
    }

    @NonNull
    public List<n> j() {
        return this.f2338d;
    }

    @NonNull
    public List<z0> k() {
        ArrayList arrayList = new ArrayList();
        for (e next : this.f2335a) {
            arrayList.add(next.d());
            for (z0 add : next.c()) {
                arrayList.add(add);
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public int l() {
        return this.f2340f.g();
    }
}
