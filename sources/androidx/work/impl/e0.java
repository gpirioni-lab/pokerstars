package androidx.work.impl;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.work.WorkerParameters;
import androidx.work.a0;
import androidx.work.b;
import androidx.work.g;
import androidx.work.impl.background.systemjob.k;
import androidx.work.impl.utils.ForceStopRunnable;
import androidx.work.p;
import androidx.work.r;
import androidx.work.s;
import androidx.work.v;
import androidx.work.z;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import q3.n;
import r3.l;
import s3.q;
import s3.t;
import s3.u;
import t3.c;
import t3.d;

public class e0 extends z {

    /* renamed from: k  reason: collision with root package name */
    private static final String f7492k = p.i("WorkManagerImpl");

    /* renamed from: l  reason: collision with root package name */
    private static e0 f7493l = null;

    /* renamed from: m  reason: collision with root package name */
    private static e0 f7494m = null;

    /* renamed from: n  reason: collision with root package name */
    private static final Object f7495n = new Object();

    /* renamed from: a  reason: collision with root package name */
    private Context f7496a;

    /* renamed from: b  reason: collision with root package name */
    private b f7497b;

    /* renamed from: c  reason: collision with root package name */
    private WorkDatabase f7498c;

    /* renamed from: d  reason: collision with root package name */
    private c f7499d;

    /* renamed from: e  reason: collision with root package name */
    private List<t> f7500e;

    /* renamed from: f  reason: collision with root package name */
    private r f7501f;

    /* renamed from: g  reason: collision with root package name */
    private q f7502g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f7503h;

    /* renamed from: i  reason: collision with root package name */
    private BroadcastReceiver.PendingResult f7504i;

    /* renamed from: j  reason: collision with root package name */
    private final n f7505j;

    @RequiresApi
    static class a {
        static boolean a(Context context) {
            return context.isDeviceProtectedStorage();
        }
    }

    public e0(@NonNull Context context, @NonNull b bVar, @NonNull c cVar) {
        this(context, bVar, cVar, context.getResources().getBoolean(v.f7736a));
    }

    public static void g(@NonNull Context context, @NonNull b bVar) {
        synchronized (f7495n) {
            e0 e0Var = f7493l;
            if (e0Var != null) {
                if (f7494m != null) {
                    throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                }
            }
            if (e0Var == null) {
                Context applicationContext = context.getApplicationContext();
                if (f7494m == null) {
                    f7494m = new e0(applicationContext, bVar, new d(bVar.m()));
                }
                f7493l = f7494m;
            }
        }
    }

    @Deprecated
    @Nullable
    public static e0 l() {
        synchronized (f7495n) {
            e0 e0Var = f7493l;
            if (e0Var != null) {
                return e0Var;
            }
            e0 e0Var2 = f7494m;
            return e0Var2;
        }
    }

    @NonNull
    public static e0 m(@NonNull Context context) {
        e0 l10;
        synchronized (f7495n) {
            l10 = l();
            if (l10 == null) {
                Context applicationContext = context.getApplicationContext();
                if (applicationContext instanceof b.c) {
                    g(applicationContext, ((b.c) applicationContext).a());
                    l10 = m(applicationContext);
                } else {
                    throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
                }
            }
        }
        return l10;
    }

    private void t(@NonNull Context context, @NonNull b bVar, @NonNull c cVar, @NonNull WorkDatabase workDatabase, @NonNull List<t> list, @NonNull r rVar) {
        Context applicationContext = context.getApplicationContext();
        this.f7496a = applicationContext;
        this.f7497b = bVar;
        this.f7499d = cVar;
        this.f7498c = workDatabase;
        this.f7500e = list;
        this.f7501f = rVar;
        this.f7502g = new q(workDatabase);
        this.f7503h = false;
        if (Build.VERSION.SDK_INT < 24 || !a.a(applicationContext)) {
            this.f7499d.c(new ForceStopRunnable(applicationContext, this));
            return;
        }
        throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
    }

    public void A(@NonNull v vVar) {
        this.f7499d.c(new u(this, vVar, false));
    }

    @NonNull
    public s a(@NonNull String str) {
        s3.c d10 = s3.c.d(str, this);
        this.f7499d.c(d10);
        return d10.e();
    }

    @NonNull
    public s c(@NonNull List<? extends a0> list) {
        if (!list.isEmpty()) {
            return new x(this, list).a();
        }
        throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
    }

    @NonNull
    public s e(@NonNull String str, @NonNull g gVar, @NonNull List<r> list) {
        return new x(this, str, gVar, list).a();
    }

    @NonNull
    public s h(@NonNull UUID uuid) {
        s3.c b10 = s3.c.b(uuid, this);
        this.f7499d.c(b10);
        return b10.e();
    }

    @NonNull
    public List<t> i(@NonNull Context context, @NonNull b bVar, @NonNull n nVar) {
        return Arrays.asList(new t[]{u.a(context, this), new n3.b(context, bVar, nVar, this)});
    }

    @NonNull
    public Context j() {
        return this.f7496a;
    }

    @NonNull
    public b k() {
        return this.f7497b;
    }

    @NonNull
    public q n() {
        return this.f7502g;
    }

    @NonNull
    public r o() {
        return this.f7501f;
    }

    @NonNull
    public List<t> p() {
        return this.f7500e;
    }

    @NonNull
    public n q() {
        return this.f7505j;
    }

    @NonNull
    public WorkDatabase r() {
        return this.f7498c;
    }

    @NonNull
    public c s() {
        return this.f7499d;
    }

    public void u() {
        synchronized (f7495n) {
            this.f7503h = true;
            BroadcastReceiver.PendingResult pendingResult = this.f7504i;
            if (pendingResult != null) {
                pendingResult.finish();
                this.f7504i = null;
            }
        }
    }

    public void v() {
        if (Build.VERSION.SDK_INT >= 23) {
            k.b(j());
        }
        r().i().m();
        u.b(k(), r(), p());
    }

    public void w(@NonNull BroadcastReceiver.PendingResult pendingResult) {
        synchronized (f7495n) {
            BroadcastReceiver.PendingResult pendingResult2 = this.f7504i;
            if (pendingResult2 != null) {
                pendingResult2.finish();
            }
            this.f7504i = pendingResult;
            if (this.f7503h) {
                pendingResult.finish();
                this.f7504i = null;
            }
        }
    }

    public void x(@NonNull v vVar) {
        y(vVar, (WorkerParameters.a) null);
    }

    public void y(@NonNull v vVar, @Nullable WorkerParameters.a aVar) {
        this.f7499d.c(new t(this, vVar, aVar));
    }

    public void z(@NonNull l lVar) {
        this.f7499d.c(new u(this, new v(lVar), true));
    }

    public e0(@NonNull Context context, @NonNull b bVar, @NonNull c cVar, boolean z10) {
        this(context, bVar, cVar, WorkDatabase.a(context.getApplicationContext(), cVar.b(), z10));
    }

    public e0(@NonNull Context context, @NonNull b bVar, @NonNull c cVar, @NonNull WorkDatabase workDatabase) {
        Context applicationContext = context.getApplicationContext();
        p.h(new p.a(bVar.j()));
        n nVar = new n(applicationContext, cVar);
        this.f7505j = nVar;
        Context context2 = context;
        b bVar2 = bVar;
        c cVar2 = cVar;
        WorkDatabase workDatabase2 = workDatabase;
        List<t> i10 = i(applicationContext, bVar, nVar);
        t(context2, bVar2, cVar2, workDatabase2, i10, new r(context2, bVar2, cVar2, workDatabase2, i10));
    }
}
