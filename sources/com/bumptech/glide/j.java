package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.e;
import com.bumptech.glide.request.f;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import f6.c;
import h6.c;
import h6.d;
import h6.h;
import h6.i;
import h6.n;
import h6.o;
import h6.q;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import n6.k;

public class j implements ComponentCallbacks2, i {

    /* renamed from: m  reason: collision with root package name */
    private static final f f8883m = ((f) f.i0(Bitmap.class).M());

    /* renamed from: n  reason: collision with root package name */
    private static final f f8884n = ((f) f.i0(c.class).M());

    /* renamed from: o  reason: collision with root package name */
    private static final f f8885o = ((f) ((f) f.j0(u5.j.f15483c).T(f.LOW)).b0(true));

    /* renamed from: a  reason: collision with root package name */
    protected final b f8886a;

    /* renamed from: b  reason: collision with root package name */
    protected final Context f8887b;

    /* renamed from: c  reason: collision with root package name */
    final h f8888c;

    /* renamed from: d  reason: collision with root package name */
    private final o f8889d;

    /* renamed from: e  reason: collision with root package name */
    private final n f8890e;

    /* renamed from: f  reason: collision with root package name */
    private final q f8891f;

    /* renamed from: g  reason: collision with root package name */
    private final Runnable f8892g;

    /* renamed from: h  reason: collision with root package name */
    private final Handler f8893h;

    /* renamed from: i  reason: collision with root package name */
    private final h6.c f8894i;

    /* renamed from: j  reason: collision with root package name */
    private final CopyOnWriteArrayList<e<Object>> f8895j;

    /* renamed from: k  reason: collision with root package name */
    private f f8896k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f8897l;

    class a implements Runnable {
        a() {
        }

        public void run() {
            j jVar = j.this;
            jVar.f8888c.b(jVar);
        }
    }

    private class b implements c.a {

        /* renamed from: a  reason: collision with root package name */
        private final o f8899a;

        b(@NonNull o oVar) {
            this.f8899a = oVar;
        }

        public void a(boolean z10) {
            if (z10) {
                synchronized (j.this) {
                    this.f8899a.e();
                }
            }
        }
    }

    public j(@NonNull b bVar, @NonNull h hVar, @NonNull n nVar, @NonNull Context context) {
        this(bVar, hVar, nVar, new o(), bVar.g(), context);
    }

    private void w(@NonNull k6.h<?> hVar) {
        boolean v10 = v(hVar);
        com.bumptech.glide.request.c request = hVar.getRequest();
        if (!v10 && !this.f8886a.p(hVar) && request != null) {
            hVar.e((com.bumptech.glide.request.c) null);
            request.clear();
        }
    }

    @NonNull
    public <ResourceType> i<ResourceType> h(@NonNull Class<ResourceType> cls) {
        return new i<>(this.f8886a, this, cls, this.f8887b);
    }

    @NonNull
    public i<Bitmap> i() {
        return h(Bitmap.class).a(f8883m);
    }

    @NonNull
    public i<Drawable> j() {
        return h(Drawable.class);
    }

    public void k(@Nullable k6.h<?> hVar) {
        if (hVar != null) {
            w(hVar);
        }
    }

    /* access modifiers changed from: package-private */
    public List<e<Object>> l() {
        return this.f8895j;
    }

    /* access modifiers changed from: package-private */
    public synchronized f m() {
        return this.f8896k;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public <T> k<?, T> n(Class<T> cls) {
        return this.f8886a.i().e(cls);
    }

    @NonNull
    public i<Drawable> o(@Nullable String str) {
        return j().x0(str);
    }

    public void onConfigurationChanged(Configuration configuration) {
    }

    public synchronized void onDestroy() {
        this.f8891f.onDestroy();
        for (k6.h<?> k10 : this.f8891f.i()) {
            k(k10);
        }
        this.f8891f.h();
        this.f8889d.b();
        this.f8888c.a(this);
        this.f8888c.a(this.f8894i);
        this.f8893h.removeCallbacks(this.f8892g);
        this.f8886a.s(this);
    }

    public void onLowMemory() {
    }

    public synchronized void onStart() {
        s();
        this.f8891f.onStart();
    }

    public synchronized void onStop() {
        r();
        this.f8891f.onStop();
    }

    public void onTrimMemory(int i10) {
        if (i10 == 60 && this.f8897l) {
            q();
        }
    }

    public synchronized void p() {
        this.f8889d.c();
    }

    public synchronized void q() {
        p();
        for (j p10 : this.f8890e.a()) {
            p10.p();
        }
    }

    public synchronized void r() {
        this.f8889d.d();
    }

    public synchronized void s() {
        this.f8889d.f();
    }

    /* access modifiers changed from: protected */
    public synchronized void t(@NonNull f fVar) {
        this.f8896k = (f) ((f) fVar.clone()).b();
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.f8889d + ", treeNode=" + this.f8890e + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }

    /* access modifiers changed from: package-private */
    public synchronized void u(@NonNull k6.h<?> hVar, @NonNull com.bumptech.glide.request.c cVar) {
        this.f8891f.j(hVar);
        this.f8889d.g(cVar);
    }

    /* access modifiers changed from: package-private */
    public synchronized boolean v(@NonNull k6.h<?> hVar) {
        com.bumptech.glide.request.c request = hVar.getRequest();
        if (request == null) {
            return true;
        }
        if (!this.f8889d.a(request)) {
            return false;
        }
        this.f8891f.k(hVar);
        hVar.e((com.bumptech.glide.request.c) null);
        return true;
    }

    j(b bVar, h hVar, n nVar, o oVar, d dVar, Context context) {
        this.f8891f = new q();
        a aVar = new a();
        this.f8892g = aVar;
        Handler handler = new Handler(Looper.getMainLooper());
        this.f8893h = handler;
        this.f8886a = bVar;
        this.f8888c = hVar;
        this.f8890e = nVar;
        this.f8889d = oVar;
        this.f8887b = context;
        h6.c a10 = dVar.a(context.getApplicationContext(), new b(oVar));
        this.f8894i = a10;
        if (k.o()) {
            handler.post(aVar);
        } else {
            hVar.b(this);
        }
        hVar.b(a10);
        this.f8895j = new CopyOnWriteArrayList<>(bVar.i().c());
        t(bVar.i().d());
        bVar.o(this);
    }
}
