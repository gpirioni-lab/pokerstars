package com.plaid.internal;

import id.n0;
import java.lang.Thread;
import org.jetbrains.annotations.NotNull;

public final class zb {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final v3 f23691a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final c4 f23692b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final t3 f23693c;

    public zb(@NotNull v3 v3Var, @NotNull c4 c4Var, @NotNull t3 t3Var) {
        this.f23691a = v3Var;
        this.f23692b = c4Var;
        this.f23693c = t3Var;
    }

    public final void a() {
        Thread.setDefaultUncaughtExceptionHandler(new n0(this, Thread.getDefaultUncaughtExceptionHandler()));
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x004e A[SYNTHETIC, Splitter:B:13:0x004e] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x006d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void a(com.plaid.internal.zb r10, java.lang.Thread.UncaughtExceptionHandler r11, java.lang.Thread r12, java.lang.Throwable r13) {
        /*
            r10.getClass()
            java.lang.Throwable r0 = r13.getCause()
            java.lang.String r1 = "com.plaid"
            r2 = 2
            r3 = 1
            r4 = 0
            r5 = 0
            if (r0 != 0) goto L_0x0010
            goto L_0x002d
        L_0x0010:
            java.lang.StackTraceElement[] r0 = r0.getStackTrace()
            int r6 = r0.length
            r7 = 0
        L_0x0016:
            if (r7 >= r6) goto L_0x002d
            r8 = r0[r7]
            int r7 = r7 + 1
            java.lang.String r8 = r8.getClassName()
            java.util.Locale r9 = java.util.Locale.US
            java.lang.String r8 = r8.toLowerCase(r9)
            boolean r8 = kotlin.text.s.W(r8, r1, r5, r2, r4)
            if (r8 == 0) goto L_0x0016
            goto L_0x0049
        L_0x002d:
            java.lang.StackTraceElement[] r0 = r13.getStackTrace()
            int r6 = r0.length
            r7 = 0
        L_0x0033:
            if (r7 >= r6) goto L_0x004b
            r8 = r0[r7]
            int r7 = r7 + 1
            java.lang.String r8 = r8.getClassName()
            java.util.Locale r9 = java.util.Locale.US
            java.lang.String r8 = r8.toLowerCase(r9)
            boolean r8 = kotlin.text.s.W(r8, r1, r5, r2, r4)
            if (r8 == 0) goto L_0x0033
        L_0x0049:
            r0 = 1
            goto L_0x004c
        L_0x004b:
            r0 = 0
        L_0x004c:
            if (r0 == 0) goto L_0x006d
            com.plaid.internal.yb r0 = new com.plaid.internal.yb     // Catch:{ Exception -> 0x0063 }
            r0.<init>(r10, r13, r4)     // Catch:{ Exception -> 0x0063 }
            java.lang.Object unused = ln.j.b(r4, r0, r3, r4)     // Catch:{ Exception -> 0x0063 }
            com.plaid.internal.t3 r0 = r10.f23693c     // Catch:{ Exception -> 0x0063 }
            boolean r0 = r0.a(r13)     // Catch:{ Exception -> 0x0063 }
            if (r0 == 0) goto L_0x005f
            goto L_0x0070
        L_0x005f:
            r10.a(r11, r12, r13)     // Catch:{ Exception -> 0x0063 }
            goto L_0x0070
        L_0x0063:
            r0 = move-exception
            com.plaid.internal.xd$a r1 = com.plaid.internal.xd.f23627a
            com.plaid.internal.xd.a.a((com.plaid.internal.xd.a) r1, (java.lang.Throwable) r0, (boolean) r5, (int) r2)
            r10.a(r11, r12, r13)
            goto L_0x0070
        L_0x006d:
            r10.a(r11, r12, r13)
        L_0x0070:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.zb.a(com.plaid.internal.zb, java.lang.Thread$UncaughtExceptionHandler, java.lang.Thread, java.lang.Throwable):void");
    }

    public final void a(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, Thread thread, Throwable th2) {
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th2);
        } else {
            System.exit(2);
            throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
        }
    }
}
