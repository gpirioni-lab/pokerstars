package gk;

import gk.n;
import java.util.concurrent.Callable;
import rj.j;
import rj.l;

public final class k<T> extends j<T> implements Callable {

    /* renamed from: a  reason: collision with root package name */
    private final T f38544a;

    public k(T t10) {
        this.f38544a = t10;
    }

    public T call() {
        return this.f38544a;
    }

    /* access modifiers changed from: protected */
    public void w(l<? super T> lVar) {
        n.a aVar = new n.a(lVar, this.f38544a);
        lVar.a(aVar);
        aVar.run();
    }
}
