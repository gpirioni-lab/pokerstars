package cm;

import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.renderer.c;
import kotlin.reflect.jvm.internal.impl.renderer.f;
import kotlin.reflect.jvm.internal.impl.types.a0;
import kotlin.reflect.jvm.internal.impl.types.b1;
import kotlin.reflect.jvm.internal.impl.types.checker.e;
import kotlin.reflect.jvm.internal.impl.types.checker.g;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.i1;
import kotlin.reflect.jvm.internal.impl.types.j1;
import kotlin.reflect.jvm.internal.impl.types.n0;
import kotlin.reflect.jvm.internal.impl.types.o0;
import org.jetbrains.annotations.NotNull;

public final class h extends a0 implements n0 {

    static final class a extends t implements Function1<String, CharSequence> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f41494l = new a();

        a() {
            super(1);
        }

        @NotNull
        public final CharSequence invoke(@NotNull String str) {
            return "(raw) " + str;
        }
    }

    private h(o0 o0Var, o0 o0Var2, boolean z10) {
        super(o0Var, o0Var2);
        if (!z10) {
            e.f42952a.d(o0Var, o0Var2);
        }
    }

    private static final boolean X0(String str, String str2) {
        return Intrinsics.a(str, s.C0(str2, "out ")) || Intrinsics.a(str2, StyleConstants.SpecialSymbols.WILD_CARD);
    }

    private static final List<String> Y0(c cVar, g0 g0Var) {
        List<j1> I0 = g0Var.I0();
        ArrayList arrayList = new ArrayList(s.u(I0, 10));
        for (j1 x10 : I0) {
            arrayList.add(cVar.x(x10));
        }
        return arrayList;
    }

    private static final String Z0(String str, String str2) {
        if (!s.V(str, '<', false, 2, (Object) null)) {
            return str;
        }
        return s.h1(str, '<', (String) null, 2, (Object) null) + '<' + str2 + '>' + s.d1(str, '>', (String) null, 2, (Object) null);
    }

    @NotNull
    public o0 R0() {
        return S0();
    }

    @NotNull
    public String U0(@NotNull c cVar, @NotNull f fVar) {
        String w10 = cVar.w(S0());
        String w11 = cVar.w(T0());
        if (fVar.i()) {
            return "raw (" + w10 + ".." + w11 + ')';
        } else if (T0().I0().isEmpty()) {
            return cVar.t(w10, w11, en.a.i(this));
        } else {
            List<String> Y0 = Y0(cVar, S0());
            List<String> Y02 = Y0(cVar, T0());
            String r02 = z.r0(Y0, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, a.f41494l, 30, (Object) null);
            List a12 = z.a1(Y0, Y02);
            boolean z10 = true;
            if (!(a12 instanceof Collection) || !a12.isEmpty()) {
                Iterator it = a12.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Pair pair = (Pair) it.next();
                    if (!X0((String) pair.c(), (String) pair.d())) {
                        z10 = false;
                        break;
                    }
                }
            }
            if (z10) {
                w11 = Z0(w11, r02);
            }
            String Z0 = Z0(w10, r02);
            if (Intrinsics.a(Z0, w11)) {
                return Z0;
            }
            return cVar.t(Z0, w11, en.a.i(this));
        }
    }

    @NotNull
    /* renamed from: V0 */
    public h O0(boolean z10) {
        return new h(S0().R0(z10), T0().R0(z10));
    }

    @NotNull
    /* renamed from: W0 */
    public a0 P0(@NotNull g gVar) {
        return new h((o0) gVar.h(S0()), (o0) gVar.h(T0()), true);
    }

    @NotNull
    /* renamed from: a1 */
    public h Q0(@NotNull b1 b1Var) {
        return new h(S0().S0(b1Var), T0().S0(b1Var));
    }

    @NotNull
    public kotlin.reflect.jvm.internal.impl.resolve.scopes.h m() {
        pl.e eVar;
        pl.h n10 = K0().n();
        if (n10 instanceof pl.e) {
            eVar = (pl.e) n10;
        } else {
            eVar = null;
        }
        if (eVar != null) {
            return eVar.p0(new g((i1) null, 1, (DefaultConstructorMarker) null));
        }
        throw new IllegalStateException(("Incorrect classifier: " + K0().n()).toString());
    }

    public h(@NotNull o0 o0Var, @NotNull o0 o0Var2) {
        this(o0Var, o0Var2, false);
    }
}
