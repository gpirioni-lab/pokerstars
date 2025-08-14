package rl;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.g0;
import org.jetbrains.annotations.NotNull;
import pl.j1;
import pl.o;
import pl.t0;
import pl.v0;

public class d0 extends b0 implements v0 {

    /* renamed from: m  reason: collision with root package name */
    private g0 f46187m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final v0 f46188n;

    /* JADX WARNING: type inference failed for: r20v0, types: [pl.v0] */
    /* JADX WARNING: Illegal instructions before constructor call */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public d0(@org.jetbrains.annotations.NotNull pl.u0 r12, @org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.descriptors.annotations.g r13, @org.jetbrains.annotations.NotNull pl.e0 r14, @org.jetbrains.annotations.NotNull pl.u r15, boolean r16, boolean r17, boolean r18, @org.jetbrains.annotations.NotNull pl.b.a r19, pl.v0 r20, @org.jetbrains.annotations.NotNull pl.a1 r21) {
        /*
            r11 = this;
            if (r12 != 0) goto L_0x0006
            r0 = 0
            f0(r0)
        L_0x0006:
            if (r13 != 0) goto L_0x000c
            r0 = 1
            f0(r0)
        L_0x000c:
            if (r14 != 0) goto L_0x0012
            r0 = 2
            f0(r0)
        L_0x0012:
            if (r15 != 0) goto L_0x0018
            r0 = 3
            f0(r0)
        L_0x0018:
            if (r19 != 0) goto L_0x001e
            r0 = 4
            f0(r0)
        L_0x001e:
            if (r21 != 0) goto L_0x0024
            r0 = 5
            f0(r0)
        L_0x0024:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "<get-"
            r0.append(r1)
            nm.f r1 = r12.getName()
            r0.append(r1)
            java.lang.String r1 = ">"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            nm.f r5 = nm.f.p(r0)
            r0 = r11
            r1 = r14
            r2 = r15
            r3 = r12
            r4 = r13
            r6 = r16
            r7 = r17
            r8 = r18
            r9 = r19
            r10 = r21
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            if (r20 == 0) goto L_0x005a
            r1 = r11
            r0 = r20
            goto L_0x005c
        L_0x005a:
            r0 = r11
            r1 = r0
        L_0x005c:
            r1.f46188n = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: rl.d0.<init>(pl.u0, kotlin.reflect.jvm.internal.impl.descriptors.annotations.g, pl.e0, pl.u, boolean, boolean, boolean, pl.b$a, pl.v0, pl.a1):void");
    }

    private static /* synthetic */ void f0(int i10) {
        String str = (i10 == 6 || i10 == 7 || i10 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[((i10 == 6 || i10 == 7 || i10 == 8) ? 2 : 3)];
        switch (i10) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "modality";
                break;
            case 3:
                objArr[0] = "visibility";
                break;
            case 4:
                objArr[0] = "kind";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
            case 7:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
                break;
            default:
                objArr[0] = "correspondingProperty";
                break;
        }
        if (i10 == 6) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i10 == 7) {
            objArr[1] = "getValueParameters";
        } else if (i10 != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
        } else {
            objArr[1] = "getOriginal";
        }
        if (!(i10 == 6 || i10 == 7 || i10 == 8)) {
            objArr[2] = "<init>";
        }
        String format = String.format(str, objArr);
        throw ((i10 == 6 || i10 == 7 || i10 == 8) ? new IllegalStateException(format) : new IllegalArgumentException(format));
    }

    public <R, D> R M(o<R, D> oVar, D d10) {
        return oVar.c(this, d10);
    }

    @NotNull
    /* renamed from: N0 */
    public v0 a() {
        v0 v0Var = this.f46188n;
        if (v0Var == null) {
            f0(8);
        }
        return v0Var;
    }

    public void O0(g0 g0Var) {
        if (g0Var == null) {
            g0Var = T().getType();
        }
        this.f46187m = g0Var;
    }

    @NotNull
    public Collection<? extends v0> e() {
        Collection<t0> J0 = super.J0(true);
        if (J0 == null) {
            f0(6);
        }
        return J0;
    }

    public g0 getReturnType() {
        return this.f46187m;
    }

    @NotNull
    public List<j1> h() {
        List<j1> emptyList = Collections.emptyList();
        if (emptyList == null) {
            f0(7);
        }
        return emptyList;
    }
}
