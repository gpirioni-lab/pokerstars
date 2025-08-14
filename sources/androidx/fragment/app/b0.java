package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentManager;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

class b0 {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CopyOnWriteArrayList<a> f5659a = new CopyOnWriteArrayList<>();
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final FragmentManager f5660b;

    private static final class a {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        final FragmentManager.k f5661a;

        /* renamed from: b  reason: collision with root package name */
        final boolean f5662b;

        a(@NonNull FragmentManager.k kVar, boolean z10) {
            this.f5661a = kVar;
            this.f5662b = z10;
        }
    }

    b0(@NonNull FragmentManager fragmentManager) {
        this.f5660b = fragmentManager;
    }

    /* access modifiers changed from: package-private */
    public void a(@NonNull Fragment fragment, @Nullable Bundle bundle, boolean z10) {
        Fragment E0 = this.f5660b.E0();
        if (E0 != null) {
            E0.getParentFragmentManager().D0().a(fragment, bundle, true);
        }
        Iterator<a> it = this.f5659a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z10 || next.f5662b) {
                next.f5661a.onFragmentActivityCreated(this.f5660b, fragment, bundle);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void b(@NonNull Fragment fragment, boolean z10) {
        Context f10 = this.f5660b.B0().f();
        Fragment E0 = this.f5660b.E0();
        if (E0 != null) {
            E0.getParentFragmentManager().D0().b(fragment, true);
        }
        Iterator<a> it = this.f5659a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z10 || next.f5662b) {
                next.f5661a.onFragmentAttached(this.f5660b, fragment, f10);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void c(@NonNull Fragment fragment, @Nullable Bundle bundle, boolean z10) {
        Fragment E0 = this.f5660b.E0();
        if (E0 != null) {
            E0.getParentFragmentManager().D0().c(fragment, bundle, true);
        }
        Iterator<a> it = this.f5659a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z10 || next.f5662b) {
                next.f5661a.onFragmentCreated(this.f5660b, fragment, bundle);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void d(@NonNull Fragment fragment, boolean z10) {
        Fragment E0 = this.f5660b.E0();
        if (E0 != null) {
            E0.getParentFragmentManager().D0().d(fragment, true);
        }
        Iterator<a> it = this.f5659a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z10 || next.f5662b) {
                next.f5661a.onFragmentDestroyed(this.f5660b, fragment);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void e(@NonNull Fragment fragment, boolean z10) {
        Fragment E0 = this.f5660b.E0();
        if (E0 != null) {
            E0.getParentFragmentManager().D0().e(fragment, true);
        }
        Iterator<a> it = this.f5659a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z10 || next.f5662b) {
                next.f5661a.onFragmentDetached(this.f5660b, fragment);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void f(@NonNull Fragment fragment, boolean z10) {
        Fragment E0 = this.f5660b.E0();
        if (E0 != null) {
            E0.getParentFragmentManager().D0().f(fragment, true);
        }
        Iterator<a> it = this.f5659a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z10 || next.f5662b) {
                next.f5661a.onFragmentPaused(this.f5660b, fragment);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void g(@NonNull Fragment fragment, boolean z10) {
        Context f10 = this.f5660b.B0().f();
        Fragment E0 = this.f5660b.E0();
        if (E0 != null) {
            E0.getParentFragmentManager().D0().g(fragment, true);
        }
        Iterator<a> it = this.f5659a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z10 || next.f5662b) {
                next.f5661a.onFragmentPreAttached(this.f5660b, fragment, f10);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void h(@NonNull Fragment fragment, @Nullable Bundle bundle, boolean z10) {
        Fragment E0 = this.f5660b.E0();
        if (E0 != null) {
            E0.getParentFragmentManager().D0().h(fragment, bundle, true);
        }
        Iterator<a> it = this.f5659a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z10 || next.f5662b) {
                next.f5661a.onFragmentPreCreated(this.f5660b, fragment, bundle);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void i(@NonNull Fragment fragment, boolean z10) {
        Fragment E0 = this.f5660b.E0();
        if (E0 != null) {
            E0.getParentFragmentManager().D0().i(fragment, true);
        }
        Iterator<a> it = this.f5659a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z10 || next.f5662b) {
                next.f5661a.onFragmentResumed(this.f5660b, fragment);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void j(@NonNull Fragment fragment, @NonNull Bundle bundle, boolean z10) {
        Fragment E0 = this.f5660b.E0();
        if (E0 != null) {
            E0.getParentFragmentManager().D0().j(fragment, bundle, true);
        }
        Iterator<a> it = this.f5659a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z10 || next.f5662b) {
                next.f5661a.onFragmentSaveInstanceState(this.f5660b, fragment, bundle);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void k(@NonNull Fragment fragment, boolean z10) {
        Fragment E0 = this.f5660b.E0();
        if (E0 != null) {
            E0.getParentFragmentManager().D0().k(fragment, true);
        }
        Iterator<a> it = this.f5659a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z10 || next.f5662b) {
                next.f5661a.onFragmentStarted(this.f5660b, fragment);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void l(@NonNull Fragment fragment, boolean z10) {
        Fragment E0 = this.f5660b.E0();
        if (E0 != null) {
            E0.getParentFragmentManager().D0().l(fragment, true);
        }
        Iterator<a> it = this.f5659a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z10 || next.f5662b) {
                next.f5661a.onFragmentStopped(this.f5660b, fragment);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void m(@NonNull Fragment fragment, @NonNull View view, @Nullable Bundle bundle, boolean z10) {
        Fragment E0 = this.f5660b.E0();
        if (E0 != null) {
            E0.getParentFragmentManager().D0().m(fragment, view, bundle, true);
        }
        Iterator<a> it = this.f5659a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z10 || next.f5662b) {
                next.f5661a.onFragmentViewCreated(this.f5660b, fragment, view, bundle);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void n(@NonNull Fragment fragment, boolean z10) {
        Fragment E0 = this.f5660b.E0();
        if (E0 != null) {
            E0.getParentFragmentManager().D0().n(fragment, true);
        }
        Iterator<a> it = this.f5659a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z10 || next.f5662b) {
                next.f5661a.onFragmentViewDestroyed(this.f5660b, fragment);
            }
        }
    }

    public void o(@NonNull FragmentManager.k kVar, boolean z10) {
        this.f5659a.add(new a(kVar, z10));
    }

    public void p(@NonNull FragmentManager.k kVar) {
        synchronized (this.f5659a) {
            int i10 = 0;
            int size = this.f5659a.size();
            while (true) {
                if (i10 >= size) {
                    break;
                } else if (this.f5659a.get(i10).f5661a == kVar) {
                    this.f5659a.remove(i10);
                    break;
                } else {
                    i10++;
                }
            }
        }
    }
}
