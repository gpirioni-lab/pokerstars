package kotlin.reflect.jvm.internal;

import an.j;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import kl.f;
import kotlin.reflect.jvm.internal.KPropertyImpl;
import kotlin.reflect.jvm.internal.impl.types.r1;
import mm.i;
import org.jetbrains.annotations.NotNull;
import pl.m;
import pl.u0;
import pm.e;

public final class t {
    /* JADX WARNING: type inference failed for: r6v0, types: [kotlin.reflect.jvm.internal.KPropertyImpl$a, kotlin.reflect.jvm.internal.KPropertyImpl$a<?, ?>] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x004b  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0070  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0073  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0118  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final kl.e<?> b(kotlin.reflect.jvm.internal.KPropertyImpl.a<?, ?> r6, boolean r7) {
        /*
            kotlin.reflect.jvm.internal.o$a r0 = kotlin.reflect.jvm.internal.o.f43225a
            kotlin.text.Regex r0 = r0.a()
            kotlin.reflect.jvm.internal.KPropertyImpl r1 = r6.E()
            java.lang.String r1 = r1.J()
            boolean r0 = r0.g(r1)
            if (r0 == 0) goto L_0x0017
            kl.k r6 = kl.k.f42478a
            return r6
        L_0x0017:
            kotlin.reflect.jvm.internal.c0 r0 = kotlin.reflect.jvm.internal.c0.f42612a
            kotlin.reflect.jvm.internal.KPropertyImpl r1 = r6.E()
            pl.u0 r1 = r1.A()
            kotlin.reflect.jvm.internal.k r0 = r0.f(r1)
            boolean r1 = r0 instanceof kotlin.reflect.jvm.internal.k.c
            r2 = 0
            if (r1 == 0) goto L_0x0168
            kotlin.reflect.jvm.internal.k$c r0 = (kotlin.reflect.jvm.internal.k.c) r0
            lm.a$d r1 = r0.f()
            if (r7 == 0) goto L_0x003d
            boolean r3 = r1.B()
            if (r3 == 0) goto L_0x0048
            lm.a$c r1 = r1.w()
            goto L_0x0049
        L_0x003d:
            boolean r3 = r1.C()
            if (r3 == 0) goto L_0x0048
            lm.a$c r1 = r1.x()
            goto L_0x0049
        L_0x0048:
            r1 = r2
        L_0x0049:
            if (r1 == 0) goto L_0x0070
            kotlin.reflect.jvm.internal.KPropertyImpl r3 = r6.E()
            kotlin.reflect.jvm.internal.o r3 = r3.y()
            km.c r4 = r0.d()
            int r5 = r1.s()
            java.lang.String r4 = r4.getString(r5)
            km.c r0 = r0.d()
            int r1 = r1.r()
            java.lang.String r0 = r0.getString(r1)
            java.lang.reflect.Method r0 = r3.v(r4, r0)
            goto L_0x0071
        L_0x0070:
            r0 = r2
        L_0x0071:
            if (r0 != 0) goto L_0x0118
            kotlin.reflect.jvm.internal.KPropertyImpl r0 = r6.E()
            pl.u0 r0 = r0.A()
            boolean r0 = pm.g.e(r0)
            if (r0 == 0) goto L_0x00ed
            kotlin.reflect.jvm.internal.KPropertyImpl r0 = r6.E()
            pl.u0 r0 = r0.A()
            pl.u r0 = r0.getVisibility()
            pl.u r1 = pl.t.f45537d
            boolean r0 = kotlin.jvm.internal.Intrinsics.a(r0, r1)
            if (r0 == 0) goto L_0x00ed
            kotlin.reflect.jvm.internal.KPropertyImpl r7 = r6.E()
            pl.u0 r7 = r7.A()
            pl.m r7 = r7.b()
            java.lang.Class r7 = kl.i.i(r7)
            if (r7 == 0) goto L_0x00cd
            kotlin.reflect.jvm.internal.KPropertyImpl r0 = r6.E()
            pl.u0 r0 = r0.A()
            java.lang.reflect.Method r7 = kl.i.f(r7, r0)
            if (r7 == 0) goto L_0x00cd
            boolean r0 = r6.C()
            if (r0 == 0) goto L_0x00c6
            kl.j$a r0 = new kl.j$a
            java.lang.Object r1 = f(r6)
            r0.<init>(r7, r1)
            goto L_0x01a1
        L_0x00c6:
            kl.j$b r0 = new kl.j$b
            r0.<init>(r7)
            goto L_0x01a1
        L_0x00cd:
            kotlin.reflect.jvm.internal.x r7 = new kotlin.reflect.jvm.internal.x
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Underlying property of inline class "
            r0.append(r1)
            kotlin.reflect.jvm.internal.KPropertyImpl r6 = r6.E()
            r0.append(r6)
            java.lang.String r6 = " should have a field"
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            r7.<init>(r6)
            throw r7
        L_0x00ed:
            kotlin.reflect.jvm.internal.KPropertyImpl r0 = r6.E()
            java.lang.reflect.Field r0 = r0.I()
            if (r0 == 0) goto L_0x00fd
            kl.f r0 = c(r6, r7, r0)
            goto L_0x01a1
        L_0x00fd:
            kotlin.reflect.jvm.internal.x r7 = new kotlin.reflect.jvm.internal.x
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "No accessors or field is found for property "
            r0.append(r1)
            kotlin.reflect.jvm.internal.KPropertyImpl r6 = r6.E()
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            r7.<init>(r6)
            throw r7
        L_0x0118:
            int r7 = r0.getModifiers()
            boolean r7 = java.lang.reflect.Modifier.isStatic(r7)
            if (r7 != 0) goto L_0x013a
            boolean r7 = r6.C()
            if (r7 == 0) goto L_0x0132
            kl.f$h$a r7 = new kl.f$h$a
            java.lang.Object r1 = f(r6)
            r7.<init>(r0, r1)
            goto L_0x0137
        L_0x0132:
            kl.f$h$d r7 = new kl.f$h$d
            r7.<init>(r0)
        L_0x0137:
            r0 = r7
            goto L_0x01a1
        L_0x013a:
            boolean r7 = d(r6)
            if (r7 == 0) goto L_0x0152
            boolean r7 = r6.C()
            if (r7 == 0) goto L_0x014c
            kl.f$h$b r7 = new kl.f$h$b
            r7.<init>(r0)
            goto L_0x0137
        L_0x014c:
            kl.f$h$e r7 = new kl.f$h$e
            r7.<init>(r0)
            goto L_0x0137
        L_0x0152:
            boolean r7 = r6.C()
            if (r7 == 0) goto L_0x0162
            kl.f$h$c r7 = new kl.f$h$c
            java.lang.Object r1 = f(r6)
            r7.<init>(r0, r1)
            goto L_0x0137
        L_0x0162:
            kl.f$h$f r7 = new kl.f$h$f
            r7.<init>(r0)
            goto L_0x0137
        L_0x0168:
            boolean r1 = r0 instanceof kotlin.reflect.jvm.internal.k.a
            if (r1 == 0) goto L_0x0177
            kotlin.reflect.jvm.internal.k$a r0 = (kotlin.reflect.jvm.internal.k.a) r0
            java.lang.reflect.Field r0 = r0.b()
            kl.f r0 = c(r6, r7, r0)
            goto L_0x01a1
        L_0x0177:
            boolean r1 = r0 instanceof kotlin.reflect.jvm.internal.k.b
            if (r1 == 0) goto L_0x01c7
            if (r7 == 0) goto L_0x0184
            kotlin.reflect.jvm.internal.k$b r0 = (kotlin.reflect.jvm.internal.k.b) r0
            java.lang.reflect.Method r7 = r0.b()
            goto L_0x018c
        L_0x0184:
            kotlin.reflect.jvm.internal.k$b r0 = (kotlin.reflect.jvm.internal.k.b) r0
            java.lang.reflect.Method r7 = r0.c()
            if (r7 == 0) goto L_0x01ac
        L_0x018c:
            boolean r0 = r6.C()
            if (r0 == 0) goto L_0x019c
            kl.f$h$a r0 = new kl.f$h$a
            java.lang.Object r1 = f(r6)
            r0.<init>(r7, r1)
            goto L_0x01a1
        L_0x019c:
            kl.f$h$d r0 = new kl.f$h$d
            r0.<init>(r7)
        L_0x01a1:
            pl.t0 r6 = r6.D()
            r7 = 0
            r1 = 2
            kl.e r6 = kl.i.c(r0, r6, r7, r1, r2)
            return r6
        L_0x01ac:
            kotlin.reflect.jvm.internal.x r6 = new kotlin.reflect.jvm.internal.x
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r1 = "No source found for setter of Java method property: "
            r7.append(r1)
            java.lang.reflect.Method r0 = r0.b()
            r7.append(r0)
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        L_0x01c7:
            boolean r1 = r0 instanceof kotlin.reflect.jvm.internal.k.d
            if (r1 == 0) goto L_0x0245
            if (r7 == 0) goto L_0x01d4
            kotlin.reflect.jvm.internal.k$d r0 = (kotlin.reflect.jvm.internal.k.d) r0
            kotlin.reflect.jvm.internal.j$e r7 = r0.b()
            goto L_0x01dc
        L_0x01d4:
            kotlin.reflect.jvm.internal.k$d r0 = (kotlin.reflect.jvm.internal.k.d) r0
            kotlin.reflect.jvm.internal.j$e r7 = r0.c()
            if (r7 == 0) goto L_0x022a
        L_0x01dc:
            kotlin.reflect.jvm.internal.KPropertyImpl r0 = r6.E()
            kotlin.reflect.jvm.internal.o r0 = r0.y()
            java.lang.String r1 = r7.c()
            java.lang.String r7 = r7.b()
            java.lang.reflect.Method r7 = r0.v(r1, r7)
            if (r7 == 0) goto L_0x020f
            int r0 = r7.getModifiers()
            java.lang.reflect.Modifier.isStatic(r0)
            boolean r0 = r6.C()
            if (r0 == 0) goto L_0x0209
            kl.f$h$a r0 = new kl.f$h$a
            java.lang.Object r6 = f(r6)
            r0.<init>(r7, r6)
            goto L_0x020e
        L_0x0209:
            kl.f$h$d r0 = new kl.f$h$d
            r0.<init>(r7)
        L_0x020e:
            return r0
        L_0x020f:
            kotlin.reflect.jvm.internal.x r7 = new kotlin.reflect.jvm.internal.x
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "No accessor found for property "
            r0.append(r1)
            kotlin.reflect.jvm.internal.KPropertyImpl r6 = r6.E()
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            r7.<init>(r6)
            throw r7
        L_0x022a:
            kotlin.reflect.jvm.internal.x r7 = new kotlin.reflect.jvm.internal.x
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "No setter found for property "
            r0.append(r1)
            kotlin.reflect.jvm.internal.KPropertyImpl r6 = r6.E()
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            r7.<init>(r6)
            throw r7
        L_0x0245:
            sk.r r6 = new sk.r
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.t.b(kotlin.reflect.jvm.internal.KPropertyImpl$a, boolean):kl.e");
    }

    private static final f<Field> c(KPropertyImpl.a<?, ?> aVar, boolean z10, Field field) {
        f<Field> fVar;
        if (g(aVar.E().A()) || !Modifier.isStatic(field.getModifiers())) {
            if (z10) {
                if (!aVar.C()) {
                    return new f.C0774f.c(field);
                }
                fVar = new f.C0774f.a(field, f(aVar));
            } else if (aVar.C()) {
                fVar = new f.g.a(field, e(aVar), f(aVar));
            } else {
                fVar = new f.g.c(field, e(aVar));
            }
        } else if (d(aVar)) {
            if (z10) {
                if (aVar.C()) {
                    return new f.C0774f.b(field);
                }
                return new f.C0774f.d(field);
            } else if (aVar.C()) {
                fVar = new f.g.b(field, e(aVar));
            } else {
                fVar = new f.g.d(field, e(aVar));
            }
        } else if (z10) {
            return new f.C0774f.e(field);
        } else {
            fVar = new f.g.e(field, e(aVar));
        }
        return fVar;
    }

    private static final boolean d(KPropertyImpl.a<?, ?> aVar) {
        return aVar.E().A().getAnnotations().p(g0.j());
    }

    private static final boolean e(KPropertyImpl.a<?, ?> aVar) {
        return !r1.l(aVar.E().A().getType());
    }

    public static final Object f(@NotNull KPropertyImpl.a<?, ?> aVar) {
        return aVar.E().E();
    }

    private static final boolean g(u0 u0Var) {
        m b10 = u0Var.b();
        if (!e.x(b10)) {
            return false;
        }
        m b11 = b10.b();
        if ((e.C(b11) || e.t(b11)) && (!(u0Var instanceof j) || !i.f(((j) u0Var).d0()))) {
            return false;
        }
        return true;
    }
}
