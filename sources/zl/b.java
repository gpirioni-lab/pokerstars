package zl;

import java.util.List;
import kotlin.Pair;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import kotlin.reflect.jvm.internal.impl.types.g0;
import org.jetbrains.annotations.NotNull;
import pl.a;
import pl.a1;
import pl.b;
import pl.e;
import pl.m;
import pl.x0;
import pl.y;
import pm.d;
import rl.f;

public class b extends f implements a {
    private Boolean F;
    private Boolean G;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    protected b(@NotNull e eVar, b bVar, @NotNull g gVar, boolean z10, @NotNull b.a aVar, @NotNull a1 a1Var) {
        super(eVar, bVar, gVar, z10, aVar, a1Var);
        if (eVar == null) {
            f0(0);
        }
        if (gVar == null) {
            f0(1);
        }
        if (aVar == null) {
            f0(2);
        }
        if (a1Var == null) {
            f0(3);
        }
        this.F = null;
        this.G = null;
    }

    private static /* synthetic */ void f0(int i10) {
        String str = (i10 == 11 || i10 == 18) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[((i10 == 11 || i10 == 18) ? 2 : 3)];
        switch (i10) {
            case 1:
            case 5:
            case 9:
            case 15:
                objArr[0] = "annotations";
                break;
            case 2:
            case 8:
            case 13:
                objArr[0] = "kind";
                break;
            case 3:
            case 6:
            case 10:
                objArr[0] = "source";
                break;
            case 7:
            case 12:
                objArr[0] = "newOwner";
                break;
            case 11:
            case 18:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
                break;
            case 14:
                objArr[0] = "sourceElement";
                break;
            case 16:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 17:
                objArr[0] = "enhancedReturnType";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        if (i10 == 11) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i10 != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i10) {
            case 4:
            case 5:
            case 6:
                objArr[2] = "createJavaConstructor";
                break;
            case 7:
            case 8:
            case 9:
            case 10:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 11:
            case 18:
                break;
            case 12:
            case 13:
            case 14:
            case 15:
                objArr[2] = "createDescriptor";
                break;
            case 16:
            case 17:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        throw ((i10 == 11 || i10 == 18) ? new IllegalStateException(format) : new IllegalArgumentException(format));
    }

    @NotNull
    public static b r1(@NotNull e eVar, @NotNull g gVar, boolean z10, @NotNull a1 a1Var) {
        if (eVar == null) {
            f0(4);
        }
        if (gVar == null) {
            f0(5);
        }
        if (a1Var == null) {
            f0(6);
        }
        return new b(eVar, (b) null, gVar, z10, b.a.DECLARATION, a1Var);
    }

    public boolean O0() {
        return this.F.booleanValue();
    }

    public void W0(boolean z10) {
        this.F = Boolean.valueOf(z10);
    }

    public void X0(boolean z10) {
        this.G = Boolean.valueOf(z10);
    }

    public boolean e0() {
        return this.G.booleanValue();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public b q1(@NotNull e eVar, b bVar, @NotNull b.a aVar, @NotNull a1 a1Var, @NotNull g gVar) {
        if (eVar == null) {
            f0(12);
        }
        if (aVar == null) {
            f0(13);
        }
        if (a1Var == null) {
            f0(14);
        }
        if (gVar == null) {
            f0(15);
        }
        return new b(eVar, bVar, gVar, this.E, aVar, a1Var);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: s1 */
    public b m1(@NotNull m mVar, y yVar, @NotNull b.a aVar, nm.f fVar, @NotNull g gVar, @NotNull a1 a1Var) {
        if (mVar == null) {
            f0(7);
        }
        if (aVar == null) {
            f0(8);
        }
        if (gVar == null) {
            f0(9);
        }
        if (a1Var == null) {
            f0(10);
        }
        if (aVar == b.a.DECLARATION || aVar == b.a.SYNTHESIZED) {
            b q12 = q1((e) mVar, (b) yVar, aVar, a1Var, gVar);
            q12.W0(O0());
            q12.X0(e0());
            return q12;
        }
        throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + mVar + "\nkind: " + aVar);
    }

    @NotNull
    /* renamed from: t1 */
    public b X(g0 g0Var, @NotNull List<g0> list, @NotNull g0 g0Var2, Pair<a.C0841a<?>, ?> pair) {
        x0 x0Var;
        g0 g0Var3 = g0Var;
        if (list == null) {
            f0(16);
        }
        if (g0Var2 == null) {
            f0(17);
        }
        b s12 = m1(b(), (y) null, getKind(), (nm.f) null, getAnnotations(), getSource());
        if (g0Var3 == null) {
            x0Var = null;
        } else {
            x0Var = d.i(s12, g0Var, g.W.b());
        }
        s12.P0(x0Var, I(), r.j(), getTypeParameters(), h.a(list, h(), s12), g0Var2, q(), getVisibility());
        if (pair != null) {
            s12.S0(pair.c(), pair.d());
        }
        return s12;
    }
}
