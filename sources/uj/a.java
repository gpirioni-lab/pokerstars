package uj;

import java.util.ArrayList;
import lk.e;
import lk.h;
import zj.b;

public final class a implements b, yj.a {

    /* renamed from: a  reason: collision with root package name */
    h<b> f40078a;

    /* renamed from: b  reason: collision with root package name */
    volatile boolean f40079b;

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0021, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean a(uj.b r3) {
        /*
            r2 = this;
            java.lang.String r0 = "Disposable item is null"
            zj.b.d(r3, r0)
            boolean r0 = r2.f40079b
            r1 = 0
            if (r0 == 0) goto L_0x000b
            return r1
        L_0x000b:
            monitor-enter(r2)
            boolean r0 = r2.f40079b     // Catch:{ all -> 0x0022 }
            if (r0 == 0) goto L_0x0012
            monitor-exit(r2)     // Catch:{ all -> 0x0022 }
            return r1
        L_0x0012:
            lk.h<uj.b> r0 = r2.f40078a     // Catch:{ all -> 0x0022 }
            if (r0 == 0) goto L_0x0020
            boolean r3 = r0.e(r3)     // Catch:{ all -> 0x0022 }
            if (r3 != 0) goto L_0x001d
            goto L_0x0020
        L_0x001d:
            monitor-exit(r2)     // Catch:{ all -> 0x0022 }
            r3 = 1
            return r3
        L_0x0020:
            monitor-exit(r2)     // Catch:{ all -> 0x0022 }
            return r1
        L_0x0022:
            r3 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x0022 }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: uj.a.a(uj.b):boolean");
    }

    public boolean b(b bVar) {
        b.d(bVar, "d is null");
        if (!this.f40079b) {
            synchronized (this) {
                if (!this.f40079b) {
                    h<b> hVar = this.f40078a;
                    if (hVar == null) {
                        hVar = new h<>();
                        this.f40078a = hVar;
                    }
                    hVar.a(bVar);
                    return true;
                }
            }
        }
        bVar.dispose();
        return false;
    }

    public boolean c(b bVar) {
        if (!a(bVar)) {
            return false;
        }
        bVar.dispose();
        return true;
    }

    /* access modifiers changed from: package-private */
    public void d(h<b> hVar) {
        if (hVar != null) {
            ArrayList arrayList = null;
            for (Object obj : hVar.b()) {
                if (obj instanceof b) {
                    try {
                        ((b) obj).dispose();
                    } catch (Throwable th2) {
                        vj.b.b(th2);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(th2);
                    }
                }
            }
            if (arrayList == null) {
                return;
            }
            if (arrayList.size() == 1) {
                throw e.c((Throwable) arrayList.get(0));
            }
            throw new vj.a((Iterable<? extends Throwable>) arrayList);
        }
    }

    public void dispose() {
        if (!this.f40079b) {
            synchronized (this) {
                if (!this.f40079b) {
                    this.f40079b = true;
                    h<b> hVar = this.f40078a;
                    this.f40078a = null;
                    d(hVar);
                }
            }
        }
    }

    public boolean isDisposed() {
        return this.f40079b;
    }
}
