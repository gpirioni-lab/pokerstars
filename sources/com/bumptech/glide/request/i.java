package com.bumptech.glide.request;

import androidx.annotation.Nullable;
import com.bumptech.glide.request.d;

public class i implements d, c {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final d f8960a;

    /* renamed from: b  reason: collision with root package name */
    private final Object f8961b;

    /* renamed from: c  reason: collision with root package name */
    private volatile c f8962c;

    /* renamed from: d  reason: collision with root package name */
    private volatile c f8963d;

    /* renamed from: e  reason: collision with root package name */
    private d.a f8964e;

    /* renamed from: f  reason: collision with root package name */
    private d.a f8965f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f8966g;

    public i(Object obj, @Nullable d dVar) {
        d.a aVar = d.a.CLEARED;
        this.f8964e = aVar;
        this.f8965f = aVar;
        this.f8961b = obj;
        this.f8960a = dVar;
    }

    private boolean k() {
        boolean z10;
        synchronized (this.f8961b) {
            d.a aVar = this.f8964e;
            d.a aVar2 = d.a.SUCCESS;
            if (aVar != aVar2) {
                if (this.f8965f != aVar2) {
                    z10 = false;
                }
            }
            z10 = true;
        }
        return z10;
    }

    private boolean l() {
        d dVar = this.f8960a;
        return dVar == null || dVar.j(this);
    }

    private boolean m() {
        d dVar = this.f8960a;
        return dVar == null || dVar.b(this);
    }

    private boolean n() {
        d dVar = this.f8960a;
        return dVar == null || dVar.c(this);
    }

    private boolean o() {
        d dVar = this.f8960a;
        return dVar != null && dVar.a();
    }

    public boolean a() {
        boolean z10;
        synchronized (this.f8961b) {
            if (!o()) {
                if (!k()) {
                    z10 = false;
                }
            }
            z10 = true;
        }
        return z10;
    }

    public boolean b(c cVar) {
        boolean z10;
        synchronized (this.f8961b) {
            if (!m() || !cVar.equals(this.f8962c) || k()) {
                z10 = false;
            } else {
                z10 = true;
            }
        }
        return z10;
    }

    public boolean c(c cVar) {
        boolean z10;
        synchronized (this.f8961b) {
            if (!n() || (!cVar.equals(this.f8962c) && this.f8964e == d.a.SUCCESS)) {
                z10 = false;
            } else {
                z10 = true;
            }
        }
        return z10;
    }

    public void clear() {
        synchronized (this.f8961b) {
            this.f8966g = false;
            d.a aVar = d.a.CLEARED;
            this.f8964e = aVar;
            this.f8965f = aVar;
            this.f8963d.clear();
            this.f8962c.clear();
        }
    }

    public boolean d() {
        boolean z10;
        synchronized (this.f8961b) {
            if (this.f8964e == d.a.CLEARED) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x001d, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void e(com.bumptech.glide.request.c r3) {
        /*
            r2 = this;
            java.lang.Object r0 = r2.f8961b
            monitor-enter(r0)
            com.bumptech.glide.request.c r1 = r2.f8962c     // Catch:{ all -> 0x001e }
            boolean r3 = r3.equals(r1)     // Catch:{ all -> 0x001e }
            if (r3 != 0) goto L_0x0011
            com.bumptech.glide.request.d$a r3 = com.bumptech.glide.request.d.a.FAILED     // Catch:{ all -> 0x001e }
            r2.f8965f = r3     // Catch:{ all -> 0x001e }
            monitor-exit(r0)     // Catch:{ all -> 0x001e }
            return
        L_0x0011:
            com.bumptech.glide.request.d$a r3 = com.bumptech.glide.request.d.a.FAILED     // Catch:{ all -> 0x001e }
            r2.f8964e = r3     // Catch:{ all -> 0x001e }
            com.bumptech.glide.request.d r3 = r2.f8960a     // Catch:{ all -> 0x001e }
            if (r3 == 0) goto L_0x001c
            r3.e(r2)     // Catch:{ all -> 0x001e }
        L_0x001c:
            monitor-exit(r0)     // Catch:{ all -> 0x001e }
            return
        L_0x001e:
            r3 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x001e }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.i.e(com.bumptech.glide.request.c):void");
    }

    public boolean f() {
        boolean z10;
        synchronized (this.f8961b) {
            if (this.f8964e == d.a.SUCCESS) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x002d A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean g(com.bumptech.glide.request.c r4) {
        /*
            r3 = this;
            boolean r0 = r4 instanceof com.bumptech.glide.request.i
            r1 = 0
            if (r0 == 0) goto L_0x002e
            com.bumptech.glide.request.i r4 = (com.bumptech.glide.request.i) r4
            com.bumptech.glide.request.c r0 = r3.f8962c
            if (r0 != 0) goto L_0x0010
            com.bumptech.glide.request.c r0 = r4.f8962c
            if (r0 != 0) goto L_0x002e
            goto L_0x001a
        L_0x0010:
            com.bumptech.glide.request.c r0 = r3.f8962c
            com.bumptech.glide.request.c r2 = r4.f8962c
            boolean r0 = r0.g(r2)
            if (r0 == 0) goto L_0x002e
        L_0x001a:
            com.bumptech.glide.request.c r0 = r3.f8963d
            if (r0 != 0) goto L_0x0023
            com.bumptech.glide.request.c r4 = r4.f8963d
            if (r4 != 0) goto L_0x002e
            goto L_0x002d
        L_0x0023:
            com.bumptech.glide.request.c r0 = r3.f8963d
            com.bumptech.glide.request.c r4 = r4.f8963d
            boolean r4 = r0.g(r4)
            if (r4 == 0) goto L_0x002e
        L_0x002d:
            r1 = 1
        L_0x002e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.i.g(com.bumptech.glide.request.c):boolean");
    }

    public void h() {
        d.a aVar;
        d.a aVar2;
        synchronized (this.f8961b) {
            this.f8966g = true;
            try {
                if (!(this.f8964e == d.a.SUCCESS || this.f8965f == (aVar2 = d.a.RUNNING))) {
                    this.f8965f = aVar2;
                    this.f8963d.h();
                }
                if (this.f8966g && this.f8964e != (aVar = d.a.RUNNING)) {
                    this.f8964e = aVar;
                    this.f8962c.h();
                }
            } finally {
                this.f8966g = false;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x002a, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void i(com.bumptech.glide.request.c r3) {
        /*
            r2 = this;
            java.lang.Object r0 = r2.f8961b
            monitor-enter(r0)
            com.bumptech.glide.request.c r1 = r2.f8963d     // Catch:{ all -> 0x002b }
            boolean r3 = r3.equals(r1)     // Catch:{ all -> 0x002b }
            if (r3 == 0) goto L_0x0011
            com.bumptech.glide.request.d$a r3 = com.bumptech.glide.request.d.a.SUCCESS     // Catch:{ all -> 0x002b }
            r2.f8965f = r3     // Catch:{ all -> 0x002b }
            monitor-exit(r0)     // Catch:{ all -> 0x002b }
            return
        L_0x0011:
            com.bumptech.glide.request.d$a r3 = com.bumptech.glide.request.d.a.SUCCESS     // Catch:{ all -> 0x002b }
            r2.f8964e = r3     // Catch:{ all -> 0x002b }
            com.bumptech.glide.request.d r3 = r2.f8960a     // Catch:{ all -> 0x002b }
            if (r3 == 0) goto L_0x001c
            r3.i(r2)     // Catch:{ all -> 0x002b }
        L_0x001c:
            com.bumptech.glide.request.d$a r3 = r2.f8965f     // Catch:{ all -> 0x002b }
            boolean r3 = r3.isComplete()     // Catch:{ all -> 0x002b }
            if (r3 != 0) goto L_0x0029
            com.bumptech.glide.request.c r3 = r2.f8963d     // Catch:{ all -> 0x002b }
            r3.clear()     // Catch:{ all -> 0x002b }
        L_0x0029:
            monitor-exit(r0)     // Catch:{ all -> 0x002b }
            return
        L_0x002b:
            r3 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x002b }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.i.i(com.bumptech.glide.request.c):void");
    }

    public boolean isRunning() {
        boolean z10;
        synchronized (this.f8961b) {
            if (this.f8964e == d.a.RUNNING) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    public boolean j(c cVar) {
        boolean z10;
        synchronized (this.f8961b) {
            if (!l() || !cVar.equals(this.f8962c) || this.f8964e == d.a.PAUSED) {
                z10 = false;
            } else {
                z10 = true;
            }
        }
        return z10;
    }

    public void p(c cVar, c cVar2) {
        this.f8962c = cVar;
        this.f8963d = cVar2;
    }

    public void pause() {
        synchronized (this.f8961b) {
            if (!this.f8965f.isComplete()) {
                this.f8965f = d.a.PAUSED;
                this.f8963d.pause();
            }
            if (!this.f8964e.isComplete()) {
                this.f8964e = d.a.PAUSED;
                this.f8962c.pause();
            }
        }
    }
}
