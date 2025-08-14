package hk;

import ak.f;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;
import lk.i;

public final class b<T> implements f<T> {

    /* renamed from: i  reason: collision with root package name */
    static final int f38697i = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();

    /* renamed from: j  reason: collision with root package name */
    private static final Object f38698j = new Object();

    /* renamed from: a  reason: collision with root package name */
    final AtomicLong f38699a = new AtomicLong();

    /* renamed from: b  reason: collision with root package name */
    int f38700b;

    /* renamed from: c  reason: collision with root package name */
    long f38701c;

    /* renamed from: d  reason: collision with root package name */
    final int f38702d;

    /* renamed from: e  reason: collision with root package name */
    AtomicReferenceArray<Object> f38703e;

    /* renamed from: f  reason: collision with root package name */
    final int f38704f;

    /* renamed from: g  reason: collision with root package name */
    AtomicReferenceArray<Object> f38705g;

    /* renamed from: h  reason: collision with root package name */
    final AtomicLong f38706h = new AtomicLong();

    public b(int i10) {
        int a10 = i.a(Math.max(8, i10));
        int i11 = a10 - 1;
        AtomicReferenceArray<Object> atomicReferenceArray = new AtomicReferenceArray<>(a10 + 1);
        this.f38703e = atomicReferenceArray;
        this.f38702d = i11;
        a(a10);
        this.f38705g = atomicReferenceArray;
        this.f38704f = i11;
        this.f38701c = (long) (i11 - 1);
        o(0);
    }

    private void a(int i10) {
        this.f38700b = Math.min(i10 / 4, f38697i);
    }

    private static int b(int i10) {
        return i10;
    }

    private static int c(long j10, int i10) {
        return b(((int) j10) & i10);
    }

    private long d() {
        return this.f38706h.get();
    }

    private long e() {
        return this.f38699a.get();
    }

    private long f() {
        return this.f38706h.get();
    }

    private static <E> Object g(AtomicReferenceArray<Object> atomicReferenceArray, int i10) {
        return atomicReferenceArray.get(i10);
    }

    private AtomicReferenceArray<Object> h(AtomicReferenceArray<Object> atomicReferenceArray, int i10) {
        int b10 = b(i10);
        AtomicReferenceArray<Object> atomicReferenceArray2 = (AtomicReferenceArray) g(atomicReferenceArray, b10);
        m(atomicReferenceArray, b10, (Object) null);
        return atomicReferenceArray2;
    }

    private long i() {
        return this.f38699a.get();
    }

    private T j(AtomicReferenceArray<Object> atomicReferenceArray, long j10, int i10) {
        this.f38705g = atomicReferenceArray;
        int c10 = c(j10, i10);
        T g10 = g(atomicReferenceArray, c10);
        if (g10 != null) {
            m(atomicReferenceArray, c10, (Object) null);
            l(j10 + 1);
        }
        return g10;
    }

    private void k(AtomicReferenceArray<Object> atomicReferenceArray, long j10, int i10, T t10, long j11) {
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
        this.f38703e = atomicReferenceArray2;
        this.f38701c = (j11 + j10) - 1;
        m(atomicReferenceArray2, i10, t10);
        n(atomicReferenceArray, atomicReferenceArray2);
        m(atomicReferenceArray, i10, f38698j);
        o(j10 + 1);
    }

    private void l(long j10) {
        this.f38706h.lazySet(j10);
    }

    private static void m(AtomicReferenceArray<Object> atomicReferenceArray, int i10, Object obj) {
        atomicReferenceArray.lazySet(i10, obj);
    }

    private void n(AtomicReferenceArray<Object> atomicReferenceArray, AtomicReferenceArray<Object> atomicReferenceArray2) {
        m(atomicReferenceArray, b(atomicReferenceArray.length() - 1), atomicReferenceArray2);
    }

    private void o(long j10) {
        this.f38699a.lazySet(j10);
    }

    private boolean p(AtomicReferenceArray<Object> atomicReferenceArray, T t10, long j10, int i10) {
        m(atomicReferenceArray, i10, t10);
        o(j10 + 1);
        return true;
    }

    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    public boolean isEmpty() {
        return i() == f();
    }

    public boolean offer(T t10) {
        if (t10 != null) {
            AtomicReferenceArray<Object> atomicReferenceArray = this.f38703e;
            long e10 = e();
            int i10 = this.f38702d;
            int c10 = c(e10, i10);
            if (e10 < this.f38701c) {
                return p(atomicReferenceArray, t10, e10, c10);
            }
            long j10 = ((long) this.f38700b) + e10;
            if (g(atomicReferenceArray, c(j10, i10)) == null) {
                this.f38701c = j10 - 1;
                return p(atomicReferenceArray, t10, e10, c10);
            } else if (g(atomicReferenceArray, c(1 + e10, i10)) == null) {
                return p(atomicReferenceArray, t10, e10, c10);
            } else {
                k(atomicReferenceArray, e10, c10, t10, (long) i10);
                return true;
            }
        } else {
            throw new NullPointerException("Null is not a valid element");
        }
    }

    public T poll() {
        boolean z10;
        AtomicReferenceArray<Object> atomicReferenceArray = this.f38705g;
        long d10 = d();
        int i10 = this.f38704f;
        int c10 = c(d10, i10);
        T g10 = g(atomicReferenceArray, c10);
        if (g10 == f38698j) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (g10 != null && !z10) {
            m(atomicReferenceArray, c10, (Object) null);
            l(d10 + 1);
            return g10;
        } else if (z10) {
            return j(h(atomicReferenceArray, i10 + 1), d10, i10);
        } else {
            return null;
        }
    }
}
