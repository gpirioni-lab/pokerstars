package com.plaid.internal;

import com.plaid.internal.core.crashreporting.internal.models.Crash;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.m0;
import org.jetbrains.annotations.NotNull;

@f(c = "com.plaid.internal.core.crashreporting.internal.CrashStorage$getCrashes$2", f = "CrashStorage.kt", l = {36, 38}, m = "invokeSuspend")
public final class y3 extends l implements Function2<m0, d<? super List<? extends Crash>>, Object> {

    /* renamed from: a  reason: collision with root package name */
    public Object f23644a;

    /* renamed from: b  reason: collision with root package name */
    public Object f23645b;

    /* renamed from: c  reason: collision with root package name */
    public Object f23646c;

    /* renamed from: d  reason: collision with root package name */
    public int f23647d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ w3 f23648e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public y3(w3 w3Var, d<? super y3> dVar) {
        super(2, dVar);
        this.f23648e = w3Var;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        return new y3(this.f23648e, dVar);
    }

    public Object invoke(Object obj, Object obj2) {
        m0 m0Var = (m0) obj;
        return new y3(this.f23648e, (d) obj2).invokeSuspend(Unit.f39065a);
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x005d  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00a0  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = vk.d.f()
            int r1 = r9.f23647d
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L_0x0037
            if (r1 == r3) goto L_0x0033
            if (r1 != r2) goto L_0x002b
            java.lang.Object r1 = r9.f23646c
            java.util.Iterator r1 = (java.util.Iterator) r1
            java.lang.Object r4 = r9.f23645b
            java.util.Collection r4 = (java.util.Collection) r4
            java.lang.Object r5 = r9.f23644a
            com.plaid.internal.w3 r5 = (com.plaid.internal.w3) r5
            sk.u.b(r10)     // Catch:{ all -> 0x0023 }
            r6 = r5
            r5 = r4
            r4 = r1
            r1 = r0
            r0 = r9
            goto L_0x007b
        L_0x0023:
            r10 = move-exception
            r6 = r5
            r5 = r4
            r4 = r1
            r1 = r0
            r0 = r9
            goto L_0x0088
        L_0x002b:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L_0x0033:
            sk.u.b(r10)
            goto L_0x0047
        L_0x0037:
            sk.u.b(r10)
            com.plaid.internal.w3 r10 = r9.f23648e
            r9.f23647d = r3
            com.plaid.internal.sd r10 = r10.f23517a
            java.lang.Object r10 = r10.a(r9)
            if (r10 != r0) goto L_0x0047
            return r0
        L_0x0047:
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            com.plaid.internal.w3 r1 = r9.f23648e
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r10 = r10.iterator()
            r5 = r1
            r1 = r10
            r10 = r9
        L_0x0057:
            boolean r6 = r1.hasNext()
            if (r6 == 0) goto L_0x00a0
            java.lang.Object r6 = r1.next()
            java.lang.String r6 = (java.lang.String) r6
            java.lang.reflect.Type r7 = r5.f23520d     // Catch:{ all -> 0x0080 }
            r10.f23644a = r5     // Catch:{ all -> 0x0080 }
            r10.f23645b = r4     // Catch:{ all -> 0x0080 }
            r10.f23646c = r1     // Catch:{ all -> 0x0080 }
            r10.f23647d = r2     // Catch:{ all -> 0x0080 }
            java.lang.Object r6 = com.plaid.internal.w3.a(r5, r6, r7, r10)     // Catch:{ all -> 0x0080 }
            if (r6 != r0) goto L_0x0074
            return r0
        L_0x0074:
            r8 = r0
            r0 = r10
            r10 = r6
            r6 = r5
            r5 = r4
            r4 = r1
            r1 = r8
        L_0x007b:
            java.util.List r10 = (java.util.List) r10     // Catch:{ all -> 0x007e }
            goto L_0x0097
        L_0x007e:
            r10 = move-exception
            goto L_0x0088
        L_0x0080:
            r6 = move-exception
            r8 = r0
            r0 = r10
            r10 = r6
            r6 = r5
            r5 = r4
            r4 = r1
            r1 = r8
        L_0x0088:
            com.plaid.internal.i9 r7 = com.plaid.internal.xd.f23628b
            r7.a(r10, r3)
            com.plaid.internal.v3 r7 = r6.f23518b
            com.plaid.internal.core.crashreporting.internal.models.Crash r10 = r7.a((java.lang.Throwable) r10)
            java.util.List r10 = kotlin.collections.q.e(r10)
        L_0x0097:
            boolean unused = kotlin.collections.w.z(r5, r10)
            r10 = r0
            r0 = r1
            r1 = r4
            r4 = r5
            r5 = r6
            goto L_0x0057
        L_0x00a0:
            java.util.List r4 = (java.util.List) r4
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.y3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
