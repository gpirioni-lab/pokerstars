package nk;

import java.util.concurrent.Callable;
import rj.b;
import rj.c;
import rj.g;
import rj.h;
import rj.j;
import rj.l;
import rj.m;
import vj.f;
import xj.d;
import xj.e;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    static volatile d<? super Throwable> f39385a;

    /* renamed from: b  reason: collision with root package name */
    static volatile e<? super Runnable, ? extends Runnable> f39386b;

    /* renamed from: c  reason: collision with root package name */
    static volatile e<? super Callable<m>, ? extends m> f39387c;

    /* renamed from: d  reason: collision with root package name */
    static volatile e<? super Callable<m>, ? extends m> f39388d;

    /* renamed from: e  reason: collision with root package name */
    static volatile e<? super Callable<m>, ? extends m> f39389e;

    /* renamed from: f  reason: collision with root package name */
    static volatile e<? super Callable<m>, ? extends m> f39390f;

    /* renamed from: g  reason: collision with root package name */
    static volatile e<? super m, ? extends m> f39391g;

    /* renamed from: h  reason: collision with root package name */
    static volatile e<? super m, ? extends m> f39392h;

    /* renamed from: i  reason: collision with root package name */
    static volatile e<? super rj.e, ? extends rj.e> f39393i;

    /* renamed from: j  reason: collision with root package name */
    static volatile e<? super wj.a, ? extends wj.a> f39394j;

    /* renamed from: k  reason: collision with root package name */
    static volatile e<? super j, ? extends j> f39395k;

    /* renamed from: l  reason: collision with root package name */
    static volatile e<? super g, ? extends g> f39396l;

    /* renamed from: m  reason: collision with root package name */
    static volatile e<? super b, ? extends b> f39397m;

    /* renamed from: n  reason: collision with root package name */
    static volatile xj.b<? super rj.e, ? super to.b, ? extends to.b> f39398n;

    /* renamed from: o  reason: collision with root package name */
    static volatile xj.b<? super g, ? super h, ? extends h> f39399o;

    /* renamed from: p  reason: collision with root package name */
    static volatile xj.b<? super j, ? super l, ? extends l> f39400p;

    /* renamed from: q  reason: collision with root package name */
    static volatile xj.b<? super b, ? super c, ? extends c> f39401q;

    /* renamed from: r  reason: collision with root package name */
    static volatile boolean f39402r;

    static <T, U, R> R a(xj.b<T, U, R> bVar, T t10, U u10) {
        try {
            return bVar.apply(t10, u10);
        } catch (Throwable th2) {
            throw lk.e.c(th2);
        }
    }

    static <T, R> R b(e<T, R> eVar, T t10) {
        try {
            return eVar.apply(t10);
        } catch (Throwable th2) {
            throw lk.e.c(th2);
        }
    }

    static m c(e<? super Callable<m>, ? extends m> eVar, Callable<m> callable) {
        return (m) zj.b.d(b(eVar, callable), "Scheduler Callable result can't be null");
    }

    static m d(Callable<m> callable) {
        try {
            return (m) zj.b.d(callable.call(), "Scheduler Callable result can't be null");
        } catch (Throwable th2) {
            throw lk.e.c(th2);
        }
    }

    public static m e(Callable<m> callable) {
        zj.b.d(callable, "Scheduler Callable can't be null");
        e<? super Callable<m>, ? extends m> eVar = f39387c;
        if (eVar == null) {
            return d(callable);
        }
        return c(eVar, callable);
    }

    public static m f(Callable<m> callable) {
        zj.b.d(callable, "Scheduler Callable can't be null");
        e<? super Callable<m>, ? extends m> eVar = f39389e;
        if (eVar == null) {
            return d(callable);
        }
        return c(eVar, callable);
    }

    public static m g(Callable<m> callable) {
        zj.b.d(callable, "Scheduler Callable can't be null");
        e<? super Callable<m>, ? extends m> eVar = f39390f;
        if (eVar == null) {
            return d(callable);
        }
        return c(eVar, callable);
    }

    public static m h(Callable<m> callable) {
        zj.b.d(callable, "Scheduler Callable can't be null");
        e<? super Callable<m>, ? extends m> eVar = f39388d;
        if (eVar == null) {
            return d(callable);
        }
        return c(eVar, callable);
    }

    static boolean i(Throwable th2) {
        if (!(th2 instanceof vj.d) && !(th2 instanceof vj.c) && !(th2 instanceof IllegalStateException) && !(th2 instanceof NullPointerException) && !(th2 instanceof IllegalArgumentException) && !(th2 instanceof vj.a)) {
            return false;
        }
        return true;
    }

    public static b j(b bVar) {
        e<? super b, ? extends b> eVar = f39397m;
        if (eVar != null) {
            return (b) b(eVar, bVar);
        }
        return bVar;
    }

    public static <T> rj.e<T> k(rj.e<T> eVar) {
        e<? super rj.e, ? extends rj.e> eVar2 = f39393i;
        if (eVar2 != null) {
            return (rj.e) b(eVar2, eVar);
        }
        return eVar;
    }

    public static <T> g<T> l(g<T> gVar) {
        e<? super g, ? extends g> eVar = f39396l;
        if (eVar != null) {
            return (g) b(eVar, gVar);
        }
        return gVar;
    }

    public static <T> j<T> m(j<T> jVar) {
        e<? super j, ? extends j> eVar = f39395k;
        if (eVar != null) {
            return (j) b(eVar, jVar);
        }
        return jVar;
    }

    public static <T> wj.a<T> n(wj.a<T> aVar) {
        e<? super wj.a, ? extends wj.a> eVar = f39394j;
        if (eVar != null) {
            return (wj.a) b(eVar, aVar);
        }
        return aVar;
    }

    public static m o(m mVar) {
        e<? super m, ? extends m> eVar = f39391g;
        if (eVar == null) {
            return mVar;
        }
        return (m) b(eVar, mVar);
    }

    public static void p(Throwable th2) {
        d<? super Throwable> dVar = f39385a;
        if (th2 == null) {
            th2 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        } else if (!i(th2)) {
            th2 = new f(th2);
        }
        if (dVar != null) {
            try {
                dVar.accept(th2);
                return;
            } catch (Throwable th3) {
                th3.printStackTrace();
                x(th3);
            }
        }
        th2.printStackTrace();
        x(th2);
    }

    public static m q(m mVar) {
        e<? super m, ? extends m> eVar = f39392h;
        if (eVar == null) {
            return mVar;
        }
        return (m) b(eVar, mVar);
    }

    public static Runnable r(Runnable runnable) {
        zj.b.d(runnable, "run is null");
        e<? super Runnable, ? extends Runnable> eVar = f39386b;
        if (eVar == null) {
            return runnable;
        }
        return (Runnable) b(eVar, runnable);
    }

    public static c s(b bVar, c cVar) {
        xj.b<? super b, ? super c, ? extends c> bVar2 = f39401q;
        if (bVar2 != null) {
            return (c) a(bVar2, bVar, cVar);
        }
        return cVar;
    }

    public static <T> h<? super T> t(g<T> gVar, h<? super T> hVar) {
        xj.b<? super g, ? super h, ? extends h> bVar = f39399o;
        if (bVar != null) {
            return (h) a(bVar, gVar, hVar);
        }
        return hVar;
    }

    public static <T> l<? super T> u(j<T> jVar, l<? super T> lVar) {
        xj.b<? super j, ? super l, ? extends l> bVar = f39400p;
        if (bVar != null) {
            return (l) a(bVar, jVar, lVar);
        }
        return lVar;
    }

    public static <T> to.b<? super T> v(rj.e<T> eVar, to.b<? super T> bVar) {
        xj.b<? super rj.e, ? super to.b, ? extends to.b> bVar2 = f39398n;
        if (bVar2 != null) {
            return (to.b) a(bVar2, eVar, bVar);
        }
        return bVar;
    }

    public static void w(d<? super Throwable> dVar) {
        if (!f39402r) {
            f39385a = dVar;
            return;
        }
        throw new IllegalStateException("Plugins can't be changed anymore");
    }

    static void x(Throwable th2) {
        Thread currentThread = Thread.currentThread();
        currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th2);
    }
}
