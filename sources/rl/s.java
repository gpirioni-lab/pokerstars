package rl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.SubstitutingScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.h;
import kotlin.reflect.jvm.internal.impl.types.checker.g;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.h0;
import kotlin.reflect.jvm.internal.impl.types.l;
import kotlin.reflect.jvm.internal.impl.types.m1;
import kotlin.reflect.jvm.internal.impl.types.o0;
import kotlin.reflect.jvm.internal.impl.types.o1;
import kotlin.reflect.jvm.internal.impl.types.r1;
import kotlin.reflect.jvm.internal.impl.types.t;
import kotlin.reflect.jvm.internal.impl.types.v1;
import org.jetbrains.annotations.NotNull;
import pl.a1;
import pl.d;
import pl.e;
import pl.e0;
import pl.f;
import pl.f1;
import pl.h1;
import pl.m;
import pl.o;
import pl.u;
import pl.x0;
import tm.c;

public class s extends t {

    /* renamed from: b  reason: collision with root package name */
    private final t f46318b;

    /* renamed from: c  reason: collision with root package name */
    private final o1 f46319c;

    /* renamed from: d  reason: collision with root package name */
    private o1 f46320d;

    /* renamed from: e  reason: collision with root package name */
    private List<f1> f46321e;

    /* renamed from: f  reason: collision with root package name */
    private List<f1> f46322f;

    /* renamed from: g  reason: collision with root package name */
    private kotlin.reflect.jvm.internal.impl.types.f1 f46323g;

    class a implements Function1<f1, Boolean> {
        a() {
        }

        /* renamed from: a */
        public Boolean invoke(f1 f1Var) {
            return Boolean.valueOf(!f1Var.O());
        }
    }

    class b implements Function1<o0, o0> {
        b() {
        }

        /* renamed from: a */
        public o0 invoke(o0 o0Var) {
            return s.this.K0(o0Var);
        }
    }

    public s(t tVar, o1 o1Var) {
        this.f46318b = tVar;
        this.f46319c = o1Var;
    }

    /* JADX WARNING: Removed duplicated region for block: B:37:0x0069  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x006e  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0073  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0078  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x007d  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0082  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0087  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x008c  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0091  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0094  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0099  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x009e  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00a3  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00a8  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00ad  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00b2  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00b7  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00bc  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00bf  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00c2  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x00c6 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x00e3 A[ADDED_TO_REGION] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static /* synthetic */ void D0(int r15) {
        /*
            r0 = 23
            r1 = 13
            r2 = 10
            r3 = 8
            r4 = 6
            r5 = 5
            r6 = 3
            r7 = 2
            if (r15 == r7) goto L_0x001f
            if (r15 == r6) goto L_0x001f
            if (r15 == r5) goto L_0x001f
            if (r15 == r4) goto L_0x001f
            if (r15 == r3) goto L_0x001f
            if (r15 == r2) goto L_0x001f
            if (r15 == r1) goto L_0x001f
            if (r15 == r0) goto L_0x001f
            java.lang.String r8 = "@NotNull method %s.%s must not return null"
            goto L_0x0021
        L_0x001f:
            java.lang.String r8 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
        L_0x0021:
            if (r15 == r7) goto L_0x0033
            if (r15 == r6) goto L_0x0033
            if (r15 == r5) goto L_0x0033
            if (r15 == r4) goto L_0x0033
            if (r15 == r3) goto L_0x0033
            if (r15 == r2) goto L_0x0033
            if (r15 == r1) goto L_0x0033
            if (r15 == r0) goto L_0x0033
            r9 = 2
            goto L_0x0034
        L_0x0033:
            r9 = 3
        L_0x0034:
            java.lang.Object[] r9 = new java.lang.Object[r9]
            java.lang.String r10 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor"
            r11 = 0
            if (r15 == r7) goto L_0x005b
            if (r15 == r6) goto L_0x0056
            if (r15 == r5) goto L_0x0051
            if (r15 == r4) goto L_0x0056
            if (r15 == r3) goto L_0x005b
            if (r15 == r2) goto L_0x0051
            if (r15 == r1) goto L_0x0056
            if (r15 == r0) goto L_0x004c
            r9[r11] = r10
            goto L_0x005f
        L_0x004c:
            java.lang.String r12 = "substitutor"
            r9[r11] = r12
            goto L_0x005f
        L_0x0051:
            java.lang.String r12 = "typeSubstitution"
            r9[r11] = r12
            goto L_0x005f
        L_0x0056:
            java.lang.String r12 = "kotlinTypeRefiner"
            r9[r11] = r12
            goto L_0x005f
        L_0x005b:
            java.lang.String r12 = "typeArguments"
            r9[r11] = r12
        L_0x005f:
            java.lang.String r11 = "substitute"
            java.lang.String r12 = "getUnsubstitutedMemberScope"
            java.lang.String r13 = "getMemberScope"
            r14 = 1
            switch(r15) {
                case 2: goto L_0x00c2;
                case 3: goto L_0x00c2;
                case 4: goto L_0x00bf;
                case 5: goto L_0x00c2;
                case 6: goto L_0x00c2;
                case 7: goto L_0x00bf;
                case 8: goto L_0x00c2;
                case 9: goto L_0x00bf;
                case 10: goto L_0x00c2;
                case 11: goto L_0x00bf;
                case 12: goto L_0x00bc;
                case 13: goto L_0x00c2;
                case 14: goto L_0x00bc;
                case 15: goto L_0x00b7;
                case 16: goto L_0x00b2;
                case 17: goto L_0x00ad;
                case 18: goto L_0x00a8;
                case 19: goto L_0x00a3;
                case 20: goto L_0x009e;
                case 21: goto L_0x0099;
                case 22: goto L_0x0094;
                case 23: goto L_0x00c2;
                case 24: goto L_0x0091;
                case 25: goto L_0x008c;
                case 26: goto L_0x0087;
                case 27: goto L_0x0082;
                case 28: goto L_0x007d;
                case 29: goto L_0x0078;
                case 30: goto L_0x0073;
                case 31: goto L_0x006e;
                default: goto L_0x0069;
            }
        L_0x0069:
            java.lang.String r10 = "getTypeConstructor"
            r9[r14] = r10
            goto L_0x00c4
        L_0x006e:
            java.lang.String r10 = "getSealedSubclasses"
            r9[r14] = r10
            goto L_0x00c4
        L_0x0073:
            java.lang.String r10 = "getDeclaredTypeParameters"
            r9[r14] = r10
            goto L_0x00c4
        L_0x0078:
            java.lang.String r10 = "getSource"
            r9[r14] = r10
            goto L_0x00c4
        L_0x007d:
            java.lang.String r10 = "getUnsubstitutedInnerClassesScope"
            r9[r14] = r10
            goto L_0x00c4
        L_0x0082:
            java.lang.String r10 = "getVisibility"
            r9[r14] = r10
            goto L_0x00c4
        L_0x0087:
            java.lang.String r10 = "getModality"
            r9[r14] = r10
            goto L_0x00c4
        L_0x008c:
            java.lang.String r10 = "getKind"
            r9[r14] = r10
            goto L_0x00c4
        L_0x0091:
            r9[r14] = r11
            goto L_0x00c4
        L_0x0094:
            java.lang.String r10 = "getContainingDeclaration"
            r9[r14] = r10
            goto L_0x00c4
        L_0x0099:
            java.lang.String r10 = "getOriginal"
            r9[r14] = r10
            goto L_0x00c4
        L_0x009e:
            java.lang.String r10 = "getName"
            r9[r14] = r10
            goto L_0x00c4
        L_0x00a3:
            java.lang.String r10 = "getAnnotations"
            r9[r14] = r10
            goto L_0x00c4
        L_0x00a8:
            java.lang.String r10 = "getConstructors"
            r9[r14] = r10
            goto L_0x00c4
        L_0x00ad:
            java.lang.String r10 = "getContextReceivers"
            r9[r14] = r10
            goto L_0x00c4
        L_0x00b2:
            java.lang.String r10 = "getDefaultType"
            r9[r14] = r10
            goto L_0x00c4
        L_0x00b7:
            java.lang.String r10 = "getStaticScope"
            r9[r14] = r10
            goto L_0x00c4
        L_0x00bc:
            r9[r14] = r12
            goto L_0x00c4
        L_0x00bf:
            r9[r14] = r13
            goto L_0x00c4
        L_0x00c2:
            r9[r14] = r10
        L_0x00c4:
            if (r15 == r7) goto L_0x00db
            if (r15 == r6) goto L_0x00db
            if (r15 == r5) goto L_0x00db
            if (r15 == r4) goto L_0x00db
            if (r15 == r3) goto L_0x00db
            if (r15 == r2) goto L_0x00db
            if (r15 == r1) goto L_0x00d8
            if (r15 == r0) goto L_0x00d5
            goto L_0x00dd
        L_0x00d5:
            r9[r7] = r11
            goto L_0x00dd
        L_0x00d8:
            r9[r7] = r12
            goto L_0x00dd
        L_0x00db:
            r9[r7] = r13
        L_0x00dd:
            java.lang.String r8 = java.lang.String.format(r8, r9)
            if (r15 == r7) goto L_0x00f7
            if (r15 == r6) goto L_0x00f7
            if (r15 == r5) goto L_0x00f7
            if (r15 == r4) goto L_0x00f7
            if (r15 == r3) goto L_0x00f7
            if (r15 == r2) goto L_0x00f7
            if (r15 == r1) goto L_0x00f7
            if (r15 == r0) goto L_0x00f7
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            r15.<init>(r8)
            goto L_0x00fc
        L_0x00f7:
            java.lang.IllegalArgumentException r15 = new java.lang.IllegalArgumentException
            r15.<init>(r8)
        L_0x00fc:
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: rl.s.D0(int):void");
    }

    private o1 I0() {
        if (this.f46320d == null) {
            if (this.f46319c.k()) {
                this.f46320d = this.f46319c;
            } else {
                List<f1> parameters = this.f46318b.i().getParameters();
                this.f46321e = new ArrayList(parameters.size());
                this.f46320d = t.b(parameters, this.f46319c.j(), this, this.f46321e);
                this.f46322f = z.d0(this.f46321e, new a());
            }
        }
        return this.f46320d;
    }

    /* access modifiers changed from: private */
    public o0 K0(o0 o0Var) {
        if (o0Var == null || this.f46319c.k()) {
            return o0Var;
        }
        return (o0) I0().p(o0Var, v1.INVARIANT);
    }

    public d C() {
        return this.f46318b.C();
    }

    public boolean F0() {
        return this.f46318b.F0();
    }

    @NotNull
    public x0 G0() {
        throw new UnsupportedOperationException();
    }

    @NotNull
    /* renamed from: J0 */
    public e c(@NotNull o1 o1Var) {
        if (o1Var == null) {
            D0(23);
        }
        if (o1Var.k()) {
            return this;
        }
        return new s(this, o1.h(o1Var.j(), I0().j()));
    }

    public <R, D> R M(o<R, D> oVar, D d10) {
        return oVar.h(this, d10);
    }

    @NotNull
    public h R() {
        h R = this.f46318b.R();
        if (R == null) {
            D0(28);
        }
        return R;
    }

    public h1<o0> S() {
        h1<o0> S = this.f46318b.S();
        if (S == null) {
            return null;
        }
        return S.b(new b());
    }

    @NotNull
    public h U() {
        h i02 = i0(c.o(pm.e.g(this.f46318b)));
        if (i02 == null) {
            D0(12);
        }
        return i02;
    }

    public boolean V() {
        return this.f46318b.V();
    }

    @NotNull
    public List<x0> W() {
        List<x0> emptyList = Collections.emptyList();
        if (emptyList == null) {
            D0(17);
        }
        return emptyList;
    }

    public boolean Y() {
        return this.f46318b.Y();
    }

    @NotNull
    public m b() {
        m b10 = this.f46318b.b();
        if (b10 == null) {
            D0(22);
        }
        return b10;
    }

    public boolean c0() {
        return this.f46318b.c0();
    }

    @NotNull
    public h f0(@NotNull m1 m1Var, @NotNull g gVar) {
        if (m1Var == null) {
            D0(5);
        }
        if (gVar == null) {
            D0(6);
        }
        h f02 = this.f46318b.f0(m1Var, gVar);
        if (!this.f46319c.k()) {
            return new SubstitutingScope(f02, I0());
        }
        if (f02 == null) {
            D0(7);
        }
        return f02;
    }

    @NotNull
    public kotlin.reflect.jvm.internal.impl.descriptors.annotations.g getAnnotations() {
        kotlin.reflect.jvm.internal.impl.descriptors.annotations.g annotations = this.f46318b.getAnnotations();
        if (annotations == null) {
            D0(19);
        }
        return annotations;
    }

    @NotNull
    public f getKind() {
        f kind = this.f46318b.getKind();
        if (kind == null) {
            D0(25);
        }
        return kind;
    }

    @NotNull
    public nm.f getName() {
        nm.f name = this.f46318b.getName();
        if (name == null) {
            D0(20);
        }
        return name;
    }

    @NotNull
    public a1 getSource() {
        a1 a1Var = a1.f45488a;
        if (a1Var == null) {
            D0(29);
        }
        return a1Var;
    }

    @NotNull
    public u getVisibility() {
        u visibility = this.f46318b.getVisibility();
        if (visibility == null) {
            D0(27);
        }
        return visibility;
    }

    public boolean h0() {
        return this.f46318b.h0();
    }

    @NotNull
    public kotlin.reflect.jvm.internal.impl.types.f1 i() {
        kotlin.reflect.jvm.internal.impl.types.f1 i10 = this.f46318b.i();
        if (this.f46319c.k()) {
            if (i10 == null) {
                D0(0);
            }
            return i10;
        }
        if (this.f46323g == null) {
            o1 I0 = I0();
            Collection<g0> i11 = i10.i();
            ArrayList arrayList = new ArrayList(i11.size());
            for (g0 p10 : i11) {
                arrayList.add(I0.p(p10, v1.INVARIANT));
            }
            this.f46323g = new l(this, this.f46321e, arrayList, bn.f.f41416e);
        }
        kotlin.reflect.jvm.internal.impl.types.f1 f1Var = this.f46323g;
        if (f1Var == null) {
            D0(1);
        }
        return f1Var;
    }

    @NotNull
    public h i0(@NotNull g gVar) {
        if (gVar == null) {
            D0(13);
        }
        h i02 = this.f46318b.i0(gVar);
        if (!this.f46319c.k()) {
            return new SubstitutingScope(i02, I0());
        }
        if (i02 == null) {
            D0(14);
        }
        return i02;
    }

    public boolean isExternal() {
        return this.f46318b.isExternal();
    }

    public boolean isInline() {
        return this.f46318b.isInline();
    }

    @NotNull
    public Collection<d> j() {
        Collection<d> j10 = this.f46318b.j();
        ArrayList arrayList = new ArrayList(j10.size());
        for (d next : j10) {
            arrayList.add(((d) next.s().c(next.a()).h(next.q()).d(next.getVisibility()).k(next.getKind()).q(false).build()).c(I0()));
        }
        return arrayList;
    }

    public boolean k0() {
        return this.f46318b.k0();
    }

    @NotNull
    public h l0() {
        h l02 = this.f46318b.l0();
        if (l02 == null) {
            D0(15);
        }
        return l02;
    }

    public e m0() {
        return this.f46318b.m0();
    }

    @NotNull
    public o0 n() {
        o0 k10 = h0.k(kotlin.reflect.jvm.internal.impl.types.o.f43109a.a(getAnnotations(), (kotlin.reflect.jvm.internal.impl.types.f1) null, (m) null), i(), r1.g(i().getParameters()), false, U());
        if (k10 == null) {
            D0(16);
        }
        return k10;
    }

    @NotNull
    public List<f1> o() {
        I0();
        List<f1> list = this.f46322f;
        if (list == null) {
            D0(30);
        }
        return list;
    }

    @NotNull
    public h p0(@NotNull m1 m1Var) {
        if (m1Var == null) {
            D0(10);
        }
        h f02 = f0(m1Var, c.o(pm.e.g(this)));
        if (f02 == null) {
            D0(11);
        }
        return f02;
    }

    @NotNull
    public e0 q() {
        e0 q10 = this.f46318b.q();
        if (q10 == null) {
            D0(26);
        }
        return q10;
    }

    @NotNull
    public Collection<e> x() {
        Collection<e> x10 = this.f46318b.x();
        if (x10 == null) {
            D0(31);
        }
        return x10;
    }

    public boolean y() {
        return this.f46318b.y();
    }

    @NotNull
    public e a() {
        e a10 = this.f46318b.a();
        if (a10 == null) {
            D0(21);
        }
        return a10;
    }
}
