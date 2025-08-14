package com.plaid.internal;

import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.m0;
import org.jetbrains.annotations.NotNull;

@f(c = "com.plaid.internal.workflow.webview.OutOfProcessWebviewViewModel$clearSessionState$1", f = "OutOfProcessWebviewViewModel.kt", l = {172, 173, 174}, m = "invokeSuspend")
public final class la extends l implements Function2<m0, d<? super Unit>, Object> {

    /* renamed from: a  reason: collision with root package name */
    public int f22756a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ma f22757b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public la(ma maVar, d<? super la> dVar) {
        super(2, dVar);
        this.f22757b = maVar;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        return new la(this.f22757b, dVar);
    }

    public Object invoke(Object obj, Object obj2) {
        m0 m0Var = (m0) obj;
        return new la(this.f22757b, (d) obj2).invokeSuspend(Unit.f39065a);
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0058 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = vk.d.f()
            int r1 = r6.f22756a
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L_0x0026
            if (r1 == r5) goto L_0x0022
            if (r1 == r4) goto L_0x001e
            if (r1 != r3) goto L_0x0016
            sk.u.b(r7)
            goto L_0x0059
        L_0x0016:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L_0x001e:
            sk.u.b(r7)
            goto L_0x004a
        L_0x0022:
            sk.u.b(r7)
            goto L_0x003a
        L_0x0026:
            sk.u.b(r7)
            com.plaid.internal.ma r7 = r6.f22757b
            com.plaid.internal.ee r7 = r7.f22826c
            if (r7 == 0) goto L_0x0030
            goto L_0x0031
        L_0x0030:
            r7 = r2
        L_0x0031:
            r6.f22756a = r5
            java.lang.Object r7 = r7.b(r6)
            if (r7 != r0) goto L_0x003a
            return r0
        L_0x003a:
            com.plaid.internal.ma r7 = r6.f22757b
            com.plaid.internal.ie r7 = r7.f22827d
            if (r7 == 0) goto L_0x0041
            r2 = r7
        L_0x0041:
            r6.f22756a = r4
            java.lang.Object r7 = r2.b(r6)
            if (r7 != r0) goto L_0x004a
            return r0
        L_0x004a:
            com.plaid.internal.ma r7 = r6.f22757b
            com.plaid.internal.ge r7 = r7.b()
            r6.f22756a = r3
            java.lang.Object r7 = r7.b(r6)
            if (r7 != r0) goto L_0x0059
            return r0
        L_0x0059:
            kotlin.Unit r7 = kotlin.Unit.f39065a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.la.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
