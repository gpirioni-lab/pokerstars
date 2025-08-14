package yj;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import lk.e;
import uj.b;
import vj.a;

public final class d implements b, a {

    /* renamed from: a  reason: collision with root package name */
    List<b> f40834a;

    /* renamed from: b  reason: collision with root package name */
    volatile boolean f40835b;

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0021, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean a(uj.b r3) {
        /*
            r2 = this;
            java.lang.String r0 = "Disposable item is null"
            zj.b.d(r3, r0)
            boolean r0 = r2.f40835b
            r1 = 0
            if (r0 == 0) goto L_0x000b
            return r1
        L_0x000b:
            monitor-enter(r2)
            boolean r0 = r2.f40835b     // Catch:{ all -> 0x0022 }
            if (r0 == 0) goto L_0x0012
            monitor-exit(r2)     // Catch:{ all -> 0x0022 }
            return r1
        L_0x0012:
            java.util.List<uj.b> r0 = r2.f40834a     // Catch:{ all -> 0x0022 }
            if (r0 == 0) goto L_0x0020
            boolean r3 = r0.remove(r3)     // Catch:{ all -> 0x0022 }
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
        throw new UnsupportedOperationException("Method not decompiled: yj.d.a(uj.b):boolean");
    }

    public boolean b(b bVar) {
        zj.b.d(bVar, "d is null");
        if (!this.f40835b) {
            synchronized (this) {
                if (!this.f40835b) {
                    List list = this.f40834a;
                    if (list == null) {
                        list = new LinkedList();
                        this.f40834a = list;
                    }
                    list.add(bVar);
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
    public void d(List<b> list) {
        if (list != null) {
            ArrayList arrayList = null;
            for (b dispose : list) {
                try {
                    dispose.dispose();
                } catch (Throwable th2) {
                    vj.b.b(th2);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th2);
                }
            }
            if (arrayList == null) {
                return;
            }
            if (arrayList.size() == 1) {
                throw e.c((Throwable) arrayList.get(0));
            }
            throw new a((Iterable<? extends Throwable>) arrayList);
        }
    }

    public void dispose() {
        if (!this.f40835b) {
            synchronized (this) {
                if (!this.f40835b) {
                    this.f40835b = true;
                    List<b> list = this.f40834a;
                    this.f40834a = null;
                    d(list);
                }
            }
        }
    }

    public boolean isDisposed() {
        return this.f40835b;
    }
}
