package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraDevice;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

@RequiresApi
class w1 {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    final Executor f2065a;

    /* renamed from: b  reason: collision with root package name */
    final Object f2066b = new Object();

    /* renamed from: c  reason: collision with root package name */
    final Set<r2> f2067c = new LinkedHashSet();

    /* renamed from: d  reason: collision with root package name */
    final Set<r2> f2068d = new LinkedHashSet();

    /* renamed from: e  reason: collision with root package name */
    final Set<r2> f2069e = new LinkedHashSet();

    /* renamed from: f  reason: collision with root package name */
    private final CameraDevice.StateCallback f2070f = new a();

    class a extends CameraDevice.StateCallback {
        a() {
        }

        private void b() {
            List<r2> g10;
            synchronized (w1.this.f2066b) {
                g10 = w1.this.g();
                w1.this.f2069e.clear();
                w1.this.f2067c.clear();
                w1.this.f2068d.clear();
            }
            for (r2 d10 : g10) {
                d10.d();
            }
        }

        private void c() {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            synchronized (w1.this.f2066b) {
                linkedHashSet.addAll(w1.this.f2069e);
                linkedHashSet.addAll(w1.this.f2067c);
            }
            w1.this.f2065a.execute(new v1(linkedHashSet));
        }

        public void onClosed(@NonNull CameraDevice cameraDevice) {
            b();
        }

        public void onDisconnected(@NonNull CameraDevice cameraDevice) {
            c();
            b();
        }

        public void onError(@NonNull CameraDevice cameraDevice, int i10) {
            c();
            b();
        }

        public void onOpened(@NonNull CameraDevice cameraDevice) {
        }
    }

    w1(@NonNull Executor executor) {
        this.f2065a = executor;
    }

    private void a(@NonNull r2 r2Var) {
        r2 next;
        Iterator<r2> it = g().iterator();
        while (it.hasNext() && (next = it.next()) != r2Var) {
            next.d();
        }
    }

    /* access modifiers changed from: package-private */
    public static void b(@NonNull Set<r2> set) {
        for (r2 next : set) {
            next.c().p(next);
        }
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public CameraDevice.StateCallback c() {
        return this.f2070f;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public List<r2> d() {
        ArrayList arrayList;
        synchronized (this.f2066b) {
            arrayList = new ArrayList(this.f2067c);
        }
        return arrayList;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public List<r2> e() {
        ArrayList arrayList;
        synchronized (this.f2066b) {
            arrayList = new ArrayList(this.f2068d);
        }
        return arrayList;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public List<r2> f() {
        ArrayList arrayList;
        synchronized (this.f2066b) {
            arrayList = new ArrayList(this.f2069e);
        }
        return arrayList;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public List<r2> g() {
        ArrayList arrayList;
        synchronized (this.f2066b) {
            arrayList = new ArrayList();
            arrayList.addAll(d());
            arrayList.addAll(f());
        }
        return arrayList;
    }

    /* access modifiers changed from: package-private */
    public void h(@NonNull r2 r2Var) {
        synchronized (this.f2066b) {
            this.f2067c.remove(r2Var);
            this.f2068d.remove(r2Var);
        }
    }

    /* access modifiers changed from: package-private */
    public void i(@NonNull r2 r2Var) {
        synchronized (this.f2066b) {
            this.f2068d.add(r2Var);
        }
    }

    /* access modifiers changed from: package-private */
    public void j(@NonNull r2 r2Var) {
        a(r2Var);
        synchronized (this.f2066b) {
            this.f2069e.remove(r2Var);
        }
    }

    /* access modifiers changed from: package-private */
    public void k(@NonNull r2 r2Var) {
        synchronized (this.f2066b) {
            this.f2067c.add(r2Var);
            this.f2069e.remove(r2Var);
        }
        a(r2Var);
    }

    /* access modifiers changed from: package-private */
    public void l(@NonNull r2 r2Var) {
        synchronized (this.f2066b) {
            this.f2069e.add(r2Var);
        }
    }
}
