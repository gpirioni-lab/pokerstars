package com.liveperson.infra;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class o {
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public static final Set<d> f10777e = new HashSet();
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final c f10778a;

    /* renamed from: b  reason: collision with root package name */
    private final d f10779b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final IntentFilter f10780c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f10781d;

    public static class b {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public IntentFilter f10782a = new IntentFilter();

        public b b(String str) {
            this.f10782a.addAction(str);
            return this;
        }

        public o c(c cVar) {
            return new o(this, cVar);
        }
    }

    public interface c {
        void a(Context context, Intent intent);
    }

    public class d extends BroadcastReceiver {

        /* renamed from: a  reason: collision with root package name */
        private p2.a f10783a = p2.a.b(i.instance.getApplicationContext());

        public d() {
        }

        public void a() {
            synchronized (o.f10777e) {
                o.f10777e.add(this);
            }
            this.f10783a.c(this, o.this.f10780c);
        }

        public void b() {
            synchronized (o.f10777e) {
                o.f10777e.remove(this);
            }
            this.f10783a.e(this);
        }

        /* access modifiers changed from: package-private */
        public void c() {
            this.f10783a.e(this);
        }

        public void onReceive(Context context, Intent intent) {
            o.this.f10778a.a(context, intent);
        }
    }

    public static void g() {
        Set<d> set = f10777e;
        synchronized (set) {
            Iterator<d> it = set.iterator();
            while (it.hasNext()) {
                d next = it.next();
                if (next != null) {
                    next.c();
                }
                it.remove();
            }
        }
    }

    public boolean d() {
        return this.f10781d;
    }

    public void e() {
        this.f10781d = true;
        this.f10779b.a();
    }

    public void f() {
        this.f10781d = false;
        this.f10779b.b();
    }

    private o(b bVar, c cVar) {
        this.f10780c = bVar.f10782a;
        this.f10778a = cVar;
        this.f10779b = new d();
        e();
    }
}
