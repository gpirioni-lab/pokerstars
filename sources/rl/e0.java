package rl;

import com.google.android.gms.ads.mediation.MediationConfiguration;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.o0;
import nm.h;
import org.jetbrains.annotations.NotNull;
import pl.a1;
import pl.j1;
import pl.o;
import pl.t0;
import pl.w0;
import tm.c;

public class e0 extends b0 implements w0 {

    /* renamed from: m  reason: collision with root package name */
    private j1 f46203m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final w0 f46204n;

    /* JADX WARNING: type inference failed for: r20v0, types: [pl.w0] */
    /* JADX WARNING: Illegal instructions before constructor call */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public e0(@org.jetbrains.annotations.NotNull pl.u0 r12, @org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.descriptors.annotations.g r13, @org.jetbrains.annotations.NotNull pl.e0 r14, @org.jetbrains.annotations.NotNull pl.u r15, boolean r16, boolean r17, boolean r18, @org.jetbrains.annotations.NotNull pl.b.a r19, pl.w0 r20, @org.jetbrains.annotations.NotNull pl.a1 r21) {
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
            java.lang.String r1 = "<set-"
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
            r1.f46204n = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: rl.e0.<init>(pl.u0, kotlin.reflect.jvm.internal.impl.descriptors.annotations.g, pl.e0, pl.u, boolean, boolean, boolean, pl.b$a, pl.w0, pl.a1):void");
    }

    public static l0 N0(@NotNull w0 w0Var, @NotNull g0 g0Var, @NotNull g gVar) {
        if (w0Var == null) {
            f0(7);
        }
        if (g0Var == null) {
            f0(8);
        }
        if (gVar == null) {
            f0(9);
        }
        return new l0(w0Var, (j1) null, 0, gVar, h.f44077o, g0Var, false, false, false, (g0) null, a1.f45488a);
    }

    private static /* synthetic */ void f0(int i10) {
        String str;
        int i11;
        Throwable th2;
        switch (i10) {
            case 10:
            case 11:
            case 12:
            case 13:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 10:
            case 11:
            case 12:
            case 13:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 9:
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
                objArr[0] = MediationConfiguration.CUSTOM_EVENT_SERVER_PARAMETER_FIELD;
                break;
            case 7:
                objArr[0] = "setterDescriptor";
                break;
            case 8:
                objArr[0] = SessionDescription.ATTR_TYPE;
                break;
            case 10:
            case 11:
            case 12:
            case 13:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
                break;
            default:
                objArr[0] = "correspondingProperty";
                break;
        }
        switch (i10) {
            case 10:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 11:
                objArr[1] = "getValueParameters";
                break;
            case 12:
                objArr[1] = "getReturnType";
                break;
            case 13:
                objArr[1] = "getOriginal";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
                break;
        }
        switch (i10) {
            case 6:
                objArr[2] = "initialize";
                break;
            case 7:
            case 8:
            case 9:
                objArr[2] = "createSetterParameter";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        switch (i10) {
            case 10:
            case 11:
            case 12:
            case 13:
                th2 = new IllegalStateException(format);
                break;
            default:
                th2 = new IllegalArgumentException(format);
                break;
        }
        throw th2;
    }

    public <R, D> R M(o<R, D> oVar, D d10) {
        return oVar.m(this, d10);
    }

    @NotNull
    /* renamed from: O0 */
    public w0 a() {
        w0 w0Var = this.f46204n;
        if (w0Var == null) {
            f0(13);
        }
        return w0Var;
    }

    public void P0(@NotNull j1 j1Var) {
        if (j1Var == null) {
            f0(6);
        }
        this.f46203m = j1Var;
    }

    @NotNull
    public Collection<? extends w0> e() {
        Collection<t0> J0 = super.J0(false);
        if (J0 == null) {
            f0(10);
        }
        return J0;
    }

    @NotNull
    public g0 getReturnType() {
        o0 Z = c.j(this).Z();
        if (Z == null) {
            f0(12);
        }
        return Z;
    }

    @NotNull
    public List<j1> h() {
        j1 j1Var = this.f46203m;
        if (j1Var != null) {
            List<j1> singletonList = Collections.singletonList(j1Var);
            if (singletonList == null) {
                f0(11);
            }
            return singletonList;
        }
        throw new IllegalStateException();
    }
}
