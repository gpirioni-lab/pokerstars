package rl;

import bn.i;
import bn.n;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.SubstitutingScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.h;
import kotlin.reflect.jvm.internal.impl.types.checker.g;
import kotlin.reflect.jvm.internal.impl.types.h0;
import kotlin.reflect.jvm.internal.impl.types.m1;
import kotlin.reflect.jvm.internal.impl.types.o0;
import kotlin.reflect.jvm.internal.impl.types.o1;
import kotlin.reflect.jvm.internal.impl.types.r1;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.e;
import pl.e1;
import pl.o;
import pl.x0;

public abstract class a extends t {

    /* renamed from: b  reason: collision with root package name */
    private final f f46130b;

    /* renamed from: c  reason: collision with root package name */
    protected final i<o0> f46131c;

    /* renamed from: d  reason: collision with root package name */
    private final i<h> f46132d;

    /* renamed from: e  reason: collision with root package name */
    private final i<x0> f46133e;

    /* renamed from: rl.a$a  reason: collision with other inner class name */
    class C0855a implements Function0<o0> {

        /* renamed from: rl.a$a$a  reason: collision with other inner class name */
        class C0856a implements Function1<g, o0> {
            C0856a() {
            }

            /* renamed from: a */
            public o0 invoke(g gVar) {
                pl.h f10 = gVar.f(a.this);
                if (f10 == null) {
                    return (o0) a.this.f46131c.invoke();
                }
                if (f10 instanceof e1) {
                    return h0.b((e1) f10, r1.g(f10.i().getParameters()));
                }
                if (f10 instanceof t) {
                    return r1.u(f10.i().m(gVar), ((t) f10).i0(gVar), this);
                }
                return f10.n();
            }
        }

        C0855a() {
        }

        /* renamed from: a */
        public o0 invoke() {
            a aVar = a.this;
            return r1.v(aVar, aVar.U(), new C0856a());
        }
    }

    class b implements Function0<h> {
        b() {
        }

        /* renamed from: a */
        public h invoke() {
            return new kotlin.reflect.jvm.internal.impl.resolve.scopes.f(a.this.U());
        }
    }

    class c implements Function0<x0> {
        c() {
        }

        /* renamed from: a */
        public x0 invoke() {
            return new q(a.this);
        }
    }

    public a(@NotNull n nVar, @NotNull f fVar) {
        if (nVar == null) {
            D0(0);
        }
        if (fVar == null) {
            D0(1);
        }
        this.f46130b = fVar;
        this.f46131c = nVar.c(new C0855a());
        this.f46132d = nVar.c(new b());
        this.f46133e = nVar.c(new c());
    }

    private static /* synthetic */ void D0(int i10) {
        int i11 = i10;
        String str = (i11 == 2 || i11 == 3 || i11 == 4 || i11 == 5 || i11 == 6 || i11 == 9 || i11 == 12 || i11 == 14 || i11 == 16 || i11 == 17 || i11 == 19 || i11 == 20) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[((i11 == 2 || i11 == 3 || i11 == 4 || i11 == 5 || i11 == 6 || i11 == 9 || i11 == 12 || i11 == 14 || i11 == 16 || i11 == 17 || i11 == 19 || i11 == 20) ? 2 : 3)];
        switch (i11) {
            case 1:
                objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
                break;
            case 7:
            case 13:
                objArr[0] = "typeArguments";
                break;
            case 8:
            case 11:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 10:
            case 15:
                objArr[0] = "typeSubstitution";
                break;
            case 18:
                objArr[0] = "substitutor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i11 == 2) {
            objArr[1] = "getName";
        } else if (i11 == 3) {
            objArr[1] = "getOriginal";
        } else if (i11 == 4) {
            objArr[1] = "getUnsubstitutedInnerClassesScope";
        } else if (i11 == 5) {
            objArr[1] = "getThisAsReceiverParameter";
        } else if (i11 == 6) {
            objArr[1] = "getContextReceivers";
        } else if (i11 == 9 || i11 == 12 || i11 == 14 || i11 == 16) {
            objArr[1] = "getMemberScope";
        } else if (i11 == 17) {
            objArr[1] = "getUnsubstitutedMemberScope";
        } else if (i11 == 19) {
            objArr[1] = "substitute";
        } else if (i11 != 20) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
        } else {
            objArr[1] = "getDefaultType";
        }
        switch (i11) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20:
                break;
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15:
                objArr[2] = "getMemberScope";
                break;
            case 18:
                objArr[2] = "substitute";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        throw ((i11 == 2 || i11 == 3 || i11 == 4 || i11 == 5 || i11 == 6 || i11 == 9 || i11 == 12 || i11 == 14 || i11 == 16 || i11 == 17 || i11 == 19 || i11 == 20) ? new IllegalStateException(format) : new IllegalArgumentException(format));
    }

    @NotNull
    public x0 G0() {
        x0 x0Var = (x0) this.f46133e.invoke();
        if (x0Var == null) {
            D0(5);
        }
        return x0Var;
    }

    @NotNull
    /* renamed from: H0 */
    public e c(@NotNull o1 o1Var) {
        if (o1Var == null) {
            D0(18);
        }
        if (o1Var.k()) {
            return this;
        }
        return new s(this, o1Var);
    }

    public <R, D> R M(o<R, D> oVar, D d10) {
        return oVar.h(this, d10);
    }

    @NotNull
    public h R() {
        h hVar = (h) this.f46132d.invoke();
        if (hVar == null) {
            D0(4);
        }
        return hVar;
    }

    @NotNull
    public h U() {
        h i02 = i0(tm.c.o(pm.e.g(this)));
        if (i02 == null) {
            D0(17);
        }
        return i02;
    }

    @NotNull
    public List<x0> W() {
        List<x0> emptyList = Collections.emptyList();
        if (emptyList == null) {
            D0(6);
        }
        return emptyList;
    }

    @NotNull
    public e a() {
        return this;
    }

    @NotNull
    public h f0(@NotNull m1 m1Var, @NotNull g gVar) {
        if (m1Var == null) {
            D0(10);
        }
        if (gVar == null) {
            D0(11);
        }
        if (m1Var.f()) {
            h i02 = i0(gVar);
            if (i02 == null) {
                D0(12);
            }
            return i02;
        }
        return new SubstitutingScope(i0(gVar), o1.g(m1Var));
    }

    @NotNull
    public f getName() {
        f fVar = this.f46130b;
        if (fVar == null) {
            D0(2);
        }
        return fVar;
    }

    @NotNull
    public o0 n() {
        o0 o0Var = (o0) this.f46131c.invoke();
        if (o0Var == null) {
            D0(20);
        }
        return o0Var;
    }

    @NotNull
    public h p0(@NotNull m1 m1Var) {
        if (m1Var == null) {
            D0(15);
        }
        h f02 = f0(m1Var, tm.c.o(pm.e.g(this)));
        if (f02 == null) {
            D0(16);
        }
        return f02;
    }
}
