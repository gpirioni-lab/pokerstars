package qn;

import org.jetbrains.annotations.NotNull;

public final class d {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final h0 f45842a = new h0("CLOSED");

    @NotNull
    public static final <N extends e<N>> N b(@NotNull N n10) {
        while (true) {
            N a10 = n10.f();
            if (a10 == f45842a) {
                return n10;
            }
            N n11 = (e) a10;
            if (n11 != null) {
                n10 = n11;
            } else if (n10.j()) {
                return n10;
            }
        }
    }

    /* JADX WARNING: type inference failed for: r7v0, types: [kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2<? super java.lang.Long, ? super S, ? extends S>] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final <S extends qn.e0<S>> java.lang.Object c(@org.jetbrains.annotations.NotNull S r4, long r5, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super java.lang.Long, ? super S, ? extends S> r7) {
        /*
        L_0x0000:
            long r0 = r4.f45847c
            int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r2 < 0) goto L_0x0012
            boolean r0 = r4.h()
            if (r0 == 0) goto L_0x000d
            goto L_0x0012
        L_0x000d:
            java.lang.Object r4 = qn.f0.a(r4)
            return r4
        L_0x0012:
            java.lang.Object r0 = r4.f()
            qn.h0 r1 = f45842a
            if (r0 != r1) goto L_0x0023
            qn.h0 r4 = f45842a
            java.lang.Object r4 = qn.f0.a(r4)
            return r4
        L_0x0023:
            qn.e r0 = (qn.e) r0
            qn.e0 r0 = (qn.e0) r0
            if (r0 == 0) goto L_0x002b
        L_0x0029:
            r4 = r0
            goto L_0x0000
        L_0x002b:
            long r0 = r4.f45847c
            r2 = 1
            long r0 = r0 + r2
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.Object r0 = r7.invoke(r0, r4)
            qn.e0 r0 = (qn.e0) r0
            boolean r1 = r4.l(r0)
            if (r1 == 0) goto L_0x0000
            boolean r1 = r4.h()
            if (r1 == 0) goto L_0x0029
            r4.k()
            goto L_0x0029
        */
        throw new UnsupportedOperationException("Method not decompiled: qn.d.c(qn.e0, long, kotlin.jvm.functions.Function2):java.lang.Object");
    }
}
