package kotlin.reflect.jvm.internal.impl.types;

import en.a;
import java.util.HashMap;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import pl.a1;
import pl.f1;
import pl.h;
import pl.m;
import rl.k0;

public class t {
    private static /* synthetic */ void a(int i10) {
        String str = i10 != 4 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[(i10 != 4 ? 3 : 2)];
        switch (i10) {
            case 1:
            case 6:
                objArr[0] = "originalSubstitution";
                break;
            case 2:
            case 7:
                objArr[0] = "newContainingDeclaration";
                break;
            case 3:
            case 8:
                objArr[0] = "result";
                break;
            case 4:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
                break;
            default:
                objArr[0] = "typeParameters";
                break;
        }
        if (i10 != 4) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
        } else {
            objArr[1] = "substituteTypeParameters";
        }
        if (i10 != 4) {
            objArr[2] = "substituteTypeParameters";
        }
        String format = String.format(str, objArr);
        throw (i10 != 4 ? new IllegalArgumentException(format) : new IllegalStateException(format));
    }

    @NotNull
    public static o1 b(@NotNull List<f1> list, @NotNull m1 m1Var, @NotNull m mVar, @NotNull List<f1> list2) {
        if (list == null) {
            a(0);
        }
        if (m1Var == null) {
            a(1);
        }
        if (mVar == null) {
            a(2);
        }
        if (list2 == null) {
            a(3);
        }
        o1 c10 = c(list, m1Var, mVar, list2, (boolean[]) null);
        if (c10 != null) {
            return c10;
        }
        throw new AssertionError("Substitution failed");
    }

    public static o1 c(@NotNull List<f1> list, @NotNull m1 m1Var, @NotNull m mVar, @NotNull List<f1> list2, boolean[] zArr) {
        o1 o1Var;
        m1 m1Var2 = m1Var;
        List<f1> list3 = list2;
        if (list == null) {
            a(5);
        }
        if (m1Var2 == null) {
            a(6);
        }
        if (mVar == null) {
            a(7);
        }
        if (list3 == null) {
            a(8);
        }
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        int i10 = 0;
        for (f1 next : list) {
            k0 N0 = k0.N0(mVar, next.getAnnotations(), next.v(), next.k(), next.getName(), i10, a1.f45488a, next.J());
            hashMap.put(next.i(), new l1(N0.n()));
            hashMap2.put(next, N0);
            list3.add(N0);
            i10++;
        }
        g1 j10 = g1.j(hashMap);
        o1 h10 = o1.h(m1Var2, j10);
        o1 h11 = o1.h(m1Var.h(), j10);
        for (f1 next2 : list) {
            k0 k0Var = (k0) hashMap2.get(next2);
            for (g0 next3 : next2.getUpperBounds()) {
                h n10 = next3.K0().n();
                if (!(n10 instanceof f1) || !a.k((f1) n10)) {
                    o1Var = h11;
                } else {
                    o1Var = h10;
                }
                g0 p10 = o1Var.p(next3, v1.OUT_VARIANCE);
                if (p10 == null) {
                    return null;
                }
                if (!(p10 == next3 || zArr == null)) {
                    zArr[0] = true;
                }
                k0Var.K0(p10);
            }
            k0Var.T0();
        }
        return h10;
    }
}
