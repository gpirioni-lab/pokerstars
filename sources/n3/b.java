package n3;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.work.impl.e;
import androidx.work.impl.e0;
import androidx.work.impl.model.a;
import androidx.work.impl.t;
import androidx.work.impl.v;
import androidx.work.impl.w;
import androidx.work.p;
import androidx.work.y;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import o3.c;
import o3.d;
import q3.n;
import r3.l;
import r3.u;
import s3.r;

public class b implements t, c, e {

    /* renamed from: j  reason: collision with root package name */
    private static final String f12629j = p.i("GreedyScheduler");

    /* renamed from: a  reason: collision with root package name */
    private final Context f12630a;

    /* renamed from: b  reason: collision with root package name */
    private final e0 f12631b;

    /* renamed from: c  reason: collision with root package name */
    private final d f12632c;

    /* renamed from: d  reason: collision with root package name */
    private final Set<a> f12633d = new HashSet();

    /* renamed from: e  reason: collision with root package name */
    private a f12634e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f12635f;

    /* renamed from: g  reason: collision with root package name */
    private final Object f12636g;

    /* renamed from: h  reason: collision with root package name */
    private final w f12637h = new w();

    /* renamed from: i  reason: collision with root package name */
    Boolean f12638i;

    public b(@NonNull Context context, @NonNull androidx.work.b bVar, @NonNull n nVar, @NonNull e0 e0Var) {
        this.f12630a = context;
        this.f12631b = e0Var;
        this.f12632c = new o3.e(nVar, (c) this);
        this.f12634e = new a(this, bVar.k());
        this.f12636g = new Object();
    }

    private void g() {
        this.f12638i = Boolean.valueOf(r.b(this.f12630a, this.f12631b.k()));
    }

    private void h() {
        if (!this.f12635f) {
            this.f12631b.o().g(this);
            this.f12635f = true;
        }
    }

    private void i(@NonNull l lVar) {
        synchronized (this.f12636g) {
            Iterator<a> it = this.f12633d.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                a next = it.next();
                if (u.a(next).equals(lVar)) {
                    p e10 = p.e();
                    String str = f12629j;
                    e10.a(str, "Stopping tracking for " + lVar);
                    this.f12633d.remove(next);
                    this.f12632c.a(this.f12633d);
                    break;
                }
            }
        }
    }

    public void a(@NonNull String str) {
        if (this.f12638i == null) {
            g();
        }
        if (!this.f12638i.booleanValue()) {
            p.e().f(f12629j, "Ignoring schedule request in non-main process");
            return;
        }
        h();
        p e10 = p.e();
        String str2 = f12629j;
        e10.a(str2, "Cancelling work ID " + str);
        a aVar = this.f12634e;
        if (aVar != null) {
            aVar.b(str);
        }
        for (v A : this.f12637h.c(str)) {
            this.f12631b.A(A);
        }
    }

    public void b(@NonNull List<a> list) {
        for (a a10 : list) {
            l a11 = u.a(a10);
            p e10 = p.e();
            String str = f12629j;
            e10.a(str, "Constraints not met: Cancelling work ID " + a11);
            v b10 = this.f12637h.b(a11);
            if (b10 != null) {
                this.f12631b.A(b10);
            }
        }
    }

    public void c(@NonNull a... aVarArr) {
        if (this.f12638i == null) {
            g();
        }
        if (!this.f12638i.booleanValue()) {
            p.e().f(f12629j, "Ignoring schedule request in a secondary process");
            return;
        }
        h();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (a aVar : aVarArr) {
            if (!this.f12637h.a(u.a(aVar))) {
                long c10 = aVar.c();
                long currentTimeMillis = System.currentTimeMillis();
                if (aVar.f7610b == y.a.ENQUEUED) {
                    if (currentTimeMillis < c10) {
                        a aVar2 = this.f12634e;
                        if (aVar2 != null) {
                            aVar2.a(aVar);
                        }
                    } else if (aVar.h()) {
                        int i10 = Build.VERSION.SDK_INT;
                        if (i10 >= 23 && aVar.f7618j.h()) {
                            p.e().a(f12629j, "Ignoring " + aVar + ". Requires device idle.");
                        } else if (i10 < 24 || !aVar.f7618j.e()) {
                            hashSet.add(aVar);
                            hashSet2.add(aVar.f7609a);
                        } else {
                            p.e().a(f12629j, "Ignoring " + aVar + ". Requires ContentUri triggers.");
                        }
                    } else if (!this.f12637h.a(u.a(aVar))) {
                        p.e().a(f12629j, "Starting work for " + aVar.f7609a);
                        this.f12631b.x(this.f12637h.d(aVar));
                    }
                }
            }
        }
        synchronized (this.f12636g) {
            if (!hashSet.isEmpty()) {
                String join = TextUtils.join(",", hashSet2);
                p.e().a(f12629j, "Starting tracking for " + join);
                this.f12633d.addAll(hashSet);
                this.f12632c.a(this.f12633d);
            }
        }
    }

    public void d(@NonNull l lVar, boolean z10) {
        this.f12637h.b(lVar);
        i(lVar);
    }

    public boolean e() {
        return false;
    }

    public void f(@NonNull List<a> list) {
        for (a a10 : list) {
            l a11 = u.a(a10);
            if (!this.f12637h.a(a11)) {
                p e10 = p.e();
                String str = f12629j;
                e10.a(str, "Constraints met: Scheduling work ID " + a11);
                this.f12631b.x(this.f12637h.e(a11));
            }
        }
    }
}
