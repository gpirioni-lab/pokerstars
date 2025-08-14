package com.sumsub.sns.core;

import android.content.Context;
import android.text.Spanned;
import com.sumsub.sns.core.common.SNSSession;
import com.sumsub.sns.core.common.b0;
import com.sumsub.sns.core.common.l0;
import com.sumsub.sns.core.common.t0;
import com.sumsub.sns.core.common.u;
import com.sumsub.sns.core.data.source.dynamic.b;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import kotlin.text.Regex;
import ln.j0;
import ln.m0;
import ln.n0;
import ln.v2;
import ln.y1;
import okhttp3.Cache;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import org.jetbrains.annotations.NotNull;
import retrofit2.v;

@Metadata(bv = {}, d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0006B\u001d\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\bf\u0010gJ\u0006\u0010\u0003\u001a\u00020\u0002R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0017\u0010\r\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0017\u001a\u00020\u00128FX\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00188FX\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010 \u001a\u00020\u001d8FX\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0014\u001a\u0004\b\u0019\u0010\u001fR\u001b\u0010%\u001a\u00020!8FX\u0002¢\u0006\f\n\u0004\b\"\u0010\u0014\u001a\u0004\b#\u0010$R\u001b\u0010)\u001a\u00020&8FX\u0002¢\u0006\f\n\u0004\b'\u0010\u0014\u001a\u0004\b\u000f\u0010(R\u001b\u0010-\u001a\u00020*8FX\u0002¢\u0006\f\n\u0004\b+\u0010\u0014\u001a\u0004\b'\u0010,R\u0017\u00103\u001a\u00020.8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001b\u00107\u001a\u0002048FX\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b5\u00106R\u0017\u0010=\u001a\u0002088\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u001b\u0010A\u001a\u00020>8FX\u0002¢\u0006\f\n\u0004\b5\u0010\u0014\u001a\u0004\b?\u0010@R!\u0010D\u001a\u00020>8FX\u0002¢\u0006\u0012\n\u0004\b1\u0010\u0014\u0012\u0004\bB\u0010C\u001a\u0004\b+\u0010@R\u001b\u0010I\u001a\u00020E8BX\u0002¢\u0006\f\n\u0004\bF\u0010\u0014\u001a\u0004\bG\u0010HR\u001b\u0010L\u001a\u00020J8FX\u0002¢\u0006\f\n\u0004\b;\u0010\u0014\u001a\u0004\bF\u0010KR\u001b\u0010P\u001a\u00020M8FX\u0002¢\u0006\f\n\u0004\b#\u0010\u0014\u001a\u0004\bN\u0010OR\u001d\u0010W\u001a\b\u0012\u0004\u0012\u00020R0Q8\u0006¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u001b\u0010Z\u001a\u00020X8BX\u0002¢\u0006\f\n\u0004\b?\u0010\u0014\u001a\u0004\b9\u0010YR\u001b\u0010]\u001a\u00020[8BX\u0002¢\u0006\f\n\u0004\bG\u0010\u0014\u001a\u0004\b\u001e\u0010\\R\u001b\u0010`\u001a\u00020^8BX\u0002¢\u0006\f\n\u0004\bN\u0010\u0014\u001a\u0004\bS\u0010_R\u001b\u0010c\u001a\u00020a8BX\u0002¢\u0006\f\n\u0004\b\u000b\u0010\u0014\u001a\u0004\b\u0013\u0010bR\u0011\u0010e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\"\u0010d¨\u0006h"}, d2 = {"Lcom/sumsub/sns/core/a;", "", "", "b", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", "a", "Ljava/lang/ref/WeakReference;", "context", "Lcom/sumsub/sns/core/common/SNSSession;", "Lcom/sumsub/sns/core/common/SNSSession;", "v", "()Lcom/sumsub/sns/core/common/SNSSession;", "session", "Lln/m0;", "c", "Lln/m0;", "scope", "Lcom/sumsub/sns/core/data/source/settings/b;", "d", "Lsk/m;", "w", "()Lcom/sumsub/sns/core/data/source/settings/b;", "settingsRepository", "Lcom/sumsub/sns/core/data/source/common/a;", "e", "k", "()Lcom/sumsub/sns/core/data/source/common/a;", "commonRepository", "Lcom/sumsub/sns/core/data/source/applicant/b;", "f", "()Lcom/sumsub/sns/core/data/source/applicant/b;", "applicantRepository", "Lcom/sumsub/sns/core/data/source/log/a;", "g", "q", "()Lcom/sumsub/sns/core/data/source/log/a;", "logRepository", "Lcom/sumsub/sns/core/data/source/analythic/a;", "h", "()Lcom/sumsub/sns/core/data/source/analythic/a;", "analyticRepository", "Lcom/sumsub/sns/core/data/source/cache/a;", "i", "()Lcom/sumsub/sns/core/data/source/cache/a;", "cacheRepository", "Lcom/sumsub/sns/core/data/source/extensions/a;", "j", "Lcom/sumsub/sns/core/data/source/extensions/a;", "n", "()Lcom/sumsub/sns/core/data/source/extensions/a;", "extensionProvider", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "m", "()Lcom/sumsub/sns/core/data/source/dynamic/b;", "dataRepository", "Lzn/a;", "l", "Lzn/a;", "p", "()Lzn/a;", "json", "Lokhttp3/OkHttpClient;", "s", "()Lokhttp3/OkHttpClient;", "okHttpClient", "getCachedDownloaderOkHttpClient$annotations", "()V", "cachedDownloaderOkHttpClient", "Lretrofit2/v;", "o", "t", "()Lretrofit2/v;", "retrofit", "Lcom/sumsub/sns/core/domain/g;", "()Lcom/sumsub/sns/core/domain/g;", "faceDetector", "Lcom/sumsub/sns/core/common/l0;", "u", "()Lcom/sumsub/sns/core/common/l0;", "rotationDetector", "Lcom/sumsub/sns/core/b;", "", "r", "Lcom/sumsub/sns/core/b;", "x", "()Lcom/sumsub/sns/core/b;", "tokenProvider", "Lcom/sumsub/sns/core/data/source/common/b;", "()Lcom/sumsub/sns/core/data/source/common/b;", "commonService", "Lcom/sumsub/sns/core/data/source/applicant/remote/d;", "()Lcom/sumsub/sns/core/data/source/applicant/remote/d;", "applicantService", "Lcom/sumsub/sns/core/data/source/log/b;", "()Lcom/sumsub/sns/core/data/source/log/b;", "logService", "Lcom/sumsub/sns/core/data/source/analythic/b;", "()Lcom/sumsub/sns/core/data/source/analythic/b;", "analyticService", "()Landroid/content/Context;", "applicationContext", "<init>", "(Ljava/lang/ref/WeakReference;Lcom/sumsub/sns/core/common/SNSSession;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @NotNull

    /* renamed from: w  reason: collision with root package name */
    public static final C0532a f33302w = new C0532a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: x  reason: collision with root package name */
    public static a f33303x;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference<Context> f33304a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final SNSSession f33305b;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final m0 f33306c = n0.a(v2.b((y1) null, 1, (Object) null));
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final sk.m f33307d = o.a(new r(this));
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final sk.m f33308e = o.a(new h(this));
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final sk.m f33309f = o.a(new d(this));
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final sk.m f33310g = o.a(new m(this));
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final sk.m f33311h = o.a(new b(this));
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final sk.m f33312i = o.a(new f(this));
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final com.sumsub.sns.core.data.source.extensions.a f33313j = new k(this);
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final sk.m f33314k = o.a(new j(this));
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final zn.a f33315l = u.a();
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final sk.m f33316m = o.a(new o(this));
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final sk.m f33317n = o.a(new g(this));
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final sk.m f33318o = o.a(new p(this));
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final sk.m f33319p = o.a(new l(this));
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private final sk.m f33320q = o.a(q.f33343a);
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    private final b<String> f33321r = new s(this);
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    private final sk.m f33322s = o.a(new i(this));
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    private final sk.m f33323t = o.a(new e(this));
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    private final sk.m f33324u = o.a(new n(this));
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    private final sk.m f33325v = o.a(new c(this));

    @Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/sumsub/sns/core/a$a;", "", "Landroid/content/Context;", "applicationContext", "Lcom/sumsub/sns/core/common/SNSSession;", "session", "Lcom/sumsub/sns/core/a;", "a", "INSTANCE", "Lcom/sumsub/sns/core/a;", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.sumsub.sns.core.a$a  reason: collision with other inner class name */
    public static final class C0532a {
        private C0532a() {
        }

        public /* synthetic */ C0532a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final a a(@NotNull Context context, @NotNull SNSSession sNSSession) {
            boolean z10;
            if (context == context.getApplicationContext()) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                a a10 = a.f33303x;
                if (a10 != null) {
                    if (!Intrinsics.a(a10.v(), sNSSession)) {
                        a10 = null;
                    }
                    if (a10 != null) {
                        return a10;
                    }
                }
                a aVar = new a(new WeakReference(context), sNSSession);
                a.f33303x = aVar;
                return aVar;
            }
            throw new IllegalStateException("Check failed.".toString());
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/sumsub/sns/core/data/source/analythic/a;", "a", "()Lcom/sumsub/sns/core/data/source/analythic/a;"}, k = 3, mv = {1, 7, 1})
    static final class b extends t implements Function0<com.sumsub.sns.core.data.source.analythic.a> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f33326a;

        @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ljava/util/UUID;", "a", "()Ljava/util/UUID;"}, k = 3, mv = {1, 7, 1})
        /* renamed from: com.sumsub.sns.core.a$b$a  reason: collision with other inner class name */
        static final class C0533a extends t implements Function0<UUID> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ a f33327a;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0533a(a aVar) {
                super(0);
                this.f33327a = aVar;
            }

            /* renamed from: a */
            public final UUID invoke() {
                return this.f33327a.w().e();
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(a aVar) {
            super(0);
            this.f33326a = aVar;
        }

        @NotNull
        /* renamed from: a */
        public final com.sumsub.sns.core.data.source.analythic.a invoke() {
            com.sumsub.log.cacher.e eVar = new com.sumsub.log.cacher.e(new com.sumsub.sns.core.analytics.k(this.f33326a.d(), new C0533a(this.f33326a)), this.f33326a.g().getCacheDir());
            eVar.a("_AnalyticsRepository");
            com.sumsub.log.cacher.d.f32462a.a(eVar);
            return new com.sumsub.sns.core.data.source.analythic.a(eVar);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/sumsub/sns/core/data/source/analythic/b;", "kotlin.jvm.PlatformType", "a", "()Lcom/sumsub/sns/core/data/source/analythic/b;"}, k = 3, mv = {1, 7, 1})
    static final class c extends t implements Function0<com.sumsub.sns.core.data.source.analythic.b> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f33328a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(a aVar) {
            super(0);
            this.f33328a = aVar;
        }

        /* renamed from: a */
        public final com.sumsub.sns.core.data.source.analythic.b invoke() {
            return (com.sumsub.sns.core.data.source.analythic.b) this.f33328a.t().b(com.sumsub.sns.core.data.source.analythic.b.class);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/sumsub/sns/core/data/source/applicant/c;", "a", "()Lcom/sumsub/sns/core/data/source/applicant/c;"}, k = 3, mv = {1, 7, 1})
    static final class d extends t implements Function0<com.sumsub.sns.core.data.source.applicant.c> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f33329a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(a aVar) {
            super(0);
            this.f33329a = aVar;
        }

        @NotNull
        /* renamed from: a */
        public final com.sumsub.sns.core.data.source.applicant.c invoke() {
            return new com.sumsub.sns.core.data.source.applicant.c(new com.sumsub.sns.core.data.source.applicant.remote.c(this.f33329a.f(), this.f33329a.s(), this.f33329a.v().getUrl()));
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/sumsub/sns/core/data/source/applicant/remote/d;", "kotlin.jvm.PlatformType", "a", "()Lcom/sumsub/sns/core/data/source/applicant/remote/d;"}, k = 3, mv = {1, 7, 1})
    static final class e extends t implements Function0<com.sumsub.sns.core.data.source.applicant.remote.d> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f33330a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(a aVar) {
            super(0);
            this.f33330a = aVar;
        }

        /* renamed from: a */
        public final com.sumsub.sns.core.data.source.applicant.remote.d invoke() {
            return (com.sumsub.sns.core.data.source.applicant.remote.d) this.f33330a.t().b(com.sumsub.sns.core.data.source.applicant.remote.d.class);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/sumsub/sns/core/data/source/cache/b;", "a", "()Lcom/sumsub/sns/core/data/source/cache/b;"}, k = 3, mv = {1, 7, 1})
    static final class f extends t implements Function0<com.sumsub.sns.core.data.source.cache.b> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f33331a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(a aVar) {
            super(0);
            this.f33331a = aVar;
        }

        @NotNull
        /* renamed from: a */
        public final com.sumsub.sns.core.data.source.cache.b invoke() {
            return new com.sumsub.sns.core.data.source.cache.b(this.f33331a.g());
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lokhttp3/OkHttpClient;", "a", "()Lokhttp3/OkHttpClient;"}, k = 3, mv = {1, 7, 1})
    static final class g extends t implements Function0<OkHttpClient> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f33332a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(a aVar) {
            super(0);
            this.f33332a = aVar;
        }

        @NotNull
        /* renamed from: a */
        public final OkHttpClient invoke() {
            return this.f33332a.s().newBuilder().cache(new Cache(new File(this.f33332a.g().getCacheDir(), "sumsub_cache"), 31457280)).build();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/sumsub/sns/core/data/source/common/c;", "a", "()Lcom/sumsub/sns/core/data/source/common/c;"}, k = 3, mv = {1, 7, 1})
    static final class h extends t implements Function0<com.sumsub.sns.core.data.source.common.c> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f33333a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        h(a aVar) {
            super(0);
            this.f33333a = aVar;
        }

        @NotNull
        /* renamed from: a */
        public final com.sumsub.sns.core.data.source.common.c invoke() {
            return new com.sumsub.sns.core.data.source.common.c(this.f33333a.l());
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/sumsub/sns/core/data/source/common/b;", "kotlin.jvm.PlatformType", "a", "()Lcom/sumsub/sns/core/data/source/common/b;"}, k = 3, mv = {1, 7, 1})
    static final class i extends t implements Function0<com.sumsub.sns.core.data.source.common.b> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f33334a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        i(a aVar) {
            super(0);
            this.f33334a = aVar;
        }

        /* renamed from: a */
        public final com.sumsub.sns.core.data.source.common.b invoke() {
            return (com.sumsub.sns.core.data.source.common.b) this.f33334a.t().b(com.sumsub.sns.core.data.source.common.b.class);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/sumsub/sns/core/data/source/dynamic/c;", "a", "()Lcom/sumsub/sns/core/data/source/dynamic/c;"}, k = 3, mv = {1, 7, 1})
    static final class j extends t implements Function0<com.sumsub.sns.core.data.source.dynamic.c> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f33335a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        j(a aVar) {
            super(0);
            this.f33335a = aVar;
        }

        @NotNull
        /* renamed from: a */
        public final com.sumsub.sns.core.data.source.dynamic.c invoke() {
            return new com.sumsub.sns.core.data.source.dynamic.c(this.f33335a.w(), new com.sumsub.sns.core.data.source.applicant.remote.c(this.f33335a.f(), this.f33335a.s(), this.f33335a.v().getUrl()), this.f33335a.l(), this.f33335a.f33306c, (j0) null, this.f33335a.x(), 16, (DefaultConstructorMarker) null);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/sumsub/sns/core/a$k", "Lcom/sumsub/sns/core/data/source/extensions/a;", "", "string", "Landroid/text/Spanned;", "a", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class k implements com.sumsub.sns.core.data.source.extensions.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f33336a;

        k(a aVar) {
            this.f33336a = aVar;
        }

        @NotNull
        public Spanned a(@NotNull CharSequence charSequence) {
            return com.sumsub.sns.core.common.h.a(charSequence, this.f33336a.g());
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/sumsub/sns/core/domain/g;", "a", "()Lcom/sumsub/sns/core/domain/g;"}, k = 3, mv = {1, 7, 1})
    static final class l extends t implements Function0<com.sumsub.sns.core.domain.g> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f33337a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        l(a aVar) {
            super(0);
            this.f33337a = aVar;
        }

        @NotNull
        /* renamed from: a */
        public final com.sumsub.sns.core.domain.g invoke() {
            return new com.sumsub.sns.core.domain.c().b((Context) this.f33337a.f33304a.get());
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/sumsub/sns/core/data/source/log/c;", "a", "()Lcom/sumsub/sns/core/data/source/log/c;"}, k = 3, mv = {1, 7, 1})
    static final class m extends t implements Function0<com.sumsub.sns.core.data.source.log.c> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f33338a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        m(a aVar) {
            super(0);
            this.f33338a = aVar;
        }

        @NotNull
        /* renamed from: a */
        public final com.sumsub.sns.core.data.source.log.c invoke() {
            return new com.sumsub.sns.core.data.source.log.c(this.f33338a.r());
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/sumsub/sns/core/data/source/log/b;", "kotlin.jvm.PlatformType", "a", "()Lcom/sumsub/sns/core/data/source/log/b;"}, k = 3, mv = {1, 7, 1})
    static final class n extends t implements Function0<com.sumsub.sns.core.data.source.log.b> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f33339a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        n(a aVar) {
            super(0);
            this.f33339a = aVar;
        }

        /* renamed from: a */
        public final com.sumsub.sns.core.data.source.log.b invoke() {
            return (com.sumsub.sns.core.data.source.log.b) this.f33339a.t().b(com.sumsub.sns.core.data.source.log.b.class);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lokhttp3/OkHttpClient;", "a", "()Lokhttp3/OkHttpClient;"}, k = 3, mv = {1, 7, 1})
    static final class o extends t implements Function0<OkHttpClient> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f33340a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        o(a aVar) {
            super(0);
            this.f33340a = aVar;
        }

        @NotNull
        /* renamed from: a */
        public final OkHttpClient invoke() {
            HttpLoggingInterceptor.Level level;
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            OkHttpClient.Builder addInterceptor = builder.callTimeout(30, timeUnit).connectTimeout(30, timeUnit).readTimeout(30, timeUnit).writeTimeout(30, timeUnit).pingInterval(20, timeUnit).addInterceptor(new com.sumsub.sns.core.data.network.interceptor.a(this.f33340a.w())).addInterceptor(new com.sumsub.sns.core.data.network.interceptor.c(this.f33340a.x()));
            HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor((HttpLoggingInterceptor.Logger) null, 1, (DefaultConstructorMarker) null);
            if (b0.f33428a.isDebug()) {
                level = HttpLoggingInterceptor.Level.BODY;
            } else {
                level = HttpLoggingInterceptor.Level.NONE;
            }
            httpLoggingInterceptor.level(level);
            return addInterceptor.addInterceptor(new com.sumsub.sns.core.data.network.interceptor.b(httpLoggingInterceptor, new Regex("resources/applicants/\\w+/info/idDoc", kotlin.text.g.IGNORE_CASE))).build();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lretrofit2/v;", "kotlin.jvm.PlatformType", "a", "()Lretrofit2/v;"}, k = 3, mv = {1, 7, 1})
    static final class p extends t implements Function0<v> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f33341a;

        @Metadata(bv = {}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/sumsub/sns/core/a$p$a", "Lcom/sumsub/sns/core/common/t0;", "", "resourceKey", "", "a", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        /* renamed from: com.sumsub.sns.core.a$p$a  reason: collision with other inner class name */
        public static final class C0534a implements t0 {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ a f33342a;

            C0534a(a aVar) {
                this.f33342a = aVar;
            }

            public CharSequence a(@NotNull String str) {
                com.sumsub.sns.core.data.source.dynamic.d<com.sumsub.sns.core.data.model.e> g10;
                com.sumsub.sns.core.data.model.e d10;
                Object obj;
                Map map;
                LinkedHashMap linkedHashMap;
                boolean z10;
                b.a value = this.f33342a.m().b().getValue();
                if (value == null || (g10 = value.g()) == null || (d10 = g10.d()) == null) {
                    return null;
                }
                Map<String, Object> B = d10.B();
                if (B != null) {
                    obj = B.get("errorCodes");
                } else {
                    obj = null;
                }
                if (obj instanceof Map) {
                    map = (Map) obj;
                } else {
                    map = null;
                }
                boolean z11 = false;
                if (map != null) {
                    linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : map.entrySet()) {
                        if (!(entry.getKey() instanceof String) || !(entry.getValue() instanceof String)) {
                            z10 = false;
                        } else {
                            z10 = true;
                        }
                        if (z10) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                } else {
                    linkedHashMap = null;
                }
                if (linkedHashMap != null && (!linkedHashMap.isEmpty())) {
                    z11 = true;
                }
                if (!z11) {
                    linkedHashMap = null;
                }
                if (!(linkedHashMap instanceof Map)) {
                    linkedHashMap = null;
                }
                if (linkedHashMap != null) {
                    return (String) linkedHashMap.get(str);
                }
                return null;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        p(a aVar) {
            super(0);
            this.f33341a = aVar;
        }

        /* renamed from: a */
        public final v invoke() {
            return new v.b().c(this.f33341a.v().getUrl()).g(this.f33341a.s()).a(new com.sumsub.sns.core.data.adapter.network.b(new C0534a(this.f33341a))).b(y6.c.a(this.f33341a.p(), MediaType.Companion.get("application/json"))).e();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/sumsub/sns/core/common/l0;", "a", "()Lcom/sumsub/sns/core/common/l0;"}, k = 3, mv = {1, 7, 1})
    static final class q extends t implements Function0<l0> {

        /* renamed from: a  reason: collision with root package name */
        public static final q f33343a = new q();

        q() {
            super(0);
        }

        @NotNull
        /* renamed from: a */
        public final l0 invoke() {
            return new com.sumsub.sns.core.common.m0().a();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/sumsub/sns/core/data/source/settings/a;", "a", "()Lcom/sumsub/sns/core/data/source/settings/a;"}, k = 3, mv = {1, 7, 1})
    static final class r extends t implements Function0<com.sumsub.sns.core.data.source.settings.a> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f33344a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        r(a aVar) {
            super(0);
            this.f33344a = aVar;
        }

        @NotNull
        /* renamed from: a */
        public final com.sumsub.sns.core.data.source.settings.a invoke() {
            return new com.sumsub.sns.core.data.source.settings.a(this.f33344a.g().getSharedPreferences("idensic_mobile_sdk", 0));
        }
    }

    public a(@NotNull WeakReference<Context> weakReference, @NotNull SNSSession sNSSession) {
        this.f33304a = weakReference;
        this.f33305b = sNSSession;
    }

    /* access modifiers changed from: private */
    public final com.sumsub.sns.core.data.source.common.b l() {
        return (com.sumsub.sns.core.data.source.common.b) this.f33322s.getValue();
    }

    /* access modifiers changed from: private */
    public final com.sumsub.sns.core.data.source.log.b r() {
        return (com.sumsub.sns.core.data.source.log.b) this.f33324u.getValue();
    }

    /* access modifiers changed from: private */
    public final v t() {
        return (v) this.f33318o.getValue();
    }

    @NotNull
    public final OkHttpClient i() {
        return (OkHttpClient) this.f33317n.getValue();
    }

    @NotNull
    public final com.sumsub.sns.core.data.source.common.a k() {
        return (com.sumsub.sns.core.data.source.common.a) this.f33308e.getValue();
    }

    @NotNull
    public final com.sumsub.sns.core.data.source.dynamic.b m() {
        return (com.sumsub.sns.core.data.source.dynamic.b) this.f33314k.getValue();
    }

    @NotNull
    public final com.sumsub.sns.core.data.source.extensions.a n() {
        return this.f33313j;
    }

    @NotNull
    public final com.sumsub.sns.core.domain.g o() {
        return (com.sumsub.sns.core.domain.g) this.f33319p.getValue();
    }

    @NotNull
    public final zn.a p() {
        return this.f33315l;
    }

    @NotNull
    public final com.sumsub.sns.core.data.source.log.a q() {
        return (com.sumsub.sns.core.data.source.log.a) this.f33310g.getValue();
    }

    @NotNull
    public final OkHttpClient s() {
        return (OkHttpClient) this.f33316m.getValue();
    }

    @NotNull
    public final l0 u() {
        return (l0) this.f33320q.getValue();
    }

    @NotNull
    public final SNSSession v() {
        return this.f33305b;
    }

    @NotNull
    public final com.sumsub.sns.core.data.source.settings.b w() {
        return (com.sumsub.sns.core.data.source.settings.b) this.f33307d.getValue();
    }

    @NotNull
    public final b<String> x() {
        return this.f33321r;
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/sumsub/sns/core/a$s", "Lcom/sumsub/sns/core/b;", "", "b", "newValue", "", "a", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class s implements b<String> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f33345a;

        s(a aVar) {
            this.f33345a = aVar;
        }

        @NotNull
        /* renamed from: b */
        public String a() {
            return this.f33345a.v().getAccessToken();
        }

        public void a(@NotNull String str) {
            this.f33345a.v().setAccessToken(str);
        }
    }

    /* access modifiers changed from: private */
    public final com.sumsub.sns.core.data.source.analythic.b d() {
        return (com.sumsub.sns.core.data.source.analythic.b) this.f33325v.getValue();
    }

    /* access modifiers changed from: private */
    public final com.sumsub.sns.core.data.source.applicant.remote.d f() {
        return (com.sumsub.sns.core.data.source.applicant.remote.d) this.f33323t.getValue();
    }

    public final void b() {
        e2.f(this.f33306c.W(), (CancellationException) null, 1, (Object) null);
    }

    @NotNull
    public final com.sumsub.sns.core.data.source.analythic.a c() {
        return (com.sumsub.sns.core.data.source.analythic.a) this.f33311h.getValue();
    }

    @NotNull
    public final com.sumsub.sns.core.data.source.applicant.b e() {
        return (com.sumsub.sns.core.data.source.applicant.b) this.f33309f.getValue();
    }

    @NotNull
    public final Context g() {
        return this.f33304a.get().getApplicationContext();
    }

    @NotNull
    public final com.sumsub.sns.core.data.source.cache.a h() {
        return (com.sumsub.sns.core.data.source.cache.a) this.f33312i.getValue();
    }
}
