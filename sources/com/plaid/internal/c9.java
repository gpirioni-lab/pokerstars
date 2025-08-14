package com.plaid.internal;

import com.plaid.internal.workflow.persistence.database.WorkflowDatabase;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import org.jetbrains.annotations.NotNull;

public final class c9 implements d9 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final k1<String, Object> f21597a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final z8 f21598b;

    @f(c = "com.plaid.internal.workflow.persistence.LocalPaneStateDatabaseStore", f = "LocalPaneStateDatabaseStore.kt", l = {23}, m = "putString")
    public static final class a extends d {

        /* renamed from: a  reason: collision with root package name */
        public Object f21599a;

        /* renamed from: b  reason: collision with root package name */
        public Object f21600b;

        /* renamed from: c  reason: collision with root package name */
        public Object f21601c;

        /* renamed from: d  reason: collision with root package name */
        public /* synthetic */ Object f21602d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ c9 f21603e;

        /* renamed from: f  reason: collision with root package name */
        public int f21604f;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(c9 c9Var, kotlin.coroutines.d<? super a> dVar) {
            super(dVar);
            this.f21603e = c9Var;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f21602d = obj;
            this.f21604f |= Integer.MIN_VALUE;
            return this.f21603e.a((String) null, (String) null, (String) null, this);
        }
    }

    public c9(@NotNull WorkflowDatabase workflowDatabase, @NotNull k1<String, Object> k1Var) {
        this.f21597a = k1Var;
        this.f21598b = workflowDatabase.a();
    }

    public Object a(@NotNull String str, @NotNull String str2, @NotNull kotlin.coroutines.d<? super String> dVar) {
        Object a10 = this.f21597a.a(str2);
        String str3 = a10 instanceof String ? (String) a10 : null;
        return str3 == null ? this.f21598b.a(str, str2, dVar) : str3;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v7, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v2, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v8, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v3, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object a(@org.jetbrains.annotations.NotNull java.lang.String r5, @org.jetbrains.annotations.NotNull java.lang.String r6, @org.jetbrains.annotations.NotNull java.lang.String r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof com.plaid.internal.c9.a
            if (r0 == 0) goto L_0x0013
            r0 = r8
            com.plaid.internal.c9$a r0 = (com.plaid.internal.c9.a) r0
            int r1 = r0.f21604f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f21604f = r1
            goto L_0x0018
        L_0x0013:
            com.plaid.internal.c9$a r0 = new com.plaid.internal.c9$a
            r0.<init>(r4, r8)
        L_0x0018:
            java.lang.Object r8 = r0.f21602d
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f21604f
            r3 = 1
            if (r2 == 0) goto L_0x003f
            if (r2 != r3) goto L_0x0037
            java.lang.Object r5 = r0.f21601c
            r7 = r5
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r5 = r0.f21600b
            r6 = r5
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r5 = r0.f21599a
            com.plaid.internal.c9 r5 = (com.plaid.internal.c9) r5
            sk.u.b(r8)
            goto L_0x0054
        L_0x0037:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x003f:
            sk.u.b(r8)
            com.plaid.internal.z8 r8 = r4.f21598b
            r0.f21599a = r4
            r0.f21600b = r6
            r0.f21601c = r7
            r0.f21604f = r3
            java.lang.Object r5 = r8.a(r5, r6, r7, r0)
            if (r5 != r1) goto L_0x0053
            return r1
        L_0x0053:
            r5 = r4
        L_0x0054:
            com.plaid.internal.k1<java.lang.String, java.lang.Object> r5 = r5.f21597a
            r5.a(r6, r7)
            kotlin.Unit r5 = kotlin.Unit.f39065a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.c9.a(java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.d):java.lang.Object");
    }

    public Object a(@NotNull String str, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
        this.f21597a.clear();
        Object a10 = this.f21598b.a(str, dVar);
        return a10 == d.f() ? a10 : Unit.f39065a;
    }
}
