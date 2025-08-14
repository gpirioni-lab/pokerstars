package yl;

import bn.i;
import bn.m;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.c;
import kotlin.reflect.jvm.internal.impl.types.o0;
import kotlin.reflect.l;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.a1;
import zl.g;

public class b implements c, g {

    /* renamed from: f  reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f46907f = {n0.j(new e0(n0.b(b.class), SessionDescription.ATTR_TYPE, "getType()Lorg/jetbrains/kotlin/types/SimpleType;"))};
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final nm.c f46908a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final a1 f46909b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final i f46910c;

    /* renamed from: d  reason: collision with root package name */
    private final em.b f46911d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f46912e;

    static final class a extends t implements Function0<o0> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ am.g f46913l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ b f46914m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(am.g gVar, b bVar) {
            super(0);
            this.f46913l = gVar;
            this.f46914m = bVar;
        }

        @NotNull
        /* renamed from: b */
        public final o0 invoke() {
            return this.f46913l.d().l().o(this.f46914m.f()).n();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0007, code lost:
        r4 = r2.a().t().a(r3);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public b(@org.jetbrains.annotations.NotNull am.g r2, em.a r3, @org.jetbrains.annotations.NotNull nm.c r4) {
        /*
            r1 = this;
            r1.<init>()
            r1.f46908a = r4
            if (r3 == 0) goto L_0x0016
            am.b r4 = r2.a()
            dm.b r4 = r4.t()
            dm.a r4 = r4.a(r3)
            if (r4 == 0) goto L_0x0016
            goto L_0x0018
        L_0x0016:
            pl.a1 r4 = pl.a1.f45488a
        L_0x0018:
            r1.f46909b = r4
            bn.n r4 = r2.e()
            yl.b$a r0 = new yl.b$a
            r0.<init>(r2, r1)
            bn.i r2 = r4.c(r0)
            r1.f46910c = r2
            if (r3 == 0) goto L_0x0038
            java.util.Collection r2 = r3.e()
            if (r2 == 0) goto L_0x0038
            java.lang.Object r2 = kotlin.collections.z.i0(r2)
            em.b r2 = (em.b) r2
            goto L_0x0039
        L_0x0038:
            r2 = 0
        L_0x0039:
            r1.f46911d = r2
            r2 = 1
            r4 = 0
            if (r3 == 0) goto L_0x0046
            boolean r3 = r3.k()
            if (r3 != r2) goto L_0x0046
            goto L_0x0047
        L_0x0046:
            r2 = 0
        L_0x0047:
            r1.f46912e = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: yl.b.<init>(am.g, em.a, nm.c):void");
    }

    @NotNull
    public Map<f, rm.g<?>> a() {
        return n0.i();
    }

    /* access modifiers changed from: protected */
    public final em.b b() {
        return this.f46911d;
    }

    @NotNull
    /* renamed from: c */
    public o0 getType() {
        return (o0) m.a(this.f46910c, this, f46907f[0]);
    }

    @NotNull
    public nm.c f() {
        return this.f46908a;
    }

    @NotNull
    public a1 getSource() {
        return this.f46909b;
    }

    public boolean k() {
        return this.f46912e;
    }
}
