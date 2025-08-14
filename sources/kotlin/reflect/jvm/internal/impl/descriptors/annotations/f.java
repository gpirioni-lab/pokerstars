package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.v1;
import ml.h;
import ml.k;
import org.jetbrains.annotations.NotNull;
import pl.h0;
import rm.b;
import rm.j;
import rm.v;
import sk.y;

public final class f {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private static final nm.f f42642a = nm.f.m(WebComponentsConstants.StarsWebConstants.MESSAGE);
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final nm.f f42643b = nm.f.m("replaceWith");
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final nm.f f42644c = nm.f.m(FirebaseAnalytics.Param.LEVEL);
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final nm.f f42645d = nm.f.m("expression");
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final nm.f f42646e = nm.f.m("imports");

    static final class a extends t implements Function1<h0, g0> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ h f42647l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(h hVar) {
            super(1);
            this.f42647l = hVar;
        }

        @NotNull
        /* renamed from: a */
        public final g0 invoke(@NotNull h0 h0Var) {
            return h0Var.l().l(v1.INVARIANT, this.f42647l.W());
        }
    }

    @NotNull
    public static final c a(@NotNull h hVar, @NotNull String str, @NotNull String str2, @NotNull String str3) {
        j jVar = new j(hVar, k.a.B, n0.l(y.a(f42645d, new v(str2)), y.a(f42646e, new b(r.j(), new a(hVar)))));
        return new j(hVar, k.a.f43973y, n0.l(y.a(f42642a, new v(str)), y.a(f42643b, new rm.a(jVar)), y.a(f42644c, new j(nm.b.m(k.a.A), nm.f.m(str3)))));
    }

    public static /* synthetic */ c b(h hVar, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        if ((i10 & 4) != 0) {
            str3 = "WARNING";
        }
        return a(hVar, str, str2, str3);
    }
}
