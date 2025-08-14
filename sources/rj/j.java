package rj;

import gk.b;
import gk.c;
import gk.e;
import gk.f;
import gk.h;
import gk.i;
import gk.k;
import gk.l;
import gk.m;
import gk.o;
import java.util.concurrent.TimeUnit;
import lk.d;
import xj.g;

public abstract class j<T> implements k<T> {

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f39672a;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                rj.a[] r0 = rj.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f39672a = r0
                rj.a r1 = rj.a.DROP     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f39672a     // Catch:{ NoSuchFieldError -> 0x001d }
                rj.a r1 = rj.a.LATEST     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f39672a     // Catch:{ NoSuchFieldError -> 0x0028 }
                rj.a r1 = rj.a.MISSING     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f39672a     // Catch:{ NoSuchFieldError -> 0x0033 }
                rj.a r1 = rj.a.ERROR     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: rj.j.a.<clinit>():void");
        }
    }

    public static int c() {
        return e.b();
    }

    public static <T> j<T> d(k<? extends T>... kVarArr) {
        if (kVarArr.length == 0) {
            return h();
        }
        if (kVarArr.length == 1) {
            return z(kVarArr[0]);
        }
        return nk.a.m(new b(k(kVarArr), zj.a.c(), c(), d.BOUNDARY));
    }

    private j<T> e(xj.d<? super T> dVar, xj.d<? super Throwable> dVar2, xj.a aVar, xj.a aVar2) {
        zj.b.d(dVar, "onNext is null");
        zj.b.d(dVar2, "onError is null");
        zj.b.d(aVar, "onComplete is null");
        zj.b.d(aVar2, "onAfterTerminate is null");
        return nk.a.m(new c(this, dVar, dVar2, aVar, aVar2));
    }

    public static <T> j<T> h() {
        return nk.a.m(f.f38528a);
    }

    public static <T> j<T> k(T... tArr) {
        zj.b.d(tArr, "items is null");
        if (tArr.length == 0) {
            return h();
        }
        if (tArr.length == 1) {
            return o(tArr[0]);
        }
        return nk.a.m(new h(tArr));
    }

    public static j<Long> l(long j10, long j11, TimeUnit timeUnit) {
        return m(j10, j11, timeUnit, ok.a.a());
    }

    public static j<Long> m(long j10, long j11, TimeUnit timeUnit, m mVar) {
        zj.b.d(timeUnit, "unit is null");
        zj.b.d(mVar, "scheduler is null");
        return nk.a.m(new gk.j(Math.max(0, j10), Math.max(0, j11), timeUnit, mVar));
    }

    public static j<Long> n(long j10, TimeUnit timeUnit) {
        return m(j10, j10, timeUnit, ok.a.a());
    }

    public static <T> j<T> o(T t10) {
        zj.b.d(t10, "The item is null");
        return nk.a.m(new k(t10));
    }

    public static <T> j<T> z(k<T> kVar) {
        zj.b.d(kVar, "source is null");
        if (kVar instanceof j) {
            return nk.a.m((j) kVar);
        }
        return nk.a.m(new i(kVar));
    }

    public final void b(l<? super T> lVar) {
        zj.b.d(lVar, "observer is null");
        try {
            l<? super Object> u10 = nk.a.u(this, lVar);
            zj.b.d(u10, "The RxJavaPlugins.onSubscribe hook returned a null Observer. Please change the handler provided to RxJavaPlugins.setOnObservableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            w(u10);
        } catch (NullPointerException e10) {
            throw e10;
        } catch (Throwable th2) {
            vj.b.b(th2);
            nk.a.p(th2);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th2);
            throw nullPointerException;
        }
    }

    public final j<T> f(xj.d<? super T> dVar) {
        xj.d b10 = zj.a.b();
        xj.a aVar = zj.a.f40984c;
        return e(dVar, b10, aVar, aVar);
    }

    public final g<T> g(long j10) {
        if (j10 >= 0) {
            return nk.a.l(new e(this, j10));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + j10);
    }

    public final j<T> i(g<? super T> gVar) {
        zj.b.d(gVar, "predicate is null");
        return nk.a.m(new gk.g(this, gVar));
    }

    public final g<T> j() {
        return g(0);
    }

    public final <R> j<R> p(xj.e<? super T, ? extends R> eVar) {
        zj.b.d(eVar, "mapper is null");
        return nk.a.m(new l(this, eVar));
    }

    public final j<T> q(m mVar) {
        return r(mVar, false, c());
    }

    public final j<T> r(m mVar, boolean z10, int i10) {
        zj.b.d(mVar, "scheduler is null");
        zj.b.e(i10, "bufferSize");
        return nk.a.m(new m(this, mVar, z10, i10));
    }

    public final j<T> s(k<? extends T> kVar) {
        zj.b.d(kVar, "other is null");
        return d(kVar, this);
    }

    public final uj.b t(xj.d<? super T> dVar) {
        return v(dVar, zj.a.f40987f, zj.a.f40984c, zj.a.b());
    }

    public final uj.b u(xj.d<? super T> dVar, xj.d<? super Throwable> dVar2) {
        return v(dVar, dVar2, zj.a.f40984c, zj.a.b());
    }

    public final uj.b v(xj.d<? super T> dVar, xj.d<? super Throwable> dVar2, xj.a aVar, xj.d<? super uj.b> dVar3) {
        zj.b.d(dVar, "onNext is null");
        zj.b.d(dVar2, "onError is null");
        zj.b.d(aVar, "onComplete is null");
        zj.b.d(dVar3, "onSubscribe is null");
        bk.f fVar = new bk.f(dVar, dVar2, aVar, dVar3);
        b(fVar);
        return fVar;
    }

    /* access modifiers changed from: protected */
    public abstract void w(l<? super T> lVar);

    public final j<T> x(m mVar) {
        zj.b.d(mVar, "scheduler is null");
        return nk.a.m(new o(this, mVar));
    }

    public final e<T> y(a aVar) {
        dk.d dVar = new dk.d(this);
        int i10 = a.f39672a[aVar.ordinal()];
        if (i10 == 1) {
            return dVar.j();
        }
        if (i10 == 2) {
            return dVar.k();
        }
        if (i10 == 3) {
            return dVar;
        }
        if (i10 != 4) {
            return dVar.h();
        }
        return nk.a.k(new dk.i(dVar));
    }
}
