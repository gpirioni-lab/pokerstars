package androidx.core.view;

import android.annotation.SuppressLint;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.lifecycle.m;
import androidx.lifecycle.s;
import androidx.lifecycle.v;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

public class l {

    /* renamed from: a  reason: collision with root package name */
    private final Runnable f4772a;

    /* renamed from: b  reason: collision with root package name */
    private final CopyOnWriteArrayList<a0> f4773b = new CopyOnWriteArrayList<>();

    /* renamed from: c  reason: collision with root package name */
    private final Map<a0, a> f4774c = new HashMap();

    private static class a {

        /* renamed from: a  reason: collision with root package name */
        final m f4775a;

        /* renamed from: b  reason: collision with root package name */
        private s f4776b;

        a(@NonNull m mVar, @NonNull s sVar) {
            this.f4775a = mVar;
            this.f4776b = sVar;
            mVar.a(sVar);
        }

        /* access modifiers changed from: package-private */
        public void a() {
            this.f4775a.d(this.f4776b);
            this.f4776b = null;
        }
    }

    public l(@NonNull Runnable runnable) {
        this.f4772a = runnable;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f(a0 a0Var, v vVar, m.a aVar) {
        if (aVar == m.a.ON_DESTROY) {
            l(a0Var);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g(m.b bVar, a0 a0Var, v vVar, m.a aVar) {
        if (aVar == m.a.upTo(bVar)) {
            c(a0Var);
        } else if (aVar == m.a.ON_DESTROY) {
            l(a0Var);
        } else if (aVar == m.a.downFrom(bVar)) {
            this.f4773b.remove(a0Var);
            this.f4772a.run();
        }
    }

    public void c(@NonNull a0 a0Var) {
        this.f4773b.add(a0Var);
        this.f4772a.run();
    }

    public void d(@NonNull a0 a0Var, @NonNull v vVar) {
        c(a0Var);
        m lifecycle = vVar.getLifecycle();
        a remove = this.f4774c.remove(a0Var);
        if (remove != null) {
            remove.a();
        }
        this.f4774c.put(a0Var, new a(lifecycle, new j(this, a0Var)));
    }

    @SuppressLint({"LambdaLast"})
    public void e(@NonNull a0 a0Var, @NonNull v vVar, @NonNull m.b bVar) {
        m lifecycle = vVar.getLifecycle();
        a remove = this.f4774c.remove(a0Var);
        if (remove != null) {
            remove.a();
        }
        this.f4774c.put(a0Var, new a(lifecycle, new k(this, bVar, a0Var)));
    }

    public void h(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        Iterator<a0> it = this.f4773b.iterator();
        while (it.hasNext()) {
            it.next().d(menu, menuInflater);
        }
    }

    public void i(@NonNull Menu menu) {
        Iterator<a0> it = this.f4773b.iterator();
        while (it.hasNext()) {
            it.next().a(menu);
        }
    }

    public boolean j(@NonNull MenuItem menuItem) {
        Iterator<a0> it = this.f4773b.iterator();
        while (it.hasNext()) {
            if (it.next().c(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public void k(@NonNull Menu menu) {
        Iterator<a0> it = this.f4773b.iterator();
        while (it.hasNext()) {
            it.next().b(menu);
        }
    }

    public void l(@NonNull a0 a0Var) {
        this.f4773b.remove(a0Var);
        a remove = this.f4774c.remove(a0Var);
        if (remove != null) {
            remove.a();
        }
        this.f4772a.run();
    }
}
