package com.plaid.internal;

import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.m0;
import org.jetbrains.annotations.NotNull;

@f(c = "com.plaid.internal.core.crashreporting.internal.CrashStorage$clear$2", f = "CrashStorage.kt", l = {47, 47}, m = "invokeSuspend")
public final class x3 extends l implements Function2<m0, d<? super Unit>, Object> {

    /* renamed from: a  reason: collision with root package name */
    public Object f23600a;

    /* renamed from: b  reason: collision with root package name */
    public Object f23601b;

    /* renamed from: c  reason: collision with root package name */
    public int f23602c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ w3 f23603d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public x3(w3 w3Var, d<? super x3> dVar) {
        super(2, dVar);
        this.f23603d = w3Var;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        return new x3(this.f23603d, dVar);
    }

    public Object invoke(Object obj, Object obj2) {
        m0 m0Var = (m0) obj;
        return new x3(this.f23603d, (d) obj2).invokeSuspend(Unit.f39065a);
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0044  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = vk.d.f()
            int r1 = r5.f23602c
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L_0x0026
            if (r1 == r3) goto L_0x0022
            if (r1 != r2) goto L_0x001a
            java.lang.Object r1 = r5.f23601b
            java.util.Iterator r1 = (java.util.Iterator) r1
            java.lang.Object r3 = r5.f23600a
            com.plaid.internal.w3 r3 = (com.plaid.internal.w3) r3
            sk.u.b(r6)
            goto L_0x003e
        L_0x001a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L_0x0022:
            sk.u.b(r6)
            goto L_0x0036
        L_0x0026:
            sk.u.b(r6)
            com.plaid.internal.w3 r6 = r5.f23603d
            r5.f23602c = r3
            com.plaid.internal.sd r6 = r6.f23517a
            java.lang.Object r6 = r6.a(r5)
            if (r6 != r0) goto L_0x0036
            return r0
        L_0x0036:
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            com.plaid.internal.w3 r3 = r5.f23603d
            java.util.Iterator r1 = r6.iterator()
        L_0x003e:
            boolean r6 = r1.hasNext()
            if (r6 == 0) goto L_0x0059
            java.lang.Object r6 = r1.next()
            java.lang.String r6 = (java.lang.String) r6
            com.plaid.internal.sd r4 = r3.f23517a
            r5.f23600a = r3
            r5.f23601b = r1
            r5.f23602c = r2
            java.lang.Object r6 = r4.b(r6, r5)
            if (r6 != r0) goto L_0x003e
            return r0
        L_0x0059:
            kotlin.Unit r6 = kotlin.Unit.f39065a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.x3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
