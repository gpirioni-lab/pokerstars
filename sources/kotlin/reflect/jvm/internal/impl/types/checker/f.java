package kotlin.reflect.jvm.internal.impl.types.checker;

import dn.i;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.o;
import kotlin.reflect.jvm.internal.impl.types.a0;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.h;
import kotlin.reflect.jvm.internal.impl.types.h0;
import kotlin.reflect.jvm.internal.impl.types.o0;
import kotlin.reflect.jvm.internal.impl.types.t1;
import kotlin.reflect.jvm.internal.impl.types.u1;
import org.jetbrains.annotations.NotNull;
import sk.r;

public abstract class f extends h {

    public static final class a extends f {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f42953a = new a();

        private a() {
        }
    }

    /* synthetic */ class b extends o implements Function1<i, u1> {
        b(Object obj) {
            super(1, obj);
        }

        @NotNull
        public final String getName() {
            return "prepareType";
        }

        @NotNull
        public final kotlin.reflect.f getOwner() {
            return n0.b(f.class);
        }

        @NotNull
        public final String getSignature() {
            return "prepareType(Lorg/jetbrains/kotlin/types/model/KotlinTypeMarker;)Lorg/jetbrains/kotlin/types/UnwrappedType;";
        }

        @NotNull
        /* renamed from: j */
        public final u1 invoke(@NotNull i iVar) {
            return ((f) this.receiver).a(iVar);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v0, resolved type: kotlin.reflect.jvm.internal.impl.types.u1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: kotlin.reflect.jvm.internal.impl.types.f0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: kotlin.reflect.jvm.internal.impl.types.g0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: kotlin.reflect.jvm.internal.impl.types.f0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: kotlin.reflect.jvm.internal.impl.types.f0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v2, resolved type: kotlin.reflect.jvm.internal.impl.types.g0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v5, resolved type: kotlin.reflect.jvm.internal.impl.types.u1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v7, resolved type: kotlin.reflect.jvm.internal.impl.types.g0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v8, resolved type: kotlin.reflect.jvm.internal.impl.types.g0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v9, resolved type: kotlin.reflect.jvm.internal.impl.types.u1} */
    /* JADX WARNING: type inference failed for: r5v3, types: [kotlin.reflect.jvm.internal.impl.types.f0] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final kotlin.reflect.jvm.internal.impl.types.o0 c(kotlin.reflect.jvm.internal.impl.types.o0 r17) {
        /*
            r16 = this;
            kotlin.reflect.jvm.internal.impl.types.f1 r0 = r17.K0()
            boolean r1 = r0 instanceof qm.c
            r2 = 1
            r3 = 0
            r4 = 10
            r5 = 0
            if (r1 == 0) goto L_0x0082
            qm.c r0 = (qm.c) r0
            kotlin.reflect.jvm.internal.impl.types.j1 r1 = r0.getProjection()
            kotlin.reflect.jvm.internal.impl.types.v1 r6 = r1.b()
            kotlin.reflect.jvm.internal.impl.types.v1 r7 = kotlin.reflect.jvm.internal.impl.types.v1.IN_VARIANCE
            if (r6 != r7) goto L_0x001c
            goto L_0x001d
        L_0x001c:
            r2 = 0
        L_0x001d:
            if (r2 == 0) goto L_0x0020
            goto L_0x0021
        L_0x0020:
            r1 = r5
        L_0x0021:
            if (r1 == 0) goto L_0x002d
            kotlin.reflect.jvm.internal.impl.types.g0 r1 = r1.getType()
            if (r1 == 0) goto L_0x002d
            kotlin.reflect.jvm.internal.impl.types.u1 r5 = r1.N0()
        L_0x002d:
            r9 = r5
            kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedTypeConstructor r1 = r0.c()
            if (r1 != 0) goto L_0x0069
            kotlin.reflect.jvm.internal.impl.types.j1 r11 = r0.getProjection()
            java.util.Collection r1 = r0.i()
            java.util.ArrayList r12 = new java.util.ArrayList
            int r2 = kotlin.collections.s.u(r1, r4)
            r12.<init>(r2)
            java.util.Iterator r1 = r1.iterator()
        L_0x0049:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x005d
            java.lang.Object r2 = r1.next()
            kotlin.reflect.jvm.internal.impl.types.g0 r2 = (kotlin.reflect.jvm.internal.impl.types.g0) r2
            kotlin.reflect.jvm.internal.impl.types.u1 r2 = r2.N0()
            r12.add(r2)
            goto L_0x0049
        L_0x005d:
            r13 = 0
            r14 = 4
            r15 = 0
            kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedTypeConstructor r1 = new kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedTypeConstructor
            r10 = r1
            r10.<init>(r11, r12, r13, r14, r15)
            r0.e(r1)
        L_0x0069:
            kotlin.reflect.jvm.internal.impl.types.checker.i r1 = new kotlin.reflect.jvm.internal.impl.types.checker.i
            dn.b r7 = dn.b.FOR_SUBTYPING
            kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedTypeConstructor r8 = r0.c()
            kotlin.reflect.jvm.internal.impl.types.b1 r10 = r17.J0()
            boolean r11 = r17.L0()
            r12 = 0
            r13 = 32
            r14 = 0
            r6 = r1
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14)
            return r1
        L_0x0082:
            boolean r1 = r0 instanceof rm.p
            if (r1 == 0) goto L_0x00c7
            rm.p r0 = (rm.p) r0
            java.util.Collection r0 = r0.i()
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = kotlin.collections.s.u(r0, r4)
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
        L_0x0099:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x00b1
            java.lang.Object r2 = r0.next()
            kotlin.reflect.jvm.internal.impl.types.g0 r2 = (kotlin.reflect.jvm.internal.impl.types.g0) r2
            boolean r4 = r17.L0()
            kotlin.reflect.jvm.internal.impl.types.g0 r2 = kotlin.reflect.jvm.internal.impl.types.r1.p(r2, r4)
            r1.add(r2)
            goto L_0x0099
        L_0x00b1:
            kotlin.reflect.jvm.internal.impl.types.f0 r0 = new kotlin.reflect.jvm.internal.impl.types.f0
            r0.<init>(r1)
            kotlin.reflect.jvm.internal.impl.types.b1 r1 = r17.J0()
            java.util.List r2 = kotlin.collections.r.j()
            kotlin.reflect.jvm.internal.impl.resolve.scopes.h r4 = r17.m()
            kotlin.reflect.jvm.internal.impl.types.o0 r0 = kotlin.reflect.jvm.internal.impl.types.h0.k(r1, r0, r2, r3, r4)
            return r0
        L_0x00c7:
            boolean r1 = r0 instanceof kotlin.reflect.jvm.internal.impl.types.f0
            if (r1 == 0) goto L_0x0118
            boolean r1 = r17.L0()
            if (r1 == 0) goto L_0x0118
            kotlin.reflect.jvm.internal.impl.types.f0 r0 = (kotlin.reflect.jvm.internal.impl.types.f0) r0
            java.util.Collection r1 = r0.i()
            java.util.ArrayList r6 = new java.util.ArrayList
            int r4 = kotlin.collections.s.u(r1, r4)
            r6.<init>(r4)
            java.util.Iterator r1 = r1.iterator()
        L_0x00e4:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L_0x00f9
            java.lang.Object r3 = r1.next()
            kotlin.reflect.jvm.internal.impl.types.g0 r3 = (kotlin.reflect.jvm.internal.impl.types.g0) r3
            kotlin.reflect.jvm.internal.impl.types.g0 r3 = en.a.w(r3)
            r6.add(r3)
            r3 = 1
            goto L_0x00e4
        L_0x00f9:
            if (r3 != 0) goto L_0x00fc
            goto L_0x010f
        L_0x00fc:
            kotlin.reflect.jvm.internal.impl.types.g0 r1 = r0.d()
            if (r1 == 0) goto L_0x0106
            kotlin.reflect.jvm.internal.impl.types.g0 r5 = en.a.w(r1)
        L_0x0106:
            kotlin.reflect.jvm.internal.impl.types.f0 r1 = new kotlin.reflect.jvm.internal.impl.types.f0
            r1.<init>(r6)
            kotlin.reflect.jvm.internal.impl.types.f0 r5 = r1.h(r5)
        L_0x010f:
            if (r5 != 0) goto L_0x0112
            goto L_0x0113
        L_0x0112:
            r0 = r5
        L_0x0113:
            kotlin.reflect.jvm.internal.impl.types.o0 r0 = r0.c()
            return r0
        L_0x0118:
            return r17
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.types.checker.f.c(kotlin.reflect.jvm.internal.impl.types.o0):kotlin.reflect.jvm.internal.impl.types.o0");
    }

    @NotNull
    /* renamed from: b */
    public u1 a(@NotNull i iVar) {
        u1 u1Var;
        if (iVar instanceof g0) {
            u1 N0 = ((g0) iVar).N0();
            if (N0 instanceof o0) {
                u1Var = c((o0) N0);
            } else if (N0 instanceof a0) {
                a0 a0Var = (a0) N0;
                o0 c10 = c(a0Var.S0());
                o0 c11 = c(a0Var.T0());
                if (c10 == a0Var.S0() && c11 == a0Var.T0()) {
                    u1Var = N0;
                } else {
                    u1Var = h0.d(c10, c11);
                }
            } else {
                throw new r();
            }
            return t1.c(u1Var, N0, new b(this));
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }
}
