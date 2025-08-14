package xl;

import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import nm.c;
import org.jetbrains.annotations.NotNull;
import sk.k;
import sk.y;
import xl.w;

public final class v {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private static final c f46860a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final c f46861b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final c f46862c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final c f46863d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final String f46864e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static final c[] f46865f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private static final d0<w> f46866g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private static final w f46867h;

    static {
        c cVar = new c("org.jspecify.nullness");
        f46860a = cVar;
        c cVar2 = new c("org.jspecify.annotations");
        f46861b = cVar2;
        c cVar3 = new c("io.reactivex.rxjava3.annotations");
        f46862c = cVar3;
        c cVar4 = new c("org.checkerframework.checker.nullness.compatqual");
        f46863d = cVar4;
        String b10 = cVar3.b();
        f46864e = b10;
        f46865f = new c[]{new c(b10 + ".Nullable"), new c(b10 + ".NonNull")};
        c cVar5 = new c("org.jetbrains.annotations");
        w.a aVar = w.f46868d;
        c cVar6 = new c("androidx.annotation.RecentlyNullable");
        g0 g0Var = g0.WARN;
        g0 g0Var2 = g0Var;
        k kVar = new k(1, 9);
        g0 g0Var3 = g0.STRICT;
        f46866g = new e0(n0.l(y.a(cVar5, aVar.a()), y.a(new c("androidx.annotation"), aVar.a()), y.a(new c("android.support.annotation"), aVar.a()), y.a(new c("android.annotation"), aVar.a()), y.a(new c("com.android.annotations"), aVar.a()), y.a(new c("org.eclipse.jdt.annotation"), aVar.a()), y.a(new c("org.checkerframework.checker.nullness.qual"), aVar.a()), y.a(cVar4, aVar.a()), y.a(new c("javax.annotation"), aVar.a()), y.a(new c("edu.umd.cs.findbugs.annotations"), aVar.a()), y.a(new c("io.reactivex.annotations"), aVar.a()), y.a(cVar6, new w(g0Var, (k) null, (g0) null, 4, (DefaultConstructorMarker) null)), y.a(new c("androidx.annotation.RecentlyNonNull"), new w(g0Var2, (k) null, (g0) null, 4, (DefaultConstructorMarker) null)), y.a(new c("lombok"), aVar.a()), y.a(cVar, new w(g0Var2, kVar, g0Var3)), y.a(cVar2, new w(g0Var2, new k(1, 9), g0Var3)), y.a(cVar3, new w(g0Var2, new k(1, 8), g0Var3))));
        f46867h = new w(g0Var2, (k) null, (g0) null, 4, (DefaultConstructorMarker) null);
    }

    @NotNull
    public static final z a(@NotNull k kVar) {
        g0 g0Var;
        w wVar = f46867h;
        if (wVar.d() == null || wVar.d().compareTo(kVar) > 0) {
            g0Var = wVar.c();
        } else {
            g0Var = wVar.b();
        }
        g0 g0Var2 = g0Var;
        return new z(g0Var2, c(g0Var2), (Map) null, 4, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ z b(k kVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            kVar = k.f39782f;
        }
        return a(kVar);
    }

    public static final g0 c(@NotNull g0 g0Var) {
        if (g0Var == g0.WARN) {
            return null;
        }
        return g0Var;
    }

    @NotNull
    public static final g0 d(@NotNull c cVar) {
        return h(cVar, d0.f46805a.a(), (k) null, 4, (Object) null);
    }

    @NotNull
    public static final c e() {
        return f46861b;
    }

    @NotNull
    public static final c[] f() {
        return f46865f;
    }

    @NotNull
    public static final g0 g(@NotNull c cVar, @NotNull d0<? extends g0> d0Var, @NotNull k kVar) {
        g0 g0Var = (g0) d0Var.a(cVar);
        if (g0Var != null) {
            return g0Var;
        }
        w a10 = f46866g.a(cVar);
        if (a10 == null) {
            return g0.IGNORE;
        }
        if (a10.d() == null || a10.d().compareTo(kVar) > 0) {
            return a10.c();
        }
        return a10.b();
    }

    public static /* synthetic */ g0 h(c cVar, d0 d0Var, k kVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            kVar = new k(1, 7, 20);
        }
        return g(cVar, d0Var, kVar);
    }
}
