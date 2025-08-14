package com.bumptech.glide.request;

import androidx.annotation.Nullable;
import com.bumptech.glide.request.d;

public final class b implements d, c {

    /* renamed from: a  reason: collision with root package name */
    private final Object f8928a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final d f8929b;

    /* renamed from: c  reason: collision with root package name */
    private volatile c f8930c;

    /* renamed from: d  reason: collision with root package name */
    private volatile c f8931d;

    /* renamed from: e  reason: collision with root package name */
    private d.a f8932e;

    /* renamed from: f  reason: collision with root package name */
    private d.a f8933f;

    public b(Object obj, @Nullable d dVar) {
        d.a aVar = d.a.CLEARED;
        this.f8932e = aVar;
        this.f8933f = aVar;
        this.f8928a = obj;
        this.f8929b = dVar;
    }

    private boolean k(c cVar) {
        if (cVar.equals(this.f8930c) || (this.f8932e == d.a.FAILED && cVar.equals(this.f8931d))) {
            return true;
        }
        return false;
    }

    private boolean l() {
        d dVar = this.f8929b;
        return dVar == null || dVar.j(this);
    }

    private boolean m() {
        d dVar = this.f8929b;
        return dVar == null || dVar.b(this);
    }

    private boolean n() {
        d dVar = this.f8929b;
        return dVar == null || dVar.c(this);
    }

    private boolean o() {
        d dVar = this.f8929b;
        return dVar != null && dVar.a();
    }

    public boolean a() {
        boolean z10;
        synchronized (this.f8928a) {
            if (!o()) {
                if (!f()) {
                    z10 = false;
                }
            }
            z10 = true;
        }
        return z10;
    }

    public boolean b(c cVar) {
        boolean z10;
        synchronized (this.f8928a) {
            if (!m() || !k(cVar)) {
                z10 = false;
            } else {
                z10 = true;
            }
        }
        return z10;
    }

    public boolean c(c cVar) {
        boolean z10;
        synchronized (this.f8928a) {
            if (!n() || !k(cVar)) {
                z10 = false;
            } else {
                z10 = true;
            }
        }
        return z10;
    }

    public void clear() {
        synchronized (this.f8928a) {
            d.a aVar = d.a.CLEARED;
            this.f8932e = aVar;
            this.f8930c.clear();
            if (this.f8933f != aVar) {
                this.f8933f = aVar;
                this.f8931d.clear();
            }
        }
    }

    public boolean d() {
        boolean z10;
        synchronized (this.f8928a) {
            d.a aVar = this.f8932e;
            d.a aVar2 = d.a.CLEARED;
            if (aVar == aVar2 && this.f8933f == aVar2) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x002a, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x001d, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void e(com.bumptech.glide.request.c r3) {
        /*
            r2 = this;
            java.lang.Object r0 = r2.f8928a
            monitor-enter(r0)
            com.bumptech.glide.request.c r1 = r2.f8931d     // Catch:{ all -> 0x002b }
            boolean r3 = r3.equals(r1)     // Catch:{ all -> 0x002b }
            if (r3 != 0) goto L_0x001e
            com.bumptech.glide.request.d$a r3 = com.bumptech.glide.request.d.a.FAILED     // Catch:{ all -> 0x002b }
            r2.f8932e = r3     // Catch:{ all -> 0x002b }
            com.bumptech.glide.request.d$a r3 = r2.f8933f     // Catch:{ all -> 0x002b }
            com.bumptech.glide.request.d$a r1 = com.bumptech.glide.request.d.a.RUNNING     // Catch:{ all -> 0x002b }
            if (r3 == r1) goto L_0x001c
            r2.f8933f = r1     // Catch:{ all -> 0x002b }
            com.bumptech.glide.request.c r3 = r2.f8931d     // Catch:{ all -> 0x002b }
            r3.h()     // Catch:{ all -> 0x002b }
        L_0x001c:
            monitor-exit(r0)     // Catch:{ all -> 0x002b }
            return
        L_0x001e:
            com.bumptech.glide.request.d$a r3 = com.bumptech.glide.request.d.a.FAILED     // Catch:{ all -> 0x002b }
            r2.f8933f = r3     // Catch:{ all -> 0x002b }
            com.bumptech.glide.request.d r3 = r2.f8929b     // Catch:{ all -> 0x002b }
            if (r3 == 0) goto L_0x0029
            r3.e(r2)     // Catch:{ all -> 0x002b }
        L_0x0029:
            monitor-exit(r0)     // Catch:{ all -> 0x002b }
            return
        L_0x002b:
            r3 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x002b }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.b.e(com.bumptech.glide.request.c):void");
    }

    public boolean f() {
        boolean z10;
        synchronized (this.f8928a) {
            d.a aVar = this.f8932e;
            d.a aVar2 = d.a.SUCCESS;
            if (aVar != aVar2) {
                if (this.f8933f != aVar2) {
                    z10 = false;
                }
            }
            z10 = true;
        }
        return z10;
    }

    public boolean g(c cVar) {
        if (!(cVar instanceof b)) {
            return false;
        }
        b bVar = (b) cVar;
        if (!this.f8930c.g(bVar.f8930c) || !this.f8931d.g(bVar.f8931d)) {
            return false;
        }
        return true;
    }

    public void h() {
        synchronized (this.f8928a) {
            d.a aVar = this.f8932e;
            d.a aVar2 = d.a.RUNNING;
            if (aVar != aVar2) {
                this.f8932e = aVar2;
                this.f8930c.h();
            }
        }
    }

    public void i(c cVar) {
        synchronized (this.f8928a) {
            if (cVar.equals(this.f8930c)) {
                this.f8932e = d.a.SUCCESS;
            } else if (cVar.equals(this.f8931d)) {
                this.f8933f = d.a.SUCCESS;
            }
            d dVar = this.f8929b;
            if (dVar != null) {
                dVar.i(this);
            }
        }
    }

    public boolean isRunning() {
        boolean z10;
        synchronized (this.f8928a) {
            d.a aVar = this.f8932e;
            d.a aVar2 = d.a.RUNNING;
            if (aVar != aVar2) {
                if (this.f8933f != aVar2) {
                    z10 = false;
                }
            }
            z10 = true;
        }
        return z10;
    }

    public boolean j(c cVar) {
        boolean z10;
        synchronized (this.f8928a) {
            if (!l() || !k(cVar)) {
                z10 = false;
            } else {
                z10 = true;
            }
        }
        return z10;
    }

    public void p(c cVar, c cVar2) {
        this.f8930c = cVar;
        this.f8931d = cVar2;
    }

    public void pause() {
        synchronized (this.f8928a) {
            d.a aVar = this.f8932e;
            d.a aVar2 = d.a.RUNNING;
            if (aVar == aVar2) {
                this.f8932e = d.a.PAUSED;
                this.f8930c.pause();
            }
            if (this.f8933f == aVar2) {
                this.f8933f = d.a.PAUSED;
                this.f8931d.pause();
            }
        }
    }
}
