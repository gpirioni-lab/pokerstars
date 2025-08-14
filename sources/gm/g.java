package gm;

import am.j;
import bn.f;
import dm.b;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mm.e;
import ol.f;
import ol.i;
import org.jetbrains.annotations.NotNull;
import pl.k0;
import rl.x;
import um.c;
import xl.p;
import ym.k;
import ym.l;
import ym.q;

public final class g {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f41669b = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final k f41670a;

    public static final class a {

        /* renamed from: gm.g$a$a  reason: collision with other inner class name */
        public static final class C0753a {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            private final g f41671a;
            @NotNull

            /* renamed from: b  reason: collision with root package name */
            private final i f41672b;

            public C0753a(@NotNull g gVar, @NotNull i iVar) {
                this.f41671a = gVar;
                this.f41672b = iVar;
            }

            @NotNull
            public final g a() {
                return this.f41671a;
            }

            @NotNull
            public final i b() {
                return this.f41672b;
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final C0753a a(@NotNull q qVar, @NotNull q qVar2, @NotNull p pVar, @NotNull String str, @NotNull q qVar3, @NotNull b bVar) {
            f fVar = new f("DeserializationComponentsForJava.ModuleData");
            ol.f fVar2 = new ol.f(fVar, f.a.FROM_DEPENDENCIES);
            bn.f fVar3 = fVar;
            x xVar = new x(nm.f.p('<' + str + '>'), fVar3, fVar2, (om.a) null, (Map) null, (nm.f) null, 56, (DefaultConstructorMarker) null);
            fVar2.E0(xVar);
            fVar2.J0(xVar, true);
            i iVar = new i();
            j jVar = new j();
            k0 k0Var = new k0(fVar, xVar);
            q qVar4 = qVar;
            q qVar5 = qVar3;
            k0 k0Var2 = k0Var;
            j jVar2 = jVar;
            i iVar2 = iVar;
            am.f c10 = h.c(pVar, xVar, fVar3, k0Var, qVar4, iVar, qVar5, bVar, jVar, (y) null, 512, (Object) null);
            bn.f fVar4 = fVar;
            g a10 = h.a(xVar, fVar4, k0Var2, c10, qVar4, iVar2, qVar5, e.f43998i);
            i iVar3 = iVar2;
            iVar3.m(a10);
            c cVar = new c(c10, yl.g.f46928a);
            jVar2.c(cVar);
            i I0 = fVar2.I0();
            i I02 = fVar2.I0();
            l.a aVar = l.a.f47009a;
            kotlin.reflect.jvm.internal.impl.types.checker.l a11 = kotlin.reflect.jvm.internal.impl.types.checker.k.f42962b.a();
            vm.b bVar2 = new vm.b(fVar, r.j());
            ol.j jVar3 = new ol.j(fVar4, qVar2, xVar, k0Var2, I0, I02, aVar, a11, bVar2);
            xVar.W0(xVar);
            List m10 = r.m(cVar.a(), jVar3);
            xVar.Q0(new rl.i(m10, "CompositeProvider@RuntimeModuleData for " + xVar));
            return new C0753a(a10, iVar3);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x001b, code lost:
        r1 = r0.I0();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public g(@org.jetbrains.annotations.NotNull bn.n r26, @org.jetbrains.annotations.NotNull pl.h0 r27, @org.jetbrains.annotations.NotNull ym.l r28, @org.jetbrains.annotations.NotNull gm.j r29, @org.jetbrains.annotations.NotNull gm.d r30, @org.jetbrains.annotations.NotNull am.f r31, @org.jetbrains.annotations.NotNull pl.k0 r32, @org.jetbrains.annotations.NotNull ym.q r33, @org.jetbrains.annotations.NotNull wl.c r34, @org.jetbrains.annotations.NotNull ym.j r35, @org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.types.checker.k r36, @org.jetbrains.annotations.NotNull cn.a r37) {
        /*
            r25 = this;
            r25.<init>()
            ml.h r0 = r27.l()
            boolean r1 = r0 instanceof ol.f
            if (r1 == 0) goto L_0x000e
            ol.f r0 = (ol.f) r0
            goto L_0x000f
        L_0x000e:
            r0 = 0
        L_0x000f:
            ym.k r15 = new ym.k
            ym.u$a r8 = ym.u.a.f47037a
            gm.k r11 = gm.k.f41683a
            java.util.List r12 = kotlin.collections.r.j()
            if (r0 == 0) goto L_0x0022
            ol.i r1 = r0.I0()
            if (r1 == 0) goto L_0x0022
            goto L_0x0024
        L_0x0022:
            ql.a$a r1 = ql.a.C0850a.f45825a
        L_0x0024:
            r16 = r1
            if (r0 == 0) goto L_0x002f
            ol.i r0 = r0.I0()
            if (r0 == 0) goto L_0x002f
            goto L_0x0031
        L_0x002f:
            ql.c$b r0 = ql.c.b.f45827a
        L_0x0031:
            mm.i r1 = mm.i.f44011a
            kotlin.reflect.jvm.internal.impl.protobuf.g r17 = r1.a()
            vm.b r1 = new vm.b
            r19 = r1
            java.util.List r2 = kotlin.collections.r.j()
            r3 = r26
            r1.<init>(r3, r2)
            r20 = 0
            java.util.List r21 = r37.a()
            r22 = 262144(0x40000, float:3.67342E-40)
            r23 = 0
            r1 = r15
            r2 = r26
            r3 = r27
            r4 = r28
            r5 = r29
            r6 = r30
            r7 = r31
            r9 = r33
            r10 = r34
            r13 = r32
            r14 = r35
            r24 = r15
            r15 = r16
            r16 = r0
            r18 = r36
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            r0 = r25
            r1 = r24
            r0.f41670a = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: gm.g.<init>(bn.n, pl.h0, ym.l, gm.j, gm.d, am.f, pl.k0, ym.q, wl.c, ym.j, kotlin.reflect.jvm.internal.impl.types.checker.k, cn.a):void");
    }

    @NotNull
    public final k a() {
        return this.f41670a;
    }
}
