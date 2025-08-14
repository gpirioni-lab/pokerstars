package com.google.android.play.integrity.internal;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.core.integrity.q;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

public final class v {

    /* renamed from: a  reason: collision with root package name */
    private static final Map f17597a = new HashMap();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final Context f17598b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final k f17599c;

    /* renamed from: d  reason: collision with root package name */
    private final String f17600d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final List f17601e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    private final Set f17602f = new HashSet();

    /* renamed from: g  reason: collision with root package name */
    private final Object f17603g = new Object();
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public boolean f17604h;

    /* renamed from: i  reason: collision with root package name */
    private final Intent f17605i;

    /* renamed from: j  reason: collision with root package name */
    private final WeakReference f17606j;

    /* renamed from: k  reason: collision with root package name */
    private final IBinder.DeathRecipient f17607k = new n(this);

    /* renamed from: l  reason: collision with root package name */
    private final AtomicInteger f17608l = new AtomicInteger(0);
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    public ServiceConnection f17609m;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    public IInterface f17610n;

    /* renamed from: o  reason: collision with root package name */
    private final q f17611o;

    public v(Context context, k kVar, String str, Intent intent, q qVar, @Nullable q qVar2, byte[] bArr) {
        this.f17598b = context;
        this.f17599c = kVar;
        this.f17600d = "IntegrityService";
        this.f17605i = intent;
        this.f17611o = qVar;
        this.f17606j = new WeakReference((Object) null);
    }

    public static /* synthetic */ void h(v vVar) {
        vVar.f17599c.d("reportBinderDeath", new Object[0]);
        q qVar = (q) vVar.f17606j.get();
        if (qVar != null) {
            vVar.f17599c.d("calling onBinderDied", new Object[0]);
            qVar.a();
        } else {
            vVar.f17599c.d("%s : Binder has died.", vVar.f17600d);
            for (l a10 : vVar.f17601e) {
                a10.a(vVar.s());
            }
            vVar.f17601e.clear();
        }
        vVar.t();
    }

    static /* bridge */ /* synthetic */ void m(v vVar, l lVar) {
        if (vVar.f17610n == null && !vVar.f17604h) {
            vVar.f17599c.d("Initiate binding to the service.", new Object[0]);
            vVar.f17601e.add(lVar);
            u uVar = new u(vVar, (t) null);
            vVar.f17609m = uVar;
            vVar.f17604h = true;
            if (!vVar.f17598b.bindService(vVar.f17605i, uVar, 1)) {
                vVar.f17599c.d("Failed to bind to the service.", new Object[0]);
                vVar.f17604h = false;
                for (l a10 : vVar.f17601e) {
                    a10.a(new w());
                }
                vVar.f17601e.clear();
            }
        } else if (vVar.f17604h) {
            vVar.f17599c.d("Waiting to bind to the service.", new Object[0]);
            vVar.f17601e.add(lVar);
        } else {
            lVar.run();
        }
    }

    static /* bridge */ /* synthetic */ void n(v vVar) {
        vVar.f17599c.d("linkToDeath", new Object[0]);
        try {
            vVar.f17610n.asBinder().linkToDeath(vVar.f17607k, 0);
        } catch (RemoteException e10) {
            vVar.f17599c.c(e10, "linkToDeath failed", new Object[0]);
        }
    }

    static /* bridge */ /* synthetic */ void o(v vVar) {
        vVar.f17599c.d("unlinkToDeath", new Object[0]);
        vVar.f17610n.asBinder().unlinkToDeath(vVar.f17607k, 0);
    }

    private final RemoteException s() {
        return new RemoteException(String.valueOf(this.f17600d).concat(" : Binder has died."));
    }

    /* access modifiers changed from: private */
    public final void t() {
        synchronized (this.f17603g) {
            for (TaskCompletionSource trySetException : this.f17602f) {
                trySetException.trySetException(s());
            }
            this.f17602f.clear();
        }
    }

    public final Handler c() {
        Handler handler;
        Map map = f17597a;
        synchronized (map) {
            if (!map.containsKey(this.f17600d)) {
                HandlerThread handlerThread = new HandlerThread(this.f17600d, 10);
                handlerThread.start();
                map.put(this.f17600d, new Handler(handlerThread.getLooper()));
            }
            handler = (Handler) map.get(this.f17600d);
        }
        return handler;
    }

    @Nullable
    public final IInterface e() {
        return this.f17610n;
    }

    public final void p(l lVar, @Nullable TaskCompletionSource taskCompletionSource) {
        synchronized (this.f17603g) {
            this.f17602f.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new m(this, taskCompletionSource));
        }
        synchronized (this.f17603g) {
            if (this.f17608l.getAndIncrement() > 0) {
                this.f17599c.a("Already connected to the service.", new Object[0]);
            }
        }
        c().post(new o(this, lVar.c(), lVar));
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void q(TaskCompletionSource taskCompletionSource, Task task) {
        synchronized (this.f17603g) {
            this.f17602f.remove(taskCompletionSource);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0029, code lost:
        c().post(new com.google.android.play.integrity.internal.p(r3));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0035, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void r(com.google.android.gms.tasks.TaskCompletionSource r4) {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f17603g
            monitor-enter(r0)
            java.util.Set r1 = r3.f17602f     // Catch:{ all -> 0x0039 }
            r1.remove(r4)     // Catch:{ all -> 0x0039 }
            monitor-exit(r0)     // Catch:{ all -> 0x0039 }
            java.lang.Object r4 = r3.f17603g
            monitor-enter(r4)
            java.util.concurrent.atomic.AtomicInteger r0 = r3.f17608l     // Catch:{ all -> 0x0036 }
            int r0 = r0.get()     // Catch:{ all -> 0x0036 }
            if (r0 <= 0) goto L_0x0028
            java.util.concurrent.atomic.AtomicInteger r0 = r3.f17608l     // Catch:{ all -> 0x0036 }
            int r0 = r0.decrementAndGet()     // Catch:{ all -> 0x0036 }
            if (r0 <= 0) goto L_0x0028
            com.google.android.play.integrity.internal.k r0 = r3.f17599c     // Catch:{ all -> 0x0036 }
            java.lang.String r1 = "Leaving the connection open for other ongoing calls."
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch:{ all -> 0x0036 }
            r0.d(r1, r2)     // Catch:{ all -> 0x0036 }
            monitor-exit(r4)     // Catch:{ all -> 0x0036 }
            return
        L_0x0028:
            monitor-exit(r4)     // Catch:{ all -> 0x0036 }
            com.google.android.play.integrity.internal.p r4 = new com.google.android.play.integrity.internal.p
            r4.<init>(r3)
            android.os.Handler r0 = r3.c()
            r0.post(r4)
            return
        L_0x0036:
            r0 = move-exception
            monitor-exit(r4)     // Catch:{ all -> 0x0036 }
            throw r0
        L_0x0039:
            r4 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0039 }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.play.integrity.internal.v.r(com.google.android.gms.tasks.TaskCompletionSource):void");
    }
}
