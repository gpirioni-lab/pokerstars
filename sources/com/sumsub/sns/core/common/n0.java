package com.sumsub.sns.core.common;

import android.content.Context;
import com.sumsub.sns.core.data.model.LogParams;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import ln.c1;
import ln.m0;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import org.jetbrains.annotations.NotNull;
import retrofit2.v;
import sk.m;

@Metadata(bv = {}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 /2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0012\u001a\u00020\u000f\u0012\u0006\u0010\u0017\u001a\u00020\u0013¢\u0006\u0004\b-\u0010.J\u001d\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ#\u0010\t\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\u000eJ\u001b\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0003H@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\u0006R\u0017\u0010\u0012\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0010\u001a\u0004\b\t\u0010\u0011R\u0017\u0010\u0017\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001b\u0010!\u001a\u00020\u001c8BX\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001b\u0010$\u001a\u00020\"8BX\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u001e\u001a\u0004\b\u0005\u0010#R#\u0010(\u001a\n &*\u0004\u0018\u00010%0%8BX\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u001e\u001a\u0004\b\u0019\u0010'R#\u0010,\u001a\n &*\u0004\u0018\u00010)0)8BX\u0002¢\u0006\f\n\u0004\b*\u0010\u001e\u001a\u0004\b\u001d\u0010+\u0002\u0004\n\u0002\b\u0019¨\u00060"}, d2 = {"Lcom/sumsub/sns/core/common/n0;", "Lcom/sumsub/log/cacher/a;", "Lcom/sumsub/sns/core/data/model/LogParams;", "Ljava/io/InputStream;", "inputStream", "b", "(Ljava/io/InputStream;Lkotlin/coroutines/d;)Ljava/lang/Object;", "value", "", "a", "(Lcom/sumsub/sns/core/data/model/LogParams;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Ljava/io/OutputStream;", "outputStream", "", "(Lcom/sumsub/sns/core/data/model/LogParams;Ljava/io/OutputStream;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Landroid/content/Context;", "Landroid/content/Context;", "()Landroid/content/Context;", "context", "", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "url", "Lzn/a;", "c", "Lzn/a;", "json", "Lcom/sumsub/sns/core/data/source/settings/b;", "d", "Lsk/m;", "e", "()Lcom/sumsub/sns/core/data/source/settings/b;", "settingsRepository", "Lokhttp3/OkHttpClient;", "()Lokhttp3/OkHttpClient;", "okHttpClient", "Lretrofit2/v;", "kotlin.jvm.PlatformType", "()Lretrofit2/v;", "retrofit", "Lcom/sumsub/sns/core/data/source/log/b;", "g", "()Lcom/sumsub/sns/core/data/source/log/b;", "service", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "h", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class n0 implements com.sumsub.log.cacher.a<LogParams> {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final a f33492h = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Context f33493a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f33494b;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final zn.a f33495c = u.a();
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final m f33496d = o.a(new i(this));
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final m f33497e = o.a(new b(this));
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final m f33498f = o.a(new f(this));
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final m f33499g = o.a(new h(this));

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/common/n0$a;", "", "", "DEFAULT_TIMEOUT", "J", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.common.SNSExceptionSink$prepareForCache$2", f = "SNSExceptionSink.kt", l = {}, m = "invokeSuspend")
    static final class c extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f33501a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ OutputStream f33502b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ n0 f33503c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ LogParams f33504d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(OutputStream outputStream, n0 n0Var, LogParams logParams, kotlin.coroutines.d<? super c> dVar) {
            super(2, dVar);
            this.f33502b = outputStream;
            this.f33503c = n0Var;
            this.f33504d = logParams;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((c) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new c(this.f33502b, this.f33503c, this.f33504d, dVar);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:10:0x0039, code lost:
            r1 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:11:0x003a, code lost:
            al.c.a(r6, r0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:12:0x003d, code lost:
            throw r1;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object unused = vk.d.f()
                int r0 = r5.f33501a
                if (r0 != 0) goto L_0x003e
                sk.u.b(r6)
                java.io.OutputStreamWriter r6 = new java.io.OutputStreamWriter
                java.io.OutputStream r0 = r5.f33502b
                r6.<init>(r0)
                com.sumsub.sns.core.common.n0 r0 = r5.f33503c
                com.sumsub.sns.core.data.model.LogParams r1 = r5.f33504d
                r2 = 0
                zn.a r0 = r0.f33495c     // Catch:{ all -> 0x0037 }
                bo.d r3 = r0.a()     // Catch:{ all -> 0x0037 }
                java.lang.Class<com.sumsub.sns.core.data.model.LogParams> r4 = com.sumsub.sns.core.data.model.LogParams.class
                kotlin.reflect.p r4 = kotlin.jvm.internal.n0.n(r4)     // Catch:{ all -> 0x0037 }
                wn.c r3 = wn.n.c(r3, r4)     // Catch:{ all -> 0x0037 }
                java.lang.String r0 = r0.c(r3, r1)     // Catch:{ all -> 0x0037 }
                r6.write(r0)     // Catch:{ all -> 0x0037 }
                kotlin.Unit r0 = kotlin.Unit.f39065a     // Catch:{ all -> 0x0037 }
                al.c.a(r6, r2)
                kotlin.Unit r6 = kotlin.Unit.f39065a
                return r6
            L_0x0037:
                r0 = move-exception
                throw r0     // Catch:{ all -> 0x0039 }
            L_0x0039:
                r1 = move-exception
                al.c.a(r6, r0)
                throw r1
            L_0x003e:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.common.n0.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.common.SNSExceptionSink", f = "SNSExceptionSink.kt", l = {103, 103}, m = "resendFromCache")
    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f33505a;

        /* renamed from: b  reason: collision with root package name */
        /* synthetic */ Object f33506b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ n0 f33507c;

        /* renamed from: d  reason: collision with root package name */
        int f33508d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(n0 n0Var, kotlin.coroutines.d<? super d> dVar) {
            super(dVar);
            this.f33507c = n0Var;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f33506b = obj;
            this.f33508d |= Integer.MIN_VALUE;
            return this.f33507c.a((InputStream) null, (kotlin.coroutines.d<? super Boolean>) this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "Lcom/sumsub/sns/core/data/model/LogParams;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.common.SNSExceptionSink$restoreParams$2", f = "SNSExceptionSink.kt", l = {}, m = "invokeSuspend")
    static final class e extends l implements Function2<m0, kotlin.coroutines.d<? super LogParams>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f33509a;

        /* renamed from: b  reason: collision with root package name */
        private /* synthetic */ Object f33510b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ InputStream f33511c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ n0 f33512d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(InputStream inputStream, n0 n0Var, kotlin.coroutines.d<? super e> dVar) {
            super(2, dVar);
            this.f33511c = inputStream;
            this.f33512d = n0Var;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super LogParams> dVar) {
            return ((e) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            e eVar = new e(this.f33511c, this.f33512d, dVar);
            eVar.f33510b = obj;
            return eVar;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:14:0x0049, code lost:
            r1 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:15:0x004a, code lost:
            al.c.a(r0, r7);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:16:0x004d, code lost:
            throw r1;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object unused = vk.d.f()
                int r0 = r6.f33509a
                if (r0 != 0) goto L_0x004e
                sk.u.b(r7)
                java.lang.Object r7 = r6.f33510b
                ln.m0 r7 = (ln.m0) r7
                java.io.InputStreamReader r0 = new java.io.InputStreamReader
                java.io.InputStream r1 = r6.f33511c
                r0.<init>(r1)
                com.sumsub.sns.core.common.n0 r1 = r6.f33512d
                r2 = 0
                zn.a r1 = r1.f33495c     // Catch:{ Exception -> 0x0037 }
                java.lang.String r3 = al.m.f(r0)     // Catch:{ Exception -> 0x0037 }
                bo.d r4 = r1.a()     // Catch:{ Exception -> 0x0037 }
                java.lang.Class<com.sumsub.sns.core.data.model.LogParams> r5 = com.sumsub.sns.core.data.model.LogParams.class
                kotlin.reflect.p r5 = kotlin.jvm.internal.n0.n(r5)     // Catch:{ Exception -> 0x0037 }
                wn.c r4 = wn.n.c(r4, r5)     // Catch:{ Exception -> 0x0037 }
                java.lang.Object r1 = r1.b(r4, r3)     // Catch:{ Exception -> 0x0037 }
                com.sumsub.sns.core.data.model.LogParams r1 = (com.sumsub.sns.core.data.model.LogParams) r1     // Catch:{ Exception -> 0x0037 }
                goto L_0x0044
            L_0x0035:
                r7 = move-exception
                goto L_0x0048
            L_0x0037:
                r1 = move-exception
                com.sumsub.log.a r3 = com.sumsub.log.a.f32454a     // Catch:{ all -> 0x0035 }
                java.lang.String r7 = com.sumsub.log.c.a(r7)     // Catch:{ all -> 0x0035 }
                java.lang.String r4 = "Can't restore params"
                r3.e(r7, r4, r1)     // Catch:{ all -> 0x0035 }
                r1 = r2
            L_0x0044:
                al.c.a(r0, r2)
                return r1
            L_0x0048:
                throw r7     // Catch:{ all -> 0x0049 }
            L_0x0049:
                r1 = move-exception
                al.c.a(r0, r7)
                throw r1
            L_0x004e:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.common.n0.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lretrofit2/v;", "kotlin.jvm.PlatformType", "a", "()Lretrofit2/v;"}, k = 3, mv = {1, 7, 1})
    static final class f extends t implements Function0<v> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ n0 f33513a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(n0 n0Var) {
            super(0);
            this.f33513a = n0Var;
        }

        /* renamed from: a */
        public final v invoke() {
            return new v.b().c(this.f33513a.f()).g(this.f33513a.b()).b(y6.c.a(this.f33513a.f33495c, MediaType.Companion.get("application/json"))).e();
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.common.SNSExceptionSink", f = "SNSExceptionSink.kt", l = {76}, m = "send")
    static final class g extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        /* synthetic */ Object f33514a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ n0 f33515b;

        /* renamed from: c  reason: collision with root package name */
        int f33516c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(n0 n0Var, kotlin.coroutines.d<? super g> dVar) {
            super(dVar);
            this.f33515b = n0Var;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f33514a = obj;
            this.f33516c |= Integer.MIN_VALUE;
            return this.f33515b.a((LogParams) null, (kotlin.coroutines.d<? super Boolean>) this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/sumsub/sns/core/data/source/log/b;", "kotlin.jvm.PlatformType", "a", "()Lcom/sumsub/sns/core/data/source/log/b;"}, k = 3, mv = {1, 7, 1})
    static final class h extends t implements Function0<com.sumsub.sns.core.data.source.log.b> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ n0 f33517a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        h(n0 n0Var) {
            super(0);
            this.f33517a = n0Var;
        }

        /* renamed from: a */
        public final com.sumsub.sns.core.data.source.log.b invoke() {
            return (com.sumsub.sns.core.data.source.log.b) this.f33517a.c().b(com.sumsub.sns.core.data.source.log.b.class);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/sumsub/sns/core/data/source/settings/a;", "a", "()Lcom/sumsub/sns/core/data/source/settings/a;"}, k = 3, mv = {1, 7, 1})
    static final class i extends t implements Function0<com.sumsub.sns.core.data.source.settings.a> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ n0 f33518a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        i(n0 n0Var) {
            super(0);
            this.f33518a = n0Var;
        }

        @NotNull
        /* renamed from: a */
        public final com.sumsub.sns.core.data.source.settings.a invoke() {
            return new com.sumsub.sns.core.data.source.settings.a(this.f33518a.a().getSharedPreferences("idensic_mobile_sdk", 0));
        }
    }

    public n0(@NotNull Context context, @NotNull String str) {
        this.f33493a = context;
        this.f33494b = str;
    }

    /* access modifiers changed from: private */
    public final com.sumsub.sns.core.data.source.settings.b e() {
        return (com.sumsub.sns.core.data.source.settings.b) this.f33496d.getValue();
    }

    @NotNull
    public final String f() {
        return this.f33494b;
    }

    /* access modifiers changed from: private */
    public final OkHttpClient b() {
        return (OkHttpClient) this.f33497e.getValue();
    }

    /* access modifiers changed from: private */
    public final v c() {
        return (v) this.f33498f.getValue();
    }

    private final com.sumsub.sns.core.data.source.log.b d() {
        return (com.sumsub.sns.core.data.source.log.b) this.f33499g.getValue();
    }

    private final Object b(InputStream inputStream, kotlin.coroutines.d<? super LogParams> dVar) {
        return ln.i.g(c1.b(), new e(inputStream, this, (kotlin.coroutines.d<? super e>) null), dVar);
    }

    @NotNull
    public final Context a() {
        return this.f33493a;
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object a(@org.jetbrains.annotations.NotNull com.sumsub.sns.core.data.model.LogParams r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super java.lang.Boolean> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.sumsub.sns.core.common.n0.g
            if (r0 == 0) goto L_0x0013
            r0 = r6
            com.sumsub.sns.core.common.n0$g r0 = (com.sumsub.sns.core.common.n0.g) r0
            int r1 = r0.f33516c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f33516c = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.core.common.n0$g r0 = new com.sumsub.sns.core.common.n0$g
            r0.<init>(r4, r6)
        L_0x0018:
            java.lang.Object r6 = r0.f33514a
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f33516c
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            sk.u.b(r6)     // Catch:{ Exception -> 0x004b }
            goto L_0x004c
        L_0x0029:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0031:
            sk.u.b(r6)
            com.sumsub.sns.core.data.source.log.b r6 = r4.d()     // Catch:{ Exception -> 0x004b }
            com.sumsub.sns.core.data.model.LogType r2 = com.sumsub.sns.core.data.model.LogType.Error     // Catch:{ Exception -> 0x004b }
            java.lang.String r2 = r2.getValue()     // Catch:{ Exception -> 0x004b }
            java.util.Map r5 = com.sumsub.sns.core.data.model.q.a(r5)     // Catch:{ Exception -> 0x004b }
            r0.f33516c = r3     // Catch:{ Exception -> 0x004b }
            java.lang.Object r5 = r6.a(r2, r5, r0)     // Catch:{ Exception -> 0x004b }
            if (r5 != r1) goto L_0x004c
            return r1
        L_0x004b:
            r3 = 0
        L_0x004c:
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.b.a(r3)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.common.n0.a(com.sumsub.sns.core.data.model.LogParams, kotlin.coroutines.d):java.lang.Object");
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lokhttp3/OkHttpClient;", "a", "()Lokhttp3/OkHttpClient;"}, k = 3, mv = {1, 7, 1})
    static final class b extends t implements Function0<OkHttpClient> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ n0 f33500a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(n0 n0Var) {
            super(0);
            this.f33500a = n0Var;
        }

        @NotNull
        /* renamed from: a */
        public final OkHttpClient invoke() {
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            OkHttpClient.Builder addInterceptor = builder.callTimeout(30, timeUnit).connectTimeout(30, timeUnit).readTimeout(30, timeUnit).writeTimeout(30, timeUnit).addInterceptor(new com.sumsub.sns.core.data.network.interceptor.a(this.f33500a.e()));
            HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor(new a());
            httpLoggingInterceptor.level(HttpLoggingInterceptor.Level.BODY);
            return addInterceptor.addInterceptor(httpLoggingInterceptor).build();
        }

        /* access modifiers changed from: private */
        public static final void a(String str) {
            System.out.println(str);
        }
    }

    public Object a(@NotNull LogParams logParams, @NotNull OutputStream outputStream, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
        Object g10 = ln.i.g(c1.b(), new c(outputStream, this, logParams, (kotlin.coroutines.d<? super c>) null), dVar);
        return g10 == d.f() ? g10 : Unit.f39065a;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x004f  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0062  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object a(@org.jetbrains.annotations.NotNull java.io.InputStream r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super java.lang.Boolean> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.sumsub.sns.core.common.n0.d
            if (r0 == 0) goto L_0x0013
            r0 = r7
            com.sumsub.sns.core.common.n0$d r0 = (com.sumsub.sns.core.common.n0.d) r0
            int r1 = r0.f33508d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f33508d = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.core.common.n0$d r0 = new com.sumsub.sns.core.common.n0$d
            r0.<init>(r5, r7)
        L_0x0018:
            java.lang.Object r7 = r0.f33506b
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f33508d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x003c
            if (r2 == r4) goto L_0x0034
            if (r2 != r3) goto L_0x002c
            sk.u.b(r7)
            goto L_0x005b
        L_0x002c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0034:
            java.lang.Object r6 = r0.f33505a
            com.sumsub.sns.core.common.n0 r6 = (com.sumsub.sns.core.common.n0) r6
            sk.u.b(r7)
            goto L_0x004b
        L_0x003c:
            sk.u.b(r7)
            r0.f33505a = r5
            r0.f33508d = r4
            java.lang.Object r7 = r5.b(r6, r0)
            if (r7 != r1) goto L_0x004a
            return r1
        L_0x004a:
            r6 = r5
        L_0x004b:
            com.sumsub.sns.core.data.model.LogParams r7 = (com.sumsub.sns.core.data.model.LogParams) r7
            if (r7 == 0) goto L_0x0062
            r2 = 0
            r0.f33505a = r2
            r0.f33508d = r3
            java.lang.Object r7 = r6.a((com.sumsub.sns.core.data.model.LogParams) r7, (kotlin.coroutines.d<? super java.lang.Boolean>) r0)
            if (r7 != r1) goto L_0x005b
            return r1
        L_0x005b:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            goto L_0x0063
        L_0x0062:
            r6 = 0
        L_0x0063:
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.b.a(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.common.n0.a(java.io.InputStream, kotlin.coroutines.d):java.lang.Object");
    }
}
