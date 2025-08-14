package zl;

import bn.j;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import fm.r;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import kotlin.reflect.jvm.internal.impl.types.g0;
import ml.h;
import org.jetbrains.annotations.NotNull;
import pl.a;
import pl.a1;
import pl.b;
import pl.e0;
import pl.m;
import pl.u;
import pl.u0;
import pl.v0;
import pl.w0;
import pl.x0;
import pm.d;
import rl.c0;
import rl.d0;

public class f extends c0 implements a {
    private final boolean C;
    private final Pair<a.C0841a<?>, ?> D;
    private g0 E;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    protected f(@NotNull m mVar, @NotNull g gVar, @NotNull e0 e0Var, @NotNull u uVar, boolean z10, @NotNull nm.f fVar, @NotNull a1 a1Var, u0 u0Var, @NotNull b.a aVar, boolean z11, Pair<a.C0841a<?>, ?> pair) {
        super(mVar, u0Var, gVar, e0Var, uVar, z10, fVar, aVar, a1Var, false, false, false, false, false, false);
        if (mVar == null) {
            f0(0);
        }
        if (gVar == null) {
            f0(1);
        }
        if (e0Var == null) {
            f0(2);
        }
        if (uVar == null) {
            f0(3);
        }
        if (fVar == null) {
            f0(4);
        }
        if (a1Var == null) {
            f0(5);
        }
        if (aVar == null) {
            f0(6);
        }
        this.E = null;
        this.C = z11;
        this.D = pair;
    }

    @NotNull
    public static f d1(@NotNull m mVar, @NotNull g gVar, @NotNull e0 e0Var, @NotNull u uVar, boolean z10, @NotNull nm.f fVar, @NotNull a1 a1Var, boolean z11) {
        if (mVar == null) {
            f0(7);
        }
        if (gVar == null) {
            f0(8);
        }
        if (e0Var == null) {
            f0(9);
        }
        if (uVar == null) {
            f0(10);
        }
        if (fVar == null) {
            f0(11);
        }
        if (a1Var == null) {
            f0(12);
        }
        return new f(mVar, gVar, e0Var, uVar, z10, fVar, a1Var, (u0) null, b.a.DECLARATION, z11, (Pair<a.C0841a<?>, ?>) null);
    }

    private static /* synthetic */ void f0(int i10) {
        String str = i10 != 21 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[(i10 != 21 ? 3 : 2)];
        switch (i10) {
            case 1:
            case 8:
                objArr[0] = "annotations";
                break;
            case 2:
            case 9:
                objArr[0] = "modality";
                break;
            case 3:
            case 10:
                objArr[0] = "visibility";
                break;
            case 4:
            case 11:
                objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
                break;
            case 5:
            case 12:
            case 18:
                objArr[0] = "source";
                break;
            case 6:
            case 16:
                objArr[0] = "kind";
                break;
            case 13:
                objArr[0] = "newOwner";
                break;
            case 14:
                objArr[0] = "newModality";
                break;
            case 15:
                objArr[0] = "newVisibility";
                break;
            case 17:
                objArr[0] = "newName";
                break;
            case 19:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
            case 21:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
                break;
            case 22:
                objArr[0] = "inType";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        if (i10 != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i10) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "create";
                break;
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 19:
            case 20:
                objArr[2] = "enhance";
                break;
            case 21:
                break;
            case 22:
                objArr[2] = "setInType";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        throw (i10 != 21 ? new IllegalArgumentException(format) : new IllegalStateException(format));
    }

    /* access modifiers changed from: protected */
    @NotNull
    public c0 N0(@NotNull m mVar, @NotNull e0 e0Var, @NotNull u uVar, u0 u0Var, @NotNull b.a aVar, @NotNull nm.f fVar, @NotNull a1 a1Var) {
        if (mVar == null) {
            f0(13);
        }
        if (e0Var == null) {
            f0(14);
        }
        if (uVar == null) {
            f0(15);
        }
        if (aVar == null) {
            f0(16);
        }
        if (fVar == null) {
            f0(17);
        }
        if (a1Var == null) {
            f0(18);
        }
        return new f(mVar, getAnnotations(), e0Var, uVar, K(), fVar, a1Var, u0Var, aVar, this.C, this.D);
    }

    @NotNull
    public a X(g0 g0Var, @NotNull List<g0> list, @NotNull g0 g0Var2, Pair<a.C0841a<?>, ?> pair) {
        u0 u0Var;
        d0 d0Var;
        rl.e0 e0Var;
        x0 x0Var;
        w0 w0Var;
        v0 v0Var;
        g0 g0Var3 = g0Var;
        g0 g0Var4 = g0Var2;
        if (list == null) {
            f0(19);
        }
        if (g0Var4 == null) {
            f0(20);
        }
        if (a() == this) {
            u0Var = null;
        } else {
            u0Var = a();
        }
        f fVar = r5;
        f fVar2 = new f(b(), getAnnotations(), q(), getVisibility(), K(), getName(), getSource(), u0Var, getKind(), this.C, pair);
        d0 P0 = d();
        if (P0 != null) {
            g annotations = P0.getAnnotations();
            e0 q10 = P0.q();
            u visibility = P0.getVisibility();
            boolean E2 = P0.E();
            boolean isExternal = P0.isExternal();
            boolean isInline = P0.isInline();
            b.a kind = getKind();
            if (u0Var == null) {
                v0Var = null;
            } else {
                v0Var = u0Var.d();
            }
            d0Var = r5;
            d0 d0Var2 = new d0(fVar, annotations, q10, visibility, E2, isExternal, isInline, kind, v0Var, P0.getSource());
            d0Var.L0(P0.r0());
            d0Var.O0(g0Var4);
        } else {
            d0Var = null;
        }
        w0 g10 = g();
        if (g10 != null) {
            g annotations2 = g10.getAnnotations();
            e0 q11 = g10.q();
            u visibility2 = g10.getVisibility();
            boolean E3 = g10.E();
            boolean isExternal2 = g10.isExternal();
            boolean isInline2 = g10.isInline();
            b.a kind2 = getKind();
            if (u0Var == null) {
                w0Var = null;
            } else {
                w0Var = u0Var.g();
            }
            rl.e0 e0Var2 = r5;
            rl.e0 e0Var3 = new rl.e0(fVar, annotations2, q11, visibility2, E3, isExternal2, isInline2, kind2, w0Var, g10.getSource());
            rl.e0 e0Var4 = e0Var2;
            e0Var4.L0(e0Var2.r0());
            e0Var4.P0(g10.h().get(0));
            e0Var = e0Var4;
        } else {
            e0Var = null;
        }
        f fVar3 = fVar;
        fVar3.T0(d0Var, e0Var, u0(), N());
        fVar3.Y0(U0());
        Function0<j<rm.g<?>>> function0 = this.f46256h;
        if (function0 != null) {
            fVar3.I0(this.f46255g, function0);
        }
        fVar3.B0(e());
        if (g0Var3 == null) {
            x0Var = null;
        } else {
            x0Var = d.i(this, g0Var3, g.W.b());
        }
        fVar3.Z0(g0Var2, getTypeParameters(), I(), x0Var, r.j());
        return fVar3;
    }

    public void X0(@NotNull g0 g0Var) {
        if (g0Var == null) {
            f0(22);
        }
        this.E = g0Var;
    }

    public boolean Z() {
        g0 type = getType();
        if (!this.C || !pl.j.a(type) || (r.i(type) && !h.v0(type))) {
            return false;
        }
        return true;
    }

    public boolean e0() {
        return false;
    }

    public <V> V j0(a.C0841a<V> aVar) {
        Pair<a.C0841a<?>, ?> pair = this.D;
        if (pair == null || !pair.c().equals(aVar)) {
            return null;
        }
        return this.D.d();
    }
}
