package androidx.camera.lifecycle;

import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.z;
import androidx.camera.core.l;
import androidx.camera.core.n;
import androidx.camera.core.p3;
import androidx.camera.core.t;
import androidx.lifecycle.f0;
import androidx.lifecycle.m;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import v0.f;

@RequiresApi
final class LifecycleCamera implements u, l {

    /* renamed from: a  reason: collision with root package name */
    private final Object f2862a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private final v f2863b;

    /* renamed from: c  reason: collision with root package name */
    private final f f2864c;

    /* renamed from: d  reason: collision with root package name */
    private volatile boolean f2865d = false;

    /* renamed from: e  reason: collision with root package name */
    private boolean f2866e = false;

    /* renamed from: f  reason: collision with root package name */
    private boolean f2867f = false;

    LifecycleCamera(v vVar, f fVar) {
        this.f2863b = vVar;
        this.f2864c = fVar;
        if (vVar.getLifecycle().b().isAtLeast(m.b.STARTED)) {
            fVar.n();
        } else {
            fVar.v();
        }
        vVar.getLifecycle().a(this);
    }

    @NonNull
    public t a() {
        return this.f2864c.a();
    }

    @NonNull
    public n b() {
        return this.f2864c.b();
    }

    /* access modifiers changed from: package-private */
    public void c(Collection<p3> collection) throws f.a {
        synchronized (this.f2862a) {
            this.f2864c.k(collection);
        }
    }

    public f d() {
        return this.f2864c;
    }

    public void l(@Nullable z zVar) {
        this.f2864c.l(zVar);
    }

    public v n() {
        v vVar;
        synchronized (this.f2862a) {
            vVar = this.f2863b;
        }
        return vVar;
    }

    @NonNull
    public List<p3> o() {
        List<p3> unmodifiableList;
        synchronized (this.f2862a) {
            unmodifiableList = Collections.unmodifiableList(this.f2864c.z());
        }
        return unmodifiableList;
    }

    @f0(m.a.ON_DESTROY)
    public void onDestroy(v vVar) {
        synchronized (this.f2862a) {
            f fVar = this.f2864c;
            fVar.H(fVar.z());
        }
    }

    @f0(m.a.ON_PAUSE)
    public void onPause(v vVar) {
        if (Build.VERSION.SDK_INT >= 24) {
            this.f2864c.g(false);
        }
    }

    @f0(m.a.ON_RESUME)
    public void onResume(v vVar) {
        if (Build.VERSION.SDK_INT >= 24) {
            this.f2864c.g(true);
        }
    }

    @f0(m.a.ON_START)
    public void onStart(v vVar) {
        synchronized (this.f2862a) {
            if (!this.f2866e && !this.f2867f) {
                this.f2864c.n();
                this.f2865d = true;
            }
        }
    }

    @f0(m.a.ON_STOP)
    public void onStop(v vVar) {
        synchronized (this.f2862a) {
            if (!this.f2866e && !this.f2867f) {
                this.f2864c.v();
                this.f2865d = false;
            }
        }
    }

    public boolean p(@NonNull p3 p3Var) {
        boolean contains;
        synchronized (this.f2862a) {
            contains = this.f2864c.z().contains(p3Var);
        }
        return contains;
    }

    public void q() {
        synchronized (this.f2862a) {
            if (!this.f2866e) {
                onStop(this.f2863b);
                this.f2866e = true;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void r() {
        synchronized (this.f2862a) {
            f fVar = this.f2864c;
            fVar.H(fVar.z());
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0024, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void s() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f2862a
            monitor-enter(r0)
            boolean r1 = r3.f2866e     // Catch:{ all -> 0x0025 }
            if (r1 != 0) goto L_0x0009
            monitor-exit(r0)     // Catch:{ all -> 0x0025 }
            return
        L_0x0009:
            r1 = 0
            r3.f2866e = r1     // Catch:{ all -> 0x0025 }
            androidx.lifecycle.v r1 = r3.f2863b     // Catch:{ all -> 0x0025 }
            androidx.lifecycle.m r1 = r1.getLifecycle()     // Catch:{ all -> 0x0025 }
            androidx.lifecycle.m$b r1 = r1.b()     // Catch:{ all -> 0x0025 }
            androidx.lifecycle.m$b r2 = androidx.lifecycle.m.b.STARTED     // Catch:{ all -> 0x0025 }
            boolean r1 = r1.isAtLeast(r2)     // Catch:{ all -> 0x0025 }
            if (r1 == 0) goto L_0x0023
            androidx.lifecycle.v r1 = r3.f2863b     // Catch:{ all -> 0x0025 }
            r3.onStart(r1)     // Catch:{ all -> 0x0025 }
        L_0x0023:
            monitor-exit(r0)     // Catch:{ all -> 0x0025 }
            return
        L_0x0025:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0025 }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.lifecycle.LifecycleCamera.s():void");
    }
}
