package ck;

import java.util.concurrent.atomic.AtomicInteger;
import rj.b;
import rj.c;
import rj.d;
import yj.f;

public final class a extends b {

    /* renamed from: a  reason: collision with root package name */
    final d[] f30430a;

    /* renamed from: ck.a$a  reason: collision with other inner class name */
    static final class C0472a extends AtomicInteger implements c {
        private static final long serialVersionUID = -7965400327305809232L;

        /* renamed from: a  reason: collision with root package name */
        final c f30431a;

        /* renamed from: b  reason: collision with root package name */
        final d[] f30432b;

        /* renamed from: c  reason: collision with root package name */
        int f30433c;

        /* renamed from: d  reason: collision with root package name */
        final f f30434d = new f();

        C0472a(c cVar, d[] dVarArr) {
            this.f30431a = cVar;
            this.f30432b = dVarArr;
        }

        public void a(uj.b bVar) {
            this.f30434d.a(bVar);
        }

        /* access modifiers changed from: package-private */
        public void b() {
            if (!this.f30434d.isDisposed() && getAndIncrement() == 0) {
                d[] dVarArr = this.f30432b;
                while (!this.f30434d.isDisposed()) {
                    int i10 = this.f30433c;
                    this.f30433c = i10 + 1;
                    if (i10 == dVarArr.length) {
                        this.f30431a.onComplete();
                        return;
                    }
                    dVarArr[i10].a(this);
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        public void onComplete() {
            b();
        }

        public void onError(Throwable th2) {
            this.f30431a.onError(th2);
        }
    }

    public a(d[] dVarArr) {
        this.f30430a = dVarArr;
    }

    public void n(c cVar) {
        C0472a aVar = new C0472a(cVar, this.f30430a);
        cVar.a(aVar.f30434d);
        aVar.b();
    }
}
