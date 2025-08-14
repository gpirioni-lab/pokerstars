package com.pokerstars.mf;

import com.google.gson.JsonElement;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import sk.m;
import we.p1;

public final class w0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final w0 f31763a = new w0();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final m f31764b = o.a(d.f31772l);
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final m f31765c = o.a(c.f31771l);
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final m f31766d = o.a(e.f31773l);
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final m f31767e = o.a(b.f31770l);
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static final m f31768f = o.a(a.f31769l);

    static final class a extends t implements Function0<Map<String, Set<? extends String>>> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f31769l = new a();

        a() {
            super(0);
        }

        @NotNull
        public final Map<String, Set<String>> invoke() {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry next : MfLobbyService.n1().z0().entrySet()) {
                linkedHashMap.put((String) next.getKey(), z.X0(w1.c(w1.H((JsonElement) next.getValue()))));
            }
            return linkedHashMap;
        }
    }

    static final class b extends t implements Function0<Set<? extends String>> {

        /* renamed from: l  reason: collision with root package name */
        public static final b f31770l = new b();

        b() {
            super(0);
        }

        @NotNull
        /* renamed from: b */
        public final Set<String> invoke() {
            return s0.d("jackpot");
        }
    }

    static final class c extends t implements Function0<Set<? extends String>> {

        /* renamed from: l  reason: collision with root package name */
        public static final c f31771l = new c();

        c() {
            super(0);
        }

        @NotNull
        /* renamed from: b */
        public final Set<String> invoke() {
            return t0.i("live", "blackjack");
        }
    }

    static final class d extends t implements Function0<Set<? extends String>> {

        /* renamed from: l  reason: collision with root package name */
        public static final d f31772l = new d();

        d() {
            super(0);
        }

        @NotNull
        /* renamed from: b */
        public final Set<String> invoke() {
            return s0.d("live");
        }
    }

    static final class e extends t implements Function0<Set<? extends String>> {

        /* renamed from: l  reason: collision with root package name */
        public static final e f31773l = new e();

        e() {
            super(0);
        }

        @NotNull
        /* renamed from: b */
        public final Set<String> invoke() {
            return t0.i("live", "roulette");
        }
    }

    private w0() {
    }

    private final Map<String, Set<String>> a() {
        return (Map) f31768f.getValue();
    }

    private final o3 b(String str) {
        return s1.p(p1.C(str));
    }

    private final Set<String> c() {
        return (Set) f31765c.getValue();
    }

    private final Set<String> d() {
        return (Set) f31764b.getValue();
    }

    private final boolean e(int i10, int i11, Set<String> set) {
        s0 s0Var = s0.f39155a;
        Set set2 = a().get(String.format(Locale.ROOT, "%d_%d", Arrays.copyOf(new Object[]{Integer.valueOf(i10), Integer.valueOf(i11)}, 2)));
        if (set2 != null) {
            return set2.containsAll(set);
        }
        return false;
    }

    private final boolean f(o3 o3Var, Set<String> set) {
        Set set2;
        int e10 = o3Var.e();
        if ((e10 == 1 || e10 == 2 || e10 == 3 || e10 == 4 || e10 == 6) && (set2 = a().get(o3Var.n())) != null) {
            return set2.containsAll(set);
        }
        return false;
    }

    public final boolean g(@NotNull o3 o3Var) {
        return f(o3Var, c());
    }

    public final boolean h(String str) {
        o3 b10 = b(str);
        if (b10 != null) {
            return g(b10);
        }
        return false;
    }

    public final boolean i(int i10, int i11) {
        return e(i10, i11, d());
    }
}
