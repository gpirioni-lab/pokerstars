package com.plaid.internal;

import android.content.Context;
import com.google.gson.Gson;
import com.plaid.internal.core.crashreporting.internal.models.Crash;
import com.plaid.internal.core.crashreporting.internal.models.CrashApiOptions;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import org.jetbrains.annotations.NotNull;

public final class c4 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final Context f21578a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final w3 f21579b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final p3<?> f21580c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final CrashApiOptions f21581d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public final Gson f21582e = new Gson();

    @f(c = "com.plaid.internal.core.crashreporting.internal.CrashWorkManager", f = "CrashWorkManager.kt", l = {30}, m = "storeCrashAndScheduleUpload")
    public static final class a extends d {

        /* renamed from: a  reason: collision with root package name */
        public Object f21583a;

        /* renamed from: b  reason: collision with root package name */
        public /* synthetic */ Object f21584b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ c4 f21585c;

        /* renamed from: d  reason: collision with root package name */
        public int f21586d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(c4 c4Var, kotlin.coroutines.d<? super a> dVar) {
            super(dVar);
            this.f21585c = c4Var;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f21584b = obj;
            this.f21586d |= Integer.MIN_VALUE;
            return this.f21585c.a((Crash) null, this);
        }
    }

    public c4(@NotNull Context context, @NotNull w3 w3Var, @NotNull p3<?> p3Var, @NotNull CrashApiOptions crashApiOptions) {
        this.f21578a = context;
        this.f21579b = w3Var;
        this.f21580c = p3Var;
        this.f21581d = crashApiOptions;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(@org.jetbrains.annotations.NotNull com.plaid.internal.core.crashreporting.internal.models.Crash r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.plaid.internal.c4.a
            if (r0 == 0) goto L_0x0013
            r0 = r7
            com.plaid.internal.c4$a r0 = (com.plaid.internal.c4.a) r0
            int r1 = r0.f21586d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f21586d = r1
            goto L_0x0018
        L_0x0013:
            com.plaid.internal.c4$a r0 = new com.plaid.internal.c4$a
            r0.<init>(r5, r7)
        L_0x0018:
            java.lang.Object r7 = r0.f21584b
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f21586d
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            java.lang.Object r6 = r0.f21583a
            com.plaid.internal.c4 r6 = (com.plaid.internal.c4) r6
            sk.u.b(r7)
            goto L_0x0061
        L_0x002d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0035:
            sk.u.b(r7)
            com.plaid.internal.w3 r7 = r5.f21579b
            com.plaid.internal.core.crashreporting.internal.models.Crash[] r2 = new com.plaid.internal.core.crashreporting.internal.models.Crash[r3]
            r4 = 0
            r2[r4] = r6
            r0.f21583a = r5
            r0.f21586d = r3
            r7.getClass()
            ln.j0 r6 = ln.c1.b()
            com.plaid.internal.a4 r3 = new com.plaid.internal.a4
            r4 = 0
            r3.<init>(r7, r2, r4)
            java.lang.Object r6 = ln.i.g(r6, r3, r0)
            java.lang.Object r7 = vk.d.f()
            if (r6 != r7) goto L_0x005b
            goto L_0x005d
        L_0x005b:
            kotlin.Unit r6 = kotlin.Unit.f39065a
        L_0x005d:
            if (r6 != r1) goto L_0x0060
            return r1
        L_0x0060:
            r6 = r5
        L_0x0061:
            r6.getClass()
            androidx.work.e$a r7 = new androidx.work.e$a
            r7.<init>()
            com.plaid.internal.p3<?> r0 = r6.f21580c
            java.lang.String r0 = r0.f23020a
            java.lang.String r1 = "crashesApiClass"
            androidx.work.e$a r7 = r7.h(r1, r0)
            com.google.gson.Gson r0 = r6.f21582e
            com.plaid.internal.core.crashreporting.internal.models.CrashApiOptions r1 = r6.f21581d
            java.lang.String r0 = r0.toJson((java.lang.Object) r1)
            java.lang.String r1 = "crashOptions"
            androidx.work.e$a r7 = r7.h(r1, r0)
            androidx.work.e r7 = r7.a()
            androidx.work.r$a r0 = new androidx.work.r$a
            java.lang.Class<com.plaid.internal.core.crashreporting.internal.CrashUploadWorker> r1 = com.plaid.internal.core.crashreporting.internal.CrashUploadWorker.class
            r0.<init>(r1)
            androidx.work.a0$a r7 = r0.m(r7)
            androidx.work.r$a r7 = (androidx.work.r.a) r7
            androidx.work.a0 r7 = r7.b()
            androidx.work.r r7 = (androidx.work.r) r7
            android.content.Context r6 = r6.f21578a
            androidx.work.z r6 = androidx.work.z.f(r6)
            r6.b(r7)
            kotlin.Unit r6 = kotlin.Unit.f39065a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.c4.a(com.plaid.internal.core.crashreporting.internal.models.Crash, kotlin.coroutines.d):java.lang.Object");
    }
}
