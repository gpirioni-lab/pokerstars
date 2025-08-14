package u5;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.f;
import com.bumptech.glide.request.g;
import java.util.Map;
import java.util.concurrent.Executor;
import n6.j;
import o6.a;
import r5.l;
import u5.h;
import u5.p;
import w5.a;
import w5.h;

public class k implements m, h.a, p.a {

    /* renamed from: i  reason: collision with root package name */
    private static final boolean f15486i = Log.isLoggable("Engine", 2);

    /* renamed from: a  reason: collision with root package name */
    private final s f15487a;

    /* renamed from: b  reason: collision with root package name */
    private final o f15488b;

    /* renamed from: c  reason: collision with root package name */
    private final h f15489c;

    /* renamed from: d  reason: collision with root package name */
    private final b f15490d;

    /* renamed from: e  reason: collision with root package name */
    private final y f15491e;

    /* renamed from: f  reason: collision with root package name */
    private final c f15492f;

    /* renamed from: g  reason: collision with root package name */
    private final a f15493g;

    /* renamed from: h  reason: collision with root package name */
    private final a f15494h;

    @VisibleForTesting
    static class a {

        /* renamed from: a  reason: collision with root package name */
        final h.e f15495a;

        /* renamed from: b  reason: collision with root package name */
        final f<h<?>> f15496b = o6.a.d(com.plaid.internal.f.SDK_ASSET_ILLUSTRATION_SDK_NAVBAR_PLAID_LOGO_VALUE, new C0206a());

        /* renamed from: c  reason: collision with root package name */
        private int f15497c;

        /* renamed from: u5.k$a$a  reason: collision with other inner class name */
        class C0206a implements a.d<h<?>> {
            C0206a() {
            }

            /* renamed from: b */
            public h<?> a() {
                a aVar = a.this;
                return new h<>(aVar.f15495a, aVar.f15496b);
            }
        }

        a(h.e eVar) {
            this.f15495a = eVar;
        }

        /* access modifiers changed from: package-private */
        public <R> h<R> a(com.bumptech.glide.d dVar, Object obj, n nVar, r5.f fVar, int i10, int i11, Class<?> cls, Class<R> cls2, com.bumptech.glide.f fVar2, j jVar, Map<Class<?>, l<?>> map, boolean z10, boolean z11, boolean z12, r5.h hVar, h.b<R> bVar) {
            h hVar2 = (h) j.d(this.f15496b.acquire());
            int i12 = this.f15497c;
            int i13 = i12;
            this.f15497c = i12 + 1;
            return hVar2.u(dVar, obj, nVar, fVar, i10, i11, cls, cls2, fVar2, jVar, map, z10, z11, z12, hVar, bVar, i13);
        }
    }

    @VisibleForTesting
    static class b {

        /* renamed from: a  reason: collision with root package name */
        final x5.a f15499a;

        /* renamed from: b  reason: collision with root package name */
        final x5.a f15500b;

        /* renamed from: c  reason: collision with root package name */
        final x5.a f15501c;

        /* renamed from: d  reason: collision with root package name */
        final x5.a f15502d;

        /* renamed from: e  reason: collision with root package name */
        final m f15503e;

        /* renamed from: f  reason: collision with root package name */
        final p.a f15504f;

        /* renamed from: g  reason: collision with root package name */
        final f<l<?>> f15505g = o6.a.d(com.plaid.internal.f.SDK_ASSET_ILLUSTRATION_SDK_NAVBAR_PLAID_LOGO_VALUE, new a());

        class a implements a.d<l<?>> {
            a() {
            }

            /* renamed from: b */
            public l<?> a() {
                b bVar = b.this;
                return new l(bVar.f15499a, bVar.f15500b, bVar.f15501c, bVar.f15502d, bVar.f15503e, bVar.f15504f, bVar.f15505g);
            }
        }

        b(x5.a aVar, x5.a aVar2, x5.a aVar3, x5.a aVar4, m mVar, p.a aVar5) {
            this.f15499a = aVar;
            this.f15500b = aVar2;
            this.f15501c = aVar3;
            this.f15502d = aVar4;
            this.f15503e = mVar;
            this.f15504f = aVar5;
        }

        /* access modifiers changed from: package-private */
        public <R> l<R> a(r5.f fVar, boolean z10, boolean z11, boolean z12, boolean z13) {
            return ((l) j.d(this.f15505g.acquire())).l(fVar, z10, z11, z12, z13);
        }
    }

    private static class c implements h.e {

        /* renamed from: a  reason: collision with root package name */
        private final a.C0217a f15507a;

        /* renamed from: b  reason: collision with root package name */
        private volatile w5.a f15508b;

        c(a.C0217a aVar) {
            this.f15507a = aVar;
        }

        public w5.a a() {
            if (this.f15508b == null) {
                synchronized (this) {
                    if (this.f15508b == null) {
                        this.f15508b = this.f15507a.build();
                    }
                    if (this.f15508b == null) {
                        this.f15508b = new w5.b();
                    }
                }
            }
            return this.f15508b;
        }
    }

    public class d {

        /* renamed from: a  reason: collision with root package name */
        private final l<?> f15509a;

        /* renamed from: b  reason: collision with root package name */
        private final g f15510b;

        d(g gVar, l<?> lVar) {
            this.f15510b = gVar;
            this.f15509a = lVar;
        }

        public void a() {
            synchronized (k.this) {
                this.f15509a.r(this.f15510b);
            }
        }
    }

    public k(w5.h hVar, a.C0217a aVar, x5.a aVar2, x5.a aVar3, x5.a aVar4, x5.a aVar5, boolean z10) {
        this(hVar, aVar, aVar2, aVar3, aVar4, aVar5, (s) null, (o) null, (a) null, (b) null, (a) null, (y) null, z10);
    }

    private p<?> e(r5.f fVar) {
        v<?> c10 = this.f15489c.c(fVar);
        if (c10 == null) {
            return null;
        }
        if (c10 instanceof p) {
            return (p) c10;
        }
        return new p<>(c10, true, true, fVar, this);
    }

    @Nullable
    private p<?> g(r5.f fVar) {
        p<?> e10 = this.f15494h.e(fVar);
        if (e10 != null) {
            e10.c();
        }
        return e10;
    }

    private p<?> h(r5.f fVar) {
        p<?> e10 = e(fVar);
        if (e10 != null) {
            e10.c();
            this.f15494h.a(fVar, e10);
        }
        return e10;
    }

    @Nullable
    private p<?> i(n nVar, boolean z10, long j10) {
        if (!z10) {
            return null;
        }
        p<?> g10 = g(nVar);
        if (g10 != null) {
            if (f15486i) {
                j("Loaded resource from active resources", j10, nVar);
            }
            return g10;
        }
        p<?> h10 = h(nVar);
        if (h10 == null) {
            return null;
        }
        if (f15486i) {
            j("Loaded resource from cache", j10, nVar);
        }
        return h10;
    }

    private static void j(String str, long j10, r5.f fVar) {
        Log.v("Engine", str + " in " + n6.f.a(j10) + "ms, key: " + fVar);
    }

    private <R> d l(com.bumptech.glide.d dVar, Object obj, r5.f fVar, int i10, int i11, Class<?> cls, Class<R> cls2, com.bumptech.glide.f fVar2, j jVar, Map<Class<?>, l<?>> map, boolean z10, boolean z11, r5.h hVar, boolean z12, boolean z13, boolean z14, boolean z15, g gVar, Executor executor, n nVar, long j10) {
        g gVar2 = gVar;
        Executor executor2 = executor;
        n nVar2 = nVar;
        long j11 = j10;
        l<?> a10 = this.f15487a.a(nVar2, z15);
        if (a10 != null) {
            a10.e(gVar2, executor2);
            if (f15486i) {
                j("Added to existing load", j11, nVar2);
            }
            return new d(gVar2, a10);
        }
        l a11 = this.f15490d.a(nVar, z12, z13, z14, z15);
        l lVar = a11;
        n nVar3 = nVar2;
        h<R> a12 = this.f15493g.a(dVar, obj, nVar, fVar, i10, i11, cls, cls2, fVar2, jVar, map, z10, z11, z15, hVar, a11);
        this.f15487a.c(nVar3, lVar);
        l lVar2 = lVar;
        n nVar4 = nVar3;
        g gVar3 = gVar;
        lVar2.e(gVar3, executor);
        lVar2.s(a12);
        if (f15486i) {
            j("Started new load", j10, nVar4);
        }
        return new d(gVar3, lVar2);
    }

    public synchronized void a(l<?> lVar, r5.f fVar) {
        this.f15487a.d(fVar, lVar);
    }

    public void b(r5.f fVar, p<?> pVar) {
        this.f15494h.d(fVar);
        if (pVar.e()) {
            this.f15489c.b(fVar, pVar);
        } else {
            this.f15491e.a(pVar);
        }
    }

    public synchronized void c(l<?> lVar, r5.f fVar, p<?> pVar) {
        if (pVar != null) {
            if (pVar.e()) {
                this.f15494h.a(fVar, pVar);
            }
        }
        this.f15487a.d(fVar, lVar);
    }

    public void d(@NonNull v<?> vVar) {
        this.f15491e.a(vVar);
    }

    public <R> d f(com.bumptech.glide.d dVar, Object obj, r5.f fVar, int i10, int i11, Class<?> cls, Class<R> cls2, com.bumptech.glide.f fVar2, j jVar, Map<Class<?>, l<?>> map, boolean z10, boolean z11, r5.h hVar, boolean z12, boolean z13, boolean z14, boolean z15, g gVar, Executor executor) {
        long b10 = f15486i ? n6.f.b() : 0;
        n a10 = this.f15488b.a(obj, fVar, i10, i11, map, cls, cls2, hVar);
        synchronized (this) {
            p<?> i12 = i(a10, z12, b10);
            if (i12 == null) {
                d l10 = l(dVar, obj, fVar, i10, i11, cls, cls2, fVar2, jVar, map, z10, z11, hVar, z12, z13, z14, z15, gVar, executor, a10, b10);
                return l10;
            }
            gVar.a(i12, r5.a.MEMORY_CACHE);
            return null;
        }
    }

    public void k(v<?> vVar) {
        if (vVar instanceof p) {
            ((p) vVar).f();
            return;
        }
        throw new IllegalArgumentException("Cannot release anything but an EngineResource");
    }

    @VisibleForTesting
    k(w5.h hVar, a.C0217a aVar, x5.a aVar2, x5.a aVar3, x5.a aVar4, x5.a aVar5, s sVar, o oVar, a aVar6, b bVar, a aVar7, y yVar, boolean z10) {
        this.f15489c = hVar;
        a.C0217a aVar8 = aVar;
        c cVar = new c(aVar);
        this.f15492f = cVar;
        a aVar9 = aVar6 == null ? new a(z10) : aVar6;
        this.f15494h = aVar9;
        aVar9.f(this);
        this.f15488b = oVar == null ? new o() : oVar;
        this.f15487a = sVar == null ? new s() : sVar;
        this.f15490d = bVar == null ? new b(aVar2, aVar3, aVar4, aVar5, this, this) : bVar;
        this.f15493g = aVar7 == null ? new a(cVar) : aVar7;
        this.f15491e = yVar == null ? new y() : yVar;
        hVar.e(this);
    }
}
