package pm;

import java.util.Collections;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import kotlin.reflect.jvm.internal.impl.types.b1;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.h0;
import kotlin.reflect.jvm.internal.impl.types.l1;
import kotlin.reflect.jvm.internal.impl.types.v1;
import ml.k;
import nm.i;
import org.jetbrains.annotations.NotNull;
import pl.a1;
import pl.b;
import pl.e;
import pl.j1;
import pl.l;
import pl.t;
import pl.u;
import pl.u0;
import pl.v0;
import pl.w0;
import pl.x;
import pl.x0;
import pl.y;
import pl.z0;
import rl.c0;
import rl.d0;
import rl.e0;
import rl.f;
import rl.f0;
import rl.l0;
import wm.c;

public class d {

    private static class a extends f {
        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(@NotNull e eVar, @NotNull a1 a1Var, boolean z10) {
            super(eVar, (l) null, g.W.b(), true, b.a.DECLARATION, a1Var);
            if (eVar == null) {
                f0(0);
            }
            if (a1Var == null) {
                f0(1);
            }
            o1(Collections.emptyList(), e.k(eVar, z10));
        }

        private static /* synthetic */ void f0(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "containingClass";
            } else {
                objArr[0] = "source";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory$DefaultClassConstructorDescriptor";
            objArr[2] = "<init>";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }
    }

    private static /* synthetic */ void a(int i10) {
        String str = (i10 == 12 || i10 == 23 || i10 == 25) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[((i10 == 12 || i10 == 23 || i10 == 25) ? 2 : 3)];
        switch (i10) {
            case 1:
            case 4:
            case 8:
            case 14:
            case 16:
            case 18:
            case 31:
            case 33:
            case 35:
                objArr[0] = "annotations";
                break;
            case 2:
            case 5:
            case 9:
                objArr[0] = "parameterAnnotations";
                break;
            case 6:
            case 11:
            case 19:
                objArr[0] = "sourceElement";
                break;
            case 10:
                objArr[0] = "visibility";
                break;
            case 12:
            case 23:
            case 25:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
                break;
            case 20:
                objArr[0] = "containingClass";
                break;
            case 21:
                objArr[0] = "source";
                break;
            case 22:
            case 24:
            case 26:
                objArr[0] = "enumClass";
                break;
            case 27:
            case 28:
            case 29:
                objArr[0] = "descriptor";
                break;
            case 30:
            case 32:
            case 34:
                objArr[0] = "owner";
                break;
            default:
                objArr[0] = "propertyDescriptor";
                break;
        }
        if (i10 == 12) {
            objArr[1] = "createSetter";
        } else if (i10 == 23) {
            objArr[1] = "createEnumValuesMethod";
        } else if (i10 != 25) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
        } else {
            objArr[1] = "createEnumValueOfMethod";
        }
        switch (i10) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "createSetter";
                break;
            case 12:
            case 23:
            case 25:
                break;
            case 13:
            case 14:
                objArr[2] = "createDefaultGetter";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[2] = "createGetter";
                break;
            case 20:
            case 21:
                objArr[2] = "createPrimaryConstructorForObject";
                break;
            case 22:
                objArr[2] = "createEnumValuesMethod";
                break;
            case 24:
                objArr[2] = "createEnumValueOfMethod";
                break;
            case 26:
                objArr[2] = "createEnumEntriesProperty";
                break;
            case 27:
                objArr[2] = "isEnumValuesMethod";
                break;
            case 28:
                objArr[2] = "isEnumValueOfMethod";
                break;
            case 29:
                objArr[2] = "isEnumSpecialMethod";
                break;
            case 30:
            case 31:
                objArr[2] = "createExtensionReceiverParameterForCallable";
                break;
            case 32:
            case 33:
                objArr[2] = "createContextReceiverParameterForCallable";
                break;
            case 34:
            case 35:
                objArr[2] = "createContextReceiverParameterForClass";
                break;
            default:
                objArr[2] = "createDefaultSetter";
                break;
        }
        String format = String.format(str, objArr);
        throw ((i10 == 12 || i10 == 23 || i10 == 25) ? new IllegalStateException(format) : new IllegalArgumentException(format));
    }

    public static x0 b(@NotNull pl.a aVar, g0 g0Var, nm.f fVar, @NotNull g gVar, int i10) {
        if (aVar == null) {
            a(32);
        }
        if (gVar == null) {
            a(33);
        }
        if (g0Var == null) {
            return null;
        }
        return new f0(aVar, new c(aVar, g0Var, fVar, (wm.g) null), gVar, nm.g.a(i10));
    }

    public static x0 c(@NotNull e eVar, g0 g0Var, nm.f fVar, @NotNull g gVar, int i10) {
        if (eVar == null) {
            a(34);
        }
        if (gVar == null) {
            a(35);
        }
        if (g0Var == null) {
            return null;
        }
        return new f0(eVar, new wm.b(eVar, g0Var, fVar, (wm.g) null), gVar, nm.g.a(i10));
    }

    @NotNull
    public static d0 d(@NotNull u0 u0Var, @NotNull g gVar) {
        if (u0Var == null) {
            a(13);
        }
        if (gVar == null) {
            a(14);
        }
        return j(u0Var, gVar, true, false, false);
    }

    @NotNull
    public static e0 e(@NotNull u0 u0Var, @NotNull g gVar, @NotNull g gVar2) {
        if (u0Var == null) {
            a(0);
        }
        if (gVar == null) {
            a(1);
        }
        if (gVar2 == null) {
            a(2);
        }
        return n(u0Var, gVar, gVar2, true, false, false, u0Var.getSource());
    }

    public static u0 f(@NotNull e eVar) {
        if (eVar == null) {
            a(26);
        }
        e a10 = x.a(e.g(eVar), i.f44081a.i());
        if (a10 == null) {
            return null;
        }
        g.a aVar = g.W;
        g b10 = aVar.b();
        pl.e0 e0Var = pl.e0.FINAL;
        u uVar = t.f45538e;
        nm.f fVar = k.f43903e;
        b.a aVar2 = b.a.SYNTHESIZED;
        c0 M0 = c0.M0(eVar, b10, e0Var, uVar, false, fVar, aVar2, eVar.getSource(), false, false, false, false, false, false);
        d0 d0Var = new d0(M0, aVar.b(), e0Var, uVar, false, false, false, aVar2, (v0) null, eVar.getSource());
        M0.S0(d0Var, (w0) null);
        M0.Z0(h0.h(b1.f42936b.h(), a10.i(), Collections.singletonList(new l1(eVar.n())), false), Collections.emptyList(), (x0) null, (x0) null, Collections.emptyList());
        d0Var.O0(M0.getReturnType());
        return M0;
    }

    @NotNull
    public static z0 g(@NotNull e eVar) {
        e eVar2 = eVar;
        if (eVar2 == null) {
            a(24);
        }
        g.a aVar = g.W;
        rl.g0 j12 = rl.g0.j1(eVar2, aVar.b(), k.f43904f, b.a.SYNTHESIZED, eVar.getSource());
        rl.g0 g0Var = j12;
        rl.g0 l12 = g0Var.P0((x0) null, (x0) null, Collections.emptyList(), Collections.emptyList(), Collections.singletonList(new l0(j12, (j1) null, 0, aVar.b(), nm.f.m("value"), tm.c.j(eVar).W(), false, false, false, (g0) null, eVar.getSource())), eVar.n(), pl.e0.FINAL, t.f45538e);
        if (l12 == null) {
            a(25);
        }
        return l12;
    }

    @NotNull
    public static z0 h(@NotNull e eVar) {
        if (eVar == null) {
            a(22);
        }
        rl.g0 l12 = rl.g0.j1(eVar, g.W.b(), k.f43902d, b.a.SYNTHESIZED, eVar.getSource()).P0((x0) null, (x0) null, Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), tm.c.j(eVar).l(v1.INVARIANT, eVar.n()), pl.e0.FINAL, t.f45538e);
        if (l12 == null) {
            a(23);
        }
        return l12;
    }

    public static x0 i(@NotNull pl.a aVar, g0 g0Var, @NotNull g gVar) {
        if (aVar == null) {
            a(30);
        }
        if (gVar == null) {
            a(31);
        }
        if (g0Var == null) {
            return null;
        }
        return new f0(aVar, new wm.d(aVar, g0Var, (wm.g) null), gVar);
    }

    @NotNull
    public static d0 j(@NotNull u0 u0Var, @NotNull g gVar, boolean z10, boolean z11, boolean z12) {
        if (u0Var == null) {
            a(15);
        }
        if (gVar == null) {
            a(16);
        }
        return k(u0Var, gVar, z10, z11, z12, u0Var.getSource());
    }

    @NotNull
    public static d0 k(@NotNull u0 u0Var, @NotNull g gVar, boolean z10, boolean z11, boolean z12, @NotNull a1 a1Var) {
        if (u0Var == null) {
            a(17);
        }
        if (gVar == null) {
            a(18);
        }
        if (a1Var == null) {
            a(19);
        }
        return new d0(u0Var, gVar, u0Var.q(), u0Var.getVisibility(), z10, z11, z12, b.a.DECLARATION, (v0) null, a1Var);
    }

    @NotNull
    public static f l(@NotNull e eVar, @NotNull a1 a1Var) {
        if (eVar == null) {
            a(20);
        }
        if (a1Var == null) {
            a(21);
        }
        return new a(eVar, a1Var, false);
    }

    @NotNull
    public static e0 m(@NotNull u0 u0Var, @NotNull g gVar, @NotNull g gVar2, boolean z10, boolean z11, boolean z12, @NotNull u uVar, @NotNull a1 a1Var) {
        g gVar3 = gVar2;
        if (u0Var == null) {
            a(7);
        }
        if (gVar == null) {
            a(8);
        }
        if (gVar3 == null) {
            a(9);
        }
        if (uVar == null) {
            a(10);
        }
        if (a1Var == null) {
            a(11);
        }
        e0 e0Var = new e0(u0Var, gVar, u0Var.q(), uVar, z10, z11, z12, b.a.DECLARATION, (w0) null, a1Var);
        e0Var.P0(e0.N0(e0Var, u0Var.getType(), gVar2));
        return e0Var;
    }

    @NotNull
    public static e0 n(@NotNull u0 u0Var, @NotNull g gVar, @NotNull g gVar2, boolean z10, boolean z11, boolean z12, @NotNull a1 a1Var) {
        if (u0Var == null) {
            a(3);
        }
        if (gVar == null) {
            a(4);
        }
        if (gVar2 == null) {
            a(5);
        }
        if (a1Var == null) {
            a(6);
        }
        return m(u0Var, gVar, gVar2, z10, z11, z12, u0Var.getVisibility(), a1Var);
    }

    private static boolean o(@NotNull y yVar) {
        if (yVar == null) {
            a(29);
        }
        if (yVar.getKind() != b.a.SYNTHESIZED || !e.A(yVar.b())) {
            return false;
        }
        return true;
    }

    public static boolean p(@NotNull y yVar) {
        if (yVar == null) {
            a(28);
        }
        return yVar.getName().equals(k.f43904f) && o(yVar);
    }

    public static boolean q(@NotNull y yVar) {
        if (yVar == null) {
            a(27);
        }
        return yVar.getName().equals(k.f43902d) && o(yVar);
    }
}
