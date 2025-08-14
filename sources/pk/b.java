package pk;

import androidx.camera.view.h;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import rj.l;

public final class b<T> extends c<T> {

    /* renamed from: c  reason: collision with root package name */
    static final a[] f39482c = new a[0];

    /* renamed from: d  reason: collision with root package name */
    static final a[] f39483d = new a[0];

    /* renamed from: a  reason: collision with root package name */
    final AtomicReference<a<T>[]> f39484a = new AtomicReference<>(f39483d);

    /* renamed from: b  reason: collision with root package name */
    Throwable f39485b;

    static final class a<T> extends AtomicBoolean implements uj.b {
        private static final long serialVersionUID = 3562861878281475070L;

        /* renamed from: a  reason: collision with root package name */
        final l<? super T> f39486a;

        /* renamed from: b  reason: collision with root package name */
        final b<T> f39487b;

        a(l<? super T> lVar, b<T> bVar) {
            this.f39486a = lVar;
            this.f39487b = bVar;
        }

        public void a() {
            if (!get()) {
                this.f39486a.onComplete();
            }
        }

        public void b(Throwable th2) {
            if (get()) {
                nk.a.p(th2);
            } else {
                this.f39486a.onError(th2);
            }
        }

        public void c(T t10) {
            if (!get()) {
                this.f39486a.onNext(t10);
            }
        }

        public void dispose() {
            if (compareAndSet(false, true)) {
                this.f39487b.D(this);
            }
        }

        public boolean isDisposed() {
            return get();
        }
    }

    b() {
    }

    public static <T> b<T> B() {
        return new b<>();
    }

    /* access modifiers changed from: package-private */
    public boolean A(a<T> aVar) {
        a[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = (a[]) this.f39484a.get();
            if (aVarArr == f39482c) {
                return false;
            }
            int length = aVarArr.length;
            aVarArr2 = new a[(length + 1)];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = aVar;
        } while (!h.a(this.f39484a, aVarArr, aVarArr2));
        return true;
    }

    public boolean C() {
        return this.f39484a.get() == f39482c && this.f39485b == null;
    }

    /* access modifiers changed from: package-private */
    public void D(a<T> aVar) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = (a[]) this.f39484a.get();
            if (aVarArr != f39482c && aVarArr != f39483d) {
                int length = aVarArr.length;
                int i10 = -1;
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        break;
                    } else if (aVarArr[i11] == aVar) {
                        i10 = i11;
                        break;
                    } else {
                        i11++;
                    }
                }
                if (i10 >= 0) {
                    if (length == 1) {
                        aVarArr2 = f39483d;
                    } else {
                        a[] aVarArr3 = new a[(length - 1)];
                        System.arraycopy(aVarArr, 0, aVarArr3, 0, i10);
                        System.arraycopy(aVarArr, i10 + 1, aVarArr3, i10, (length - i10) - 1);
                        aVarArr2 = aVarArr3;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } while (!h.a(this.f39484a, aVarArr, aVarArr2));
    }

    public void a(uj.b bVar) {
        if (this.f39484a.get() == f39482c) {
            bVar.dispose();
        }
    }

    public void onComplete() {
        a<T>[] aVarArr = this.f39484a.get();
        a<T>[] aVarArr2 = f39482c;
        if (aVarArr != aVarArr2) {
            for (a a10 : (a[]) this.f39484a.getAndSet(aVarArr2)) {
                a10.a();
            }
        }
    }

    public void onError(Throwable th2) {
        zj.b.d(th2, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        a<T>[] aVarArr = this.f39484a.get();
        a<T>[] aVarArr2 = f39482c;
        if (aVarArr == aVarArr2) {
            nk.a.p(th2);
            return;
        }
        this.f39485b = th2;
        for (a b10 : (a[]) this.f39484a.getAndSet(aVarArr2)) {
            b10.b(th2);
        }
    }

    public void onNext(T t10) {
        zj.b.d(t10, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        for (a c10 : (a[]) this.f39484a.get()) {
            c10.c(t10);
        }
    }

    /* access modifiers changed from: protected */
    public void w(l<? super T> lVar) {
        a aVar = new a(lVar, this);
        lVar.a(aVar);
        if (!A(aVar)) {
            Throwable th2 = this.f39485b;
            if (th2 != null) {
                lVar.onError(th2);
            } else {
                lVar.onComplete();
            }
        } else if (aVar.isDisposed()) {
            D(aVar);
        }
    }
}
