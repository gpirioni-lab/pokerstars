package com.plaid.internal.core.crashreporting.internal;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import androidx.work.e;
import androidx.work.o;
import com.google.gson.Gson;
import com.plaid.internal.core.crashreporting.internal.models.CrashApiOptions;
import com.plaid.internal.kd;
import com.plaid.internal.o3;
import com.plaid.internal.w3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.m0;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/plaid/internal/core/crashreporting/internal/CrashUploadWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "crash-reporting_release"}, k = 1, mv = {1, 6, 0})
public final class CrashUploadWorker extends CoroutineWorker {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final kd f21635a = kd.f22643e.a(false, (String) null);
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final Gson f21636b = new Gson();

    @f(c = "com.plaid.internal.core.crashreporting.internal.CrashUploadWorker", f = "CrashUploadWorker.kt", l = {35}, m = "doWork")
    public static final class a extends d {

        /* renamed from: a  reason: collision with root package name */
        public /* synthetic */ Object f21637a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ CrashUploadWorker f21638b;

        /* renamed from: c  reason: collision with root package name */
        public int f21639c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(CrashUploadWorker crashUploadWorker, kotlin.coroutines.d<? super a> dVar) {
            super(dVar);
            this.f21638b = crashUploadWorker;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f21637a = obj;
            this.f21639c |= Integer.MIN_VALUE;
            return this.f21638b.doWork(this);
        }
    }

    @f(c = "com.plaid.internal.core.crashreporting.internal.CrashUploadWorker$doWork$2", f = "CrashUploadWorker.kt", l = {36, 39, 40}, m = "invokeSuspend")
    public static final class b extends l implements Function2<m0, kotlin.coroutines.d<? super o.a>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public Object f21640a;

        /* renamed from: b  reason: collision with root package name */
        public int f21641b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ w3 f21642c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ o3 f21643d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(w3 w3Var, o3 o3Var, kotlin.coroutines.d<? super b> dVar) {
            super(2, dVar);
            this.f21642c = w3Var;
            this.f21643d = o3Var;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new b(this.f21642c, this.f21643d, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new b(this.f21642c, this.f21643d, (kotlin.coroutines.d) obj2).invokeSuspend(Unit.f39065a);
        }

        /* JADX WARNING: Removed duplicated region for block: B:20:0x0075 A[RETURN] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r6.f21641b
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L_0x002a
                if (r1 == r4) goto L_0x0026
                if (r1 == r3) goto L_0x001e
                if (r1 != r2) goto L_0x0016
                sk.u.b(r7)
                goto L_0x0076
            L_0x0016:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L_0x001e:
                java.lang.Object r1 = r6.f21640a
                java.util.List r1 = (java.util.List) r1
                sk.u.b(r7)
                goto L_0x0069
            L_0x0026:
                sk.u.b(r7)
                goto L_0x0044
            L_0x002a:
                sk.u.b(r7)
                com.plaid.internal.w3 r7 = r6.f21642c
                r6.f21641b = r4
                r7.getClass()
                ln.j0 r1 = ln.c1.b()
                com.plaid.internal.y3 r4 = new com.plaid.internal.y3
                r4.<init>(r7, r5)
                java.lang.Object r7 = ln.i.g(r1, r4, r6)
                if (r7 != r0) goto L_0x0044
                return r0
            L_0x0044:
                r1 = r7
                java.util.List r1 = (java.util.List) r1
                com.plaid.internal.w3 r7 = r6.f21642c
                r6.f21640a = r1
                r6.f21641b = r3
                r7.getClass()
                ln.j0 r3 = ln.c1.b()
                com.plaid.internal.x3 r4 = new com.plaid.internal.x3
                r4.<init>(r7, r5)
                java.lang.Object r7 = ln.i.g(r3, r4, r6)
                java.lang.Object r3 = vk.d.f()
                if (r7 != r3) goto L_0x0064
                goto L_0x0066
            L_0x0064:
                kotlin.Unit r7 = kotlin.Unit.f39065a
            L_0x0066:
                if (r7 != r0) goto L_0x0069
                return r0
            L_0x0069:
                com.plaid.internal.o3 r7 = r6.f21643d
                r6.f21640a = r5
                r6.f21641b = r2
                java.lang.Object r7 = r7.a((java.util.List<com.plaid.internal.core.crashreporting.internal.models.Crash>) r1, (kotlin.coroutines.d<? super java.lang.Boolean>) r6)
                if (r7 != r0) goto L_0x0076
                return r0
            L_0x0076:
                androidx.work.o$a r7 = androidx.work.o.a.c()
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.core.crashreporting.internal.CrashUploadWorker.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public CrashUploadWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    public final CrashApiOptions a(e eVar) {
        CrashApiOptions crashApiOptions = (CrashApiOptions) this.f21636b.fromJson(eVar.l("crashOptions"), CrashApiOptions.class);
        if (crashApiOptions != null) {
            return crashApiOptions;
        }
        throw new IllegalArgumentException("No crash options provided");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object doWork(@org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super androidx.work.o.a> r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.plaid.internal.core.crashreporting.internal.CrashUploadWorker.a
            if (r0 == 0) goto L_0x0013
            r0 = r10
            com.plaid.internal.core.crashreporting.internal.CrashUploadWorker$a r0 = (com.plaid.internal.core.crashreporting.internal.CrashUploadWorker.a) r0
            int r1 = r0.f21639c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f21639c = r1
            goto L_0x0018
        L_0x0013:
            com.plaid.internal.core.crashreporting.internal.CrashUploadWorker$a r0 = new com.plaid.internal.core.crashreporting.internal.CrashUploadWorker$a
            r0.<init>(r9, r10)
        L_0x0018:
            java.lang.Object r10 = r0.f21637a
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f21639c
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            sk.u.b(r10)
            goto L_0x0093
        L_0x0029:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L_0x0031:
            sk.u.b(r10)
            androidx.work.e r10 = r9.getInputData()
            com.plaid.internal.kd r2 = r9.f21635a
            java.lang.String r4 = "crashesApiClass"
            java.lang.String r4 = r10.l(r4)
            java.lang.Class<com.plaid.internal.df> r5 = com.plaid.internal.df.class
            java.lang.String r5 = r5.getSimpleName()
            boolean r5 = kotlin.jvm.internal.Intrinsics.a(r4, r5)
            if (r5 == 0) goto L_0x0094
            com.plaid.internal.df r4 = new com.plaid.internal.df
            r4.<init>(r2)
            com.plaid.internal.core.crashreporting.internal.models.CrashApiOptions r10 = r9.a(r10)
            r4.f22017c = r10
            android.content.Context r10 = r9.getApplicationContext()
            com.plaid.internal.v3 r2 = new com.plaid.internal.v3
            android.content.Context r5 = r9.getApplicationContext()
            androidx.work.e r6 = r9.getInputData()
            com.plaid.internal.core.crashreporting.internal.models.CrashApiOptions r6 = r9.a(r6)
            com.plaid.internal.b4 r7 = com.plaid.internal.b4.f21526a
            com.plaid.internal.cb r8 = com.plaid.internal.cb.f21610a
            r2.<init>(r5, r6, r7, r8)
            com.plaid.internal.ec r5 = new com.plaid.internal.ec
            java.io.File r10 = r10.getFilesDir()
            java.lang.String r6 = "plaid-sdk/crashes"
            r5.<init>(r10, r6)
            com.plaid.internal.w3 r10 = new com.plaid.internal.w3
            r10.<init>(r5, r2)
            ln.j0 r2 = ln.c1.b()
            com.plaid.internal.core.crashreporting.internal.CrashUploadWorker$b r5 = new com.plaid.internal.core.crashreporting.internal.CrashUploadWorker$b
            r6 = 0
            r5.<init>(r10, r4, r6)
            r0.f21639c = r3
            java.lang.Object r10 = ln.i.g(r2, r5, r0)
            if (r10 != r1) goto L_0x0093
            return r1
        L_0x0093:
            return r10
        L_0x0094:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Unknown crash api class: "
            java.lang.String r0 = kotlin.jvm.internal.Intrinsics.i(r0, r4)
            r10.<init>(r0)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.core.crashreporting.internal.CrashUploadWorker.doWork(kotlin.coroutines.d):java.lang.Object");
    }
}
