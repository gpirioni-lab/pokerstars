package rl;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.o1;
import nm.h;
import org.jetbrains.annotations.NotNull;
import pl.a1;
import pl.b;
import pl.d;
import pl.e;
import pl.e0;
import pl.f1;
import pl.j1;
import pl.l;
import pl.m;
import pl.o;
import pl.u;
import pl.x0;
import pl.y;

public class f extends p implements d {
    protected final boolean E;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    protected f(@NotNull e eVar, l lVar, @NotNull g gVar, boolean z10, @NotNull b.a aVar, @NotNull a1 a1Var) {
        super(eVar, lVar, gVar, h.f44072j, aVar, a1Var);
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
        this.E = z10;
    }

    private static /* synthetic */ void f0(int i10) {
        String str;
        int i11;
        Throwable th2;
        if (!(i10 == 21 || i10 == 27)) {
            switch (i10) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        }
        str = "@NotNull method %s.%s must not return null";
        if (!(i10 == 21 || i10 == 27)) {
            switch (i10) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    break;
                default:
                    i11 = 3;
                    break;
            }
        }
        i11 = 2;
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 5:
            case 8:
            case 25:
                objArr[0] = "annotations";
                break;
            case 2:
            case 24:
                objArr[0] = "kind";
                break;
            case 3:
            case 6:
            case 9:
            case 26:
                objArr[0] = "source";
                break;
            case 10:
            case 13:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 11:
            case 14:
                objArr[0] = "visibility";
                break;
            case 12:
                objArr[0] = "typeParameterDescriptors";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case 27:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassConstructorDescriptorImpl";
                break;
            case 20:
                objArr[0] = "originalSubstitutor";
                break;
            case 22:
                objArr[0] = "overriddenDescriptors";
                break;
            case 23:
                objArr[0] = "newOwner";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        if (i10 == 21) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i10 != 27) {
            switch (i10) {
                case 15:
                case 16:
                    objArr[1] = "calculateContextReceiverParameters";
                    break;
                case 17:
                    objArr[1] = "getContainingDeclaration";
                    break;
                case 18:
                    objArr[1] = "getConstructedClass";
                    break;
                case 19:
                    objArr[1] = "getOriginal";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassConstructorDescriptorImpl";
                    break;
            }
        } else {
            objArr[1] = "copy";
        }
        switch (i10) {
            case 4:
            case 5:
            case 6:
                objArr[2] = "create";
                break;
            case 7:
            case 8:
            case 9:
                objArr[2] = "createSynthesized";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
                objArr[2] = "initialize";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case 27:
                break;
            case 20:
                objArr[2] = "substitute";
                break;
            case 22:
                objArr[2] = "setOverriddenDescriptors";
                break;
            case 23:
            case 24:
            case 25:
            case 26:
                objArr[2] = "createSubstitutedCopy";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        if (!(i10 == 21 || i10 == 27)) {
            switch (i10) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    break;
                default:
                    th2 = new IllegalArgumentException(format);
                    break;
            }
        }
        th2 = new IllegalStateException(format);
        throw th2;
    }

    @NotNull
    private List<x0> i1() {
        e n12 = b();
        if (!n12.W().isEmpty()) {
            List<x0> W = n12.W();
            if (W == null) {
                f0(15);
            }
            return W;
        }
        List<x0> emptyList = Collections.emptyList();
        if (emptyList == null) {
            f0(16);
        }
        return emptyList;
    }

    @NotNull
    public static f l1(@NotNull e eVar, @NotNull g gVar, boolean z10, @NotNull a1 a1Var) {
        if (eVar == null) {
            f0(4);
        }
        if (gVar == null) {
            f0(5);
        }
        if (a1Var == null) {
            f0(6);
        }
        return new f(eVar, (l) null, gVar, z10, b.a.DECLARATION, a1Var);
    }

    public void B0(@NotNull Collection<? extends b> collection) {
        if (collection == null) {
            f0(22);
        }
    }

    public <R, D> R M(o<R, D> oVar, D d10) {
        return oVar.i(this, d10);
    }

    public boolean a0() {
        return this.E;
    }

    @NotNull
    public e b0() {
        e n12 = b();
        if (n12 == null) {
            f0(18);
        }
        return n12;
    }

    @NotNull
    public Collection<? extends y> e() {
        Set emptySet = Collections.emptySet();
        if (emptySet == null) {
            f0(21);
        }
        return emptySet;
    }

    public x0 j1() {
        e n12 = b();
        if (!n12.y()) {
            return null;
        }
        m b10 = n12.b();
        if (b10 instanceof e) {
            return ((e) b10).G0();
        }
        return null;
    }

    @NotNull
    /* renamed from: k1 */
    public d w(m mVar, e0 e0Var, u uVar, b.a aVar, boolean z10) {
        d dVar = (d) super.w(mVar, e0Var, uVar, aVar, z10);
        if (dVar == null) {
            f0(27);
        }
        return dVar;
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: m1 */
    public f J0(@NotNull m mVar, y yVar, @NotNull b.a aVar, nm.f fVar, @NotNull g gVar, @NotNull a1 a1Var) {
        if (mVar == null) {
            f0(23);
        }
        if (aVar == null) {
            f0(24);
        }
        if (gVar == null) {
            f0(25);
        }
        if (a1Var == null) {
            f0(26);
        }
        b.a aVar2 = b.a.DECLARATION;
        if (aVar == aVar2 || aVar == b.a.SYNTHESIZED) {
            return new f((e) mVar, this, gVar, this.E, aVar2, a1Var);
        }
        throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + mVar + "\nkind: " + aVar);
    }

    @NotNull
    /* renamed from: n1 */
    public e b() {
        e eVar = (e) super.b();
        if (eVar == null) {
            f0(17);
        }
        return eVar;
    }

    public f o1(@NotNull List<j1> list, @NotNull u uVar) {
        if (list == null) {
            f0(13);
        }
        if (uVar == null) {
            f0(14);
        }
        p1(list, uVar, b().o());
        return this;
    }

    public f p1(@NotNull List<j1> list, @NotNull u uVar, @NotNull List<f1> list2) {
        if (list == null) {
            f0(10);
        }
        if (uVar == null) {
            f0(11);
        }
        if (list2 == null) {
            f0(12);
        }
        super.P0((x0) null, j1(), i1(), list2, list, (g0) null, e0.FINAL, uVar);
        return this;
    }

    public d c(@NotNull o1 o1Var) {
        if (o1Var == null) {
            f0(20);
        }
        return (d) super.c(o1Var);
    }

    @NotNull
    public d a() {
        d dVar = (d) super.a();
        if (dVar == null) {
            f0(19);
        }
        return dVar;
    }
}
