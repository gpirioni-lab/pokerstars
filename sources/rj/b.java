package rj;

import ck.c;
import ck.d;
import ck.e;
import ck.f;
import ck.h;
import java.util.concurrent.Callable;
import nk.a;
import xj.g;

public abstract class b implements d {
    public static b c() {
        return a.j(c.f30440a);
    }

    public static b d(d... dVarArr) {
        zj.b.d(dVarArr, "sources is null");
        if (dVarArr.length == 0) {
            return c();
        }
        if (dVarArr.length == 1) {
            return q(dVarArr[0]);
        }
        return a.j(new ck.a(dVarArr));
    }

    public static b f(xj.a aVar) {
        zj.b.d(aVar, "run is null");
        return a.j(new d(aVar));
    }

    public static b g(Callable<?> callable) {
        zj.b.d(callable, "callable is null");
        return a.j(new e(callable));
    }

    private static NullPointerException o(Throwable th2) {
        NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
        nullPointerException.initCause(th2);
        return nullPointerException;
    }

    public static b q(d dVar) {
        zj.b.d(dVar, "source is null");
        if (dVar instanceof b) {
            return a.j((b) dVar);
        }
        return a.j(new f(dVar));
    }

    public final void a(c cVar) {
        zj.b.d(cVar, "s is null");
        try {
            c s10 = a.s(this, cVar);
            zj.b.d(s10, "The RxJavaPlugins.onSubscribe hook returned a null CompletableObserver. Please check the handler provided to RxJavaPlugins.setOnCompletableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            n(s10);
        } catch (NullPointerException e10) {
            throw e10;
        } catch (Throwable th2) {
            vj.b.b(th2);
            a.p(th2);
            throw o(th2);
        }
    }

    public final <T> e<T> b(to.a<T> aVar) {
        zj.b.d(aVar, "next is null");
        return a.k(new fk.a(this, aVar));
    }

    public final b e(xj.a aVar) {
        zj.b.d(aVar, "onFinally is null");
        return a.j(new ck.b(this, aVar));
    }

    public final b h() {
        return i(zj.a.a());
    }

    public final b i(g<? super Throwable> gVar) {
        zj.b.d(gVar, "predicate is null");
        return a.j(new ck.g(this, gVar));
    }

    public final b j(d dVar) {
        zj.b.d(dVar, "other is null");
        return d(dVar, this);
    }

    public final uj.b k() {
        bk.e eVar = new bk.e();
        a(eVar);
        return eVar;
    }

    public final uj.b l(xj.a aVar) {
        zj.b.d(aVar, "onComplete is null");
        bk.d dVar = new bk.d(aVar);
        a(dVar);
        return dVar;
    }

    public final uj.b m(xj.a aVar, xj.d<? super Throwable> dVar) {
        zj.b.d(dVar, "onError is null");
        zj.b.d(aVar, "onComplete is null");
        bk.d dVar2 = new bk.d(dVar, aVar);
        a(dVar2);
        return dVar2;
    }

    /* access modifiers changed from: protected */
    public abstract void n(c cVar);

    public final <T> j<T> p() {
        if (this instanceof ak.b) {
            return ((ak.b) this).a();
        }
        return a.m(new h(this));
    }
}
