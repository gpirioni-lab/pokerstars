package com.pokerstars.mf;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import ld.f0;
import we.j;
import yo.u;
import zo.c;

public class s0 extends i3<v0> {

    /* renamed from: g  reason: collision with root package name */
    private static final s0 f31632g = new s0();

    /* renamed from: c  reason: collision with root package name */
    private final Map<Long, Set<String>> f31633c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    private final Set<Long> f31634d = new HashSet();

    /* renamed from: e  reason: collision with root package name */
    private boolean f31635e = true;

    /* renamed from: f  reason: collision with root package name */
    private MfStompServiceDelegate f31636f;

    class a extends MfStompServiceDelegate {
        a() {
        }

        public void b() {
            super.b();
            s0.this.o();
        }

        public void d() {
            super.d();
            s0.this.n();
        }
    }

    class b extends i3<v0>.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ o3 f31638b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(o3 o3Var) {
            super();
            this.f31638b = o3Var;
        }

        /* renamed from: b */
        public void a(@NonNull v0 v0Var) {
            v0Var.f(this.f31638b);
        }
    }

    private s0() {
    }

    @NonNull
    public static s0 i() {
        return f31632g;
    }

    private void j() {
        j.g(MfRAMService.R1().O4(), "Casino Jackpot update shouldn't be initialised for this app.");
        if (this.f31636f == null) {
            this.f31636f = new a();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k(o3 o3Var) {
        b(new b(o3Var));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(Long l10, c cVar) throws Exception {
        if (this.f31635e) {
            o0 o0Var = new o0(w1.G(cVar.d()));
            ArrayList<o3> arrayList = new ArrayList<>();
            synchronized (this.f31633c) {
                Set set = this.f31633c.get(l10);
                if (set != null) {
                    arrayList = s1.z(set);
                }
            }
            for (o3 next : arrayList) {
                if (next.W(o0Var, false)) {
                    f0.M.post(new r0(this, next));
                }
            }
        }
    }

    @SuppressLint({"CheckResult"})
    private void m(@NonNull Long l10) {
        u o10 = o7.f31497a.o();
        if (o10 != null) {
            synchronized (this.f31634d) {
                if (!this.f31634d.contains(l10)) {
                    this.f31634d.add(l10);
                    o10.L("/topic/jackpot." + l10).o(new p0(this, l10), new q0());
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public void n() {
        synchronized (this.f31633c) {
            for (Long m10 : this.f31633c.keySet()) {
                m(m10);
            }
        }
    }

    /* access modifiers changed from: private */
    public void o() {
        synchronized (this.f31634d) {
            this.f31634d.clear();
        }
    }

    /* access modifiers changed from: package-private */
    public void h(long j10, @NonNull String str) {
        j();
        synchronized (this.f31633c) {
            Set set = this.f31633c.get(Long.valueOf(j10));
            if (set == null) {
                set = new HashSet();
                this.f31633c.put(Long.valueOf(j10), set);
                m(Long.valueOf(j10));
            }
            set.add(str);
        }
    }
}
