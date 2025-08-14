package androidx.camera.core;

import android.media.ImageReader;
import android.util.LongSparseArray;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.n;
import androidx.camera.core.impl.p1;
import androidx.camera.core.impl.w;
import androidx.camera.core.m0;
import androidx.core.util.i;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import v0.c;

@RequiresApi
public class h2 implements p1, m0.a {

    /* renamed from: a  reason: collision with root package name */
    private final Object f2210a;

    /* renamed from: b  reason: collision with root package name */
    private n f2211b;

    /* renamed from: c  reason: collision with root package name */
    private int f2212c;

    /* renamed from: d  reason: collision with root package name */
    private p1.a f2213d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f2214e;

    /* renamed from: f  reason: collision with root package name */
    private final p1 f2215f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    p1.a f2216g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private Executor f2217h;

    /* renamed from: i  reason: collision with root package name */
    private final LongSparseArray<s1> f2218i;

    /* renamed from: j  reason: collision with root package name */
    private final LongSparseArray<v1> f2219j;

    /* renamed from: k  reason: collision with root package name */
    private int f2220k;

    /* renamed from: l  reason: collision with root package name */
    private final List<v1> f2221l;

    /* renamed from: m  reason: collision with root package name */
    private final List<v1> f2222m;

    class a extends n {
        a() {
        }

        public void b(@NonNull w wVar) {
            super.b(wVar);
            h2.this.s(wVar);
        }
    }

    public h2(int i10, int i11, int i12, int i13) {
        this(j(i10, i11, i12, i13));
    }

    private static p1 j(int i10, int i11, int i12, int i13) {
        return new d(ImageReader.newInstance(i10, i11, i12, i13));
    }

    private void k(v1 v1Var) {
        synchronized (this.f2210a) {
            int indexOf = this.f2221l.indexOf(v1Var);
            if (indexOf >= 0) {
                this.f2221l.remove(indexOf);
                int i10 = this.f2220k;
                if (indexOf <= i10) {
                    this.f2220k = i10 - 1;
                }
            }
            this.f2222m.remove(v1Var);
            if (this.f2212c > 0) {
                n(this.f2215f);
            }
        }
    }

    private void l(b3 b3Var) {
        p1.a aVar;
        Executor executor;
        synchronized (this.f2210a) {
            aVar = null;
            if (this.f2221l.size() < e()) {
                b3Var.a(this);
                this.f2221l.add(b3Var);
                aVar = this.f2216g;
                executor = this.f2217h;
            } else {
                e2.a("TAG", "Maximum image number reached.");
                b3Var.close();
                executor = null;
            }
        }
        if (aVar == null) {
            return;
        }
        if (executor != null) {
            executor.execute(new g2(this, aVar));
        } else {
            aVar.a(this);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o(p1.a aVar) {
        aVar.a(this);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p(p1 p1Var) {
        synchronized (this.f2210a) {
            this.f2212c++;
        }
        n(p1Var);
    }

    private void q() {
        synchronized (this.f2210a) {
            for (int size = this.f2218i.size() - 1; size >= 0; size--) {
                s1 valueAt = this.f2218i.valueAt(size);
                long timestamp = valueAt.getTimestamp();
                v1 v1Var = this.f2219j.get(timestamp);
                if (v1Var != null) {
                    this.f2219j.remove(timestamp);
                    this.f2218i.removeAt(size);
                    l(new b3(v1Var, valueAt));
                }
            }
            r();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x008b, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x008d, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void r() {
        /*
            r10 = this;
            java.lang.Object r0 = r10.f2210a
            monitor-enter(r0)
            android.util.LongSparseArray<androidx.camera.core.v1> r1 = r10.f2219j     // Catch:{ all -> 0x008e }
            int r1 = r1.size()     // Catch:{ all -> 0x008e }
            if (r1 == 0) goto L_0x008c
            android.util.LongSparseArray<androidx.camera.core.s1> r1 = r10.f2218i     // Catch:{ all -> 0x008e }
            int r1 = r1.size()     // Catch:{ all -> 0x008e }
            if (r1 != 0) goto L_0x0015
            goto L_0x008c
        L_0x0015:
            android.util.LongSparseArray<androidx.camera.core.v1> r1 = r10.f2219j     // Catch:{ all -> 0x008e }
            r2 = 0
            long r3 = r1.keyAt(r2)     // Catch:{ all -> 0x008e }
            java.lang.Long r1 = java.lang.Long.valueOf(r3)     // Catch:{ all -> 0x008e }
            android.util.LongSparseArray<androidx.camera.core.s1> r3 = r10.f2218i     // Catch:{ all -> 0x008e }
            long r3 = r3.keyAt(r2)     // Catch:{ all -> 0x008e }
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch:{ all -> 0x008e }
            boolean r4 = r3.equals(r1)     // Catch:{ all -> 0x008e }
            r5 = 1
            if (r4 != 0) goto L_0x0032
            r2 = 1
        L_0x0032:
            androidx.core.util.i.a(r2)     // Catch:{ all -> 0x008e }
            long r6 = r3.longValue()     // Catch:{ all -> 0x008e }
            long r8 = r1.longValue()     // Catch:{ all -> 0x008e }
            int r2 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r2 <= 0) goto L_0x006b
            android.util.LongSparseArray<androidx.camera.core.v1> r1 = r10.f2219j     // Catch:{ all -> 0x008e }
            int r1 = r1.size()     // Catch:{ all -> 0x008e }
            int r1 = r1 - r5
        L_0x0048:
            if (r1 < 0) goto L_0x008a
            android.util.LongSparseArray<androidx.camera.core.v1> r2 = r10.f2219j     // Catch:{ all -> 0x008e }
            long r4 = r2.keyAt(r1)     // Catch:{ all -> 0x008e }
            long r6 = r3.longValue()     // Catch:{ all -> 0x008e }
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 >= 0) goto L_0x0068
            android.util.LongSparseArray<androidx.camera.core.v1> r2 = r10.f2219j     // Catch:{ all -> 0x008e }
            java.lang.Object r2 = r2.valueAt(r1)     // Catch:{ all -> 0x008e }
            androidx.camera.core.v1 r2 = (androidx.camera.core.v1) r2     // Catch:{ all -> 0x008e }
            r2.close()     // Catch:{ all -> 0x008e }
            android.util.LongSparseArray<androidx.camera.core.v1> r2 = r10.f2219j     // Catch:{ all -> 0x008e }
            r2.removeAt(r1)     // Catch:{ all -> 0x008e }
        L_0x0068:
            int r1 = r1 + -1
            goto L_0x0048
        L_0x006b:
            android.util.LongSparseArray<androidx.camera.core.s1> r2 = r10.f2218i     // Catch:{ all -> 0x008e }
            int r2 = r2.size()     // Catch:{ all -> 0x008e }
            int r2 = r2 - r5
        L_0x0072:
            if (r2 < 0) goto L_0x008a
            android.util.LongSparseArray<androidx.camera.core.s1> r3 = r10.f2218i     // Catch:{ all -> 0x008e }
            long r3 = r3.keyAt(r2)     // Catch:{ all -> 0x008e }
            long r5 = r1.longValue()     // Catch:{ all -> 0x008e }
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 >= 0) goto L_0x0087
            android.util.LongSparseArray<androidx.camera.core.s1> r3 = r10.f2218i     // Catch:{ all -> 0x008e }
            r3.removeAt(r2)     // Catch:{ all -> 0x008e }
        L_0x0087:
            int r2 = r2 + -1
            goto L_0x0072
        L_0x008a:
            monitor-exit(r0)     // Catch:{ all -> 0x008e }
            return
        L_0x008c:
            monitor-exit(r0)     // Catch:{ all -> 0x008e }
            return
        L_0x008e:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x008e }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.h2.r():void");
    }

    public void a(@NonNull v1 v1Var) {
        synchronized (this.f2210a) {
            k(v1Var);
        }
    }

    @Nullable
    public v1 b() {
        synchronized (this.f2210a) {
            if (this.f2221l.isEmpty()) {
                return null;
            }
            if (this.f2220k < this.f2221l.size()) {
                ArrayList<v1> arrayList = new ArrayList<>();
                for (int i10 = 0; i10 < this.f2221l.size() - 1; i10++) {
                    if (!this.f2222m.contains(this.f2221l.get(i10))) {
                        arrayList.add(this.f2221l.get(i10));
                    }
                }
                for (v1 close : arrayList) {
                    close.close();
                }
                int size = this.f2221l.size() - 1;
                List<v1> list = this.f2221l;
                this.f2220k = size + 1;
                v1 v1Var = list.get(size);
                this.f2222m.add(v1Var);
                return v1Var;
            }
            throw new IllegalStateException("Maximum image number reached.");
        }
    }

    public int c() {
        int c10;
        synchronized (this.f2210a) {
            c10 = this.f2215f.c();
        }
        return c10;
    }

    public void close() {
        synchronized (this.f2210a) {
            if (!this.f2214e) {
                for (v1 close : new ArrayList(this.f2221l)) {
                    close.close();
                }
                this.f2221l.clear();
                this.f2215f.close();
                this.f2214e = true;
            }
        }
    }

    public void d() {
        synchronized (this.f2210a) {
            this.f2215f.d();
            this.f2216g = null;
            this.f2217h = null;
            this.f2212c = 0;
        }
    }

    public int e() {
        int e10;
        synchronized (this.f2210a) {
            e10 = this.f2215f.e();
        }
        return e10;
    }

    public void f(@NonNull p1.a aVar, @NonNull Executor executor) {
        synchronized (this.f2210a) {
            this.f2216g = (p1.a) i.g(aVar);
            this.f2217h = (Executor) i.g(executor);
            this.f2215f.f(this.f2213d, executor);
        }
    }

    @Nullable
    public v1 g() {
        synchronized (this.f2210a) {
            if (this.f2221l.isEmpty()) {
                return null;
            }
            if (this.f2220k < this.f2221l.size()) {
                List<v1> list = this.f2221l;
                int i10 = this.f2220k;
                this.f2220k = i10 + 1;
                v1 v1Var = list.get(i10);
                this.f2222m.add(v1Var);
                return v1Var;
            }
            throw new IllegalStateException("Maximum image number reached.");
        }
    }

    public int getHeight() {
        int height;
        synchronized (this.f2210a) {
            height = this.f2215f.getHeight();
        }
        return height;
    }

    @Nullable
    public Surface getSurface() {
        Surface surface;
        synchronized (this.f2210a) {
            surface = this.f2215f.getSurface();
        }
        return surface;
    }

    public int getWidth() {
        int width;
        synchronized (this.f2210a) {
            width = this.f2215f.getWidth();
        }
        return width;
    }

    @NonNull
    public n m() {
        return this.f2211b;
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x005c, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void n(androidx.camera.core.impl.p1 r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.f2210a
            monitor-enter(r0)
            boolean r1 = r6.f2214e     // Catch:{ all -> 0x005e }
            if (r1 == 0) goto L_0x0009
            monitor-exit(r0)     // Catch:{ all -> 0x005e }
            return
        L_0x0009:
            android.util.LongSparseArray<androidx.camera.core.v1> r1 = r6.f2219j     // Catch:{ all -> 0x005e }
            int r1 = r1.size()     // Catch:{ all -> 0x005e }
            java.util.List<androidx.camera.core.v1> r2 = r6.f2221l     // Catch:{ all -> 0x005e }
            int r2 = r2.size()     // Catch:{ all -> 0x005e }
            int r1 = r1 + r2
            int r2 = r7.e()     // Catch:{ all -> 0x005e }
            if (r1 < r2) goto L_0x0025
            java.lang.String r7 = "MetadataImageReader"
            java.lang.String r1 = "Skip to acquire the next image because the acquired image count has reached the max images count."
            androidx.camera.core.e2.a(r7, r1)     // Catch:{ all -> 0x005e }
            monitor-exit(r0)     // Catch:{ all -> 0x005e }
            return
        L_0x0025:
            r2 = 0
            androidx.camera.core.v1 r2 = r7.g()     // Catch:{ IllegalStateException -> 0x0047 }
            if (r2 == 0) goto L_0x004f
            int r3 = r6.f2212c     // Catch:{ all -> 0x005e }
            int r3 = r3 + -1
            r6.f2212c = r3     // Catch:{ all -> 0x005e }
            int r1 = r1 + 1
            android.util.LongSparseArray<androidx.camera.core.v1> r3 = r6.f2219j     // Catch:{ all -> 0x005e }
            androidx.camera.core.s1 r4 = r2.G0()     // Catch:{ all -> 0x005e }
            long r4 = r4.getTimestamp()     // Catch:{ all -> 0x005e }
            r3.put(r4, r2)     // Catch:{ all -> 0x005e }
            r6.q()     // Catch:{ all -> 0x005e }
            goto L_0x004f
        L_0x0045:
            r7 = move-exception
            goto L_0x005d
        L_0x0047:
            r3 = move-exception
            java.lang.String r4 = "MetadataImageReader"
            java.lang.String r5 = "Failed to acquire next image."
            androidx.camera.core.e2.b(r4, r5, r3)     // Catch:{ all -> 0x0045 }
        L_0x004f:
            if (r2 == 0) goto L_0x005b
            int r2 = r6.f2212c     // Catch:{ all -> 0x005e }
            if (r2 <= 0) goto L_0x005b
            int r2 = r7.e()     // Catch:{ all -> 0x005e }
            if (r1 < r2) goto L_0x0025
        L_0x005b:
            monitor-exit(r0)     // Catch:{ all -> 0x005e }
            return
        L_0x005d:
            throw r7     // Catch:{ all -> 0x005e }
        L_0x005e:
            r7 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x005e }
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.h2.n(androidx.camera.core.impl.p1):void");
    }

    /* access modifiers changed from: package-private */
    public void s(w wVar) {
        synchronized (this.f2210a) {
            if (!this.f2214e) {
                this.f2218i.put(wVar.getTimestamp(), new c(wVar));
                q();
            }
        }
    }

    h2(@NonNull p1 p1Var) {
        this.f2210a = new Object();
        this.f2211b = new a();
        this.f2212c = 0;
        this.f2213d = new f2(this);
        this.f2214e = false;
        this.f2218i = new LongSparseArray<>();
        this.f2219j = new LongSparseArray<>();
        this.f2222m = new ArrayList();
        this.f2215f = p1Var;
        this.f2220k = 0;
        this.f2221l = new ArrayList(e());
    }
}
