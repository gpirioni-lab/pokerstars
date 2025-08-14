package dk;

import ak.g;
import androidx.camera.view.h;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import rj.e;
import rj.f;

public final class k<T> extends wj.a<T> {

    /* renamed from: b  reason: collision with root package name */
    final e<T> f38240b;

    /* renamed from: c  reason: collision with root package name */
    final AtomicReference<c<T>> f38241c;

    /* renamed from: d  reason: collision with root package name */
    final int f38242d;

    /* renamed from: e  reason: collision with root package name */
    final to.a<T> f38243e;

    static final class a<T> implements to.a<T> {

        /* renamed from: a  reason: collision with root package name */
        private final AtomicReference<c<T>> f38244a;

        /* renamed from: b  reason: collision with root package name */
        private final int f38245b;

        a(AtomicReference<c<T>> atomicReference, int i10) {
            this.f38244a = atomicReference;
            this.f38245b = i10;
        }

        public void a(to.b<? super T> bVar) {
            c<T> cVar;
            b bVar2 = new b(bVar);
            bVar.b(bVar2);
            while (true) {
                cVar = this.f38244a.get();
                if (cVar == null || cVar.isDisposed()) {
                    c<T> cVar2 = new c<>(this.f38244a, this.f38245b);
                    if (!h.a(this.f38244a, cVar, cVar2)) {
                        continue;
                    } else {
                        cVar = cVar2;
                    }
                }
                if (cVar.a(bVar2)) {
                    break;
                }
            }
            if (bVar2.get() == Long.MIN_VALUE) {
                cVar.f(bVar2);
            } else {
                bVar2.f38247b = cVar;
            }
            cVar.e();
        }
    }

    static final class b<T> extends AtomicLong implements to.c {
        private static final long serialVersionUID = -4453897557930727610L;

        /* renamed from: a  reason: collision with root package name */
        final to.b<? super T> f38246a;

        /* renamed from: b  reason: collision with root package name */
        volatile c<T> f38247b;

        /* renamed from: c  reason: collision with root package name */
        long f38248c;

        b(to.b<? super T> bVar) {
            this.f38246a = bVar;
        }

        public void cancel() {
            c<T> cVar;
            if (get() != Long.MIN_VALUE && getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE && (cVar = this.f38247b) != null) {
                cVar.f(this);
                cVar.e();
            }
        }

        public void request(long j10) {
            if (kk.c.validate(j10)) {
                lk.c.b(this, j10);
                c<T> cVar = this.f38247b;
                if (cVar != null) {
                    cVar.e();
                }
            }
        }
    }

    static final class c<T> extends AtomicInteger implements f<T>, uj.b {

        /* renamed from: i  reason: collision with root package name */
        static final b[] f38249i = new b[0];

        /* renamed from: j  reason: collision with root package name */
        static final b[] f38250j = new b[0];
        private static final long serialVersionUID = -202316842419149694L;

        /* renamed from: a  reason: collision with root package name */
        final AtomicReference<c<T>> f38251a;

        /* renamed from: b  reason: collision with root package name */
        final int f38252b;

        /* renamed from: c  reason: collision with root package name */
        final AtomicReference<b<T>[]> f38253c = new AtomicReference<>(f38249i);

        /* renamed from: d  reason: collision with root package name */
        final AtomicBoolean f38254d;

        /* renamed from: e  reason: collision with root package name */
        final AtomicReference<to.c> f38255e = new AtomicReference<>();

        /* renamed from: f  reason: collision with root package name */
        volatile Object f38256f;

        /* renamed from: g  reason: collision with root package name */
        int f38257g;

        /* renamed from: h  reason: collision with root package name */
        volatile g<T> f38258h;

        c(AtomicReference<c<T>> atomicReference, int i10) {
            this.f38251a = atomicReference;
            this.f38254d = new AtomicBoolean();
            this.f38252b = i10;
        }

        /* access modifiers changed from: package-private */
        public boolean a(b<T> bVar) {
            b[] bVarArr;
            b[] bVarArr2;
            do {
                bVarArr = (b[]) this.f38253c.get();
                if (bVarArr == f38250j) {
                    return false;
                }
                int length = bVarArr.length;
                bVarArr2 = new b[(length + 1)];
                System.arraycopy(bVarArr, 0, bVarArr2, 0, length);
                bVarArr2[length] = bVar;
            } while (!h.a(this.f38253c, bVarArr, bVarArr2));
            return true;
        }

        public void b(to.c cVar) {
            if (kk.c.setOnce(this.f38255e, cVar)) {
                if (cVar instanceof ak.e) {
                    ak.e eVar = (ak.e) cVar;
                    int requestFusion = eVar.requestFusion(7);
                    if (requestFusion == 1) {
                        this.f38257g = requestFusion;
                        this.f38258h = eVar;
                        this.f38256f = lk.g.complete();
                        e();
                        return;
                    } else if (requestFusion == 2) {
                        this.f38257g = requestFusion;
                        this.f38258h = eVar;
                        cVar.request((long) this.f38252b);
                        return;
                    }
                }
                this.f38258h = new hk.a(this.f38252b);
                cVar.request((long) this.f38252b);
            }
        }

        /* access modifiers changed from: package-private */
        public boolean d(Object obj, boolean z10) {
            int i10 = 0;
            if (obj != null) {
                if (!lk.g.isComplete(obj)) {
                    Throwable error = lk.g.getError(obj);
                    h.a(this.f38251a, this, (Object) null);
                    b[] bVarArr = (b[]) this.f38253c.getAndSet(f38250j);
                    if (bVarArr.length != 0) {
                        int length = bVarArr.length;
                        while (i10 < length) {
                            bVarArr[i10].f38246a.onError(error);
                            i10++;
                        }
                    } else {
                        nk.a.p(error);
                    }
                    return true;
                } else if (z10) {
                    h.a(this.f38251a, this, (Object) null);
                    b[] bVarArr2 = (b[]) this.f38253c.getAndSet(f38250j);
                    int length2 = bVarArr2.length;
                    while (i10 < length2) {
                        bVarArr2[i10].f38246a.onComplete();
                        i10++;
                    }
                    return true;
                }
            }
            return false;
        }

        public void dispose() {
            b<T>[] bVarArr = this.f38253c.get();
            b<T>[] bVarArr2 = f38250j;
            if (bVarArr != bVarArr2 && ((b[]) this.f38253c.getAndSet(bVarArr2)) != bVarArr2) {
                h.a(this.f38251a, this, (Object) null);
                kk.c.cancel(this.f38255e);
            }
        }

        /* access modifiers changed from: package-private */
        /* JADX WARNING: Code restructure failed: missing block: B:73:0x0136, code lost:
            if (r11 == 0) goto L_0x0149;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:74:0x0138, code lost:
            r3 = 1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:75:0x013b, code lost:
            if (r1.f38257g == 1) goto L_0x014a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:76:0x013d, code lost:
            r1.f38255e.get().request(r12);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:77:0x0149, code lost:
            r3 = 1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:79:0x014e, code lost:
            if (r14 == 0) goto L_0x0154;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:80:0x0150, code lost:
            if (r8 != false) goto L_0x0154;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:93:0x0014, code lost:
            continue;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void e() {
            /*
                r25 = this;
                r1 = r25
                int r0 = r25.getAndIncrement()
                if (r0 == 0) goto L_0x0009
                return
            L_0x0009:
                java.util.concurrent.atomic.AtomicReference<dk.k$b<T>[]> r2 = r1.f38253c
                java.lang.Object r0 = r2.get()
                dk.k$b[] r0 = (dk.k.b[]) r0
                r3 = 1
                r4 = r0
                r5 = 1
            L_0x0014:
                java.lang.Object r0 = r1.f38256f
                ak.g<T> r6 = r1.f38258h
                if (r6 == 0) goto L_0x0023
                boolean r8 = r6.isEmpty()
                if (r8 == 0) goto L_0x0021
                goto L_0x0023
            L_0x0021:
                r8 = 0
                goto L_0x0024
            L_0x0023:
                r8 = 1
            L_0x0024:
                boolean r0 = r1.d(r0, r8)
                if (r0 == 0) goto L_0x002b
                return
            L_0x002b:
                if (r8 != 0) goto L_0x0154
                int r0 = r4.length
                int r9 = r4.length
                r12 = 0
                r13 = 0
                r14 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            L_0x0036:
                r16 = -9223372036854775808
                if (r12 >= r9) goto L_0x0052
                r7 = r4[r12]
                long r18 = r7.get()
                int r20 = (r18 > r16 ? 1 : (r18 == r16 ? 0 : -1))
                if (r20 == 0) goto L_0x004d
                long r10 = r7.f38248c
                long r10 = r18 - r10
                long r14 = java.lang.Math.min(r14, r10)
                goto L_0x004f
            L_0x004d:
                int r13 = r13 + 1
            L_0x004f:
                int r12 = r12 + 1
                goto L_0x0036
            L_0x0052:
                r9 = 1
                if (r0 != r13) goto L_0x0090
                java.lang.Object r0 = r1.f38256f
                java.lang.Object r7 = r6.poll()     // Catch:{ all -> 0x005d }
                goto L_0x0074
            L_0x005d:
                r0 = move-exception
                r6 = r0
                vj.b.b(r6)
                java.util.concurrent.atomic.AtomicReference<to.c> r0 = r1.f38255e
                java.lang.Object r0 = r0.get()
                to.c r0 = (to.c) r0
                r0.cancel()
                java.lang.Object r0 = lk.g.error(r6)
                r1.f38256f = r0
                r7 = 0
            L_0x0074:
                if (r7 != 0) goto L_0x0078
                r7 = 1
                goto L_0x0079
            L_0x0078:
                r7 = 0
            L_0x0079:
                boolean r0 = r1.d(r0, r7)
                if (r0 == 0) goto L_0x0080
                return
            L_0x0080:
                int r0 = r1.f38257g
                if (r0 == r3) goto L_0x0014
                java.util.concurrent.atomic.AtomicReference<to.c> r0 = r1.f38255e
                java.lang.Object r0 = r0.get()
                to.c r0 = (to.c) r0
                r0.request(r9)
                goto L_0x0014
            L_0x0090:
                r11 = 0
            L_0x0091:
                long r12 = (long) r11
                int r0 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
                if (r0 >= 0) goto L_0x0136
                java.lang.Object r0 = r1.f38256f
                java.lang.Object r8 = r6.poll()     // Catch:{ all -> 0x009d }
                goto L_0x00b4
            L_0x009d:
                r0 = move-exception
                r8 = r0
                vj.b.b(r8)
                java.util.concurrent.atomic.AtomicReference<to.c> r0 = r1.f38255e
                java.lang.Object r0 = r0.get()
                to.c r0 = (to.c) r0
                r0.cancel()
                java.lang.Object r0 = lk.g.error(r8)
                r1.f38256f = r0
                r8 = 0
            L_0x00b4:
                if (r8 != 0) goto L_0x00b8
                r7 = 1
                goto L_0x00b9
            L_0x00b8:
                r7 = 0
            L_0x00b9:
                boolean r0 = r1.d(r0, r7)
                if (r0 == 0) goto L_0x00c0
                return
            L_0x00c0:
                if (r7 == 0) goto L_0x00c5
                r8 = r7
                goto L_0x0136
            L_0x00c5:
                java.lang.Object r0 = lk.g.getValue(r8)
                int r8 = r4.length
                r12 = 0
                r13 = 0
            L_0x00cc:
                if (r12 >= r8) goto L_0x0102
                r3 = r4[r12]
                long r22 = r3.get()
                int r24 = (r22 > r16 ? 1 : (r22 == r16 ? 0 : -1))
                if (r24 == 0) goto L_0x00f0
                r20 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                int r24 = (r22 > r20 ? 1 : (r22 == r20 ? 0 : -1))
                r22 = r6
                r23 = r7
                if (r24 == 0) goto L_0x00ea
                long r6 = r3.f38248c
                long r6 = r6 + r9
                r3.f38248c = r6
            L_0x00ea:
                to.b<? super T> r3 = r3.f38246a
                r3.onNext(r0)
                goto L_0x00fa
            L_0x00f0:
                r22 = r6
                r23 = r7
                r20 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                r13 = 1
            L_0x00fa:
                int r12 = r12 + 1
                r6 = r22
                r7 = r23
                r3 = 1
                goto L_0x00cc
            L_0x0102:
                r22 = r6
                r23 = r7
                r20 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                int r11 = r11 + 1
                java.lang.Object r0 = r2.get()
                dk.k$b[] r0 = (dk.k.b[]) r0
                if (r13 != 0) goto L_0x011f
                if (r0 == r4) goto L_0x0118
                goto L_0x011f
            L_0x0118:
                r6 = r22
                r8 = r23
                r3 = 1
                goto L_0x0091
            L_0x011f:
                if (r11 == 0) goto L_0x0132
                int r3 = r1.f38257g
                r4 = 1
                if (r3 == r4) goto L_0x0132
                java.util.concurrent.atomic.AtomicReference<to.c> r3 = r1.f38255e
                java.lang.Object r3 = r3.get()
                to.c r3 = (to.c) r3
                long r6 = (long) r11
                r3.request(r6)
            L_0x0132:
                r4 = r0
                r3 = 1
                goto L_0x0014
            L_0x0136:
                if (r11 == 0) goto L_0x0149
                int r0 = r1.f38257g
                r3 = 1
                if (r0 == r3) goto L_0x014a
                java.util.concurrent.atomic.AtomicReference<to.c> r0 = r1.f38255e
                java.lang.Object r0 = r0.get()
                to.c r0 = (to.c) r0
                r0.request(r12)
                goto L_0x014a
            L_0x0149:
                r3 = 1
            L_0x014a:
                r6 = 0
                int r0 = (r14 > r6 ? 1 : (r14 == r6 ? 0 : -1))
                if (r0 == 0) goto L_0x0154
                if (r8 != 0) goto L_0x0154
                goto L_0x0014
            L_0x0154:
                int r0 = -r5
                int r5 = r1.addAndGet(r0)
                if (r5 != 0) goto L_0x015c
                return
            L_0x015c:
                java.lang.Object r0 = r2.get()
                r4 = r0
                dk.k$b[] r4 = (dk.k.b[]) r4
                goto L_0x0014
            */
            throw new UnsupportedOperationException("Method not decompiled: dk.k.c.e():void");
        }

        /* access modifiers changed from: package-private */
        public void f(b<T> bVar) {
            b[] bVarArr;
            b[] bVarArr2;
            do {
                bVarArr = (b[]) this.f38253c.get();
                int length = bVarArr.length;
                if (length != 0) {
                    int i10 = -1;
                    int i11 = 0;
                    while (true) {
                        if (i11 >= length) {
                            break;
                        } else if (bVarArr[i11].equals(bVar)) {
                            i10 = i11;
                            break;
                        } else {
                            i11++;
                        }
                    }
                    if (i10 >= 0) {
                        if (length == 1) {
                            bVarArr2 = f38249i;
                        } else {
                            b[] bVarArr3 = new b[(length - 1)];
                            System.arraycopy(bVarArr, 0, bVarArr3, 0, i10);
                            System.arraycopy(bVarArr, i10 + 1, bVarArr3, i10, (length - i10) - 1);
                            bVarArr2 = bVarArr3;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } while (!h.a(this.f38253c, bVarArr, bVarArr2));
        }

        public boolean isDisposed() {
            return this.f38253c.get() == f38250j;
        }

        public void onComplete() {
            if (this.f38256f == null) {
                this.f38256f = lk.g.complete();
                e();
            }
        }

        public void onError(Throwable th2) {
            if (this.f38256f == null) {
                this.f38256f = lk.g.error(th2);
                e();
                return;
            }
            nk.a.p(th2);
        }

        public void onNext(T t10) {
            if (this.f38257g != 0 || this.f38258h.offer(t10)) {
                e();
            } else {
                onError(new vj.c("Prefetch queue is full?!"));
            }
        }
    }

    private k(to.a<T> aVar, e<T> eVar, AtomicReference<c<T>> atomicReference, int i10) {
        this.f38243e = aVar;
        this.f38240b = eVar;
        this.f38241c = atomicReference;
        this.f38242d = i10;
    }

    public static <T> wj.a<T> w(e<T> eVar, int i10) {
        AtomicReference atomicReference = new AtomicReference();
        return nk.a.n(new k(new a(atomicReference, i10), eVar, atomicReference, i10));
    }

    /* access modifiers changed from: protected */
    public void r(to.b<? super T> bVar) {
        this.f38243e.a(bVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:0:0x0000 A[LOOP_START, MTH_ENTER_BLOCK] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void u(xj.d<? super uj.b> r5) {
        /*
            r4 = this;
        L_0x0000:
            java.util.concurrent.atomic.AtomicReference<dk.k$c<T>> r0 = r4.f38241c
            java.lang.Object r0 = r0.get()
            dk.k$c r0 = (dk.k.c) r0
            if (r0 == 0) goto L_0x0010
            boolean r1 = r0.isDisposed()
            if (r1 == 0) goto L_0x0023
        L_0x0010:
            dk.k$c r1 = new dk.k$c
            java.util.concurrent.atomic.AtomicReference<dk.k$c<T>> r2 = r4.f38241c
            int r3 = r4.f38242d
            r1.<init>(r2, r3)
            java.util.concurrent.atomic.AtomicReference<dk.k$c<T>> r2 = r4.f38241c
            boolean r0 = androidx.camera.view.h.a(r2, r0, r1)
            if (r0 != 0) goto L_0x0022
            goto L_0x0000
        L_0x0022:
            r0 = r1
        L_0x0023:
            java.util.concurrent.atomic.AtomicBoolean r1 = r0.f38254d
            boolean r1 = r1.get()
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L_0x0036
            java.util.concurrent.atomic.AtomicBoolean r1 = r0.f38254d
            boolean r1 = r1.compareAndSet(r3, r2)
            if (r1 == 0) goto L_0x0036
            goto L_0x0037
        L_0x0036:
            r2 = 0
        L_0x0037:
            r5.accept(r0)     // Catch:{ all -> 0x0042 }
            if (r2 == 0) goto L_0x0041
            rj.e<T> r5 = r4.f38240b
            r5.q(r0)
        L_0x0041:
            return
        L_0x0042:
            r5 = move-exception
            vj.b.b(r5)
            java.lang.RuntimeException r5 = lk.e.c(r5)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: dk.k.u(xj.d):void");
    }
}
