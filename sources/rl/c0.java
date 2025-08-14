package rl;

import bn.j;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.m1;
import kotlin.reflect.jvm.internal.impl.types.o1;
import kotlin.reflect.jvm.internal.impl.types.v1;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.a;
import pl.a1;
import pl.b;
import pl.e0;
import pl.f1;
import pl.j1;
import pl.m;
import pl.o;
import pl.t;
import pl.t0;
import pl.u;
import pl.u0;
import pl.v0;
import pl.w;
import pl.w0;
import pl.x0;
import pl.y;
import wm.c;
import wm.d;

public class c0 extends n0 implements u0 {
    private w A;
    private w B;

    /* renamed from: i  reason: collision with root package name */
    private final e0 f46150i;

    /* renamed from: j  reason: collision with root package name */
    private u f46151j;

    /* renamed from: k  reason: collision with root package name */
    private Collection<? extends u0> f46152k;

    /* renamed from: l  reason: collision with root package name */
    private final u0 f46153l;

    /* renamed from: m  reason: collision with root package name */
    private final b.a f46154m;

    /* renamed from: n  reason: collision with root package name */
    private final boolean f46155n;

    /* renamed from: o  reason: collision with root package name */
    private final boolean f46156o;

    /* renamed from: p  reason: collision with root package name */
    private final boolean f46157p;

    /* renamed from: q  reason: collision with root package name */
    private final boolean f46158q;

    /* renamed from: r  reason: collision with root package name */
    private final boolean f46159r;

    /* renamed from: s  reason: collision with root package name */
    private final boolean f46160s;

    /* renamed from: t  reason: collision with root package name */
    private List<x0> f46161t;
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public x0 f46162u;

    /* renamed from: v  reason: collision with root package name */
    private x0 f46163v;

    /* renamed from: w  reason: collision with root package name */
    private List<f1> f46164w;

    /* renamed from: x  reason: collision with root package name */
    private d0 f46165x;

    /* renamed from: y  reason: collision with root package name */
    private w0 f46166y;

    /* renamed from: z  reason: collision with root package name */
    private boolean f46167z;

    public class a {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public m f46168a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public e0 f46169b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public u f46170c;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public u0 f46171d = null;
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public boolean f46172e = false;
        /* access modifiers changed from: private */

        /* renamed from: f  reason: collision with root package name */
        public b.a f46173f;
        /* access modifiers changed from: private */

        /* renamed from: g  reason: collision with root package name */
        public m1 f46174g;
        /* access modifiers changed from: private */

        /* renamed from: h  reason: collision with root package name */
        public boolean f46175h;
        /* access modifiers changed from: private */

        /* renamed from: i  reason: collision with root package name */
        public x0 f46176i;
        /* access modifiers changed from: private */

        /* renamed from: j  reason: collision with root package name */
        public List<f1> f46177j;
        /* access modifiers changed from: private */

        /* renamed from: k  reason: collision with root package name */
        public f f46178k;
        /* access modifiers changed from: private */

        /* renamed from: l  reason: collision with root package name */
        public g0 f46179l;

        public a() {
            this.f46168a = c0.this.b();
            this.f46169b = c0.this.q();
            this.f46170c = c0.this.getVisibility();
            this.f46173f = c0.this.getKind();
            this.f46174g = m1.f43107b;
            this.f46175h = true;
            this.f46176i = c0.this.f46162u;
            this.f46177j = null;
            this.f46178k = c0.this.getName();
            this.f46179l = c0.this.getType();
        }

        private static /* synthetic */ void a(int i10) {
            int i11 = i10;
            String str = (i11 == 1 || i11 == 2 || i11 == 3 || i11 == 5 || i11 == 7 || i11 == 9 || i11 == 11 || i11 == 19 || i11 == 13 || i11 == 14 || i11 == 16 || i11 == 17) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[((i11 == 1 || i11 == 2 || i11 == 3 || i11 == 5 || i11 == 7 || i11 == 9 || i11 == 11 || i11 == 19 || i11 == 13 || i11 == 14 || i11 == 16 || i11 == 17) ? 2 : 3)];
            switch (i11) {
                case 1:
                case 2:
                case 3:
                case 5:
                case 7:
                case 9:
                case 11:
                case 13:
                case 14:
                case 16:
                case 17:
                case 19:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
                    break;
                case 4:
                    objArr[0] = SessionDescription.ATTR_TYPE;
                    break;
                case 6:
                    objArr[0] = "modality";
                    break;
                case 8:
                    objArr[0] = "visibility";
                    break;
                case 10:
                    objArr[0] = "kind";
                    break;
                case 12:
                    objArr[0] = "typeParameters";
                    break;
                case 15:
                    objArr[0] = "substitution";
                    break;
                case 18:
                    objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
                    break;
                default:
                    objArr[0] = "owner";
                    break;
            }
            if (i11 == 1) {
                objArr[1] = "setOwner";
            } else if (i11 == 2) {
                objArr[1] = "setOriginal";
            } else if (i11 == 3) {
                objArr[1] = "setPreserveSourceElement";
            } else if (i11 == 5) {
                objArr[1] = "setReturnType";
            } else if (i11 == 7) {
                objArr[1] = "setModality";
            } else if (i11 == 9) {
                objArr[1] = "setVisibility";
            } else if (i11 == 11) {
                objArr[1] = "setKind";
            } else if (i11 == 19) {
                objArr[1] = "setName";
            } else if (i11 == 13) {
                objArr[1] = "setTypeParameters";
            } else if (i11 == 14) {
                objArr[1] = "setDispatchReceiverParameter";
            } else if (i11 == 16) {
                objArr[1] = "setSubstitution";
            } else if (i11 != 17) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
            } else {
                objArr[1] = "setCopyOverrides";
            }
            switch (i11) {
                case 1:
                case 2:
                case 3:
                case 5:
                case 7:
                case 9:
                case 11:
                case 13:
                case 14:
                case 16:
                case 17:
                case 19:
                    break;
                case 4:
                    objArr[2] = "setReturnType";
                    break;
                case 6:
                    objArr[2] = "setModality";
                    break;
                case 8:
                    objArr[2] = "setVisibility";
                    break;
                case 10:
                    objArr[2] = "setKind";
                    break;
                case 12:
                    objArr[2] = "setTypeParameters";
                    break;
                case 15:
                    objArr[2] = "setSubstitution";
                    break;
                case 18:
                    objArr[2] = "setName";
                    break;
                default:
                    objArr[2] = "setOwner";
                    break;
            }
            String format = String.format(str, objArr);
            throw ((i11 == 1 || i11 == 2 || i11 == 3 || i11 == 5 || i11 == 7 || i11 == 9 || i11 == 11 || i11 == 19 || i11 == 13 || i11 == 14 || i11 == 16 || i11 == 17) ? new IllegalStateException(format) : new IllegalArgumentException(format));
        }

        public u0 n() {
            return c0.this.O0(this);
        }

        /* access modifiers changed from: package-private */
        public v0 o() {
            u0 u0Var = this.f46171d;
            if (u0Var == null) {
                return null;
            }
            return u0Var.d();
        }

        /* access modifiers changed from: package-private */
        public w0 p() {
            u0 u0Var = this.f46171d;
            if (u0Var == null) {
                return null;
            }
            return u0Var.g();
        }

        @NotNull
        public a q(boolean z10) {
            this.f46175h = z10;
            return this;
        }

        @NotNull
        public a r(@NotNull b.a aVar) {
            if (aVar == null) {
                a(10);
            }
            this.f46173f = aVar;
            return this;
        }

        @NotNull
        public a s(@NotNull e0 e0Var) {
            if (e0Var == null) {
                a(6);
            }
            this.f46169b = e0Var;
            return this;
        }

        @NotNull
        public a t(b bVar) {
            this.f46171d = (u0) bVar;
            return this;
        }

        @NotNull
        public a u(@NotNull m mVar) {
            if (mVar == null) {
                a(0);
            }
            this.f46168a = mVar;
            return this;
        }

        @NotNull
        public a v(@NotNull m1 m1Var) {
            if (m1Var == null) {
                a(15);
            }
            this.f46174g = m1Var;
            return this;
        }

        @NotNull
        public a w(@NotNull u uVar) {
            if (uVar == null) {
                a(8);
            }
            this.f46170c = uVar;
            return this;
        }
    }

    /* JADX WARNING: type inference failed for: r13v0, types: [pl.u0] */
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    protected c0(@org.jetbrains.annotations.NotNull pl.m r12, pl.u0 r13, @org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.descriptors.annotations.g r14, @org.jetbrains.annotations.NotNull pl.e0 r15, @org.jetbrains.annotations.NotNull pl.u r16, boolean r17, @org.jetbrains.annotations.NotNull nm.f r18, @org.jetbrains.annotations.NotNull pl.b.a r19, @org.jetbrains.annotations.NotNull pl.a1 r20, boolean r21, boolean r22, boolean r23, boolean r24, boolean r25, boolean r26) {
        /*
            r11 = this;
            r7 = r11
            r8 = r15
            r9 = r16
            r10 = r19
            if (r12 != 0) goto L_0x000c
            r0 = 0
            f0(r0)
        L_0x000c:
            if (r14 != 0) goto L_0x0012
            r0 = 1
            f0(r0)
        L_0x0012:
            if (r8 != 0) goto L_0x0018
            r0 = 2
            f0(r0)
        L_0x0018:
            if (r9 != 0) goto L_0x001e
            r0 = 3
            f0(r0)
        L_0x001e:
            if (r18 != 0) goto L_0x0024
            r0 = 4
            f0(r0)
        L_0x0024:
            if (r10 != 0) goto L_0x002a
            r0 = 5
            f0(r0)
        L_0x002a:
            if (r20 != 0) goto L_0x0030
            r0 = 6
            f0(r0)
        L_0x0030:
            r4 = 0
            r0 = r11
            r1 = r12
            r2 = r14
            r3 = r18
            r5 = r17
            r6 = r20
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r0 = 0
            r7.f46152k = r0
            java.util.List r0 = java.util.Collections.emptyList()
            r7.f46161t = r0
            r7.f46150i = r8
            r7.f46151j = r9
            if (r13 != 0) goto L_0x004e
            r0 = r7
            goto L_0x004f
        L_0x004e:
            r0 = r13
        L_0x004f:
            r7.f46153l = r0
            r7.f46154m = r10
            r0 = r21
            r7.f46155n = r0
            r0 = r22
            r7.f46156o = r0
            r0 = r23
            r7.f46157p = r0
            r0 = r24
            r7.f46158q = r0
            r0 = r25
            r7.f46159r = r0
            r0 = r26
            r7.f46160s = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: rl.c0.<init>(pl.m, pl.u0, kotlin.reflect.jvm.internal.impl.descriptors.annotations.g, pl.e0, pl.u, boolean, nm.f, pl.b$a, pl.a1, boolean, boolean, boolean, boolean, boolean, boolean):void");
    }

    @NotNull
    public static c0 M0(@NotNull m mVar, @NotNull g gVar, @NotNull e0 e0Var, @NotNull u uVar, boolean z10, @NotNull f fVar, @NotNull b.a aVar, @NotNull a1 a1Var, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16) {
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
        if (aVar == null) {
            f0(12);
        }
        if (a1Var == null) {
            f0(13);
        }
        return new c0(mVar, (u0) null, gVar, e0Var, uVar, z10, fVar, aVar, a1Var, z11, z12, z13, z14, z15, z16);
    }

    @NotNull
    private a1 Q0(boolean z10, u0 u0Var) {
        a1 a1Var;
        if (z10) {
            if (u0Var == null) {
                u0Var = a();
            }
            a1Var = u0Var.getSource();
        } else {
            a1Var = a1.f45488a;
        }
        if (a1Var == null) {
            f0(28);
        }
        return a1Var;
    }

    private static y R0(@NotNull o1 o1Var, @NotNull t0 t0Var) {
        if (o1Var == null) {
            f0(30);
        }
        if (t0Var == null) {
            f0(31);
        }
        if (t0Var.r0() != null) {
            return t0Var.r0().c(o1Var);
        }
        return null;
    }

    private static u W0(u uVar, b.a aVar) {
        if (aVar != b.a.FAKE_OVERRIDE || !t.g(uVar.f())) {
            return uVar;
        }
        return t.f45541h;
    }

    private static x0 b1(o1 o1Var, u0 u0Var, x0 x0Var) {
        g0 p10 = o1Var.p(x0Var.getType(), v1.IN_VARIANCE);
        if (p10 == null) {
            return null;
        }
        return new f0(u0Var, new c(u0Var, p10, ((wm.f) x0Var.getValue()).a(), x0Var.getValue()), x0Var.getAnnotations());
    }

    private static x0 c1(o1 o1Var, u0 u0Var, x0 x0Var) {
        g0 p10 = o1Var.p(x0Var.getType(), v1.IN_VARIANCE);
        if (p10 == null) {
            return null;
        }
        return new f0(u0Var, new d(u0Var, p10, x0Var.getValue()), x0Var.getAnnotations());
    }

    private static /* synthetic */ void f0(int i10) {
        String str;
        int i11;
        Throwable th2;
        if (!(i10 == 28 || i10 == 38 || i10 == 39 || i10 == 41 || i10 == 42)) {
            switch (i10) {
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        }
        str = "@NotNull method %s.%s must not return null";
        if (!(i10 == 28 || i10 == 38 || i10 == 39 || i10 == 41 || i10 == 42)) {
            switch (i10) {
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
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
            case 8:
                objArr[0] = "annotations";
                break;
            case 2:
            case 9:
                objArr[0] = "modality";
                break;
            case 3:
            case 10:
            case 20:
                objArr[0] = "visibility";
                break;
            case 4:
            case 11:
                objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
                break;
            case 5:
            case 12:
            case 35:
                objArr[0] = "kind";
                break;
            case 6:
            case 13:
            case 37:
                objArr[0] = "source";
                break;
            case 14:
                objArr[0] = "inType";
                break;
            case 15:
            case 17:
                objArr[0] = "outType";
                break;
            case 16:
            case 18:
                objArr[0] = "typeParameters";
                break;
            case 19:
                objArr[0] = "contextReceiverParameters";
                break;
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 28:
            case 38:
            case 39:
            case 41:
            case 42:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl";
                break;
            case 27:
                objArr[0] = "originalSubstitutor";
                break;
            case 29:
                objArr[0] = "copyConfiguration";
                break;
            case 30:
                objArr[0] = "substitutor";
                break;
            case 31:
                objArr[0] = "accessorDescriptor";
                break;
            case 32:
                objArr[0] = "newOwner";
                break;
            case 33:
                objArr[0] = "newModality";
                break;
            case 34:
                objArr[0] = "newVisibility";
                break;
            case 36:
                objArr[0] = "newName";
                break;
            case 40:
                objArr[0] = "overriddenDescriptors";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        if (i10 == 28) {
            objArr[1] = "getSourceToUseForCopy";
        } else if (i10 == 38) {
            objArr[1] = "getOriginal";
        } else if (i10 == 39) {
            objArr[1] = "getKind";
        } else if (i10 == 41) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i10 != 42) {
            switch (i10) {
                case 21:
                    objArr[1] = "getTypeParameters";
                    break;
                case 22:
                    objArr[1] = "getContextReceiverParameters";
                    break;
                case 23:
                    objArr[1] = "getReturnType";
                    break;
                case 24:
                    objArr[1] = "getModality";
                    break;
                case 25:
                    objArr[1] = "getVisibility";
                    break;
                case 26:
                    objArr[1] = "getAccessors";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl";
                    break;
            }
        } else {
            objArr[1] = "copy";
        }
        switch (i10) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
                objArr[2] = "create";
                break;
            case 14:
                objArr[2] = "setInType";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[2] = "setType";
                break;
            case 20:
                objArr[2] = "setVisibility";
                break;
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 28:
            case 38:
            case 39:
            case 41:
            case 42:
                break;
            case 27:
                objArr[2] = "substitute";
                break;
            case 29:
                objArr[2] = "doSubstitute";
                break;
            case 30:
            case 31:
                objArr[2] = "getSubstitutedInitialSignatureDescriptor";
                break;
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 40:
                objArr[2] = "setOverriddenDescriptors";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        if (!(i10 == 28 || i10 == 38 || i10 == 39 || i10 == 41 || i10 == 42)) {
            switch (i10) {
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                    break;
                default:
                    th2 = new IllegalArgumentException(format);
                    break;
            }
        }
        th2 = new IllegalStateException(format);
        throw th2;
    }

    public void B0(@NotNull Collection<? extends b> collection) {
        if (collection == null) {
            f0(40);
        }
        this.f46152k = collection;
    }

    public x0 I() {
        return this.f46162u;
    }

    public x0 L() {
        return this.f46163v;
    }

    @NotNull
    /* renamed from: L0 */
    public u0 w(m mVar, e0 e0Var, u uVar, b.a aVar, boolean z10) {
        u0 n10 = V0().u(mVar).t((b) null).s(e0Var).w(uVar).r(aVar).q(z10).n();
        if (n10 == null) {
            f0(42);
        }
        return n10;
    }

    public <R, D> R M(o<R, D> oVar, D d10) {
        return oVar.d(this, d10);
    }

    public w N() {
        return this.B;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public c0 N0(@NotNull m mVar, @NotNull e0 e0Var, @NotNull u uVar, u0 u0Var, @NotNull b.a aVar, @NotNull f fVar, @NotNull a1 a1Var) {
        if (mVar == null) {
            f0(32);
        }
        if (e0Var == null) {
            f0(33);
        }
        if (uVar == null) {
            f0(34);
        }
        if (aVar == null) {
            f0(35);
        }
        if (fVar == null) {
            f0(36);
        }
        if (a1Var == null) {
            f0(37);
        }
        return new c0(mVar, u0Var, getAnnotations(), e0Var, uVar, K(), fVar, aVar, a1Var, w0(), Z(), k0(), V(), isExternal(), z());
    }

    /* access modifiers changed from: protected */
    public u0 O0(@NotNull a aVar) {
        List<f1> list;
        x0 x0Var;
        x0 x0Var2;
        d0 d0Var;
        e0 e0Var;
        o oVar;
        Function0<j<rm.g<?>>> function0;
        g0 g0Var;
        if (aVar == null) {
            f0(29);
        }
        c0 N0 = N0(aVar.f46168a, aVar.f46169b, aVar.f46170c, aVar.f46171d, aVar.f46173f, aVar.f46178k, Q0(aVar.f46172e, aVar.f46171d));
        if (aVar.f46177j == null) {
            list = getTypeParameters();
        } else {
            list = aVar.f46177j;
        }
        ArrayList arrayList = new ArrayList(list.size());
        o1 b10 = kotlin.reflect.jvm.internal.impl.types.t.b(list, aVar.f46174g, N0, arrayList);
        g0 c10 = aVar.f46179l;
        g0 p10 = b10.p(c10, v1.OUT_VARIANCE);
        o oVar2 = null;
        if (p10 == null) {
            return null;
        }
        g0 p11 = b10.p(c10, v1.IN_VARIANCE);
        if (p11 != null) {
            N0.X0(p11);
        }
        x0 d10 = aVar.f46176i;
        if (d10 != null) {
            x0 c11 = d10.c(b10);
            if (c11 == null) {
                return null;
            }
            x0Var = c11;
        } else {
            x0Var = null;
        }
        x0 x0Var3 = this.f46163v;
        if (x0Var3 != null) {
            x0Var2 = c1(b10, N0, x0Var3);
        } else {
            x0Var2 = null;
        }
        ArrayList arrayList2 = new ArrayList();
        for (x0 b12 : this.f46161t) {
            x0 b13 = b1(b10, N0, b12);
            if (b13 != null) {
                arrayList2.add(b13);
            }
        }
        N0.Z0(p10, arrayList, x0Var, x0Var2, arrayList2);
        if (this.f46165x == null) {
            d0Var = null;
        } else {
            d0Var = new d0(N0, this.f46165x.getAnnotations(), aVar.f46169b, W0(this.f46165x.getVisibility(), aVar.f46173f), this.f46165x.E(), this.f46165x.isExternal(), this.f46165x.isInline(), aVar.f46173f, aVar.o(), a1.f45488a);
        }
        if (d0Var != null) {
            g0 returnType = this.f46165x.getReturnType();
            d0Var.L0(R0(b10, this.f46165x));
            if (returnType != null) {
                g0Var = b10.p(returnType, v1.OUT_VARIANCE);
            } else {
                g0Var = null;
            }
            d0Var.O0(g0Var);
        }
        if (this.f46166y == null) {
            e0Var = null;
        } else {
            e0Var = new e0(N0, this.f46166y.getAnnotations(), aVar.f46169b, W0(this.f46166y.getVisibility(), aVar.f46173f), this.f46166y.E(), this.f46166y.isExternal(), this.f46166y.isInline(), aVar.f46173f, aVar.p(), a1.f45488a);
        }
        if (e0Var != null) {
            List<j1> N02 = p.N0(e0Var, this.f46166y.h(), b10, false, false, (boolean[]) null);
            if (N02 == null) {
                N0.Y0(true);
                N02 = Collections.singletonList(e0.N0(e0Var, tm.c.j(aVar.f46168a).H(), this.f46166y.h().get(0).getAnnotations()));
            }
            if (N02.size() == 1) {
                e0Var.L0(R0(b10, this.f46166y));
                e0Var.P0(N02.get(0));
            } else {
                throw new IllegalStateException();
            }
        }
        w wVar = this.A;
        if (wVar == null) {
            oVar = null;
        } else {
            oVar = new o(wVar.getAnnotations(), N0);
        }
        w wVar2 = this.B;
        if (wVar2 != null) {
            oVar2 = new o(wVar2.getAnnotations(), N0);
        }
        N0.T0(d0Var, e0Var, oVar, oVar2);
        if (aVar.f46175h) {
            jn.g b11 = jn.g.b();
            for (u0 c12 : e()) {
                b11.add(c12.c(b10));
            }
            N0.B0(b11);
        }
        if (Z() && (function0 = this.f46256h) != null) {
            N0.I0(this.f46255g, function0);
        }
        return N0;
    }

    /* renamed from: P0 */
    public d0 d() {
        return this.f46165x;
    }

    public void S0(d0 d0Var, w0 w0Var) {
        T0(d0Var, w0Var, (w) null, (w) null);
    }

    public void T0(d0 d0Var, w0 w0Var, w wVar, w wVar2) {
        this.f46165x = d0Var;
        this.f46166y = w0Var;
        this.A = wVar;
        this.B = wVar2;
    }

    public boolean U0() {
        return this.f46167z;
    }

    public boolean V() {
        return this.f46158q;
    }

    @NotNull
    public a V0() {
        return new a();
    }

    public void X0(@NotNull g0 g0Var) {
        if (g0Var == null) {
            f0(14);
        }
    }

    public void Y0(boolean z10) {
        this.f46167z = z10;
    }

    public boolean Z() {
        return this.f46156o;
    }

    public void Z0(@NotNull g0 g0Var, @NotNull List<? extends f1> list, x0 x0Var, x0 x0Var2, @NotNull List<x0> list2) {
        if (g0Var == null) {
            f0(17);
        }
        if (list == null) {
            f0(18);
        }
        if (list2 == null) {
            f0(19);
        }
        H0(g0Var);
        this.f46164w = new ArrayList(list);
        this.f46163v = x0Var2;
        this.f46162u = x0Var;
        this.f46161t = list2;
    }

    public void a1(@NotNull u uVar) {
        if (uVar == null) {
            f0(20);
        }
        this.f46151j = uVar;
    }

    @NotNull
    public Collection<? extends u0> e() {
        Collection<? extends u0> collection = this.f46152k;
        if (collection == null) {
            collection = Collections.emptyList();
        }
        if (collection == null) {
            f0(41);
        }
        return collection;
    }

    public w0 g() {
        return this.f46166y;
    }

    @NotNull
    public b.a getKind() {
        b.a aVar = this.f46154m;
        if (aVar == null) {
            f0(39);
        }
        return aVar;
    }

    @NotNull
    public g0 getReturnType() {
        g0 type = getType();
        if (type == null) {
            f0(23);
        }
        return type;
    }

    @NotNull
    public List<f1> getTypeParameters() {
        List<f1> list = this.f46164w;
        if (list != null) {
            return list;
        }
        throw new IllegalStateException("typeParameters == null for " + toString());
    }

    @NotNull
    public u getVisibility() {
        u uVar = this.f46151j;
        if (uVar == null) {
            f0(25);
        }
        return uVar;
    }

    public boolean isExternal() {
        return this.f46159r;
    }

    public <V> V j0(a.C0841a<V> aVar) {
        return null;
    }

    public boolean k0() {
        return this.f46157p;
    }

    @NotNull
    public e0 q() {
        e0 e0Var = this.f46150i;
        if (e0Var == null) {
            f0(24);
        }
        return e0Var;
    }

    @NotNull
    public List<t0> t() {
        ArrayList arrayList = new ArrayList(2);
        d0 d0Var = this.f46165x;
        if (d0Var != null) {
            arrayList.add(d0Var);
        }
        w0 w0Var = this.f46166y;
        if (w0Var != null) {
            arrayList.add(w0Var);
        }
        return arrayList;
    }

    public w u0() {
        return this.A;
    }

    @NotNull
    public List<x0> v0() {
        List<x0> list = this.f46161t;
        if (list == null) {
            f0(22);
        }
        return list;
    }

    public boolean w0() {
        return this.f46155n;
    }

    public boolean z() {
        return this.f46160s;
    }

    public u0 c(@NotNull o1 o1Var) {
        if (o1Var == null) {
            f0(27);
        }
        if (o1Var.k()) {
            return this;
        }
        return V0().v(o1Var.j()).t(a()).n();
    }

    @NotNull
    public u0 a() {
        u0 u0Var = this.f46153l;
        u0 a10 = u0Var == this ? this : u0Var.a();
        if (a10 == null) {
            f0(38);
        }
        return a10;
    }
}
