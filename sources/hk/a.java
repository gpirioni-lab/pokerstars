package hk;

import ak.f;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;
import lk.i;

public final class a<E> extends AtomicReferenceArray<E> implements f<E> {

    /* renamed from: f  reason: collision with root package name */
    private static final Integer f38691f = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096);
    private static final long serialVersionUID = -1296597691183856449L;

    /* renamed from: a  reason: collision with root package name */
    final int f38692a = (length() - 1);

    /* renamed from: b  reason: collision with root package name */
    final AtomicLong f38693b = new AtomicLong();

    /* renamed from: c  reason: collision with root package name */
    long f38694c;

    /* renamed from: d  reason: collision with root package name */
    final AtomicLong f38695d = new AtomicLong();

    /* renamed from: e  reason: collision with root package name */
    final int f38696e;

    public a(int i10) {
        super(i.a(i10));
        this.f38696e = Math.min(i10 / 4, f38691f.intValue());
    }

    /* access modifiers changed from: package-private */
    public int a(long j10) {
        return this.f38692a & ((int) j10);
    }

    /* access modifiers changed from: package-private */
    public int b(long j10, int i10) {
        return ((int) j10) & i10;
    }

    /* access modifiers changed from: package-private */
    public E c(int i10) {
        return get(i10);
    }

    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void d(long j10) {
        this.f38695d.lazySet(j10);
    }

    /* access modifiers changed from: package-private */
    public void e(int i10, E e10) {
        lazySet(i10, e10);
    }

    /* access modifiers changed from: package-private */
    public void f(long j10) {
        this.f38693b.lazySet(j10);
    }

    public boolean isEmpty() {
        return this.f38693b.get() == this.f38695d.get();
    }

    public boolean offer(E e10) {
        if (e10 != null) {
            int i10 = this.f38692a;
            long j10 = this.f38693b.get();
            int b10 = b(j10, i10);
            if (j10 >= this.f38694c) {
                long j11 = ((long) this.f38696e) + j10;
                if (c(b(j11, i10)) == null) {
                    this.f38694c = j11;
                } else if (c(b10) != null) {
                    return false;
                }
            }
            e(b10, e10);
            f(j10 + 1);
            return true;
        }
        throw new NullPointerException("Null is not a valid element");
    }

    public E poll() {
        long j10 = this.f38695d.get();
        int a10 = a(j10);
        E c10 = c(a10);
        if (c10 == null) {
            return null;
        }
        d(j10 + 1);
        e(a10, (Object) null);
        return c10;
    }
}
