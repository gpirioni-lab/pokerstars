package sn;

import androidx.concurrent.futures.b;
import com.google.common.util.concurrent.r;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.m0;
import org.jetbrains.annotations.NotNull;

public final class n {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f46467b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final AtomicIntegerFieldUpdater f46468c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final AtomicIntegerFieldUpdater f46469d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final AtomicIntegerFieldUpdater f46470e;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final AtomicReferenceArray<h> f46471a = new AtomicReferenceArray<>(128);
    private volatile int blockingTasksInBuffer;
    private volatile int consumerIndex;
    private volatile Object lastScheduledTask;
    private volatile int producerIndex;

    static {
        Class<n> cls = n.class;
        f46467b = AtomicReferenceFieldUpdater.newUpdater(cls, Object.class, "lastScheduledTask");
        f46468c = AtomicIntegerFieldUpdater.newUpdater(cls, "producerIndex");
        f46469d = AtomicIntegerFieldUpdater.newUpdater(cls, "consumerIndex");
        f46470e = AtomicIntegerFieldUpdater.newUpdater(cls, "blockingTasksInBuffer");
    }

    private final h b(h hVar) {
        if (d() == 127) {
            return hVar;
        }
        boolean z10 = true;
        if (hVar.f46455b.b() != 1) {
            z10 = false;
        }
        if (z10) {
            f46470e.incrementAndGet(this);
        }
        int i10 = f46468c.get(this) & 127;
        while (this.f46471a.get(i10) != null) {
            Thread.yield();
        }
        this.f46471a.lazySet(i10, hVar);
        f46468c.incrementAndGet(this);
        return null;
    }

    private final void c(h hVar) {
        if (hVar != null) {
            boolean z10 = true;
            if (hVar.f46455b.b() != 1) {
                z10 = false;
            }
            if (z10) {
                f46470e.decrementAndGet(this);
            }
        }
    }

    private final int d() {
        return f46468c.get(this) - f46469d.get(this);
    }

    private final h i() {
        h andSet;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f46469d;
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 - f46468c.get(this) == 0) {
                return null;
            }
            int i11 = i10 & 127;
            if (atomicIntegerFieldUpdater.compareAndSet(this, i10, i10 + 1) && (andSet = this.f46471a.getAndSet(i11, (Object) null)) != null) {
                c(andSet);
                return andSet;
            }
        }
    }

    private final boolean j(d dVar) {
        h i10 = i();
        if (i10 == null) {
            return false;
        }
        dVar.a(i10);
        return true;
    }

    private final h k(boolean z10) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        h hVar;
        do {
            atomicReferenceFieldUpdater = f46467b;
            hVar = (h) atomicReferenceFieldUpdater.get(this);
            if (hVar != null) {
                boolean z11 = true;
                if (hVar.f46455b.b() != 1) {
                    z11 = false;
                }
                if (z11 == z10) {
                }
            }
            int i10 = f46469d.get(this);
            int i11 = f46468c.get(this);
            while (i10 != i11) {
                if (z10 && f46470e.get(this) == 0) {
                    return null;
                }
                i11--;
                h m10 = m(i11, z10);
                if (m10 != null) {
                    return m10;
                }
            }
            return null;
        } while (!b.a(atomicReferenceFieldUpdater, this, hVar, (Object) null));
        return hVar;
    }

    private final h l(int i10) {
        int i11 = f46469d.get(this);
        int i12 = f46468c.get(this);
        boolean z10 = true;
        if (i10 != 1) {
            z10 = false;
        }
        while (i11 != i12) {
            if (z10 && f46470e.get(this) == 0) {
                return null;
            }
            int i13 = i11 + 1;
            h m10 = m(i11, z10);
            if (m10 != null) {
                return m10;
            }
            i11 = i13;
        }
        return null;
    }

    private final h m(int i10, boolean z10) {
        int i11 = i10 & 127;
        h hVar = this.f46471a.get(i11);
        if (hVar != null) {
            boolean z11 = true;
            if (hVar.f46455b.b() != 1) {
                z11 = false;
            }
            if (z11 == z10 && r.a(this.f46471a, i11, hVar, (Object) null)) {
                if (z10) {
                    f46470e.decrementAndGet(this);
                }
                return hVar;
            }
        }
        return null;
    }

    private final long o(int i10, m0<h> m0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        T t10;
        boolean z10;
        do {
            atomicReferenceFieldUpdater = f46467b;
            t10 = (h) atomicReferenceFieldUpdater.get(this);
            if (t10 == null) {
                return -2;
            }
            int i11 = 1;
            if (t10.f46455b.b() == 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                i11 = 2;
            }
            if ((i11 & i10) == 0) {
                return -2;
            }
            long a10 = l.f46463f.a() - t10.f46454a;
            long j10 = l.f46459b;
            if (a10 < j10) {
                return j10 - a10;
            }
        } while (!b.a(atomicReferenceFieldUpdater, this, t10, (Object) null));
        m0Var.f39149a = t10;
        return -1;
    }

    public final h a(@NotNull h hVar, boolean z10) {
        if (z10) {
            return b(hVar);
        }
        h hVar2 = (h) f46467b.getAndSet(this, hVar);
        if (hVar2 == null) {
            return null;
        }
        return b(hVar2);
    }

    public final int e() {
        return f46467b.get(this) != null ? d() + 1 : d();
    }

    public final void f(@NotNull d dVar) {
        h hVar = (h) f46467b.getAndSet(this, (Object) null);
        if (hVar != null) {
            dVar.a(hVar);
        }
        do {
        } while (j(dVar));
    }

    public final h g() {
        h hVar = (h) f46467b.getAndSet(this, (Object) null);
        return hVar == null ? i() : hVar;
    }

    public final h h() {
        return k(true);
    }

    public final long n(int i10, @NotNull m0<h> m0Var) {
        T t10;
        if (i10 == 3) {
            t10 = i();
        } else {
            t10 = l(i10);
        }
        if (t10 == null) {
            return o(i10, m0Var);
        }
        m0Var.f39149a = t10;
        return -1;
    }
}
