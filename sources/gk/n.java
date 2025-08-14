package gk;

import ak.c;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import rj.k;
import rj.l;
import xj.e;
import zj.b;

public final class n {

    public static final class a<T> extends AtomicInteger implements c<T>, Runnable {
        private static final long serialVersionUID = 3880992722410194083L;

        /* renamed from: a  reason: collision with root package name */
        final l<? super T> f38561a;

        /* renamed from: b  reason: collision with root package name */
        final T f38562b;

        public a(l<? super T> lVar, T t10) {
            this.f38561a = lVar;
            this.f38562b = t10;
        }

        public void clear() {
            lazySet(3);
        }

        public void dispose() {
            set(3);
        }

        public boolean isDisposed() {
            return get() == 3;
        }

        public boolean isEmpty() {
            return get() != 1;
        }

        public boolean offer(T t10) {
            throw new UnsupportedOperationException("Should not be called!");
        }

        public T poll() throws Exception {
            if (get() != 1) {
                return null;
            }
            lazySet(3);
            return this.f38562b;
        }

        public int requestFusion(int i10) {
            if ((i10 & 1) == 0) {
                return 0;
            }
            lazySet(1);
            return 1;
        }

        public void run() {
            if (get() == 0 && compareAndSet(0, 2)) {
                this.f38561a.onNext(this.f38562b);
                if (get() == 2) {
                    lazySet(3);
                    this.f38561a.onComplete();
                }
            }
        }
    }

    public static <T, R> boolean a(k<T> kVar, l<? super R> lVar, e<? super T, ? extends k<? extends R>> eVar) {
        if (!(kVar instanceof Callable)) {
            return false;
        }
        try {
            Object call = ((Callable) kVar).call();
            if (call == null) {
                yj.c.complete((l<?>) lVar);
                return true;
            }
            try {
                k kVar2 = (k) b.d(eVar.apply(call), "The mapper returned a null ObservableSource");
                if (kVar2 instanceof Callable) {
                    try {
                        Object call2 = ((Callable) kVar2).call();
                        if (call2 == null) {
                            yj.c.complete((l<?>) lVar);
                            return true;
                        }
                        a aVar = new a(lVar, call2);
                        lVar.a(aVar);
                        aVar.run();
                    } catch (Throwable th2) {
                        vj.b.b(th2);
                        yj.c.error(th2, (l<?>) lVar);
                        return true;
                    }
                } else {
                    kVar2.b(lVar);
                }
                return true;
            } catch (Throwable th3) {
                vj.b.b(th3);
                yj.c.error(th3, (l<?>) lVar);
                return true;
            }
        } catch (Throwable th4) {
            vj.b.b(th4);
            yj.c.error(th4, (l<?>) lVar);
            return true;
        }
    }
}
