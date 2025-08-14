package rj;

import nk.a;
import zj.b;

public abstract class g<T> implements i<T> {
    public final void b(h<? super T> hVar) {
        b.d(hVar, "observer is null");
        h<? super Object> t10 = a.t(this, hVar);
        b.d(t10, "The RxJavaPlugins.onSubscribe hook returned a null MaybeObserver. Please check the handler provided to RxJavaPlugins.setOnMaybeSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
        try {
            d(t10);
        } catch (NullPointerException e10) {
            throw e10;
        } catch (Throwable th2) {
            vj.b.b(th2);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th2);
            throw nullPointerException;
        }
    }

    public final b c() {
        return a.j(new ek.a(this));
    }

    /* access modifiers changed from: protected */
    public abstract void d(h<? super T> hVar);
}
