package com.squareup.picasso;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.squareup.picasso.s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;

class i {

    /* renamed from: a  reason: collision with root package name */
    final b f32279a;

    /* renamed from: b  reason: collision with root package name */
    final Context f32280b;

    /* renamed from: c  reason: collision with root package name */
    final ExecutorService f32281c;

    /* renamed from: d  reason: collision with root package name */
    final j f32282d;

    /* renamed from: e  reason: collision with root package name */
    final Map<String, c> f32283e = new LinkedHashMap();

    /* renamed from: f  reason: collision with root package name */
    final Map<Object, a> f32284f = new WeakHashMap();

    /* renamed from: g  reason: collision with root package name */
    final Map<Object, a> f32285g = new WeakHashMap();

    /* renamed from: h  reason: collision with root package name */
    final Set<Object> f32286h = new LinkedHashSet();

    /* renamed from: i  reason: collision with root package name */
    final Handler f32287i;

    /* renamed from: j  reason: collision with root package name */
    final Handler f32288j;

    /* renamed from: k  reason: collision with root package name */
    final d f32289k;

    /* renamed from: l  reason: collision with root package name */
    final b0 f32290l;

    /* renamed from: m  reason: collision with root package name */
    final List<c> f32291m;

    /* renamed from: n  reason: collision with root package name */
    final c f32292n;

    /* renamed from: o  reason: collision with root package name */
    final boolean f32293o;

    /* renamed from: p  reason: collision with root package name */
    boolean f32294p;

    private static class a extends Handler {

        /* renamed from: a  reason: collision with root package name */
        private final i f32295a;

        /* renamed from: com.squareup.picasso.i$a$a  reason: collision with other inner class name */
        class C0495a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Message f32296a;

            C0495a(Message message) {
                this.f32296a = message;
            }

            public void run() {
                throw new AssertionError("Unknown handler message received: " + this.f32296a.what);
            }
        }

        a(Looper looper, i iVar) {
            super(looper);
            this.f32295a = iVar;
        }

        public void handleMessage(Message message) {
            boolean z10 = false;
            switch (message.what) {
                case 1:
                    this.f32295a.v((a) message.obj);
                    return;
                case 2:
                    this.f32295a.o((a) message.obj);
                    return;
                case 4:
                    this.f32295a.p((c) message.obj);
                    return;
                case 5:
                    this.f32295a.u((c) message.obj);
                    return;
                case 6:
                    this.f32295a.q((c) message.obj, false);
                    return;
                case 7:
                    this.f32295a.n();
                    return;
                case 9:
                    this.f32295a.r((NetworkInfo) message.obj);
                    return;
                case 10:
                    i iVar = this.f32295a;
                    if (message.arg1 == 1) {
                        z10 = true;
                    }
                    iVar.m(z10);
                    return;
                case 11:
                    this.f32295a.s(message.obj);
                    return;
                case 12:
                    this.f32295a.t(message.obj);
                    return;
                default:
                    u.f32319p.post(new C0495a(message));
                    return;
            }
        }
    }

    static class b extends HandlerThread {
        b() {
            super("Picasso-Dispatcher", 10);
        }
    }

    static class c extends BroadcastReceiver {

        /* renamed from: a  reason: collision with root package name */
        private final i f32298a;

        c(i iVar) {
            this.f32298a = iVar;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.AIRPLANE_MODE");
            if (this.f32298a.f32293o) {
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            }
            this.f32298a.f32280b.registerReceiver(this, intentFilter);
        }

        @SuppressLint({"MissingPermission"})
        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                String action = intent.getAction();
                if ("android.intent.action.AIRPLANE_MODE".equals(action)) {
                    if (intent.hasExtra(RemoteConfigConstants.ResponseFieldKey.STATE)) {
                        this.f32298a.b(intent.getBooleanExtra(RemoteConfigConstants.ResponseFieldKey.STATE, false));
                    }
                } else if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
                    this.f32298a.f(((ConnectivityManager) g0.o(context, "connectivity")).getActiveNetworkInfo());
                }
            }
        }
    }

    i(Context context, ExecutorService executorService, Handler handler, j jVar, d dVar, b0 b0Var) {
        b bVar = new b();
        this.f32279a = bVar;
        bVar.start();
        g0.i(bVar.getLooper());
        this.f32280b = context;
        this.f32281c = executorService;
        this.f32287i = new a(bVar.getLooper(), this);
        this.f32282d = jVar;
        this.f32288j = handler;
        this.f32289k = dVar;
        this.f32290l = b0Var;
        this.f32291m = new ArrayList(4);
        this.f32294p = g0.q(context);
        this.f32293o = g0.p(context, "android.permission.ACCESS_NETWORK_STATE");
        c cVar = new c(this);
        this.f32292n = cVar;
        cVar.a();
    }

    private void a(c cVar) {
        if (!cVar.u()) {
            Bitmap bitmap = cVar.f32244m;
            if (bitmap != null) {
                bitmap.prepareToDraw();
            }
            this.f32291m.add(cVar);
            if (!this.f32287i.hasMessages(7)) {
                this.f32287i.sendEmptyMessageDelayed(7, 200);
            }
        }
    }

    private void i() {
        if (!this.f32284f.isEmpty()) {
            Iterator<a> it = this.f32284f.values().iterator();
            while (it.hasNext()) {
                a next = it.next();
                it.remove();
                if (next.g().f32334n) {
                    g0.t("Dispatcher", "replaying", next.i().d());
                }
                w(next, false);
            }
        }
    }

    private void j(List<c> list) {
        if (list != null && !list.isEmpty() && list.get(0).q().f32334n) {
            StringBuilder sb2 = new StringBuilder();
            for (c next : list) {
                if (sb2.length() > 0) {
                    sb2.append(", ");
                }
                sb2.append(g0.k(next));
            }
            g0.t("Dispatcher", "delivered", sb2.toString());
        }
    }

    private void k(a aVar) {
        Object k10 = aVar.k();
        if (k10 != null) {
            aVar.f32203k = true;
            this.f32284f.put(k10, aVar);
        }
    }

    private void l(c cVar) {
        a h10 = cVar.h();
        if (h10 != null) {
            k(h10);
        }
        List<a> i10 = cVar.i();
        if (i10 != null) {
            int size = i10.size();
            for (int i11 = 0; i11 < size; i11++) {
                k(i10.get(i11));
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void b(boolean z10) {
        Handler handler = this.f32287i;
        handler.sendMessage(handler.obtainMessage(10, z10 ? 1 : 0, 0));
    }

    /* access modifiers changed from: package-private */
    public void c(a aVar) {
        Handler handler = this.f32287i;
        handler.sendMessage(handler.obtainMessage(2, aVar));
    }

    /* access modifiers changed from: package-private */
    public void d(c cVar) {
        Handler handler = this.f32287i;
        handler.sendMessage(handler.obtainMessage(4, cVar));
    }

    /* access modifiers changed from: package-private */
    public void e(c cVar) {
        Handler handler = this.f32287i;
        handler.sendMessage(handler.obtainMessage(6, cVar));
    }

    /* access modifiers changed from: package-private */
    public void f(NetworkInfo networkInfo) {
        Handler handler = this.f32287i;
        handler.sendMessage(handler.obtainMessage(9, networkInfo));
    }

    /* access modifiers changed from: package-private */
    public void g(c cVar) {
        Handler handler = this.f32287i;
        handler.sendMessageDelayed(handler.obtainMessage(5, cVar), 500);
    }

    /* access modifiers changed from: package-private */
    public void h(a aVar) {
        Handler handler = this.f32287i;
        handler.sendMessage(handler.obtainMessage(1, aVar));
    }

    /* access modifiers changed from: package-private */
    public void m(boolean z10) {
        this.f32294p = z10;
    }

    /* access modifiers changed from: package-private */
    public void n() {
        ArrayList arrayList = new ArrayList(this.f32291m);
        this.f32291m.clear();
        Handler handler = this.f32288j;
        handler.sendMessage(handler.obtainMessage(8, arrayList));
        j(arrayList);
    }

    /* access modifiers changed from: package-private */
    public void o(a aVar) {
        String d10 = aVar.d();
        c cVar = this.f32283e.get(d10);
        if (cVar != null) {
            cVar.f(aVar);
            if (cVar.c()) {
                this.f32283e.remove(d10);
                if (aVar.g().f32334n) {
                    g0.t("Dispatcher", "canceled", aVar.i().d());
                }
            }
        }
        if (this.f32286h.contains(aVar.j())) {
            this.f32285g.remove(aVar.k());
            if (aVar.g().f32334n) {
                g0.u("Dispatcher", "canceled", aVar.i().d(), "because paused request got canceled");
            }
        }
        a remove = this.f32284f.remove(aVar.k());
        if (remove != null && remove.g().f32334n) {
            g0.u("Dispatcher", "canceled", remove.i().d(), "from replaying");
        }
    }

    /* access modifiers changed from: package-private */
    public void p(c cVar) {
        if (q.shouldWriteToMemoryCache(cVar.p())) {
            this.f32289k.b(cVar.n(), cVar.s());
        }
        this.f32283e.remove(cVar.n());
        a(cVar);
        if (cVar.q().f32334n) {
            g0.u("Dispatcher", "batched", g0.k(cVar), "for completion");
        }
    }

    /* access modifiers changed from: package-private */
    public void q(c cVar, boolean z10) {
        String str;
        if (cVar.q().f32334n) {
            String k10 = g0.k(cVar);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("for error");
            if (z10) {
                str = " (will replay)";
            } else {
                str = "";
            }
            sb2.append(str);
            g0.u("Dispatcher", "batched", k10, sb2.toString());
        }
        this.f32283e.remove(cVar.n());
        a(cVar);
    }

    /* access modifiers changed from: package-private */
    public void r(NetworkInfo networkInfo) {
        ExecutorService executorService = this.f32281c;
        if (executorService instanceof w) {
            ((w) executorService).a(networkInfo);
        }
        if (networkInfo != null && networkInfo.isConnected()) {
            i();
        }
    }

    /* access modifiers changed from: package-private */
    public void s(Object obj) {
        boolean z10;
        if (this.f32286h.add(obj)) {
            Iterator<c> it = this.f32283e.values().iterator();
            while (it.hasNext()) {
                c next = it.next();
                boolean z11 = next.q().f32334n;
                a h10 = next.h();
                List<a> i10 = next.i();
                if (i10 == null || i10.isEmpty()) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (h10 != null || z10) {
                    if (h10 != null && h10.j().equals(obj)) {
                        next.f(h10);
                        this.f32285g.put(h10.k(), h10);
                        if (z11) {
                            g0.u("Dispatcher", "paused", h10.f32194b.d(), "because tag '" + obj + "' was paused");
                        }
                    }
                    if (z10) {
                        for (int size = i10.size() - 1; size >= 0; size--) {
                            a aVar = i10.get(size);
                            if (aVar.j().equals(obj)) {
                                next.f(aVar);
                                this.f32285g.put(aVar.k(), aVar);
                                if (z11) {
                                    g0.u("Dispatcher", "paused", aVar.f32194b.d(), "because tag '" + obj + "' was paused");
                                }
                            }
                        }
                    }
                    if (next.c()) {
                        it.remove();
                        if (z11) {
                            g0.u("Dispatcher", "canceled", g0.k(next), "all actions paused");
                        }
                    }
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void t(Object obj) {
        if (this.f32286h.remove(obj)) {
            ArrayList arrayList = null;
            Iterator<a> it = this.f32285g.values().iterator();
            while (it.hasNext()) {
                a next = it.next();
                if (next.j().equals(obj)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(next);
                    it.remove();
                }
            }
            if (arrayList != null) {
                Handler handler = this.f32288j;
                handler.sendMessage(handler.obtainMessage(13, arrayList));
            }
        }
    }

    /* access modifiers changed from: package-private */
    @SuppressLint({"MissingPermission"})
    public void u(c cVar) {
        if (!cVar.u()) {
            boolean z10 = false;
            if (this.f32281c.isShutdown()) {
                q(cVar, false);
                return;
            }
            NetworkInfo networkInfo = null;
            if (this.f32293o) {
                networkInfo = ((ConnectivityManager) g0.o(this.f32280b, "connectivity")).getActiveNetworkInfo();
            }
            if (cVar.w(this.f32294p, networkInfo)) {
                if (cVar.q().f32334n) {
                    g0.t("Dispatcher", "retrying", g0.k(cVar));
                }
                if (cVar.k() instanceof s.a) {
                    cVar.f32240i |= r.NO_CACHE.index;
                }
                cVar.f32245n = this.f32281c.submit(cVar);
                return;
            }
            if (this.f32293o && cVar.x()) {
                z10 = true;
            }
            q(cVar, z10);
            if (z10) {
                l(cVar);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void v(a aVar) {
        w(aVar, true);
    }

    /* access modifiers changed from: package-private */
    public void w(a aVar, boolean z10) {
        if (this.f32286h.contains(aVar.j())) {
            this.f32285g.put(aVar.k(), aVar);
            if (aVar.g().f32334n) {
                String d10 = aVar.f32194b.d();
                g0.u("Dispatcher", "paused", d10, "because tag '" + aVar.j() + "' is paused");
                return;
            }
            return;
        }
        c cVar = this.f32283e.get(aVar.d());
        if (cVar != null) {
            cVar.b(aVar);
        } else if (!this.f32281c.isShutdown()) {
            c g10 = c.g(aVar.g(), this, this.f32289k, this.f32290l, aVar);
            g10.f32245n = this.f32281c.submit(g10);
            this.f32283e.put(aVar.d(), g10);
            if (z10) {
                this.f32284f.remove(aVar.k());
            }
            if (aVar.g().f32334n) {
                g0.t("Dispatcher", "enqueued", aVar.f32194b.d());
            }
        } else if (aVar.g().f32334n) {
            g0.u("Dispatcher", "ignored", aVar.f32194b.d(), "because shut down");
        }
    }
}
