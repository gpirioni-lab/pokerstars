package qn;

import java.lang.Comparable;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import org.jetbrains.annotations.NotNull;
import qn.o0;

public class n0<T extends o0 & Comparable<? super T>> {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final AtomicIntegerFieldUpdater f45872b = AtomicIntegerFieldUpdater.newUpdater(n0.class, "_size");
    private volatile int _size;

    /* renamed from: a  reason: collision with root package name */
    private T[] f45873a;

    private final T[] f() {
        T[] tArr = this.f45873a;
        if (tArr == null) {
            T[] tArr2 = new o0[4];
            this.f45873a = tArr2;
            return tArr2;
        } else if (c() < tArr.length) {
            return tArr;
        } else {
            T[] tArr3 = (o0[]) Arrays.copyOf(tArr, c() * 2);
            this.f45873a = tArr3;
            return tArr3;
        }
    }

    private final void j(int i10) {
        f45872b.set(this, i10);
    }

    private final void k(int i10) {
        while (true) {
            int i11 = (i10 * 2) + 1;
            if (i11 < c()) {
                T[] tArr = this.f45873a;
                int i12 = i11 + 1;
                if (i12 < c() && ((Comparable) tArr[i12]).compareTo(tArr[i11]) < 0) {
                    i11 = i12;
                }
                if (((Comparable) tArr[i10]).compareTo(tArr[i11]) > 0) {
                    m(i10, i11);
                    i10 = i11;
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    private final void l(int i10) {
        while (i10 > 0) {
            T[] tArr = this.f45873a;
            int i11 = (i10 - 1) / 2;
            if (((Comparable) tArr[i11]).compareTo(tArr[i10]) > 0) {
                m(i10, i11);
                i10 = i11;
            } else {
                return;
            }
        }
    }

    private final void m(int i10, int i11) {
        T[] tArr = this.f45873a;
        T t10 = tArr[i11];
        T t11 = tArr[i10];
        tArr[i10] = t10;
        tArr[i11] = t11;
        t10.setIndex(i10);
        t11.setIndex(i11);
    }

    public final void a(@NotNull T t10) {
        t10.d(this);
        o0[] f10 = f();
        int c10 = c();
        j(c10 + 1);
        f10[c10] = t10;
        t10.setIndex(c10);
        l(c10);
    }

    public final T b() {
        T[] tArr = this.f45873a;
        if (tArr != null) {
            return tArr[0];
        }
        return null;
    }

    public final int c() {
        return f45872b.get(this);
    }

    public final boolean d() {
        return c() == 0;
    }

    public final T e() {
        T b10;
        synchronized (this) {
            b10 = b();
        }
        return b10;
    }

    public final boolean g(@NotNull T t10) {
        boolean z10;
        synchronized (this) {
            if (t10.c() == null) {
                z10 = false;
            } else {
                h(t10.getIndex());
                z10 = true;
            }
        }
        return z10;
    }

    @NotNull
    public final T h(int i10) {
        T[] tArr = this.f45873a;
        j(c() - 1);
        if (i10 < c()) {
            m(i10, c());
            int i11 = (i10 - 1) / 2;
            if (i10 <= 0 || ((Comparable) tArr[i10]).compareTo(tArr[i11]) >= 0) {
                k(i10);
            } else {
                m(i10, i11);
                l(i11);
            }
        }
        T t10 = tArr[c()];
        t10.d((n0<?>) null);
        t10.setIndex(-1);
        tArr[c()] = null;
        return t10;
    }

    public final T i() {
        T t10;
        synchronized (this) {
            if (c() > 0) {
                t10 = h(0);
            } else {
                t10 = null;
            }
        }
        return t10;
    }
}
