package com.plaid.internal;

import com.google.gson.GsonBuilder;
import com.plaid.internal.core.crashreporting.internal.models.Crash;
import com.plaid.internal.core.crashreporting.internal.models.CrashApiOptions;
import com.plaid.internal.core.crashreporting.internal.models.CrashContext;
import com.plaid.internal.core.crashreporting.internal.models.CrashContextTypeAdapter;
import java.util.List;
import javax.net.SocketFactory;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ln.m0;
import ln.o0;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import sk.m;
import sk.u;

public final class df implements o3 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final kd f22015a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final m f22016b = o.a(new d(this));

    /* renamed from: c  reason: collision with root package name */
    public CrashApiOptions f22017c;

    @f(c = "com.plaid.internal.core.crashreporting.internal.implementation.api.SentryCrashApi", f = "SentryCrashApi.kt", l = {41}, m = "sendCrash")
    public static final class a extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        public /* synthetic */ Object f22018a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ df f22019b;

        /* renamed from: c  reason: collision with root package name */
        public int f22020c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(df dfVar, kotlin.coroutines.d<? super a> dVar) {
            super(dVar);
            this.f22019b = dfVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f22018a = obj;
            this.f22020c |= Integer.MIN_VALUE;
            return this.f22019b.a((Crash) null, (kotlin.coroutines.d<? super Boolean>) this);
        }
    }

    @f(c = "com.plaid.internal.core.crashreporting.internal.implementation.api.SentryCrashApi", f = "SentryCrashApi.kt", l = {55}, m = "sendCrashes")
    public static final class b extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        public Object f22021a;

        /* renamed from: b  reason: collision with root package name */
        public /* synthetic */ Object f22022b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ df f22023c;

        /* renamed from: d  reason: collision with root package name */
        public int f22024d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(df dfVar, kotlin.coroutines.d<? super b> dVar) {
            super(dVar);
            this.f22023c = dfVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f22022b = obj;
            this.f22024d |= Integer.MIN_VALUE;
            return this.f22023c.a((List<Crash>) null, (kotlin.coroutines.d<? super Boolean>) this);
        }
    }

    @f(c = "com.plaid.internal.core.crashreporting.internal.implementation.api.SentryCrashApi$sendCrashes$2", f = "SentryCrashApi.kt", l = {}, m = "invokeSuspend")
    public static final class c extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public /* synthetic */ Object f22025a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ List<Crash> f22026b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ List<m9<Object, Object>> f22027c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ df f22028d;

        @f(c = "com.plaid.internal.core.crashreporting.internal.implementation.api.SentryCrashApi$sendCrashes$2$1$1", f = "SentryCrashApi.kt", l = {58}, m = "invokeSuspend")
        public static final class a extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

            /* renamed from: a  reason: collision with root package name */
            public Object f22029a;

            /* renamed from: b  reason: collision with root package name */
            public int f22030b;

            /* renamed from: c  reason: collision with root package name */
            public final /* synthetic */ List<m9<Object, Object>> f22031c;

            /* renamed from: d  reason: collision with root package name */
            public final /* synthetic */ df f22032d;

            /* renamed from: e  reason: collision with root package name */
            public final /* synthetic */ Crash f22033e;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public a(List<m9<Object, Object>> list, df dfVar, Crash crash, kotlin.coroutines.d<? super a> dVar) {
                super(2, dVar);
                this.f22031c = list;
                this.f22032d = dfVar;
                this.f22033e = crash;
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                return new a(this.f22031c, this.f22032d, this.f22033e, dVar);
            }

            public Object invoke(Object obj, Object obj2) {
                m0 m0Var = (m0) obj;
                return new a(this.f22031c, this.f22032d, this.f22033e, (kotlin.coroutines.d) obj2).invokeSuspend(Unit.f39065a);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                List<m9<Object, Object>> list;
                Object f10 = d.f();
                int i10 = this.f22030b;
                if (i10 == 0) {
                    u.b(obj);
                    List<m9<Object, Object>> list2 = this.f22031c;
                    ef efVar = (ef) this.f22032d.f22016b.getValue();
                    CrashApiOptions crashApiOptions = this.f22032d.f22017c;
                    CrashApiOptions crashApiOptions2 = null;
                    if (crashApiOptions == null) {
                        crashApiOptions = null;
                    }
                    String i11 = Intrinsics.i("Sentry sentry_version=6,sentry_key=", crashApiOptions.getApiKey());
                    CrashApiOptions crashApiOptions3 = this.f22032d.f22017c;
                    if (crashApiOptions3 != null) {
                        crashApiOptions2 = crashApiOptions3;
                    }
                    String apiKey = crashApiOptions2.getApiKey();
                    Crash crash = this.f22033e;
                    this.f22029a = list2;
                    this.f22030b = 1;
                    Object a10 = efVar.a(i11, apiKey, crash, this);
                    if (a10 == f10) {
                        return f10;
                    }
                    list = list2;
                    obj = a10;
                } else if (i10 == 1) {
                    list = (List) this.f22029a;
                    u.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list.add(obj);
                return Unit.f39065a;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(List<Crash> list, List<m9<Object, Object>> list2, df dfVar, kotlin.coroutines.d<? super c> dVar) {
            super(2, dVar);
            this.f22026b = list;
            this.f22027c = list2;
            this.f22028d = dfVar;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            c cVar = new c(this.f22026b, this.f22027c, this.f22028d, dVar);
            cVar.f22025a = obj;
            return cVar;
        }

        public Object invoke(Object obj, Object obj2) {
            c cVar = new c(this.f22026b, this.f22027c, this.f22028d, (kotlin.coroutines.d) obj2);
            cVar.f22025a = (m0) obj;
            return cVar.invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            u.b(obj);
            m0 m0Var = (m0) this.f22025a;
            List<Crash> list = this.f22026b;
            List<m9<Object, Object>> list2 = this.f22027c;
            df dfVar = this.f22028d;
            for (Crash aVar : list) {
                y1 unused2 = k.d(m0Var, (CoroutineContext) null, (o0) null, new a(list2, dfVar, aVar, (kotlin.coroutines.d<? super a>) null), 3, (Object) null);
            }
            return Unit.f39065a;
        }
    }

    public static final class d extends t implements Function0<ef> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ df f22034a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(df dfVar) {
            super(0);
            this.f22034a = dfVar;
        }

        public Object invoke() {
            kd kdVar = this.f22034a.f22015a;
            StringBuilder a10 = da.a("https://analytics.plaid.com/sentry/api/");
            CrashApiOptions crashApiOptions = this.f22034a.f22017c;
            if (crashApiOptions == null) {
                crashApiOptions = null;
            }
            a10.append(crashApiOptions.getProjectId());
            a10.append('/');
            return (ef) kdVar.a(a10.toString(), new md(new GsonBuilder().setDateFormat("yyyy-MM-dd'T'HH:mm:ss").registerTypeAdapter(CrashContext.class, new CrashContextTypeAdapter()).create(), (SocketFactory) null, 2)).b(ef.class);
        }
    }

    public df(@NotNull kd kdVar) {
        this.f22015a = kdVar;
    }

    public void a(@NotNull CrashApiOptions crashApiOptions) {
        this.f22017c = crashApiOptions;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object a(@org.jetbrains.annotations.NotNull com.plaid.internal.core.crashreporting.internal.models.Crash r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super java.lang.Boolean> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.plaid.internal.df.a
            if (r0 == 0) goto L_0x0013
            r0 = r8
            com.plaid.internal.df$a r0 = (com.plaid.internal.df.a) r0
            int r1 = r0.f22020c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f22020c = r1
            goto L_0x0018
        L_0x0013:
            com.plaid.internal.df$a r0 = new com.plaid.internal.df$a
            r0.<init>(r6, r8)
        L_0x0018:
            java.lang.Object r8 = r0.f22018a
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f22020c
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            sk.u.b(r8)
            goto L_0x005f
        L_0x0029:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x0031:
            sk.u.b(r8)
            sk.m r8 = r6.f22016b
            java.lang.Object r8 = r8.getValue()
            com.plaid.internal.ef r8 = (com.plaid.internal.ef) r8
            com.plaid.internal.core.crashreporting.internal.models.CrashApiOptions r2 = r6.f22017c
            r4 = 0
            if (r2 != 0) goto L_0x0042
            r2 = r4
        L_0x0042:
            java.lang.String r2 = r2.getApiKey()
            java.lang.String r5 = "Sentry sentry_version=6,sentry_key="
            java.lang.String r2 = kotlin.jvm.internal.Intrinsics.i(r5, r2)
            com.plaid.internal.core.crashreporting.internal.models.CrashApiOptions r5 = r6.f22017c
            if (r5 != 0) goto L_0x0051
            goto L_0x0052
        L_0x0051:
            r4 = r5
        L_0x0052:
            java.lang.String r4 = r4.getApiKey()
            r0.f22020c = r3
            java.lang.Object r8 = r8.a(r2, r4, r7, r0)
            if (r8 != r1) goto L_0x005f
            return r1
        L_0x005f:
            com.plaid.internal.m9 r8 = (com.plaid.internal.m9) r8
            boolean r7 = r8.a()
            r7 = r7 ^ r3
            java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.b.a(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.df.a(com.plaid.internal.core.crashreporting.internal.models.Crash, kotlin.coroutines.d):java.lang.Object");
    }

    public void a(@NotNull String str) {
        throw new RuntimeException(str);
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0062  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object a(@org.jetbrains.annotations.NotNull java.util.List<com.plaid.internal.core.crashreporting.internal.models.Crash> r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super java.lang.Boolean> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.plaid.internal.df.b
            if (r0 == 0) goto L_0x0013
            r0 = r8
            com.plaid.internal.df$b r0 = (com.plaid.internal.df.b) r0
            int r1 = r0.f22024d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f22024d = r1
            goto L_0x0018
        L_0x0013:
            com.plaid.internal.df$b r0 = new com.plaid.internal.df$b
            r0.<init>(r6, r8)
        L_0x0018:
            java.lang.Object r8 = r0.f22022b
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f22024d
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            java.lang.Object r7 = r0.f22021a
            java.util.List r7 = (java.util.List) r7
            sk.u.b(r8)
            goto L_0x0053
        L_0x002d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x0035:
            sk.u.b(r8)
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            ln.j0 r2 = ln.c1.b()
            com.plaid.internal.df$c r4 = new com.plaid.internal.df$c
            r5 = 0
            r4.<init>(r7, r8, r6, r5)
            r0.f22021a = r8
            r0.f22024d = r3
            java.lang.Object r7 = ln.i.g(r2, r4, r0)
            if (r7 != r1) goto L_0x0052
            return r1
        L_0x0052:
            r7 = r8
        L_0x0053:
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.Iterator r7 = r7.iterator()
        L_0x005c:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L_0x0073
            java.lang.Object r0 = r7.next()
            r1 = r0
            com.plaid.internal.m9 r1 = (com.plaid.internal.m9) r1
            boolean r1 = r1.a()
            if (r1 == 0) goto L_0x005c
            r8.add(r0)
            goto L_0x005c
        L_0x0073:
            boolean r7 = kotlin.collections.z.U(r8)
            r7 = r7 ^ r3
            java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.b.a(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.df.a(java.util.List, kotlin.coroutines.d):java.lang.Object");
    }
}
