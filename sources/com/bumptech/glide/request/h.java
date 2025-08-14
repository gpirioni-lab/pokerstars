package com.bumptech.glide.request;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.d;
import com.bumptech.glide.f;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.List;
import java.util.concurrent.Executor;
import k6.g;
import o6.c;
import u5.k;
import u5.q;
import u5.v;

public final class h<R> implements c, g, g {
    private static final boolean D = Log.isLoggable("Request", 2);
    private int A;
    private boolean B;
    @Nullable
    private RuntimeException C;
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final String f8934a;

    /* renamed from: b  reason: collision with root package name */
    private final c f8935b;

    /* renamed from: c  reason: collision with root package name */
    private final Object f8936c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final e<R> f8937d;

    /* renamed from: e  reason: collision with root package name */
    private final d f8938e;

    /* renamed from: f  reason: collision with root package name */
    private final Context f8939f;

    /* renamed from: g  reason: collision with root package name */
    private final d f8940g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private final Object f8941h;

    /* renamed from: i  reason: collision with root package name */
    private final Class<R> f8942i;

    /* renamed from: j  reason: collision with root package name */
    private final a<?> f8943j;

    /* renamed from: k  reason: collision with root package name */
    private final int f8944k;

    /* renamed from: l  reason: collision with root package name */
    private final int f8945l;

    /* renamed from: m  reason: collision with root package name */
    private final f f8946m;

    /* renamed from: n  reason: collision with root package name */
    private final k6.h<R> f8947n;
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    private final List<e<R>> f8948o;

    /* renamed from: p  reason: collision with root package name */
    private final l6.c<? super R> f8949p;

    /* renamed from: q  reason: collision with root package name */
    private final Executor f8950q;

    /* renamed from: r  reason: collision with root package name */
    private v<R> f8951r;

    /* renamed from: s  reason: collision with root package name */
    private k.d f8952s;

    /* renamed from: t  reason: collision with root package name */
    private long f8953t;

    /* renamed from: u  reason: collision with root package name */
    private volatile k f8954u;

    /* renamed from: v  reason: collision with root package name */
    private a f8955v;
    @Nullable

    /* renamed from: w  reason: collision with root package name */
    private Drawable f8956w;
    @Nullable

    /* renamed from: x  reason: collision with root package name */
    private Drawable f8957x;
    @Nullable

    /* renamed from: y  reason: collision with root package name */
    private Drawable f8958y;

    /* renamed from: z  reason: collision with root package name */
    private int f8959z;

    private enum a {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    private h(Context context, d dVar, @NonNull Object obj, @Nullable Object obj2, Class<R> cls, a<?> aVar, int i10, int i11, f fVar, k6.h<R> hVar, @Nullable e<R> eVar, @Nullable List<e<R>> list, d dVar2, k kVar, l6.c<? super R> cVar, Executor executor) {
        this.f8934a = D ? String.valueOf(super.hashCode()) : null;
        this.f8935b = c.a();
        this.f8936c = obj;
        this.f8939f = context;
        this.f8940g = dVar;
        this.f8941h = obj2;
        this.f8942i = cls;
        this.f8943j = aVar;
        this.f8944k = i10;
        this.f8945l = i11;
        this.f8946m = fVar;
        this.f8947n = hVar;
        this.f8937d = eVar;
        this.f8948o = list;
        this.f8938e = dVar2;
        this.f8954u = kVar;
        this.f8949p = cVar;
        this.f8950q = executor;
        this.f8955v = a.PENDING;
        if (this.C == null && dVar.i()) {
            this.C = new RuntimeException("Glide request origin trace");
        }
    }

    private void i() {
        if (this.B) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    private boolean j() {
        d dVar = this.f8938e;
        return dVar == null || dVar.j(this);
    }

    private boolean k() {
        d dVar = this.f8938e;
        return dVar == null || dVar.b(this);
    }

    private boolean l() {
        d dVar = this.f8938e;
        return dVar == null || dVar.c(this);
    }

    private void m() {
        i();
        this.f8935b.c();
        this.f8947n.d(this);
        k.d dVar = this.f8952s;
        if (dVar != null) {
            dVar.a();
            this.f8952s = null;
        }
    }

    private Drawable n() {
        if (this.f8956w == null) {
            Drawable m10 = this.f8943j.m();
            this.f8956w = m10;
            if (m10 == null && this.f8943j.l() > 0) {
                this.f8956w = r(this.f8943j.l());
            }
        }
        return this.f8956w;
    }

    private Drawable o() {
        if (this.f8958y == null) {
            Drawable n10 = this.f8943j.n();
            this.f8958y = n10;
            if (n10 == null && this.f8943j.o() > 0) {
                this.f8958y = r(this.f8943j.o());
            }
        }
        return this.f8958y;
    }

    private Drawable p() {
        if (this.f8957x == null) {
            Drawable t10 = this.f8943j.t();
            this.f8957x = t10;
            if (t10 == null && this.f8943j.u() > 0) {
                this.f8957x = r(this.f8943j.u());
            }
        }
        return this.f8957x;
    }

    private boolean q() {
        d dVar = this.f8938e;
        return dVar == null || !dVar.a();
    }

    private Drawable r(int i10) {
        Resources.Theme theme;
        if (this.f8943j.z() != null) {
            theme = this.f8943j.z();
        } else {
            theme = this.f8939f.getTheme();
        }
        return d6.a.a(this.f8940g, i10, theme);
    }

    private void s(String str) {
        Log.v("Request", str + " this: " + this.f8934a);
    }

    private static int t(int i10, float f10) {
        return i10 == Integer.MIN_VALUE ? i10 : Math.round(f10 * ((float) i10));
    }

    private void u() {
        d dVar = this.f8938e;
        if (dVar != null) {
            dVar.e(this);
        }
    }

    private void v() {
        d dVar = this.f8938e;
        if (dVar != null) {
            dVar.i(this);
        }
    }

    public static <R> h<R> w(Context context, d dVar, Object obj, Object obj2, Class<R> cls, a<?> aVar, int i10, int i11, f fVar, k6.h<R> hVar, e<R> eVar, @Nullable List<e<R>> list, d dVar2, k kVar, l6.c<? super R> cVar, Executor executor) {
        return new h(context, dVar, obj, obj2, cls, aVar, i10, i11, fVar, hVar, eVar, list, dVar2, kVar, cVar, executor);
    }

    /* JADX INFO: finally extract failed */
    private void x(q qVar, int i10) {
        boolean z10;
        this.f8935b.c();
        synchronized (this.f8936c) {
            qVar.k(this.C);
            int g10 = this.f8940g.g();
            if (g10 <= i10) {
                Log.w("Glide", "Load failed for " + this.f8941h + " with size [" + this.f8959z + "x" + this.A + "]", qVar);
                if (g10 <= 4) {
                    qVar.g("Glide");
                }
            }
            this.f8952s = null;
            this.f8955v = a.FAILED;
            boolean z11 = true;
            this.B = true;
            try {
                List<e<R>> list = this.f8948o;
                if (list != null) {
                    z10 = false;
                    for (e<R> b10 : list) {
                        z10 |= b10.b(qVar, this.f8941h, this.f8947n, q());
                    }
                } else {
                    z10 = false;
                }
                e<R> eVar = this.f8937d;
                if (eVar == null || !eVar.b(qVar, this.f8941h, this.f8947n, q())) {
                    z11 = false;
                }
                if (!z10 && !z11) {
                    z();
                }
                this.B = false;
                u();
            } catch (Throwable th2) {
                this.B = false;
                throw th2;
            }
        }
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x00a7 A[Catch:{ all -> 0x00b8 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void y(u5.v<R> r11, R r12, r5.a r13) {
        /*
            r10 = this;
            boolean r6 = r10.q()
            com.bumptech.glide.request.h$a r0 = com.bumptech.glide.request.h.a.COMPLETE
            r10.f8955v = r0
            r10.f8951r = r11
            com.bumptech.glide.d r11 = r10.f8940g
            int r11 = r11.g()
            r0 = 3
            if (r11 > r0) goto L_0x006a
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r0 = "Finished loading "
            r11.append(r0)
            java.lang.Class r0 = r12.getClass()
            java.lang.String r0 = r0.getSimpleName()
            r11.append(r0)
            java.lang.String r0 = " from "
            r11.append(r0)
            r11.append(r13)
            java.lang.String r0 = " for "
            r11.append(r0)
            java.lang.Object r0 = r10.f8941h
            r11.append(r0)
            java.lang.String r0 = " with size ["
            r11.append(r0)
            int r0 = r10.f8959z
            r11.append(r0)
            java.lang.String r0 = "x"
            r11.append(r0)
            int r0 = r10.A
            r11.append(r0)
            java.lang.String r0 = "] in "
            r11.append(r0)
            long r0 = r10.f8953t
            double r0 = n6.f.a(r0)
            r11.append(r0)
            java.lang.String r0 = " ms"
            r11.append(r0)
            java.lang.String r11 = r11.toString()
            java.lang.String r0 = "Glide"
            android.util.Log.d(r0, r11)
        L_0x006a:
            r11 = 1
            r10.B = r11
            r7 = 0
            java.util.List<com.bumptech.glide.request.e<R>> r0 = r10.f8948o     // Catch:{ all -> 0x00b8 }
            if (r0 == 0) goto L_0x0090
            java.util.Iterator r8 = r0.iterator()     // Catch:{ all -> 0x00b8 }
            r9 = 0
        L_0x0077:
            boolean r0 = r8.hasNext()     // Catch:{ all -> 0x00b8 }
            if (r0 == 0) goto L_0x0091
            java.lang.Object r0 = r8.next()     // Catch:{ all -> 0x00b8 }
            com.bumptech.glide.request.e r0 = (com.bumptech.glide.request.e) r0     // Catch:{ all -> 0x00b8 }
            java.lang.Object r2 = r10.f8941h     // Catch:{ all -> 0x00b8 }
            k6.h<R> r3 = r10.f8947n     // Catch:{ all -> 0x00b8 }
            r1 = r12
            r4 = r13
            r5 = r6
            boolean r0 = r0.a(r1, r2, r3, r4, r5)     // Catch:{ all -> 0x00b8 }
            r9 = r9 | r0
            goto L_0x0077
        L_0x0090:
            r9 = 0
        L_0x0091:
            com.bumptech.glide.request.e<R> r0 = r10.f8937d     // Catch:{ all -> 0x00b8 }
            if (r0 == 0) goto L_0x00a3
            java.lang.Object r2 = r10.f8941h     // Catch:{ all -> 0x00b8 }
            k6.h<R> r3 = r10.f8947n     // Catch:{ all -> 0x00b8 }
            r1 = r12
            r4 = r13
            r5 = r6
            boolean r0 = r0.a(r1, r2, r3, r4, r5)     // Catch:{ all -> 0x00b8 }
            if (r0 == 0) goto L_0x00a3
            goto L_0x00a4
        L_0x00a3:
            r11 = 0
        L_0x00a4:
            r11 = r11 | r9
            if (r11 != 0) goto L_0x00b2
            l6.c<? super R> r11 = r10.f8949p     // Catch:{ all -> 0x00b8 }
            l6.b r11 = r11.a(r13, r6)     // Catch:{ all -> 0x00b8 }
            k6.h<R> r13 = r10.f8947n     // Catch:{ all -> 0x00b8 }
            r13.b(r12, r11)     // Catch:{ all -> 0x00b8 }
        L_0x00b2:
            r10.B = r7
            r10.v()
            return
        L_0x00b8:
            r11 = move-exception
            r10.B = r7
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.h.y(u5.v, java.lang.Object, r5.a):void");
    }

    private void z() {
        if (k()) {
            Drawable drawable = null;
            if (this.f8941h == null) {
                drawable = o();
            }
            if (drawable == null) {
                drawable = n();
            }
            if (drawable == null) {
                drawable = p();
            }
            this.f8947n.f(drawable);
        }
    }

    public void a(v<?> vVar, r5.a aVar) {
        Object obj;
        String str;
        this.f8935b.c();
        v<?> vVar2 = null;
        try {
            synchronized (this.f8936c) {
                try {
                    this.f8952s = null;
                    if (vVar == null) {
                        b(new q("Expected to receive a Resource<R> with an object of " + this.f8942i + " inside, but instead got null."));
                        return;
                    }
                    Object obj2 = vVar.get();
                    if (obj2 != null) {
                        if (this.f8942i.isAssignableFrom(obj2.getClass())) {
                            if (!l()) {
                                try {
                                    this.f8951r = null;
                                    this.f8955v = a.COMPLETE;
                                    this.f8954u.k(vVar);
                                    return;
                                } catch (Throwable th2) {
                                    vVar2 = vVar;
                                    th = th2;
                                    throw th;
                                }
                            } else {
                                y(vVar, obj2, aVar);
                                return;
                            }
                        }
                    }
                    this.f8951r = null;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Expected to receive an object of ");
                    sb2.append(this.f8942i);
                    sb2.append(" but instead got ");
                    if (obj2 != null) {
                        obj = obj2.getClass();
                    } else {
                        obj = "";
                    }
                    sb2.append(obj);
                    sb2.append(StyleConstants.SpecialSymbols.PLACEHOLDER_START);
                    sb2.append(obj2);
                    sb2.append("} inside Resource{");
                    sb2.append(vVar);
                    sb2.append("}.");
                    if (obj2 != null) {
                        str = "";
                    } else {
                        str = " To indicate failure return a null Resource object, rather than a Resource object containing null data.";
                    }
                    sb2.append(str);
                    b(new q(sb2.toString()));
                    this.f8954u.k(vVar);
                } catch (Throwable th3) {
                    th = th3;
                    throw th;
                }
            }
        } catch (Throwable th4) {
            if (vVar2 != null) {
                this.f8954u.k(vVar2);
            }
            throw th4;
        }
    }

    public void b(q qVar) {
        x(qVar, 5);
    }

    public void c(int i10, int i11) {
        Object obj;
        this.f8935b.c();
        Object obj2 = this.f8936c;
        synchronized (obj2) {
            try {
                boolean z10 = D;
                if (z10) {
                    s("Got onSizeReady in " + n6.f.a(this.f8953t));
                }
                if (this.f8955v == a.WAITING_FOR_SIZE) {
                    a aVar = a.RUNNING;
                    this.f8955v = aVar;
                    float y10 = this.f8943j.y();
                    this.f8959z = t(i10, y10);
                    this.A = t(i11, y10);
                    if (z10) {
                        s("finished setup for calling load in " + n6.f.a(this.f8953t));
                    }
                    a aVar2 = aVar;
                    boolean z11 = z10;
                    a aVar3 = aVar2;
                    obj = obj2;
                    try {
                        this.f8952s = this.f8954u.f(this.f8940g, this.f8941h, this.f8943j.x(), this.f8959z, this.A, this.f8943j.w(), this.f8942i, this.f8946m, this.f8943j.k(), this.f8943j.A(), this.f8943j.J(), this.f8943j.F(), this.f8943j.q(), this.f8943j.D(), this.f8943j.C(), this.f8943j.B(), this.f8943j.p(), this, this.f8950q);
                        if (this.f8955v != aVar3) {
                            this.f8952s = null;
                        }
                        if (z11) {
                            s("finished onSizeReady in " + n6.f.a(this.f8953t));
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                obj = obj2;
                throw th;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0031, code lost:
        if (r1 == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0033, code lost:
        r5.f8954u.k(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void clear() {
        /*
            r5 = this;
            java.lang.Object r0 = r5.f8936c
            monitor-enter(r0)
            r5.i()     // Catch:{ all -> 0x0039 }
            o6.c r1 = r5.f8935b     // Catch:{ all -> 0x0039 }
            r1.c()     // Catch:{ all -> 0x0039 }
            com.bumptech.glide.request.h$a r1 = r5.f8955v     // Catch:{ all -> 0x0039 }
            com.bumptech.glide.request.h$a r2 = com.bumptech.glide.request.h.a.CLEARED     // Catch:{ all -> 0x0039 }
            if (r1 != r2) goto L_0x0013
            monitor-exit(r0)     // Catch:{ all -> 0x0039 }
            return
        L_0x0013:
            r5.m()     // Catch:{ all -> 0x0039 }
            u5.v<R> r1 = r5.f8951r     // Catch:{ all -> 0x0039 }
            r3 = 0
            if (r1 == 0) goto L_0x001e
            r5.f8951r = r3     // Catch:{ all -> 0x0039 }
            goto L_0x001f
        L_0x001e:
            r1 = r3
        L_0x001f:
            boolean r3 = r5.j()     // Catch:{ all -> 0x0039 }
            if (r3 == 0) goto L_0x002e
            k6.h<R> r3 = r5.f8947n     // Catch:{ all -> 0x0039 }
            android.graphics.drawable.Drawable r4 = r5.p()     // Catch:{ all -> 0x0039 }
            r3.c(r4)     // Catch:{ all -> 0x0039 }
        L_0x002e:
            r5.f8955v = r2     // Catch:{ all -> 0x0039 }
            monitor-exit(r0)     // Catch:{ all -> 0x0039 }
            if (r1 == 0) goto L_0x0038
            u5.k r0 = r5.f8954u
            r0.k(r1)
        L_0x0038:
            return
        L_0x0039:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0039 }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.h.clear():void");
    }

    public boolean d() {
        boolean z10;
        synchronized (this.f8936c) {
            if (this.f8955v == a.CLEARED) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    public Object e() {
        this.f8935b.c();
        return this.f8936c;
    }

    public boolean f() {
        boolean z10;
        synchronized (this.f8936c) {
            if (this.f8955v == a.COMPLETE) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    public boolean g(c cVar) {
        int i10;
        int i11;
        Object obj;
        Class<R> cls;
        a<?> aVar;
        f fVar;
        int i12;
        int i13;
        int i14;
        Object obj2;
        Class<R> cls2;
        a<?> aVar2;
        f fVar2;
        int i15;
        c cVar2 = cVar;
        if (!(cVar2 instanceof h)) {
            return false;
        }
        synchronized (this.f8936c) {
            i10 = this.f8944k;
            i11 = this.f8945l;
            obj = this.f8941h;
            cls = this.f8942i;
            aVar = this.f8943j;
            fVar = this.f8946m;
            List<e<R>> list = this.f8948o;
            if (list != null) {
                i12 = list.size();
            } else {
                i12 = 0;
            }
        }
        h hVar = (h) cVar2;
        synchronized (hVar.f8936c) {
            i13 = hVar.f8944k;
            i14 = hVar.f8945l;
            obj2 = hVar.f8941h;
            cls2 = hVar.f8942i;
            aVar2 = hVar.f8943j;
            fVar2 = hVar.f8946m;
            List<e<R>> list2 = hVar.f8948o;
            if (list2 != null) {
                i15 = list2.size();
            } else {
                i15 = 0;
            }
        }
        if (i10 == i13 && i11 == i14 && n6.k.b(obj, obj2) && cls.equals(cls2) && aVar.equals(aVar2) && fVar == fVar2 && i12 == i15) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:36:0x009e, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void h() {
        /*
            r5 = this;
            java.lang.Object r0 = r5.f8936c
            monitor-enter(r0)
            r5.i()     // Catch:{ all -> 0x00a7 }
            o6.c r1 = r5.f8935b     // Catch:{ all -> 0x00a7 }
            r1.c()     // Catch:{ all -> 0x00a7 }
            long r1 = n6.f.b()     // Catch:{ all -> 0x00a7 }
            r5.f8953t = r1     // Catch:{ all -> 0x00a7 }
            java.lang.Object r1 = r5.f8941h     // Catch:{ all -> 0x00a7 }
            if (r1 != 0) goto L_0x003c
            int r1 = r5.f8944k     // Catch:{ all -> 0x00a7 }
            int r2 = r5.f8945l     // Catch:{ all -> 0x00a7 }
            boolean r1 = n6.k.r(r1, r2)     // Catch:{ all -> 0x00a7 }
            if (r1 == 0) goto L_0x0027
            int r1 = r5.f8944k     // Catch:{ all -> 0x00a7 }
            r5.f8959z = r1     // Catch:{ all -> 0x00a7 }
            int r1 = r5.f8945l     // Catch:{ all -> 0x00a7 }
            r5.A = r1     // Catch:{ all -> 0x00a7 }
        L_0x0027:
            android.graphics.drawable.Drawable r1 = r5.o()     // Catch:{ all -> 0x00a7 }
            if (r1 != 0) goto L_0x002f
            r1 = 5
            goto L_0x0030
        L_0x002f:
            r1 = 3
        L_0x0030:
            u5.q r2 = new u5.q     // Catch:{ all -> 0x00a7 }
            java.lang.String r3 = "Received null model"
            r2.<init>(r3)     // Catch:{ all -> 0x00a7 }
            r5.x(r2, r1)     // Catch:{ all -> 0x00a7 }
            monitor-exit(r0)     // Catch:{ all -> 0x00a7 }
            return
        L_0x003c:
            com.bumptech.glide.request.h$a r1 = r5.f8955v     // Catch:{ all -> 0x00a7 }
            com.bumptech.glide.request.h$a r2 = com.bumptech.glide.request.h.a.RUNNING     // Catch:{ all -> 0x00a7 }
            if (r1 == r2) goto L_0x009f
            com.bumptech.glide.request.h$a r3 = com.bumptech.glide.request.h.a.COMPLETE     // Catch:{ all -> 0x00a7 }
            if (r1 != r3) goto L_0x004f
            u5.v<R> r1 = r5.f8951r     // Catch:{ all -> 0x00a7 }
            r5.a r2 = r5.a.MEMORY_CACHE     // Catch:{ all -> 0x00a7 }
            r5.a(r1, r2)     // Catch:{ all -> 0x00a7 }
            monitor-exit(r0)     // Catch:{ all -> 0x00a7 }
            return
        L_0x004f:
            com.bumptech.glide.request.h$a r1 = com.bumptech.glide.request.h.a.WAITING_FOR_SIZE     // Catch:{ all -> 0x00a7 }
            r5.f8955v = r1     // Catch:{ all -> 0x00a7 }
            int r3 = r5.f8944k     // Catch:{ all -> 0x00a7 }
            int r4 = r5.f8945l     // Catch:{ all -> 0x00a7 }
            boolean r3 = n6.k.r(r3, r4)     // Catch:{ all -> 0x00a7 }
            if (r3 == 0) goto L_0x0065
            int r3 = r5.f8944k     // Catch:{ all -> 0x00a7 }
            int r4 = r5.f8945l     // Catch:{ all -> 0x00a7 }
            r5.c(r3, r4)     // Catch:{ all -> 0x00a7 }
            goto L_0x006a
        L_0x0065:
            k6.h<R> r3 = r5.f8947n     // Catch:{ all -> 0x00a7 }
            r3.g(r5)     // Catch:{ all -> 0x00a7 }
        L_0x006a:
            com.bumptech.glide.request.h$a r3 = r5.f8955v     // Catch:{ all -> 0x00a7 }
            if (r3 == r2) goto L_0x0070
            if (r3 != r1) goto L_0x007f
        L_0x0070:
            boolean r1 = r5.k()     // Catch:{ all -> 0x00a7 }
            if (r1 == 0) goto L_0x007f
            k6.h<R> r1 = r5.f8947n     // Catch:{ all -> 0x00a7 }
            android.graphics.drawable.Drawable r2 = r5.p()     // Catch:{ all -> 0x00a7 }
            r1.a(r2)     // Catch:{ all -> 0x00a7 }
        L_0x007f:
            boolean r1 = D     // Catch:{ all -> 0x00a7 }
            if (r1 == 0) goto L_0x009d
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x00a7 }
            r1.<init>()     // Catch:{ all -> 0x00a7 }
            java.lang.String r2 = "finished run method in "
            r1.append(r2)     // Catch:{ all -> 0x00a7 }
            long r2 = r5.f8953t     // Catch:{ all -> 0x00a7 }
            double r2 = n6.f.a(r2)     // Catch:{ all -> 0x00a7 }
            r1.append(r2)     // Catch:{ all -> 0x00a7 }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x00a7 }
            r5.s(r1)     // Catch:{ all -> 0x00a7 }
        L_0x009d:
            monitor-exit(r0)     // Catch:{ all -> 0x00a7 }
            return
        L_0x009f:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException     // Catch:{ all -> 0x00a7 }
            java.lang.String r2 = "Cannot restart a running request"
            r1.<init>(r2)     // Catch:{ all -> 0x00a7 }
            throw r1     // Catch:{ all -> 0x00a7 }
        L_0x00a7:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x00a7 }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.h.h():void");
    }

    public boolean isRunning() {
        boolean z10;
        synchronized (this.f8936c) {
            a aVar = this.f8955v;
            if (aVar != a.RUNNING) {
                if (aVar != a.WAITING_FOR_SIZE) {
                    z10 = false;
                }
            }
            z10 = true;
        }
        return z10;
    }

    public void pause() {
        synchronized (this.f8936c) {
            if (isRunning()) {
                clear();
            }
        }
    }
}
