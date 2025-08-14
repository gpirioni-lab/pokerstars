package zm;

import nm.c;
import org.jetbrains.annotations.NotNull;

public final class a extends xm.a {
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    public static final a f47130r = new a();

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private a() {
        /*
            r18 = this;
            r0 = r18
            kotlin.reflect.jvm.internal.impl.protobuf.g r2 = kotlin.reflect.jvm.internal.impl.protobuf.g.d()
            r1 = r2
            jm.b.a(r2)
            kotlin.reflect.jvm.internal.impl.protobuf.i$f<im.l, java.lang.Integer> r2 = jm.b.f42387a
            kotlin.reflect.jvm.internal.impl.protobuf.i$f<im.d, java.util.List<im.b>> r3 = jm.b.f42389c
            kotlin.reflect.jvm.internal.impl.protobuf.i$f<im.c, java.util.List<im.b>> r4 = jm.b.f42388b
            kotlin.reflect.jvm.internal.impl.protobuf.i$f<im.i, java.util.List<im.b>> r5 = jm.b.f42390d
            kotlin.reflect.jvm.internal.impl.protobuf.i$f<im.n, java.util.List<im.b>> r7 = jm.b.f42391e
            kotlin.reflect.jvm.internal.impl.protobuf.i$f<im.n, java.util.List<im.b>> r8 = jm.b.f42392f
            kotlin.reflect.jvm.internal.impl.protobuf.i$f<im.n, java.util.List<im.b>> r9 = jm.b.f42393g
            kotlin.reflect.jvm.internal.impl.protobuf.i$f<im.g, java.util.List<im.b>> r13 = jm.b.f42395i
            kotlin.reflect.jvm.internal.impl.protobuf.i$f<im.n, im.b$b$c> r14 = jm.b.f42394h
            kotlin.reflect.jvm.internal.impl.protobuf.i$f<im.u, java.util.List<im.b>> r15 = jm.b.f42396j
            kotlin.reflect.jvm.internal.impl.protobuf.i$f<im.q, java.util.List<im.b>> r16 = jm.b.f42397k
            kotlin.reflect.jvm.internal.impl.protobuf.i$f<im.s, java.util.List<im.b>> r17 = jm.b.f42398l
            r6 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: zm.a.<init>():void");
    }

    private final String s(c cVar) {
        return cVar.d() ? "default-package" : cVar.g().c();
    }

    @NotNull
    public final String q(@NotNull c cVar) {
        return s(cVar) + ".kotlin_builtins";
    }

    @NotNull
    public final String r(@NotNull c cVar) {
        return r.K(cVar.b(), '.', '/', false, 4, (Object) null) + '/' + q(cVar);
    }
}
