package qn;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.g;
import ln.e1;
import ln.j0;
import ln.l0;
import ln.s0;
import ln.v0;
import org.jetbrains.annotations.NotNull;

public final class o extends j0 implements v0 {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private static final AtomicIntegerFieldUpdater f45874g = AtomicIntegerFieldUpdater.newUpdater(o.class, "runningWorkers");
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final j0 f45875b;

    /* renamed from: c  reason: collision with root package name */
    private final int f45876c;

    /* renamed from: d  reason: collision with root package name */
    private final /* synthetic */ v0 f45877d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final t<Runnable> f45878e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final Object f45879f;
    private volatile int runningWorkers;

    private final class a implements Runnable {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private Runnable f45880a;

        public a(@NotNull Runnable runnable) {
            this.f45880a = runnable;
        }

        public void run() {
            int i10 = 0;
            while (true) {
                try {
                    this.f45880a.run();
                } catch (Throwable th2) {
                    l0.a(g.f39114a, th2);
                }
                Runnable c12 = o.this.d1();
                if (c12 != null) {
                    this.f45880a = c12;
                    i10++;
                    if (i10 >= 16 && o.this.f45875b.Z0(o.this)) {
                        o.this.f45875b.X0(o.this, this);
                        return;
                    }
                } else {
                    return;
                }
            }
        }
    }

    public o(@NotNull j0 j0Var, int i10) {
        v0 v0Var;
        this.f45875b = j0Var;
        this.f45876c = i10;
        if (j0Var instanceof v0) {
            v0Var = (v0) j0Var;
        } else {
            v0Var = null;
        }
        this.f45877d = v0Var == null ? s0.a() : v0Var;
        this.f45878e = new t<>(false);
        this.f45879f = new Object();
    }

    /* access modifiers changed from: private */
    public final Runnable d1() {
        while (true) {
            Runnable d10 = this.f45878e.d();
            if (d10 != null) {
                return d10;
            }
            synchronized (this.f45879f) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f45874g;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f45878e.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    private final boolean e1() {
        synchronized (this.f45879f) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f45874g;
            if (atomicIntegerFieldUpdater.get(this) >= this.f45876c) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }

    public void J0(long j10, @NotNull ln.o<? super Unit> oVar) {
        this.f45877d.J0(j10, oVar);
    }

    @NotNull
    public e1 W(long j10, @NotNull Runnable runnable, @NotNull CoroutineContext coroutineContext) {
        return this.f45877d.W(j10, runnable, coroutineContext);
    }

    public void X0(@NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable) {
        Runnable d12;
        this.f45878e.a(runnable);
        if (f45874g.get(this) < this.f45876c && e1() && (d12 = d1()) != null) {
            this.f45875b.X0(this, new a(d12));
        }
    }

    public void Y0(@NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable) {
        Runnable d12;
        this.f45878e.a(runnable);
        if (f45874g.get(this) < this.f45876c && e1() && (d12 = d1()) != null) {
            this.f45875b.Y0(this, new a(d12));
        }
    }

    @NotNull
    public j0 a1(int i10) {
        p.a(i10);
        if (i10 >= this.f45876c) {
            return this;
        }
        return super.a1(i10);
    }
}
