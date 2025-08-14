package androidx.appcompat.view;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.core.view.p2;
import androidx.core.view.q2;
import androidx.core.view.r2;
import java.util.ArrayList;
import java.util.Iterator;

public class h {

    /* renamed from: a  reason: collision with root package name */
    final ArrayList<p2> f804a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private long f805b = -1;

    /* renamed from: c  reason: collision with root package name */
    private Interpolator f806c;

    /* renamed from: d  reason: collision with root package name */
    q2 f807d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f808e;

    /* renamed from: f  reason: collision with root package name */
    private final r2 f809f = new a();

    class a extends r2 {

        /* renamed from: a  reason: collision with root package name */
        private boolean f810a = false;

        /* renamed from: b  reason: collision with root package name */
        private int f811b = 0;

        a() {
        }

        public void b(View view) {
            int i10 = this.f811b + 1;
            this.f811b = i10;
            if (i10 == h.this.f804a.size()) {
                q2 q2Var = h.this.f807d;
                if (q2Var != null) {
                    q2Var.b((View) null);
                }
                d();
            }
        }

        public void c(View view) {
            if (!this.f810a) {
                this.f810a = true;
                q2 q2Var = h.this.f807d;
                if (q2Var != null) {
                    q2Var.c((View) null);
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void d() {
            this.f811b = 0;
            this.f810a = false;
            h.this.b();
        }
    }

    public void a() {
        if (this.f808e) {
            Iterator<p2> it = this.f804a.iterator();
            while (it.hasNext()) {
                it.next().c();
            }
            this.f808e = false;
        }
    }

    /* access modifiers changed from: package-private */
    public void b() {
        this.f808e = false;
    }

    public h c(p2 p2Var) {
        if (!this.f808e) {
            this.f804a.add(p2Var);
        }
        return this;
    }

    public h d(p2 p2Var, p2 p2Var2) {
        this.f804a.add(p2Var);
        p2Var2.j(p2Var.d());
        this.f804a.add(p2Var2);
        return this;
    }

    public h e(long j10) {
        if (!this.f808e) {
            this.f805b = j10;
        }
        return this;
    }

    public h f(Interpolator interpolator) {
        if (!this.f808e) {
            this.f806c = interpolator;
        }
        return this;
    }

    public h g(q2 q2Var) {
        if (!this.f808e) {
            this.f807d = q2Var;
        }
        return this;
    }

    public void h() {
        if (!this.f808e) {
            Iterator<p2> it = this.f804a.iterator();
            while (it.hasNext()) {
                p2 next = it.next();
                long j10 = this.f805b;
                if (j10 >= 0) {
                    next.f(j10);
                }
                Interpolator interpolator = this.f806c;
                if (interpolator != null) {
                    next.g(interpolator);
                }
                if (this.f807d != null) {
                    next.h(this.f809f);
                }
                next.l();
            }
            this.f808e = true;
        }
    }
}
