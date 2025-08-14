package androidx.work.impl;

import android.content.Context;
import android.os.PowerManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.work.WorkerParameters;
import androidx.work.b;
import androidx.work.h;
import androidx.work.p;
import com.google.common.util.concurrent.ListenableFuture;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import r3.l;
import s3.w;
import t3.c;

public class r implements e, androidx.work.impl.foreground.a {

    /* renamed from: m  reason: collision with root package name */
    private static final String f7647m = p.i("Processor");
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private PowerManager.WakeLock f7648a;

    /* renamed from: b  reason: collision with root package name */
    private Context f7649b;

    /* renamed from: c  reason: collision with root package name */
    private b f7650c;

    /* renamed from: d  reason: collision with root package name */
    private c f7651d;

    /* renamed from: e  reason: collision with root package name */
    private WorkDatabase f7652e;

    /* renamed from: f  reason: collision with root package name */
    private Map<String, h0> f7653f = new HashMap();

    /* renamed from: g  reason: collision with root package name */
    private Map<String, h0> f7654g = new HashMap();

    /* renamed from: h  reason: collision with root package name */
    private Map<String, Set<v>> f7655h;

    /* renamed from: i  reason: collision with root package name */
    private List<t> f7656i;

    /* renamed from: j  reason: collision with root package name */
    private Set<String> f7657j;

    /* renamed from: k  reason: collision with root package name */
    private final List<e> f7658k;

    /* renamed from: l  reason: collision with root package name */
    private final Object f7659l;

    private static class a implements Runnable {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private e f7660a;
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        private final l f7661b;
        @NonNull

        /* renamed from: c  reason: collision with root package name */
        private ListenableFuture<Boolean> f7662c;

        a(@NonNull e eVar, @NonNull l lVar, @NonNull ListenableFuture<Boolean> listenableFuture) {
            this.f7660a = eVar;
            this.f7661b = lVar;
            this.f7662c = listenableFuture;
        }

        public void run() {
            boolean z10;
            try {
                z10 = this.f7662c.get().booleanValue();
            } catch (InterruptedException | ExecutionException unused) {
                z10 = true;
            }
            this.f7660a.d(this.f7661b, z10);
        }
    }

    public r(@NonNull Context context, @NonNull b bVar, @NonNull c cVar, @NonNull WorkDatabase workDatabase, @NonNull List<t> list) {
        this.f7649b = context;
        this.f7650c = bVar;
        this.f7651d = cVar;
        this.f7652e = workDatabase;
        this.f7656i = list;
        this.f7657j = new HashSet();
        this.f7658k = new ArrayList();
        this.f7648a = null;
        this.f7659l = new Object();
        this.f7655h = new HashMap();
    }

    private static boolean i(@NonNull String str, @Nullable h0 h0Var) {
        if (h0Var != null) {
            h0Var.g();
            p e10 = p.e();
            String str2 = f7647m;
            e10.a(str2, "WorkerWrapper interrupted for " + str);
            return true;
        }
        p e11 = p.e();
        String str3 = f7647m;
        e11.a(str3, "WorkerWrapper could not be found for " + str);
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ androidx.work.impl.model.a m(ArrayList arrayList, String str) throws Exception {
        arrayList.addAll(this.f7652e.j().a(str));
        return this.f7652e.i().h(str);
    }

    private void o(@NonNull l lVar, boolean z10) {
        this.f7651d.a().execute(new q(this, lVar, z10));
    }

    private void s() {
        synchronized (this.f7659l) {
            if (!(!this.f7653f.isEmpty())) {
                try {
                    this.f7649b.startService(androidx.work.impl.foreground.b.g(this.f7649b));
                } catch (Throwable th2) {
                    p.e().d(f7647m, "Unable to stop foreground service", th2);
                }
                PowerManager.WakeLock wakeLock = this.f7648a;
                if (wakeLock != null) {
                    wakeLock.release();
                    this.f7648a = null;
                }
            }
        }
    }

    public void a(@NonNull String str) {
        synchronized (this.f7659l) {
            this.f7653f.remove(str);
            s();
        }
    }

    public boolean b(@NonNull String str) {
        boolean containsKey;
        synchronized (this.f7659l) {
            containsKey = this.f7653f.containsKey(str);
        }
        return containsKey;
    }

    public void c(@NonNull String str, @NonNull h hVar) {
        synchronized (this.f7659l) {
            p e10 = p.e();
            String str2 = f7647m;
            e10.f(str2, "Moving WorkSpec (" + str + ") to the foreground");
            h0 remove = this.f7654g.remove(str);
            if (remove != null) {
                if (this.f7648a == null) {
                    PowerManager.WakeLock b10 = w.b(this.f7649b, "ProcessorForegroundLck");
                    this.f7648a = b10;
                    b10.acquire();
                }
                this.f7653f.put(str, remove);
                androidx.core.content.a.startForegroundService(this.f7649b, androidx.work.impl.foreground.b.e(this.f7649b, remove.d(), hVar));
            }
        }
    }

    /* renamed from: d */
    public void l(@NonNull l lVar, boolean z10) {
        synchronized (this.f7659l) {
            h0 h0Var = this.f7654g.get(lVar.b());
            if (h0Var != null && lVar.equals(h0Var.d())) {
                this.f7654g.remove(lVar.b());
            }
            p e10 = p.e();
            String str = f7647m;
            e10.a(str, getClass().getSimpleName() + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + lVar.b() + " executed; reschedule = " + z10);
            for (e d10 : this.f7658k) {
                d10.d(lVar, z10);
            }
        }
    }

    public void g(@NonNull e eVar) {
        synchronized (this.f7659l) {
            this.f7658k.add(eVar);
        }
    }

    @Nullable
    public androidx.work.impl.model.a h(@NonNull String str) {
        synchronized (this.f7659l) {
            h0 h0Var = this.f7653f.get(str);
            if (h0Var == null) {
                h0Var = this.f7654g.get(str);
            }
            if (h0Var == null) {
                return null;
            }
            androidx.work.impl.model.a e10 = h0Var.e();
            return e10;
        }
    }

    public boolean j(@NonNull String str) {
        boolean contains;
        synchronized (this.f7659l) {
            contains = this.f7657j.contains(str);
        }
        return contains;
    }

    public boolean k(@NonNull String str) {
        boolean z10;
        synchronized (this.f7659l) {
            if (!this.f7654g.containsKey(str)) {
                if (!this.f7653f.containsKey(str)) {
                    z10 = false;
                }
            }
            z10 = true;
        }
        return z10;
    }

    public void n(@NonNull e eVar) {
        synchronized (this.f7659l) {
            this.f7658k.remove(eVar);
        }
    }

    public boolean p(@NonNull v vVar) {
        return q(vVar, (WorkerParameters.a) null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x008c, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean q(@androidx.annotation.NonNull androidx.work.impl.v r13, @androidx.annotation.Nullable androidx.work.WorkerParameters.a r14) {
        /*
            r12 = this;
            r3.l r0 = r13.a()
            java.lang.String r1 = r0.b()
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            androidx.work.impl.WorkDatabase r2 = r12.f7652e
            androidx.work.impl.p r3 = new androidx.work.impl.p
            r3.<init>(r12, r9, r1)
            java.lang.Object r2 = r2.runInTransaction(r3)
            r8 = r2
            androidx.work.impl.model.a r8 = (androidx.work.impl.model.a) r8
            r2 = 0
            if (r8 != 0) goto L_0x003c
            androidx.work.p r13 = androidx.work.p.e()
            java.lang.String r14 = f7647m
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "Didn't find WorkSpec for id "
            r1.append(r3)
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            r13.k(r14, r1)
            r12.o(r0, r2)
            return r2
        L_0x003c:
            java.lang.Object r10 = r12.f7659l
            monitor-enter(r10)
            boolean r3 = r12.k(r1)     // Catch:{ all -> 0x0112 }
            if (r3 == 0) goto L_0x008d
            java.util.Map<java.lang.String, java.util.Set<androidx.work.impl.v>> r14 = r12.f7655h     // Catch:{ all -> 0x0112 }
            java.lang.Object r14 = r14.get(r1)     // Catch:{ all -> 0x0112 }
            java.util.Set r14 = (java.util.Set) r14     // Catch:{ all -> 0x0112 }
            java.util.Iterator r1 = r14.iterator()     // Catch:{ all -> 0x0112 }
            java.lang.Object r1 = r1.next()     // Catch:{ all -> 0x0112 }
            androidx.work.impl.v r1 = (androidx.work.impl.v) r1     // Catch:{ all -> 0x0112 }
            r3.l r1 = r1.a()     // Catch:{ all -> 0x0112 }
            int r1 = r1.a()     // Catch:{ all -> 0x0112 }
            int r3 = r0.a()     // Catch:{ all -> 0x0112 }
            if (r1 != r3) goto L_0x0088
            r14.add(r13)     // Catch:{ all -> 0x0112 }
            androidx.work.p r13 = androidx.work.p.e()     // Catch:{ all -> 0x0112 }
            java.lang.String r14 = f7647m     // Catch:{ all -> 0x0112 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x0112 }
            r1.<init>()     // Catch:{ all -> 0x0112 }
            java.lang.String r3 = "Work "
            r1.append(r3)     // Catch:{ all -> 0x0112 }
            r1.append(r0)     // Catch:{ all -> 0x0112 }
            java.lang.String r0 = " is already enqueued for processing"
            r1.append(r0)     // Catch:{ all -> 0x0112 }
            java.lang.String r0 = r1.toString()     // Catch:{ all -> 0x0112 }
            r13.a(r14, r0)     // Catch:{ all -> 0x0112 }
            goto L_0x008b
        L_0x0088:
            r12.o(r0, r2)     // Catch:{ all -> 0x0112 }
        L_0x008b:
            monitor-exit(r10)     // Catch:{ all -> 0x0112 }
            return r2
        L_0x008d:
            int r3 = r8.f()     // Catch:{ all -> 0x0112 }
            int r4 = r0.a()     // Catch:{ all -> 0x0112 }
            if (r3 == r4) goto L_0x009c
            r12.o(r0, r2)     // Catch:{ all -> 0x0112 }
            monitor-exit(r10)     // Catch:{ all -> 0x0112 }
            return r2
        L_0x009c:
            androidx.work.impl.h0$c r11 = new androidx.work.impl.h0$c     // Catch:{ all -> 0x0112 }
            android.content.Context r3 = r12.f7649b     // Catch:{ all -> 0x0112 }
            androidx.work.b r4 = r12.f7650c     // Catch:{ all -> 0x0112 }
            t3.c r5 = r12.f7651d     // Catch:{ all -> 0x0112 }
            androidx.work.impl.WorkDatabase r7 = r12.f7652e     // Catch:{ all -> 0x0112 }
            r2 = r11
            r6 = r12
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)     // Catch:{ all -> 0x0112 }
            java.util.List<androidx.work.impl.t> r2 = r12.f7656i     // Catch:{ all -> 0x0112 }
            androidx.work.impl.h0$c r2 = r11.d(r2)     // Catch:{ all -> 0x0112 }
            androidx.work.impl.h0$c r14 = r2.c(r14)     // Catch:{ all -> 0x0112 }
            androidx.work.impl.h0 r14 = r14.b()     // Catch:{ all -> 0x0112 }
            com.google.common.util.concurrent.ListenableFuture r2 = r14.c()     // Catch:{ all -> 0x0112 }
            androidx.work.impl.r$a r3 = new androidx.work.impl.r$a     // Catch:{ all -> 0x0112 }
            r3.l r4 = r13.a()     // Catch:{ all -> 0x0112 }
            r3.<init>(r12, r4, r2)     // Catch:{ all -> 0x0112 }
            t3.c r4 = r12.f7651d     // Catch:{ all -> 0x0112 }
            java.util.concurrent.Executor r4 = r4.a()     // Catch:{ all -> 0x0112 }
            r2.addListener(r3, r4)     // Catch:{ all -> 0x0112 }
            java.util.Map<java.lang.String, androidx.work.impl.h0> r2 = r12.f7654g     // Catch:{ all -> 0x0112 }
            r2.put(r1, r14)     // Catch:{ all -> 0x0112 }
            java.util.HashSet r2 = new java.util.HashSet     // Catch:{ all -> 0x0112 }
            r2.<init>()     // Catch:{ all -> 0x0112 }
            r2.add(r13)     // Catch:{ all -> 0x0112 }
            java.util.Map<java.lang.String, java.util.Set<androidx.work.impl.v>> r13 = r12.f7655h     // Catch:{ all -> 0x0112 }
            r13.put(r1, r2)     // Catch:{ all -> 0x0112 }
            monitor-exit(r10)     // Catch:{ all -> 0x0112 }
            t3.c r13 = r12.f7651d
            t3.a r13 = r13.b()
            r13.execute(r14)
            androidx.work.p r13 = androidx.work.p.e()
            java.lang.String r14 = f7647m
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.Class r2 = r12.getClass()
            java.lang.String r2 = r2.getSimpleName()
            r1.append(r2)
            java.lang.String r2 = ": processing "
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r13.a(r14, r0)
            r13 = 1
            return r13
        L_0x0112:
            r13 = move-exception
            monitor-exit(r10)     // Catch:{ all -> 0x0112 }
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.r.q(androidx.work.impl.v, androidx.work.WorkerParameters$a):boolean");
    }

    public boolean r(@NonNull String str) {
        h0 remove;
        boolean z10;
        synchronized (this.f7659l) {
            p e10 = p.e();
            String str2 = f7647m;
            e10.a(str2, "Processor cancelling " + str);
            this.f7657j.add(str);
            remove = this.f7653f.remove(str);
            if (remove != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (remove == null) {
                remove = this.f7654g.remove(str);
            }
            if (remove != null) {
                this.f7655h.remove(str);
            }
        }
        boolean i10 = i(str, remove);
        if (z10) {
            s();
        }
        return i10;
    }

    public boolean t(@NonNull v vVar) {
        h0 remove;
        String b10 = vVar.a().b();
        synchronized (this.f7659l) {
            p e10 = p.e();
            String str = f7647m;
            e10.a(str, "Processor stopping foreground work " + b10);
            remove = this.f7653f.remove(b10);
            if (remove != null) {
                this.f7655h.remove(b10);
            }
        }
        return i(b10, remove);
    }

    public boolean u(@NonNull v vVar) {
        String b10 = vVar.a().b();
        synchronized (this.f7659l) {
            h0 remove = this.f7654g.remove(b10);
            if (remove == null) {
                p e10 = p.e();
                String str = f7647m;
                e10.a(str, "WorkerWrapper could not be found for " + b10);
                return false;
            }
            Set set = this.f7655h.get(b10);
            if (set != null) {
                if (set.contains(vVar)) {
                    p e11 = p.e();
                    String str2 = f7647m;
                    e11.a(str2, "Processor stopping background work " + b10);
                    this.f7655h.remove(b10);
                    return i(b10, remove);
                }
            }
            return false;
        }
    }
}
