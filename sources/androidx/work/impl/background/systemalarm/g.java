package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.work.impl.e;
import androidx.work.impl.e0;
import androidx.work.impl.r;
import androidx.work.impl.w;
import androidx.work.p;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import r3.l;
import s3.c0;

public class g implements e {

    /* renamed from: k  reason: collision with root package name */
    static final String f7453k = p.i("SystemAlarmDispatcher");

    /* renamed from: a  reason: collision with root package name */
    final Context f7454a;

    /* renamed from: b  reason: collision with root package name */
    final t3.c f7455b;

    /* renamed from: c  reason: collision with root package name */
    private final c0 f7456c;

    /* renamed from: d  reason: collision with root package name */
    private final r f7457d;

    /* renamed from: e  reason: collision with root package name */
    private final e0 f7458e;

    /* renamed from: f  reason: collision with root package name */
    final b f7459f;

    /* renamed from: g  reason: collision with root package name */
    final List<Intent> f7460g;

    /* renamed from: h  reason: collision with root package name */
    Intent f7461h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private c f7462i;

    /* renamed from: j  reason: collision with root package name */
    private w f7463j;

    class a implements Runnable {
        a() {
        }

        public void run() {
            d dVar;
            Executor executor;
            synchronized (g.this.f7460g) {
                g gVar = g.this;
                gVar.f7461h = gVar.f7460g.get(0);
            }
            Intent intent = g.this.f7461h;
            if (intent != null) {
                String action = intent.getAction();
                int intExtra = g.this.f7461h.getIntExtra("KEY_START_ID", 0);
                p e10 = p.e();
                String str = g.f7453k;
                e10.a(str, "Processing command " + g.this.f7461h + ", " + intExtra);
                Context context = g.this.f7454a;
                PowerManager.WakeLock b10 = s3.w.b(context, action + " (" + intExtra + ")");
                try {
                    p e11 = p.e();
                    e11.a(str, "Acquiring operation wake lock (" + action + ") " + b10);
                    b10.acquire();
                    g gVar2 = g.this;
                    gVar2.f7459f.q(gVar2.f7461h, intExtra, gVar2);
                    p e12 = p.e();
                    e12.a(str, "Releasing operation wake lock (" + action + ") " + b10);
                    b10.release();
                    executor = g.this.f7455b.a();
                    dVar = new d(g.this);
                } catch (Throwable th2) {
                    p e13 = p.e();
                    String str2 = g.f7453k;
                    e13.a(str2, "Releasing operation wake lock (" + action + ") " + b10);
                    b10.release();
                    g.this.f7455b.a().execute(new d(g.this));
                    throw th2;
                }
                executor.execute(dVar);
            }
        }
    }

    static class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final g f7465a;

        /* renamed from: b  reason: collision with root package name */
        private final Intent f7466b;

        /* renamed from: c  reason: collision with root package name */
        private final int f7467c;

        b(@NonNull g gVar, @NonNull Intent intent, int i10) {
            this.f7465a = gVar;
            this.f7466b = intent;
            this.f7467c = i10;
        }

        public void run() {
            this.f7465a.a(this.f7466b, this.f7467c);
        }
    }

    interface c {
        void b();
    }

    static class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final g f7468a;

        d(@NonNull g gVar) {
            this.f7468a = gVar;
        }

        public void run() {
            this.f7468a.c();
        }
    }

    g(@NonNull Context context) {
        this(context, (r) null, (e0) null);
    }

    private void b() {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Needs to be invoked on the main thread.");
        }
    }

    private boolean i(@NonNull String str) {
        b();
        synchronized (this.f7460g) {
            for (Intent action : this.f7460g) {
                if (str.equals(action.getAction())) {
                    return true;
                }
            }
            return false;
        }
    }

    private void k() {
        b();
        PowerManager.WakeLock b10 = s3.w.b(this.f7454a, "ProcessCommand");
        try {
            b10.acquire();
            this.f7458e.s().c(new a());
        } finally {
            b10.release();
        }
    }

    public boolean a(@NonNull Intent intent, int i10) {
        p e10 = p.e();
        String str = f7453k;
        e10.a(str, "Adding command " + intent + " (" + i10 + ")");
        b();
        String action = intent.getAction();
        boolean z10 = false;
        if (TextUtils.isEmpty(action)) {
            p.e().k(str, "Unknown command. Ignoring");
            return false;
        } else if ("ACTION_CONSTRAINTS_CHANGED".equals(action) && i("ACTION_CONSTRAINTS_CHANGED")) {
            return false;
        } else {
            intent.putExtra("KEY_START_ID", i10);
            synchronized (this.f7460g) {
                if (!this.f7460g.isEmpty()) {
                    z10 = true;
                }
                this.f7460g.add(intent);
                if (!z10) {
                    k();
                }
            }
            return true;
        }
    }

    /* access modifiers changed from: package-private */
    public void c() {
        p e10 = p.e();
        String str = f7453k;
        e10.a(str, "Checking if commands are complete.");
        b();
        synchronized (this.f7460g) {
            if (this.f7461h != null) {
                p e11 = p.e();
                e11.a(str, "Removing command " + this.f7461h);
                if (this.f7460g.remove(0).equals(this.f7461h)) {
                    this.f7461h = null;
                } else {
                    throw new IllegalStateException("Dequeue-d command is not the first.");
                }
            }
            t3.a b10 = this.f7455b.b();
            if (!this.f7459f.p() && this.f7460g.isEmpty() && !b10.z0()) {
                p.e().a(str, "No more commands & intents.");
                c cVar = this.f7462i;
                if (cVar != null) {
                    cVar.b();
                }
            } else if (!this.f7460g.isEmpty()) {
                k();
            }
        }
    }

    public void d(@NonNull l lVar, boolean z10) {
        this.f7455b.a().execute(new b(this, b.c(this.f7454a, lVar, z10), 0));
    }

    /* access modifiers changed from: package-private */
    public r e() {
        return this.f7457d;
    }

    /* access modifiers changed from: package-private */
    public t3.c f() {
        return this.f7455b;
    }

    /* access modifiers changed from: package-private */
    public e0 g() {
        return this.f7458e;
    }

    /* access modifiers changed from: package-private */
    public c0 h() {
        return this.f7456c;
    }

    /* access modifiers changed from: package-private */
    public void j() {
        p.e().a(f7453k, "Destroying SystemAlarmDispatcher");
        this.f7457d.n(this);
        this.f7462i = null;
    }

    /* access modifiers changed from: package-private */
    public void l(@NonNull c cVar) {
        if (this.f7462i != null) {
            p.e().c(f7453k, "A completion listener for SystemAlarmDispatcher already exists.");
        } else {
            this.f7462i = cVar;
        }
    }

    @VisibleForTesting
    g(@NonNull Context context, @Nullable r rVar, @Nullable e0 e0Var) {
        Context applicationContext = context.getApplicationContext();
        this.f7454a = applicationContext;
        this.f7463j = new w();
        this.f7459f = new b(applicationContext, this.f7463j);
        e0Var = e0Var == null ? e0.m(context) : e0Var;
        this.f7458e = e0Var;
        this.f7456c = new c0(e0Var.k().k());
        rVar = rVar == null ? e0Var.o() : rVar;
        this.f7457d = rVar;
        this.f7455b = e0Var.s();
        rVar.g(this);
        this.f7460g = new ArrayList();
        this.f7461h = null;
    }
}
