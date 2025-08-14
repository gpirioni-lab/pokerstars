package rj;

import dk.c;
import dk.f;
import dk.g;
import dk.h;
import dk.j;
import dk.k;
import dk.m;
import java.util.concurrent.Callable;
import to.a;
import xj.d;
import zj.b;

public abstract class e<T> implements a<T> {

    /* renamed from: a  reason: collision with root package name */
    static final int f39671a = Math.max(1, Integer.getInteger("rx2.buffer-size", 128).intValue());

    public static int b() {
        return f39671a;
    }

    public static <T> e<T> d(Throwable th2) {
        b.d(th2, "throwable is null");
        return e(zj.a.d(th2));
    }

    public static <T> e<T> e(Callable<? extends Throwable> callable) {
        b.d(callable, "errorSupplier is null");
        return nk.a.k(new c(callable));
    }

    public final void a(to.b<? super T> bVar) {
        if (bVar instanceof f) {
            q((f) bVar);
            return;
        }
        b.d(bVar, "s is null");
        q(new jk.b(bVar));
    }

    public final e<T> c(xj.a aVar) {
        b.d(aVar, "onFinally is null");
        return nk.a.k(new dk.b(this, aVar));
    }

    public final e<T> f(m mVar) {
        return g(mVar, false, b());
    }

    public final e<T> g(m mVar, boolean z10, int i10) {
        b.d(mVar, "scheduler is null");
        b.e(i10, "bufferSize");
        return nk.a.k(new f(this, mVar, z10, i10));
    }

    public final e<T> h() {
        return i(b(), false, true);
    }

    public final e<T> i(int i10, boolean z10, boolean z11) {
        b.e(i10, "bufferSize");
        return nk.a.k(new g(this, i10, z11, z10, zj.a.f40984c));
    }

    public final e<T> j() {
        return nk.a.k(new h(this));
    }

    public final e<T> k() {
        return nk.a.k(new j(this));
    }

    public final wj.a<T> l() {
        return m(b());
    }

    public final wj.a<T> m(int i10) {
        b.e(i10, "bufferSize");
        return k.w(this, i10);
    }

    public final e<T> n() {
        return l().v();
    }

    public final uj.b o(d<? super T> dVar, d<? super Throwable> dVar2) {
        return p(dVar, dVar2, zj.a.f40984c, dk.e.INSTANCE);
    }

    public final uj.b p(d<? super T> dVar, d<? super Throwable> dVar2, xj.a aVar, d<? super to.c> dVar3) {
        b.d(dVar, "onNext is null");
        b.d(dVar2, "onError is null");
        b.d(aVar, "onComplete is null");
        b.d(dVar3, "onSubscribe is null");
        jk.a aVar2 = new jk.a(dVar, dVar2, aVar, dVar3);
        q(aVar2);
        return aVar2;
    }

    public final void q(f<? super T> fVar) {
        b.d(fVar, "s is null");
        try {
            to.b<? super Object> v10 = nk.a.v(this, fVar);
            b.d(v10, "The RxJavaPlugins.onSubscribe hook returned a null FlowableSubscriber. Please check the handler provided to RxJavaPlugins.setOnFlowableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            r(v10);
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

    /* access modifiers changed from: protected */
    public abstract void r(to.b<? super T> bVar);

    public final e<T> s(m mVar) {
        b.d(mVar, "scheduler is null");
        return t(mVar, true);
    }

    public final e<T> t(m mVar, boolean z10) {
        b.d(mVar, "scheduler is null");
        return nk.a.k(new m(this, mVar, z10));
    }
}
