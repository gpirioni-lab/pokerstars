package com.pokerstars.mf;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.JsonObject;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import u6.e;
import yo.u;

public final class a2 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a2 f30950a = new a2();

    /* renamed from: b  reason: collision with root package name */
    private static MfStompServiceDelegate f30951b;

    /* renamed from: c  reason: collision with root package name */
    private static t6 f30952c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final Map<Long, uj.b> f30953d = new LinkedHashMap();

    public static final class a extends MfStompServiceDelegate {
        a() {
        }

        public void d() {
            a2.f30950a.g();
        }
    }

    public static final class b extends t6 {
        b() {
        }

        public void E() {
            a2.f30950a.g();
        }
    }

    static final class c extends t implements Function1<zo.c, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ o3 f30954l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(o3 o3Var) {
            super(1);
            this.f30954l = o3Var;
        }

        public final void a(zo.c cVar) {
            a2.f30950a.f(cVar, this.f30954l);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((zo.c) obj);
            return Unit.f39065a;
        }
    }

    static final class d extends t implements Function1<Throwable, Unit> {

        /* renamed from: l  reason: collision with root package name */
        public static final d f30955l = new d();

        d() {
            super(1);
        }

        public final void b(Throwable th2) {
            d1.f(th2);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Throwable) obj);
            return Unit.f39065a;
        }
    }

    private a2() {
    }

    public static final void e() {
        f30951b = new a();
        f30952c = new b();
    }

    /* access modifiers changed from: private */
    public final void f(zo.c cVar, o3 o3Var) {
        String b10 = cVar.b(FirebaseAnalytics.Param.DESTINATION);
        boolean z10 = true;
        if (b10 == null || !r.R(b10, "/topic/live.", false, 2, (Object) null)) {
            z10 = false;
        }
        if (z10) {
            String d10 = cVar.d();
            JsonObject g10 = o3Var.o().g();
            if (g10 != null) {
                ObjectMapper objectMapper = new ObjectMapper();
                String R = w1.R(g10);
                JsonNode h10 = objectMapper.h(d10);
                JsonNode h11 = objectMapper.h(R);
                try {
                    u6.d.b(h10, h11, EnumSet.of(u6.a.ALLOW_MISSING_TARGET_OBJECT_ON_REPLACE));
                } catch (e e10) {
                    d1.f(e10);
                }
                o3Var.V(new m3(w1.G(h11.toString())));
            }
        }
    }

    /* access modifiers changed from: private */
    public final void g() {
        for (Map.Entry<Long, uj.b> value : f30953d.entrySet()) {
            uj.b bVar = (uj.b) value.getValue();
            if (bVar != null) {
                bVar.dispose();
            }
        }
        f30953d.clear();
        Iterator<o3> it = s1.z(s1.k("live_dealer")).iterator();
        while (it.hasNext()) {
            h(it.next());
        }
    }

    private final void h(o3 o3Var) {
        uj.b bVar;
        rj.e<zo.c> L;
        rj.e<zo.c> s10;
        rj.e<zo.c> f10;
        Map<Long, uj.b> map = f30953d;
        if (!map.containsKey(Long.valueOf(o3Var.D()))) {
            String str = "/topic/live." + o3Var.D();
            u o10 = o7.f31497a.o();
            if (o10 == null || (L = o10.L(str)) == null || (s10 = L.s(ok.a.b())) == null || (f10 = s10.f(ok.a.a())) == null) {
                bVar = null;
            } else {
                bVar = f10.o(new y1(new c(o3Var)), new z1(d.f30955l));
            }
            map.put(Long.valueOf(o3Var.D()), bVar);
        }
    }

    /* access modifiers changed from: private */
    public static final void i(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void j(Function1 function1, Object obj) {
        function1.invoke(obj);
    }
}
