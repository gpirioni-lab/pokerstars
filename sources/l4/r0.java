package l4;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import x4.f;

public class r0<T> {

    /* renamed from: e  reason: collision with root package name */
    public static Executor f12064e = Executors.newCachedThreadPool();

    /* renamed from: a  reason: collision with root package name */
    private final Set<l0<T>> f12065a;

    /* renamed from: b  reason: collision with root package name */
    private final Set<l0<Throwable>> f12066b;

    /* renamed from: c  reason: collision with root package name */
    private final Handler f12067c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private volatile p0<T> f12068d;

    private class a extends FutureTask<p0<T>> {
        a(Callable<p0<T>> callable) {
            super(callable);
        }

        /* access modifiers changed from: protected */
        public void done() {
            if (!isCancelled()) {
                try {
                    r0.this.k((p0) get());
                } catch (InterruptedException | ExecutionException e10) {
                    r0.this.k(new p0(e10));
                }
            }
        }
    }

    public r0(Callable<p0<T>> callable) {
        this(callable, false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e() {
        p0<T> p0Var = this.f12068d;
        if (p0Var != null) {
            if (p0Var.b() != null) {
                h(p0Var.b());
            } else {
                f(p0Var.a());
            }
        }
    }

    private synchronized void f(Throwable th2) {
        ArrayList<l0> arrayList = new ArrayList<>(this.f12066b);
        if (arrayList.isEmpty()) {
            f.d("Lottie encountered an error but no failure listener was added:", th2);
            return;
        }
        for (l0 onResult : arrayList) {
            onResult.onResult(th2);
        }
    }

    private void g() {
        this.f12067c.post(new q0(this));
    }

    private synchronized void h(T t10) {
        for (l0 onResult : new ArrayList(this.f12065a)) {
            onResult.onResult(t10);
        }
    }

    /* access modifiers changed from: private */
    public void k(@Nullable p0<T> p0Var) {
        if (this.f12068d == null) {
            this.f12068d = p0Var;
            g();
            return;
        }
        throw new IllegalStateException("A task may only be set once.");
    }

    public synchronized r0<T> c(l0<Throwable> l0Var) {
        p0<T> p0Var = this.f12068d;
        if (!(p0Var == null || p0Var.a() == null)) {
            l0Var.onResult(p0Var.a());
        }
        this.f12066b.add(l0Var);
        return this;
    }

    public synchronized r0<T> d(l0<T> l0Var) {
        p0<T> p0Var = this.f12068d;
        if (!(p0Var == null || p0Var.b() == null)) {
            l0Var.onResult(p0Var.b());
        }
        this.f12065a.add(l0Var);
        return this;
    }

    public synchronized r0<T> i(l0<Throwable> l0Var) {
        this.f12066b.remove(l0Var);
        return this;
    }

    public synchronized r0<T> j(l0<T> l0Var) {
        this.f12065a.remove(l0Var);
        return this;
    }

    r0(Callable<p0<T>> callable, boolean z10) {
        this.f12065a = new LinkedHashSet(1);
        this.f12066b = new LinkedHashSet(1);
        this.f12067c = new Handler(Looper.getMainLooper());
        this.f12068d = null;
        if (z10) {
            try {
                k(callable.call());
            } catch (Throwable th2) {
                k(new p0(th2));
            }
        } else {
            f12064e.execute(new a(callable));
        }
    }
}
