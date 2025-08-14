package androidx.camera.lifecycle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.o;
import androidx.camera.core.p3;
import androidx.camera.core.x3;
import androidx.core.util.i;
import androidx.lifecycle.f0;
import androidx.lifecycle.m;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import com.google.auto.value.AutoValue;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import v0.f;

@RequiresApi
final class LifecycleCameraRepository {

    /* renamed from: a  reason: collision with root package name */
    private final Object f2868a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private final Map<a, LifecycleCamera> f2869b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private final Map<LifecycleCameraRepositoryObserver, Set<a>> f2870c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    private final ArrayDeque<v> f2871d = new ArrayDeque<>();

    private static class LifecycleCameraRepositoryObserver implements u {

        /* renamed from: a  reason: collision with root package name */
        private final LifecycleCameraRepository f2872a;

        /* renamed from: b  reason: collision with root package name */
        private final v f2873b;

        LifecycleCameraRepositoryObserver(v vVar, LifecycleCameraRepository lifecycleCameraRepository) {
            this.f2873b = vVar;
            this.f2872a = lifecycleCameraRepository;
        }

        /* access modifiers changed from: package-private */
        public v a() {
            return this.f2873b;
        }

        @f0(m.a.ON_DESTROY)
        public void onDestroy(v vVar) {
            this.f2872a.l(vVar);
        }

        @f0(m.a.ON_START)
        public void onStart(v vVar) {
            this.f2872a.h(vVar);
        }

        @f0(m.a.ON_STOP)
        public void onStop(v vVar) {
            this.f2872a.i(vVar);
        }
    }

    @AutoValue
    static abstract class a {
        a() {
        }

        static a a(@NonNull v vVar, @NonNull f.b bVar) {
            return new a(vVar, bVar);
        }

        @NonNull
        public abstract f.b b();

        @NonNull
        public abstract v c();
    }

    LifecycleCameraRepository() {
    }

    private LifecycleCameraRepositoryObserver d(v vVar) {
        synchronized (this.f2868a) {
            for (LifecycleCameraRepositoryObserver next : this.f2870c.keySet()) {
                if (vVar.equals(next.a())) {
                    return next;
                }
            }
            return null;
        }
    }

    private boolean f(v vVar) {
        synchronized (this.f2868a) {
            LifecycleCameraRepositoryObserver d10 = d(vVar);
            if (d10 == null) {
                return false;
            }
            for (a aVar : this.f2870c.get(d10)) {
                if (!((LifecycleCamera) i.g(this.f2869b.get(aVar))).o().isEmpty()) {
                    return true;
                }
            }
            return false;
        }
    }

    private void g(LifecycleCamera lifecycleCamera) {
        Set set;
        synchronized (this.f2868a) {
            v n10 = lifecycleCamera.n();
            a a10 = a.a(n10, lifecycleCamera.d().x());
            LifecycleCameraRepositoryObserver d10 = d(n10);
            if (d10 != null) {
                set = this.f2870c.get(d10);
            } else {
                set = new HashSet();
            }
            set.add(a10);
            this.f2869b.put(a10, lifecycleCamera);
            if (d10 == null) {
                LifecycleCameraRepositoryObserver lifecycleCameraRepositoryObserver = new LifecycleCameraRepositoryObserver(n10, this);
                this.f2870c.put(lifecycleCameraRepositoryObserver, set);
                n10.getLifecycle().a(lifecycleCameraRepositoryObserver);
            }
        }
    }

    private void j(v vVar) {
        synchronized (this.f2868a) {
            LifecycleCameraRepositoryObserver d10 = d(vVar);
            if (d10 != null) {
                for (a aVar : this.f2870c.get(d10)) {
                    ((LifecycleCamera) i.g(this.f2869b.get(aVar))).q();
                }
            }
        }
    }

    private void m(v vVar) {
        synchronized (this.f2868a) {
            for (a aVar : this.f2870c.get(d(vVar))) {
                LifecycleCamera lifecycleCamera = this.f2869b.get(aVar);
                if (!((LifecycleCamera) i.g(lifecycleCamera)).o().isEmpty()) {
                    lifecycleCamera.s();
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void a(@NonNull LifecycleCamera lifecycleCamera, @Nullable x3 x3Var, @NonNull List<o> list, @NonNull Collection<p3> collection) {
        boolean z10;
        synchronized (this.f2868a) {
            if (!collection.isEmpty()) {
                z10 = true;
            } else {
                z10 = false;
            }
            i.a(z10);
            v n10 = lifecycleCamera.n();
            for (a aVar : this.f2870c.get(d(n10))) {
                LifecycleCamera lifecycleCamera2 = (LifecycleCamera) i.g(this.f2869b.get(aVar));
                if (!lifecycleCamera2.equals(lifecycleCamera)) {
                    if (!lifecycleCamera2.o().isEmpty()) {
                        throw new IllegalArgumentException("Multiple LifecycleCameras with use cases are registered to the same LifecycleOwner.");
                    }
                }
            }
            try {
                lifecycleCamera.d().K(x3Var);
                lifecycleCamera.d().J(list);
                lifecycleCamera.c(collection);
                if (n10.getLifecycle().b().isAtLeast(m.b.STARTED)) {
                    h(n10);
                }
            } catch (f.a e10) {
                throw new IllegalArgumentException(e10.getMessage());
            }
        }
    }

    /* access modifiers changed from: package-private */
    public LifecycleCamera b(@NonNull v vVar, @NonNull f fVar) {
        boolean z10;
        LifecycleCamera lifecycleCamera;
        synchronized (this.f2868a) {
            if (this.f2869b.get(a.a(vVar, fVar.x())) == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            i.b(z10, "LifecycleCamera already exists for the given LifecycleOwner and set of cameras");
            if (vVar.getLifecycle().b() != m.b.DESTROYED) {
                lifecycleCamera = new LifecycleCamera(vVar, fVar);
                if (fVar.z().isEmpty()) {
                    lifecycleCamera.q();
                }
                g(lifecycleCamera);
            } else {
                throw new IllegalArgumentException("Trying to create LifecycleCamera with destroyed lifecycle.");
            }
        }
        return lifecycleCamera;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public LifecycleCamera c(v vVar, f.b bVar) {
        LifecycleCamera lifecycleCamera;
        synchronized (this.f2868a) {
            lifecycleCamera = this.f2869b.get(a.a(vVar, bVar));
        }
        return lifecycleCamera;
    }

    /* access modifiers changed from: package-private */
    public Collection<LifecycleCamera> e() {
        Collection<LifecycleCamera> unmodifiableCollection;
        synchronized (this.f2868a) {
            unmodifiableCollection = Collections.unmodifiableCollection(this.f2869b.values());
        }
        return unmodifiableCollection;
    }

    /* access modifiers changed from: package-private */
    public void h(v vVar) {
        synchronized (this.f2868a) {
            if (f(vVar)) {
                if (this.f2871d.isEmpty()) {
                    this.f2871d.push(vVar);
                } else {
                    v peek = this.f2871d.peek();
                    if (!vVar.equals(peek)) {
                        j(peek);
                        this.f2871d.remove(vVar);
                        this.f2871d.push(vVar);
                    }
                }
                m(vVar);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void i(v vVar) {
        synchronized (this.f2868a) {
            this.f2871d.remove(vVar);
            j(vVar);
            if (!this.f2871d.isEmpty()) {
                m(this.f2871d.peek());
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void k() {
        synchronized (this.f2868a) {
            for (a aVar : this.f2869b.keySet()) {
                LifecycleCamera lifecycleCamera = this.f2869b.get(aVar);
                lifecycleCamera.r();
                i(lifecycleCamera.n());
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void l(v vVar) {
        synchronized (this.f2868a) {
            LifecycleCameraRepositoryObserver d10 = d(vVar);
            if (d10 != null) {
                i(vVar);
                for (a remove : this.f2870c.get(d10)) {
                    this.f2869b.remove(remove);
                }
                this.f2870c.remove(d10);
                d10.a().getLifecycle().d(d10);
            }
        }
    }
}
