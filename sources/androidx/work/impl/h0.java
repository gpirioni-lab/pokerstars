package androidx.work.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.work.WorkerParameters;
import androidx.work.e;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import androidx.work.j;
import androidx.work.o;
import androidx.work.p;
import androidx.work.y;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import r3.l;
import r3.t;
import r3.u;
import s3.a0;
import s3.b0;
import s3.v;
import s3.z;

public class h0 implements Runnable {

    /* renamed from: s  reason: collision with root package name */
    static final String f7540s = p.i("WorkerWrapper");

    /* renamed from: a  reason: collision with root package name */
    Context f7541a;

    /* renamed from: b  reason: collision with root package name */
    private final String f7542b;

    /* renamed from: c  reason: collision with root package name */
    private List<t> f7543c;

    /* renamed from: d  reason: collision with root package name */
    private WorkerParameters.a f7544d;

    /* renamed from: e  reason: collision with root package name */
    androidx.work.impl.model.a f7545e;

    /* renamed from: f  reason: collision with root package name */
    o f7546f;

    /* renamed from: g  reason: collision with root package name */
    t3.c f7547g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    o.a f7548h = o.a.a();

    /* renamed from: i  reason: collision with root package name */
    private androidx.work.b f7549i;

    /* renamed from: j  reason: collision with root package name */
    private androidx.work.impl.foreground.a f7550j;

    /* renamed from: k  reason: collision with root package name */
    private WorkDatabase f7551k;

    /* renamed from: l  reason: collision with root package name */
    private t f7552l;

    /* renamed from: m  reason: collision with root package name */
    private r3.b f7553m;

    /* renamed from: n  reason: collision with root package name */
    private List<String> f7554n;

    /* renamed from: o  reason: collision with root package name */
    private String f7555o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    androidx.work.impl.utils.futures.c<Boolean> f7556p = androidx.work.impl.utils.futures.c.s();
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    final androidx.work.impl.utils.futures.c<o.a> f7557q = androidx.work.impl.utils.futures.c.s();

    /* renamed from: r  reason: collision with root package name */
    private volatile boolean f7558r;

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ListenableFuture f7559a;

        a(ListenableFuture listenableFuture) {
            this.f7559a = listenableFuture;
        }

        public void run() {
            if (!h0.this.f7557q.isCancelled()) {
                try {
                    this.f7559a.get();
                    p e10 = p.e();
                    String str = h0.f7540s;
                    e10.a(str, "Starting work for " + h0.this.f7545e.f7611c);
                    h0 h0Var = h0.this;
                    h0Var.f7557q.q(h0Var.f7546f.startWork());
                } catch (Throwable th2) {
                    h0.this.f7557q.p(th2);
                }
            }
        }
    }

    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f7561a;

        b(String str) {
            this.f7561a = str;
        }

        @SuppressLint({"SyntheticAccessor"})
        public void run() {
            try {
                o.a aVar = h0.this.f7557q.get();
                if (aVar == null) {
                    p e10 = p.e();
                    String str = h0.f7540s;
                    e10.c(str, h0.this.f7545e.f7611c + " returned a null result. Treating it as a failure.");
                } else {
                    p e11 = p.e();
                    String str2 = h0.f7540s;
                    e11.a(str2, h0.this.f7545e.f7611c + " returned a " + aVar + ".");
                    h0.this.f7548h = aVar;
                }
            } catch (CancellationException e12) {
                p e13 = p.e();
                String str3 = h0.f7540s;
                e13.g(str3, this.f7561a + " was cancelled", e12);
            } catch (InterruptedException | ExecutionException e14) {
                p e15 = p.e();
                String str4 = h0.f7540s;
                e15.d(str4, this.f7561a + " failed because it threw an exception/error", e14);
            } catch (Throwable th2) {
                h0.this.j();
                throw th2;
            }
            h0.this.j();
        }
    }

    public static class c {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        Context f7563a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        o f7564b;
        @NonNull

        /* renamed from: c  reason: collision with root package name */
        androidx.work.impl.foreground.a f7565c;
        @NonNull

        /* renamed from: d  reason: collision with root package name */
        t3.c f7566d;
        @NonNull

        /* renamed from: e  reason: collision with root package name */
        androidx.work.b f7567e;
        @NonNull

        /* renamed from: f  reason: collision with root package name */
        WorkDatabase f7568f;
        @NonNull

        /* renamed from: g  reason: collision with root package name */
        androidx.work.impl.model.a f7569g;

        /* renamed from: h  reason: collision with root package name */
        List<t> f7570h;
        /* access modifiers changed from: private */

        /* renamed from: i  reason: collision with root package name */
        public final List<String> f7571i;
        @NonNull

        /* renamed from: j  reason: collision with root package name */
        WorkerParameters.a f7572j = new WorkerParameters.a();

        public c(@NonNull Context context, @NonNull androidx.work.b bVar, @NonNull t3.c cVar, @NonNull androidx.work.impl.foreground.a aVar, @NonNull WorkDatabase workDatabase, @NonNull androidx.work.impl.model.a aVar2, @NonNull List<String> list) {
            this.f7563a = context.getApplicationContext();
            this.f7566d = cVar;
            this.f7565c = aVar;
            this.f7567e = bVar;
            this.f7568f = workDatabase;
            this.f7569g = aVar2;
            this.f7571i = list;
        }

        @NonNull
        public h0 b() {
            return new h0(this);
        }

        @NonNull
        public c c(@Nullable WorkerParameters.a aVar) {
            if (aVar != null) {
                this.f7572j = aVar;
            }
            return this;
        }

        @NonNull
        public c d(@NonNull List<t> list) {
            this.f7570h = list;
            return this;
        }
    }

    h0(@NonNull c cVar) {
        this.f7541a = cVar.f7563a;
        this.f7547g = cVar.f7566d;
        this.f7550j = cVar.f7565c;
        androidx.work.impl.model.a aVar = cVar.f7569g;
        this.f7545e = aVar;
        this.f7542b = aVar.f7609a;
        this.f7543c = cVar.f7570h;
        this.f7544d = cVar.f7572j;
        this.f7546f = cVar.f7564b;
        this.f7549i = cVar.f7567e;
        WorkDatabase workDatabase = cVar.f7568f;
        this.f7551k = workDatabase;
        this.f7552l = workDatabase.i();
        this.f7553m = this.f7551k.d();
        this.f7554n = cVar.f7571i;
    }

    private String b(List<String> list) {
        StringBuilder sb2 = new StringBuilder("Work [ id=");
        sb2.append(this.f7542b);
        sb2.append(", tags={ ");
        boolean z10 = true;
        for (String next : list) {
            if (z10) {
                z10 = false;
            } else {
                sb2.append(", ");
            }
            sb2.append(next);
        }
        sb2.append(" } ]");
        return sb2.toString();
    }

    private void f(o.a aVar) {
        if (aVar instanceof o.a.c) {
            p e10 = p.e();
            String str = f7540s;
            e10.f(str, "Worker result SUCCESS for " + this.f7555o);
            if (this.f7545e.j()) {
                l();
            } else {
                q();
            }
        } else if (aVar instanceof o.a.b) {
            p e11 = p.e();
            String str2 = f7540s;
            e11.f(str2, "Worker result RETRY for " + this.f7555o);
            k();
        } else {
            p e12 = p.e();
            String str3 = f7540s;
            e12.f(str3, "Worker result FAILURE for " + this.f7555o);
            if (this.f7545e.j()) {
                l();
            } else {
                p();
            }
        }
    }

    private void h(String str) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            if (this.f7552l.a(str2) != y.a.CANCELLED) {
                this.f7552l.q(y.a.FAILED, str2);
            }
            linkedList.addAll(this.f7553m.a(str2));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i(ListenableFuture listenableFuture) {
        if (this.f7557q.isCancelled()) {
            listenableFuture.cancel(true);
        }
    }

    private void k() {
        this.f7551k.beginTransaction();
        try {
            this.f7552l.q(y.a.ENQUEUED, this.f7542b);
            this.f7552l.i(this.f7542b, System.currentTimeMillis());
            this.f7552l.n(this.f7542b, -1);
            this.f7551k.setTransactionSuccessful();
        } finally {
            this.f7551k.endTransaction();
            m(true);
        }
    }

    private void l() {
        this.f7551k.beginTransaction();
        try {
            this.f7552l.i(this.f7542b, System.currentTimeMillis());
            this.f7552l.q(y.a.ENQUEUED, this.f7542b);
            this.f7552l.u(this.f7542b);
            this.f7552l.c(this.f7542b);
            this.f7552l.n(this.f7542b, -1);
            this.f7551k.setTransactionSuccessful();
        } finally {
            this.f7551k.endTransaction();
            m(false);
        }
    }

    /* JADX INFO: finally extract failed */
    private void m(boolean z10) {
        this.f7551k.beginTransaction();
        try {
            if (!this.f7551k.i().t()) {
                s3.p.a(this.f7541a, RescheduleReceiver.class, false);
            }
            if (z10) {
                this.f7552l.q(y.a.ENQUEUED, this.f7542b);
                this.f7552l.n(this.f7542b, -1);
            }
            if (!(this.f7545e == null || this.f7546f == null || !this.f7550j.b(this.f7542b))) {
                this.f7550j.a(this.f7542b);
            }
            this.f7551k.setTransactionSuccessful();
            this.f7551k.endTransaction();
            this.f7556p.o(Boolean.valueOf(z10));
        } catch (Throwable th2) {
            this.f7551k.endTransaction();
            throw th2;
        }
    }

    private void n() {
        y.a a10 = this.f7552l.a(this.f7542b);
        if (a10 == y.a.RUNNING) {
            p e10 = p.e();
            String str = f7540s;
            e10.a(str, "Status for " + this.f7542b + " is RUNNING; not doing any work and rescheduling for later execution");
            m(true);
            return;
        }
        p e11 = p.e();
        String str2 = f7540s;
        e11.a(str2, "Status for " + this.f7542b + " is " + a10 + " ; not doing any work");
        m(false);
    }

    private void o() {
        e b10;
        if (!r()) {
            this.f7551k.beginTransaction();
            try {
                androidx.work.impl.model.a aVar = this.f7545e;
                if (aVar.f7610b != y.a.ENQUEUED) {
                    n();
                    this.f7551k.setTransactionSuccessful();
                    p e10 = p.e();
                    String str = f7540s;
                    e10.a(str, this.f7545e.f7611c + " is not in ENQUEUED state. Nothing more to do");
                } else if ((aVar.j() || this.f7545e.i()) && System.currentTimeMillis() < this.f7545e.c()) {
                    p.e().a(f7540s, String.format("Delaying execution for %s because it is being executed before schedule.", new Object[]{this.f7545e.f7611c}));
                    m(true);
                    this.f7551k.setTransactionSuccessful();
                    this.f7551k.endTransaction();
                } else {
                    this.f7551k.setTransactionSuccessful();
                    this.f7551k.endTransaction();
                    if (this.f7545e.j()) {
                        b10 = this.f7545e.f7613e;
                    } else {
                        j b11 = this.f7549i.f().b(this.f7545e.f7612d);
                        if (b11 == null) {
                            p e11 = p.e();
                            String str2 = f7540s;
                            e11.c(str2, "Could not create Input Merger " + this.f7545e.f7612d);
                            p();
                            return;
                        }
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(this.f7545e.f7613e);
                        arrayList.addAll(this.f7552l.k(this.f7542b));
                        b10 = b11.b(arrayList);
                    }
                    e eVar = b10;
                    UUID fromString = UUID.fromString(this.f7542b);
                    List<String> list = this.f7554n;
                    WorkerParameters.a aVar2 = this.f7544d;
                    androidx.work.impl.model.a aVar3 = this.f7545e;
                    WorkerParameters workerParameters = new WorkerParameters(fromString, eVar, list, aVar2, aVar3.f7619k, aVar3.f(), this.f7549i.d(), this.f7547g, this.f7549i.n(), new b0(this.f7551k, this.f7547g), new a0(this.f7551k, this.f7550j, this.f7547g));
                    if (this.f7546f == null) {
                        this.f7546f = this.f7549i.n().b(this.f7541a, this.f7545e.f7611c, workerParameters);
                    }
                    o oVar = this.f7546f;
                    if (oVar == null) {
                        p e12 = p.e();
                        String str3 = f7540s;
                        e12.c(str3, "Could not create Worker " + this.f7545e.f7611c);
                        p();
                    } else if (oVar.isUsed()) {
                        p e13 = p.e();
                        String str4 = f7540s;
                        e13.c(str4, "Received an already-used Worker " + this.f7545e.f7611c + "; Worker Factory should return new instances");
                        p();
                    } else {
                        this.f7546f.setUsed();
                        if (!s()) {
                            n();
                        } else if (!r()) {
                            z zVar = new z(this.f7541a, this.f7545e, this.f7546f, workerParameters.b(), this.f7547g);
                            this.f7547g.a().execute(zVar);
                            ListenableFuture<Void> b12 = zVar.b();
                            this.f7557q.addListener(new g0(this, b12), new v());
                            b12.addListener(new a(b12), this.f7547g.a());
                            this.f7557q.addListener(new b(this.f7555o), this.f7547g.b());
                        }
                    }
                }
            } finally {
                this.f7551k.endTransaction();
            }
        }
    }

    private void q() {
        this.f7551k.beginTransaction();
        try {
            this.f7552l.q(y.a.SUCCEEDED, this.f7542b);
            this.f7552l.r(this.f7542b, ((o.a.c) this.f7548h).e());
            long currentTimeMillis = System.currentTimeMillis();
            for (String next : this.f7553m.a(this.f7542b)) {
                if (this.f7552l.a(next) == y.a.BLOCKED && this.f7553m.b(next)) {
                    p e10 = p.e();
                    String str = f7540s;
                    e10.f(str, "Setting status to enqueued for " + next);
                    this.f7552l.q(y.a.ENQUEUED, next);
                    this.f7552l.i(next, currentTimeMillis);
                }
            }
            this.f7551k.setTransactionSuccessful();
        } finally {
            this.f7551k.endTransaction();
            m(false);
        }
    }

    private boolean r() {
        if (!this.f7558r) {
            return false;
        }
        p e10 = p.e();
        String str = f7540s;
        e10.a(str, "Work interrupted for " + this.f7555o);
        y.a a10 = this.f7552l.a(this.f7542b);
        if (a10 == null) {
            m(false);
        } else {
            m(!a10.isFinished());
        }
        return true;
    }

    private boolean s() {
        boolean z10;
        this.f7551k.beginTransaction();
        try {
            if (this.f7552l.a(this.f7542b) == y.a.ENQUEUED) {
                this.f7552l.q(y.a.RUNNING, this.f7542b);
                this.f7552l.v(this.f7542b);
                z10 = true;
            } else {
                z10 = false;
            }
            this.f7551k.setTransactionSuccessful();
            return z10;
        } finally {
            this.f7551k.endTransaction();
        }
    }

    @NonNull
    public ListenableFuture<Boolean> c() {
        return this.f7556p;
    }

    @NonNull
    public l d() {
        return u.a(this.f7545e);
    }

    @NonNull
    public androidx.work.impl.model.a e() {
        return this.f7545e;
    }

    public void g() {
        this.f7558r = true;
        r();
        this.f7557q.cancel(true);
        if (this.f7546f == null || !this.f7557q.isCancelled()) {
            p.e().a(f7540s, "WorkSpec " + this.f7545e + " is already done. Not interrupting.");
            return;
        }
        this.f7546f.stop();
    }

    /* access modifiers changed from: package-private */
    public void j() {
        if (!r()) {
            this.f7551k.beginTransaction();
            try {
                y.a a10 = this.f7552l.a(this.f7542b);
                this.f7551k.h().b(this.f7542b);
                if (a10 == null) {
                    m(false);
                } else if (a10 == y.a.RUNNING) {
                    f(this.f7548h);
                } else if (!a10.isFinished()) {
                    k();
                }
                this.f7551k.setTransactionSuccessful();
            } finally {
                this.f7551k.endTransaction();
            }
        }
        List<t> list = this.f7543c;
        if (list != null) {
            for (t a11 : list) {
                a11.a(this.f7542b);
            }
            u.b(this.f7549i, this.f7551k, this.f7543c);
        }
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public void p() {
        this.f7551k.beginTransaction();
        try {
            h(this.f7542b);
            this.f7552l.r(this.f7542b, ((o.a.C0115a) this.f7548h).e());
            this.f7551k.setTransactionSuccessful();
        } finally {
            this.f7551k.endTransaction();
            m(false);
        }
    }

    public void run() {
        this.f7555o = b(this.f7554n);
        o();
    }
}
