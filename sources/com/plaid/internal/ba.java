package com.plaid.internal;

import com.plaid.internal.aa;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import org.jetbrains.annotations.NotNull;

public final class ba implements ee, sh {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final d9 f21530a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final zn.a f21531b;

    @f(c = "com.plaid.internal.workflow.di.OutOfProcessChannelInfoStore", f = "OutOfProcessChannelInfoStore.kt", l = {25}, m = "readOutOfProcessChannelInfo")
    public static final class a extends d {

        /* renamed from: a  reason: collision with root package name */
        public Object f21532a;

        /* renamed from: b  reason: collision with root package name */
        public /* synthetic */ Object f21533b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ ba f21534c;

        /* renamed from: d  reason: collision with root package name */
        public int f21535d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(ba baVar, kotlin.coroutines.d<? super a> dVar) {
            super(dVar);
            this.f21534c = baVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f21533b = obj;
            this.f21535d |= Integer.MIN_VALUE;
            return this.f21534c.a(this);
        }
    }

    public ba(@NotNull d9 d9Var, @NotNull zn.a aVar) {
        this.f21530a = d9Var;
        this.f21531b = aVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x004e A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0050  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object a(@org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super com.plaid.internal.aa> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.plaid.internal.ba.a
            if (r0 == 0) goto L_0x0013
            r0 = r5
            com.plaid.internal.ba$a r0 = (com.plaid.internal.ba.a) r0
            int r1 = r0.f21535d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f21535d = r1
            goto L_0x0018
        L_0x0013:
            com.plaid.internal.ba$a r0 = new com.plaid.internal.ba$a
            r0.<init>(r4, r5)
        L_0x0018:
            java.lang.Object r5 = r0.f21533b
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f21535d
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            java.lang.Object r0 = r0.f21532a
            com.plaid.internal.ba r0 = (com.plaid.internal.ba) r0
            sk.u.b(r5)
            goto L_0x004a
        L_0x002d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L_0x0035:
            sk.u.b(r5)
            com.plaid.internal.d9 r5 = r4.f21530a
            r0.f21532a = r4
            r0.f21535d = r3
            java.lang.String r2 = "out_of_process_state"
            java.lang.String r3 = "out_of_process_channel_info"
            java.lang.Object r5 = r5.a(r2, r3, r0)
            if (r5 != r1) goto L_0x0049
            return r1
        L_0x0049:
            r0 = r4
        L_0x004a:
            java.lang.String r5 = (java.lang.String) r5
            if (r5 != 0) goto L_0x0050
            r5 = 0
            goto L_0x005a
        L_0x0050:
            zn.a r0 = r0.f21531b
            com.plaid.internal.aa$a r1 = com.plaid.internal.aa.a.f21492a
            java.lang.Object r5 = r0.b(r1, r5)
            com.plaid.internal.aa r5 = (com.plaid.internal.aa) r5
        L_0x005a:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.ba.a(kotlin.coroutines.d):java.lang.Object");
    }

    public Object b(@NotNull kotlin.coroutines.d<? super Unit> dVar) {
        Object a10 = this.f21530a.a("out_of_process_state", dVar);
        return a10 == d.f() ? a10 : Unit.f39065a;
    }

    public Object a(@NotNull aa aaVar, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
        Object a10 = this.f21530a.a("out_of_process_state", "out_of_process_channel_info", this.f21531b.c(aa.a.f21492a, aaVar), dVar);
        return a10 == d.f() ? a10 : Unit.f39065a;
    }
}
