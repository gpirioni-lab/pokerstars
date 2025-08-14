package com.sumsub.sentry;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J \u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00052\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u0002J,\u0010\u0006\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0016\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00052\u0006\u0010\b\u001a\u00020\u0007J\u0016\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0006\u0010\b\u001a\u00020\u0007R\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/sumsub/sentry/b0;", "", "Ljava/util/Deque;", "Lcom/sumsub/sentry/a0;", "exceptions", "", "a", "", "throwable", "Lcom/sumsub/sentry/o;", "exceptionMechanism", "Ljava/lang/Thread;", "thread", "", "snapshot", "b", "Lcom/sumsub/sentry/j0;", "Lcom/sumsub/sentry/j0;", "sentryStackTraceFactory", "<init>", "(Lcom/sumsub/sentry/j0;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class b0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final j0 f32781a;

    public b0(@NotNull j0 j0Var) {
        Objects.requireNonNull(j0Var, "The SentryStackTraceFactory is required.");
        this.f32781a = j0Var;
    }

    private final List<a0> a(Deque<a0> deque) {
        return new ArrayList(deque);
    }

    @NotNull
    public final List<a0> b(@NotNull Throwable th2) {
        return a(a(th2));
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0075  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final com.sumsub.sentry.a0 a(java.lang.Throwable r14, com.sumsub.sentry.o r15, java.lang.Thread r16, boolean r17) {
        /*
            r13 = this;
            java.lang.Class r0 = r14.getClass()
            java.lang.Package r0 = r0.getPackage()
            java.lang.Class r1 = r14.getClass()
            java.lang.String r2 = r1.getName()
            java.lang.String r1 = r14.getMessage()
            if (r0 == 0) goto L_0x0034
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = r0.getName()
            r3.append(r4)
            r4 = 46
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r5 = 0
            r6 = 4
            r7 = 0
            java.lang.String r4 = ""
            java.lang.String r2 = kotlin.text.r.L(r2, r3, r4, r5, r6, r7)
        L_0x0034:
            r4 = r2
            r2 = 0
            if (r0 == 0) goto L_0x003f
            java.lang.String r0 = r0.getName()
            r6 = r0
            r0 = r13
            goto L_0x0041
        L_0x003f:
            r0 = r13
            r6 = r2
        L_0x0041:
            com.sumsub.sentry.j0 r3 = r0.f32781a
            java.lang.StackTraceElement[] r5 = r14.getStackTrace()
            java.util.List r8 = r3.a((java.lang.StackTraceElement[]) r5)
            if (r8 == 0) goto L_0x0072
            boolean r3 = r8.isEmpty()
            r3 = r3 ^ 1
            if (r3 == 0) goto L_0x0057
            r3 = r8
            goto L_0x0058
        L_0x0057:
            r3 = r2
        L_0x0058:
            if (r3 == 0) goto L_0x0072
            r9 = 0
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r17)
            boolean r5 = r3.booleanValue()
            if (r5 == 0) goto L_0x0067
            r10 = r3
            goto L_0x0068
        L_0x0067:
            r10 = r2
        L_0x0068:
            com.sumsub.sentry.i0 r3 = new com.sumsub.sentry.i0
            r11 = 2
            r12 = 0
            r7 = r3
            r7.<init>((java.util.List) r8, (java.util.Map) r9, (java.lang.Boolean) r10, (int) r11, (kotlin.jvm.internal.DefaultConstructorMarker) r12)
            r8 = r3
            goto L_0x0073
        L_0x0072:
            r8 = r2
        L_0x0073:
            if (r16 == 0) goto L_0x007d
            long r2 = r16.getId()
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
        L_0x007d:
            r7 = r2
            com.sumsub.sentry.a0 r2 = new com.sumsub.sentry.a0
            r3 = r2
            r5 = r1
            r9 = r15
            r3.<init>(r4, r5, r6, r7, r8, r9)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sentry.b0.a(java.lang.Throwable, com.sumsub.sentry.o, java.lang.Thread, boolean):com.sumsub.sentry.a0");
    }

    @NotNull
    public final Deque<a0> a(@NotNull Throwable th2) {
        Thread thread;
        boolean z10;
        o oVar;
        ArrayDeque arrayDeque = new ArrayDeque();
        HashSet hashSet = new HashSet();
        while (th2 != null && hashSet.add(th2)) {
            if (th2 instanceof i) {
                i iVar = (i) th2;
                oVar = iVar.a();
                Throwable c10 = iVar.c();
                thread = iVar.b();
                Throwable th3 = c10;
                z10 = iVar.d();
                th2 = th3;
            } else {
                thread = Thread.currentThread();
                oVar = null;
                z10 = false;
            }
            arrayDeque.addFirst(a(th2, oVar, thread, z10));
            th2 = th2.getCause();
        }
        return arrayDeque;
    }
}
