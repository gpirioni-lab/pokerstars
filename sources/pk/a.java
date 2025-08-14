package pk;

import androidx.camera.view.h;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import lk.a;
import lk.e;
import lk.g;
import rj.l;
import uj.b;

public final class a<T> extends c<T> {

    /* renamed from: h  reason: collision with root package name */
    private static final Object[] f39464h = new Object[0];

    /* renamed from: i  reason: collision with root package name */
    static final C0692a[] f39465i = new C0692a[0];

    /* renamed from: j  reason: collision with root package name */
    static final C0692a[] f39466j = new C0692a[0];

    /* renamed from: a  reason: collision with root package name */
    final AtomicReference<Object> f39467a;

    /* renamed from: b  reason: collision with root package name */
    final AtomicReference<C0692a<T>[]> f39468b;

    /* renamed from: c  reason: collision with root package name */
    final ReadWriteLock f39469c;

    /* renamed from: d  reason: collision with root package name */
    final Lock f39470d;

    /* renamed from: e  reason: collision with root package name */
    final Lock f39471e;

    /* renamed from: f  reason: collision with root package name */
    final AtomicReference<Throwable> f39472f;

    /* renamed from: g  reason: collision with root package name */
    long f39473g;

    /* renamed from: pk.a$a  reason: collision with other inner class name */
    static final class C0692a<T> implements b, a.C0685a<Object> {

        /* renamed from: a  reason: collision with root package name */
        final l<? super T> f39474a;

        /* renamed from: b  reason: collision with root package name */
        final a<T> f39475b;

        /* renamed from: c  reason: collision with root package name */
        boolean f39476c;

        /* renamed from: d  reason: collision with root package name */
        boolean f39477d;

        /* renamed from: e  reason: collision with root package name */
        lk.a<Object> f39478e;

        /* renamed from: f  reason: collision with root package name */
        boolean f39479f;

        /* renamed from: g  reason: collision with root package name */
        volatile boolean f39480g;

        /* renamed from: h  reason: collision with root package name */
        long f39481h;

        C0692a(l<? super T> lVar, a<T> aVar) {
            this.f39474a = lVar;
            this.f39475b = aVar;
        }

        /* access modifiers changed from: package-private */
        /* JADX WARNING: Code restructure failed: missing block: B:19:0x0031, code lost:
            if (r0 == null) goto L_?;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:21:0x0037, code lost:
            if (test(r0) == false) goto L_0x003a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:22:0x0039, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:23:0x003a, code lost:
            b();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:31:?, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:32:?, code lost:
            return;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void a() {
            /*
                r4 = this;
                boolean r0 = r4.f39480g
                if (r0 == 0) goto L_0x0005
                return
            L_0x0005:
                monitor-enter(r4)
                boolean r0 = r4.f39480g     // Catch:{ all -> 0x003e }
                if (r0 == 0) goto L_0x000c
                monitor-exit(r4)     // Catch:{ all -> 0x003e }
                return
            L_0x000c:
                boolean r0 = r4.f39476c     // Catch:{ all -> 0x003e }
                if (r0 == 0) goto L_0x0012
                monitor-exit(r4)     // Catch:{ all -> 0x003e }
                return
            L_0x0012:
                pk.a<T> r0 = r4.f39475b     // Catch:{ all -> 0x003e }
                java.util.concurrent.locks.Lock r1 = r0.f39470d     // Catch:{ all -> 0x003e }
                r1.lock()     // Catch:{ all -> 0x003e }
                long r2 = r0.f39473g     // Catch:{ all -> 0x003e }
                r4.f39481h = r2     // Catch:{ all -> 0x003e }
                java.util.concurrent.atomic.AtomicReference<java.lang.Object> r0 = r0.f39467a     // Catch:{ all -> 0x003e }
                java.lang.Object r0 = r0.get()     // Catch:{ all -> 0x003e }
                r1.unlock()     // Catch:{ all -> 0x003e }
                r1 = 1
                if (r0 == 0) goto L_0x002b
                r2 = 1
                goto L_0x002c
            L_0x002b:
                r2 = 0
            L_0x002c:
                r4.f39477d = r2     // Catch:{ all -> 0x003e }
                r4.f39476c = r1     // Catch:{ all -> 0x003e }
                monitor-exit(r4)     // Catch:{ all -> 0x003e }
                if (r0 == 0) goto L_0x003d
                boolean r0 = r4.test(r0)
                if (r0 == 0) goto L_0x003a
                return
            L_0x003a:
                r4.b()
            L_0x003d:
                return
            L_0x003e:
                r0 = move-exception
                monitor-exit(r4)     // Catch:{ all -> 0x003e }
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: pk.a.C0692a.a():void");
        }

        /* access modifiers changed from: package-private */
        /* JADX WARNING: Code restructure failed: missing block: B:12:0x0013, code lost:
            r0.c(r2);
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void b() {
            /*
                r2 = this;
            L_0x0000:
                boolean r0 = r2.f39480g
                if (r0 == 0) goto L_0x0005
                return
            L_0x0005:
                monitor-enter(r2)
                lk.a<java.lang.Object> r0 = r2.f39478e     // Catch:{ all -> 0x0017 }
                if (r0 != 0) goto L_0x000f
                r0 = 0
                r2.f39477d = r0     // Catch:{ all -> 0x0017 }
                monitor-exit(r2)     // Catch:{ all -> 0x0017 }
                return
            L_0x000f:
                r1 = 0
                r2.f39478e = r1     // Catch:{ all -> 0x0017 }
                monitor-exit(r2)     // Catch:{ all -> 0x0017 }
                r0.c(r2)
                goto L_0x0000
            L_0x0017:
                r0 = move-exception
                monitor-exit(r2)     // Catch:{ all -> 0x0017 }
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: pk.a.C0692a.b():void");
        }

        /* access modifiers changed from: package-private */
        /* JADX WARNING: Code restructure failed: missing block: B:25:0x0031, code lost:
            r3.f39479f = true;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void c(java.lang.Object r4, long r5) {
            /*
                r3 = this;
                boolean r0 = r3.f39480g
                if (r0 == 0) goto L_0x0005
                return
            L_0x0005:
                boolean r0 = r3.f39479f
                if (r0 != 0) goto L_0x0037
                monitor-enter(r3)
                boolean r0 = r3.f39480g     // Catch:{ all -> 0x0034 }
                if (r0 == 0) goto L_0x0010
                monitor-exit(r3)     // Catch:{ all -> 0x0034 }
                return
            L_0x0010:
                long r0 = r3.f39481h     // Catch:{ all -> 0x0034 }
                int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
                if (r2 != 0) goto L_0x0018
                monitor-exit(r3)     // Catch:{ all -> 0x0034 }
                return
            L_0x0018:
                boolean r5 = r3.f39477d     // Catch:{ all -> 0x0034 }
                if (r5 == 0) goto L_0x002d
                lk.a<java.lang.Object> r5 = r3.f39478e     // Catch:{ all -> 0x0034 }
                if (r5 != 0) goto L_0x0028
                lk.a r5 = new lk.a     // Catch:{ all -> 0x0034 }
                r6 = 4
                r5.<init>(r6)     // Catch:{ all -> 0x0034 }
                r3.f39478e = r5     // Catch:{ all -> 0x0034 }
            L_0x0028:
                r5.b(r4)     // Catch:{ all -> 0x0034 }
                monitor-exit(r3)     // Catch:{ all -> 0x0034 }
                return
            L_0x002d:
                r5 = 1
                r3.f39476c = r5     // Catch:{ all -> 0x0034 }
                monitor-exit(r3)     // Catch:{ all -> 0x0034 }
                r3.f39479f = r5
                goto L_0x0037
            L_0x0034:
                r4 = move-exception
                monitor-exit(r3)     // Catch:{ all -> 0x0034 }
                throw r4
            L_0x0037:
                r3.test(r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: pk.a.C0692a.c(java.lang.Object, long):void");
        }

        public void dispose() {
            if (!this.f39480g) {
                this.f39480g = true;
                this.f39475b.E(this);
            }
        }

        public boolean isDisposed() {
            return this.f39480g;
        }

        public boolean test(Object obj) {
            return this.f39480g || g.accept(obj, this.f39474a);
        }
    }

    a() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f39469c = reentrantReadWriteLock;
        this.f39470d = reentrantReadWriteLock.readLock();
        this.f39471e = reentrantReadWriteLock.writeLock();
        this.f39468b = new AtomicReference<>(f39465i);
        this.f39467a = new AtomicReference<>();
        this.f39472f = new AtomicReference<>();
    }

    public static <T> a<T> B(T t10) {
        return new a<>(t10);
    }

    /* access modifiers changed from: package-private */
    public boolean A(C0692a<T> aVar) {
        C0692a[] aVarArr;
        C0692a[] aVarArr2;
        do {
            aVarArr = (C0692a[]) this.f39468b.get();
            if (aVarArr == f39466j) {
                return false;
            }
            int length = aVarArr.length;
            aVarArr2 = new C0692a[(length + 1)];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = aVar;
        } while (!h.a(this.f39468b, aVarArr, aVarArr2));
        return true;
    }

    public T C() {
        Object obj = this.f39467a.get();
        if (g.isComplete(obj) || g.isError(obj)) {
            return null;
        }
        return g.getValue(obj);
    }

    public boolean D() {
        return g.isComplete(this.f39467a.get());
    }

    /* access modifiers changed from: package-private */
    public void E(C0692a<T> aVar) {
        C0692a<T>[] aVarArr;
        C0692a[] aVarArr2;
        do {
            aVarArr = (C0692a[]) this.f39468b.get();
            int length = aVarArr.length;
            if (length != 0) {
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
                        aVarArr2 = f39465i;
                    } else {
                        C0692a[] aVarArr3 = new C0692a[(length - 1)];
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
        } while (!h.a(this.f39468b, aVarArr, aVarArr2));
    }

    /* access modifiers changed from: package-private */
    public void F(Object obj) {
        this.f39471e.lock();
        this.f39473g++;
        this.f39467a.lazySet(obj);
        this.f39471e.unlock();
    }

    /* access modifiers changed from: package-private */
    public C0692a<T>[] G(Object obj) {
        AtomicReference<C0692a<T>[]> atomicReference = this.f39468b;
        C0692a<T>[] aVarArr = f39466j;
        C0692a<T>[] aVarArr2 = (C0692a[]) atomicReference.getAndSet(aVarArr);
        if (aVarArr2 != aVarArr) {
            F(obj);
        }
        return aVarArr2;
    }

    public void a(b bVar) {
        if (this.f39472f.get() != null) {
            bVar.dispose();
        }
    }

    public void onComplete() {
        if (h.a(this.f39472f, (Object) null, e.f39292a)) {
            Object complete = g.complete();
            for (C0692a c10 : G(complete)) {
                c10.c(complete, this.f39473g);
            }
        }
    }

    public void onError(Throwable th2) {
        zj.b.d(th2, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!h.a(this.f39472f, (Object) null, th2)) {
            nk.a.p(th2);
            return;
        }
        Object error = g.error(th2);
        for (C0692a c10 : G(error)) {
            c10.c(error, this.f39473g);
        }
    }

    public void onNext(T t10) {
        zj.b.d(t10, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f39472f.get() == null) {
            Object next = g.next(t10);
            F(next);
            for (C0692a c10 : (C0692a[]) this.f39468b.get()) {
                c10.c(next, this.f39473g);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void w(l<? super T> lVar) {
        C0692a aVar = new C0692a(lVar, this);
        lVar.a(aVar);
        if (!A(aVar)) {
            Throwable th2 = this.f39472f.get();
            if (th2 == e.f39292a) {
                lVar.onComplete();
            } else {
                lVar.onError(th2);
            }
        } else if (aVar.f39480g) {
            E(aVar);
        } else {
            aVar.a();
        }
    }

    a(T t10) {
        this();
        this.f39467a.lazySet(zj.b.d(t10, "defaultValue is null"));
    }
}
