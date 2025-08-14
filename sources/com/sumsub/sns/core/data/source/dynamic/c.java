package com.sumsub.sns.core.data.source.dynamic;

import com.sumsub.sns.core.data.model.Document;
import com.sumsub.sns.core.data.model.DocumentType;
import com.sumsub.sns.core.data.model.SNSMessage;
import com.sumsub.sns.core.data.model.remote.response.d;
import com.sumsub.sns.core.data.source.dynamic.b;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ln.c1;
import ln.j0;
import ln.m0;
import ln.o0;
import ln.y1;
import on.h0;
import on.n0;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 V2\u00020\u0001:\u0001\bB?\u0012\u0006\u0010%\u001a\u00020#\u0012\u0006\u0010)\u001a\u00020&\u0012\u0006\u0010,\u001a\u00020*\u0012\u0006\u0010.\u001a\u00020\f\u0012\b\b\u0002\u00101\u001a\u00020/\u0012\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u001202¢\u0006\u0004\bT\u0010UJA\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00018\u00002\u001c\u0010\u0007\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004H@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u000b\u001a\u00020\nH\u0002J\u001b\u0010\b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\u000eJ\b\u0010\u000f\u001a\u00020\nH\u0002J\u0013\u0010\u0010\u001a\u00020\nH@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\b\u001a\u00020\u00162\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u0014H@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\u0017J+\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u00182\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u0014H@ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u0017J\u001d\u0010\b\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0016H@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\u001bJ!\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00182\u0006\u0010\u0015\u001a\u00020\u0014H@ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001dJ\u001b\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\u0014H@ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010\u001dJ!\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00182\u0006\u0010\u0015\u001a\u00020\u0014H@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\u001dJ\u0013\u0010\b\u001a\u00020 H@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\u0011J\u0019\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u0018H@ø\u0001\u0000¢\u0006\u0004\b!\u0010\u0011J\u0013\u0010\u001f\u001a\u00020\"H@ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010\u0011J\u0019\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\"0\u0018H@ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u0011R\u0014\u0010%\u001a\u00020#8\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010$R\u0017\u0010)\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b\u0019\u0010'\u001a\u0004\b\u0010\u0010(R\u0014\u0010,\u001a\u00020*8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010+R\u0014\u0010.\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010-R\u0014\u00101\u001a\u00020/8\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u00100R\u001a\u00105\u001a\b\u0012\u0004\u0012\u00020\u0012028\u0002X\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00108\u001a\u0004\u0018\u0001068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u00107R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u00107R \u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00120:8\u0002X\u0004¢\u0006\u0006\n\u0004\b;\u0010<R \u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\n0:8\u0002X\u0004¢\u0006\u0006\n\u0004\b>\u0010<R \u0010A\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00140:8\u0002X\u0004¢\u0006\u0006\n\u0004\b@\u0010<R \u0010C\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\n0:8\u0002X\u0004¢\u0006\u0006\n\u0004\bB\u0010<R \u0010E\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\n0:8\u0002X\u0004¢\u0006\u0006\n\u0004\bD\u0010<R \u0010K\u001a\b\u0012\u0004\u0012\u00020G0F8\u0016X\u0004¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\b3\u0010JR\u001c\u0010P\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010M0L8\u0002X\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\"\u0010S\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010M0L8\u0016X\u0004¢\u0006\f\n\u0004\bQ\u0010O\u001a\u0004\b!\u0010R\u0002\u0004\n\u0002\b\u0019¨\u0006W"}, d2 = {"Lcom/sumsub/sns/core/data/source/dynamic/c;", "Lcom/sumsub/sns/core/data/source/dynamic/b;", "T", "prev", "Lkotlin/Function1;", "Lkotlin/coroutines/d;", "", "task", "a", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "g", "Lln/m0;", "coroutineScope", "(Lln/m0;Lkotlin/coroutines/d;)Ljava/lang/Object;", "h", "d", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "id", "", "reload", "Lcom/sumsub/sns/core/data/model/g;", "(Ljava/lang/String;ZLkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/source/dynamic/d;", "b", "applicant", "(Lcom/sumsub/sns/core/data/model/g;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/model/s;", "(ZLkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/model/e;", "c", "Lcom/sumsub/sns/core/data/source/dynamic/b$c;", "e", "Lcom/sumsub/sns/core/data/source/dynamic/b$b;", "Lcom/sumsub/sns/core/data/source/settings/b;", "Lcom/sumsub/sns/core/data/source/settings/b;", "settingsRepository", "Lcom/sumsub/sns/core/data/source/applicant/a;", "Lcom/sumsub/sns/core/data/source/applicant/a;", "()Lcom/sumsub/sns/core/data/source/applicant/a;", "applicantDataSource", "Lcom/sumsub/sns/core/data/source/common/b;", "Lcom/sumsub/sns/core/data/source/common/b;", "commonService", "Lln/m0;", "scope", "Lln/j0;", "Lln/j0;", "dispatcher", "Lcom/sumsub/sns/core/b;", "f", "Lcom/sumsub/sns/core/b;", "tokenProvider", "Lln/y1;", "Lln/y1;", "periodicalUpdateJob", "docsAndApplicantJob", "Lcom/sumsub/sns/core/data/source/dynamic/a;", "i", "Lcom/sumsub/sns/core/data/source/dynamic/a;", "applicantKeeper", "j", "documentsKeeper", "k", "configKeeper", "l", "stringsKeeper", "m", "featureFlagsKeeper", "Lon/b0;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage;", "n", "Lon/b0;", "()Lon/b0;", "socketEventsFlow", "Lon/x;", "Lcom/sumsub/sns/core/data/source/dynamic/b$a;", "o", "Lon/x;", "_dataFlow", "p", "()Lon/x;", "dataFlow", "<init>", "(Lcom/sumsub/sns/core/data/source/settings/b;Lcom/sumsub/sns/core/data/source/applicant/a;Lcom/sumsub/sns/core/data/source/common/b;Lln/m0;Lln/j0;Lcom/sumsub/sns/core/b;)V", "q", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class c implements b {
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    public static final a f34344q = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    public static final List<String> f34345t = r.m("ARG", "BRA", "ARM", "ATA", "ATF", "ATG", "AUS", "AUT", "AZE", "BDI", "BEL", "BEN");
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final com.sumsub.sns.core.data.source.settings.b f34346a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final com.sumsub.sns.core.data.source.applicant.a f34347b;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final com.sumsub.sns.core.data.source.common.b f34348c;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final m0 f34349d;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public final j0 f34350e;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final com.sumsub.sns.core.b<String> f34351f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public y1 f34352g;

    /* renamed from: h  reason: collision with root package name */
    private y1 f34353h;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public final a<com.sumsub.sns.core.data.model.g, String> f34354i;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public final a<com.sumsub.sns.core.data.model.s, Unit> f34355j;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public final a<com.sumsub.sns.core.data.model.e, Boolean> f34356k;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public final a<b.c, Unit> f34357l;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public final a<b.C0575b, Unit> f34358m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final on.b0<SNSMessage.ServerMessage> f34359n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final on.x<b.a> f34360o;
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final on.x<b.a> f34361p;

    @Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002XT¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, d2 = {"Lcom/sumsub/sns/core/data/source/dynamic/c$a;", "", "Lcom/sumsub/sns/core/data/source/common/b;", "commonService", "", "Lcom/sumsub/sns/core/data/model/d;", "a", "(Lcom/sumsub/sns/core/data/source/common/b;Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "MANUAL_UPDATE_PERIOD", "J", "", "TAG", "Ljava/lang/String;", "fakeCountries", "Ljava/util/List;", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {

        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.data.source.dynamic.DataRepositoryImpl$Companion", f = "DataRepositoryImpl.kt", l = {344}, m = "generateFakeAgreements")
        /* renamed from: com.sumsub.sns.core.data.source.dynamic.c$a$a  reason: collision with other inner class name */
        static final class C0576a extends kotlin.coroutines.jvm.internal.d {

            /* renamed from: a  reason: collision with root package name */
            /* synthetic */ Object f34362a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ a f34363b;

            /* renamed from: c  reason: collision with root package name */
            int f34364c;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0576a(a aVar, kotlin.coroutines.d<? super C0576a> dVar) {
                super(dVar);
                this.f34363b = aVar;
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                this.f34362a = obj;
                this.f34364c |= Integer.MIN_VALUE;
                return this.f34363b.a((com.sumsub.sns.core.data.source.common.b) null, this);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        /* JADX WARNING: Code restructure failed: missing block: B:17:0x004b, code lost:
            r14 = kotlin.text.q.q(r14);
         */
        /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
        /* JADX WARNING: Removed duplicated region for block: B:19:0x0051  */
        /* JADX WARNING: Removed duplicated region for block: B:20:0x0056  */
        /* JADX WARNING: Removed duplicated region for block: B:23:0x0060  */
        /* JADX WARNING: Removed duplicated region for block: B:24:0x0065  */
        /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object a(com.sumsub.sns.core.data.source.common.b r14, kotlin.coroutines.d<? super java.util.List<com.sumsub.sns.core.data.model.d>> r15) {
            /*
                r13 = this;
                boolean r0 = r15 instanceof com.sumsub.sns.core.data.source.dynamic.c.a.C0576a
                if (r0 == 0) goto L_0x0013
                r0 = r15
                com.sumsub.sns.core.data.source.dynamic.c$a$a r0 = (com.sumsub.sns.core.data.source.dynamic.c.a.C0576a) r0
                int r1 = r0.f34364c
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.f34364c = r1
                goto L_0x0018
            L_0x0013:
                com.sumsub.sns.core.data.source.dynamic.c$a$a r0 = new com.sumsub.sns.core.data.source.dynamic.c$a$a
                r0.<init>(r13, r15)
            L_0x0018:
                java.lang.Object r15 = r0.f34362a
                java.lang.Object r1 = vk.d.f()
                int r2 = r0.f34364c
                r3 = 1
                if (r2 == 0) goto L_0x0031
                if (r2 != r3) goto L_0x0029
                sk.u.b(r15)
                goto L_0x003d
            L_0x0029:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r15)
                throw r14
            L_0x0031:
                sk.u.b(r15)
                r0.f34364c = r3
                java.lang.Object r15 = r14.b(r0)
                if (r15 != r1) goto L_0x003d
                return r1
            L_0x003d:
                java.util.List r15 = (java.util.List) r15
                com.sumsub.ff.a r14 = com.sumsub.ff.a.f32415a
                com.sumsub.ff.core.a r14 = r14.a()
                java.lang.String r14 = r14.f()
                if (r14 == 0) goto L_0x0056
                java.lang.Integer r14 = kotlin.text.q.q(r14)
                if (r14 == 0) goto L_0x0056
                int r14 = r14.intValue()
                goto L_0x005a
            L_0x0056:
                int r14 = r15.size()
            L_0x005a:
                int r0 = r15.size()
                if (r14 >= r0) goto L_0x0065
                java.util.List r14 = kotlin.collections.z.M0(r15, r14)
                goto L_0x00af
            L_0x0065:
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r0.addAll(r15)
                int r15 = r15.size()
            L_0x0071:
                if (r15 >= r14) goto L_0x00ae
                java.util.List r1 = com.sumsub.sns.core.data.source.dynamic.c.f34345t
                kotlin.random.c$a r2 = kotlin.random.c.f39167a
                java.lang.Object r1 = kotlin.collections.z.E0(r1, r2)
                r3 = r1
                java.lang.String r3 = (java.lang.String) r3
                com.sumsub.sns.core.data.model.d r1 = new com.sumsub.sns.core.data.model.d
                com.sumsub.sns.core.data.model.c r11 = new com.sumsub.sns.core.data.model.c
                r11.<init>(r3)
                com.sumsub.sns.core.data.model.b r12 = new com.sumsub.sns.core.data.model.b
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                java.lang.String r4 = "countries."
                r2.append(r4)
                r2.append(r3)
                java.lang.String r8 = r2.toString()
                r4 = 0
                r5 = 0
                r6 = 0
                r7 = 0
                r9 = 30
                r10 = 0
                r2 = r12
                r2.<init>((java.lang.String) r3, (java.lang.String) r4, (java.lang.String) r5, (java.util.List) r6, (java.lang.String) r7, (java.lang.String) r8, (int) r9, (kotlin.jvm.internal.DefaultConstructorMarker) r10)
                r1.<init>(r11, r12)
                r0.add(r1)
                int r15 = r15 + 1
                goto L_0x0071
            L_0x00ae:
                r14 = r0
            L_0x00af:
                return r14
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.source.dynamic.c.a.a(com.sumsub.sns.core.data.source.common.b, kotlin.coroutines.d):java.lang.Object");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H@"}, d2 = {"", "<anonymous parameter 0>", "Lcom/sumsub/sns/core/data/source/dynamic/b$c;", "<anonymous parameter 1>", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.data.source.dynamic.DataRepositoryImpl$stringsKeeper$1", f = "DataRepositoryImpl.kt", l = {121, 125, 127}, m = "invokeSuspend")
    static final class a0 extends kotlin.coroutines.jvm.internal.l implements cl.n<Unit, b.c, kotlin.coroutines.d<? super b.c>, Object> {

        /* renamed from: a  reason: collision with root package name */
        Object f34365a;

        /* renamed from: b  reason: collision with root package name */
        int f34366b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ c f34367c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a0(c cVar, kotlin.coroutines.d<? super a0> dVar) {
            super(3, dVar);
            this.f34367c = cVar;
        }

        /* renamed from: a */
        public final Object invoke(Unit unit, b.c cVar, kotlin.coroutines.d<? super b.c> dVar) {
            return new a0(this.f34367c, dVar).invokeSuspend(Unit.f39065a);
        }

        /* JADX WARNING: Removed duplicated region for block: B:37:0x00f2  */
        /* JADX WARNING: Removed duplicated region for block: B:40:0x0103  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r8.f34366b
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L_0x002f
                if (r1 == r4) goto L_0x002b
                if (r1 == r3) goto L_0x0022
                if (r1 != r2) goto L_0x001a
                java.lang.Object r0 = r8.f34365a
                java.util.Map r0 = (java.util.Map) r0
                sk.u.b(r9)
                goto L_0x00e8
            L_0x001a:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L_0x0022:
                java.lang.Object r0 = r8.f34365a
                java.util.Map r0 = (java.util.Map) r0
                sk.u.b(r9)
                goto L_0x00d2
            L_0x002b:
                sk.u.b(r9)
                goto L_0x004b
            L_0x002f:
                sk.u.b(r9)
                com.sumsub.sns.core.common.b0 r9 = com.sumsub.sns.core.common.b0.f33428a
                java.util.Locale r9 = r9.getLocale()
                java.lang.String r9 = r9.getLanguage()
                com.sumsub.sns.core.data.source.dynamic.c r1 = r8.f34367c
                com.sumsub.sns.core.data.source.common.b r1 = r1.f34348c
                r8.f34366b = r4
                java.lang.Object r9 = r1.c(r9, r8)
                if (r9 != r0) goto L_0x004b
                return r0
            L_0x004b:
                java.util.Map r9 = (java.util.Map) r9
                java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
                r1.<init>()
                java.util.Set r9 = r9.entrySet()
                java.util.Iterator r9 = r9.iterator()
            L_0x005a:
                boolean r4 = r9.hasNext()
                if (r4 == 0) goto L_0x007a
                java.lang.Object r4 = r9.next()
                java.util.Map$Entry r4 = (java.util.Map.Entry) r4
                java.lang.Object r5 = r4.getValue()
                boolean r5 = r5 instanceof java.lang.String
                if (r5 == 0) goto L_0x005a
                java.lang.Object r5 = r4.getKey()
                java.lang.Object r4 = r4.getValue()
                r1.put(r5, r4)
                goto L_0x005a
            L_0x007a:
                java.util.ArrayList r9 = new java.util.ArrayList
                int r4 = r1.size()
                r9.<init>(r4)
                java.util.Set r1 = r1.entrySet()
                java.util.Iterator r1 = r1.iterator()
            L_0x008b:
                boolean r4 = r1.hasNext()
                if (r4 == 0) goto L_0x00a9
                java.lang.Object r4 = r1.next()
                java.util.Map$Entry r4 = (java.util.Map.Entry) r4
                java.lang.Object r5 = r4.getKey()
                java.lang.Object r4 = r4.getValue()
                java.lang.String r4 = (java.lang.String) r4
                kotlin.Pair r4 = sk.y.a(r5, r4)
                r9.add(r4)
                goto L_0x008b
            L_0x00a9:
                java.util.Map r9 = kotlin.collections.n0.t(r9)
                java.util.Map r9 = kotlin.collections.n0.z(r9)
                com.sumsub.ff.a r1 = com.sumsub.ff.a.f32415a
                com.sumsub.ff.core.a r1 = r1.a()
                boolean r1 = r1.g()
                if (r1 == 0) goto L_0x00d5
                com.sumsub.sns.core.data.source.dynamic.c$a r1 = com.sumsub.sns.core.data.source.dynamic.c.f34344q
                com.sumsub.sns.core.data.source.dynamic.c r2 = r8.f34367c
                com.sumsub.sns.core.data.source.common.b r2 = r2.f34348c
                r8.f34365a = r9
                r8.f34366b = r3
                java.lang.Object r1 = r1.a(r2, r8)
                if (r1 != r0) goto L_0x00d0
                return r0
            L_0x00d0:
                r0 = r9
                r9 = r1
            L_0x00d2:
                java.util.List r9 = (java.util.List) r9
                goto L_0x00ea
            L_0x00d5:
                com.sumsub.sns.core.data.source.dynamic.c r1 = r8.f34367c
                com.sumsub.sns.core.data.source.common.b r1 = r1.f34348c
                r8.f34365a = r9
                r8.f34366b = r2
                java.lang.Object r1 = r1.b(r8)
                if (r1 != r0) goto L_0x00e6
                return r0
            L_0x00e6:
                r0 = r9
                r9 = r1
            L_0x00e8:
                java.util.List r9 = (java.util.List) r9
            L_0x00ea:
                com.sumsub.sns.core.common.b0 r1 = com.sumsub.sns.core.common.b0.f33428a
                com.sumsub.sns.core.data.model.SNSInitConfig r1 = r1.getConf()
                if (r1 != 0) goto L_0x00fd
                com.sumsub.sns.core.data.model.SNSInitConfig r1 = new com.sumsub.sns.core.data.model.SNSInitConfig
                r3 = 0
                r4 = 0
                r5 = 0
                r6 = 7
                r7 = 0
                r2 = r1
                r2.<init>((java.lang.String) r3, (java.lang.String) r4, (java.util.Map) r5, (int) r6, (kotlin.jvm.internal.DefaultConstructorMarker) r7)
            L_0x00fd:
                java.util.Map r1 = r1.getStrings()
                if (r1 == 0) goto L_0x0127
                java.util.Set r1 = r1.entrySet()
                java.util.Iterator r1 = r1.iterator()
            L_0x010b:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L_0x0127
                java.lang.Object r2 = r1.next()
                java.util.Map$Entry r2 = (java.util.Map.Entry) r2
                java.lang.Object r3 = r2.getKey()
                java.lang.String r3 = (java.lang.String) r3
                java.lang.Object r2 = r2.getValue()
                java.lang.String r2 = (java.lang.String) r2
                r0.put(r3, r2)
                goto L_0x010b
            L_0x0127:
                com.sumsub.sns.core.data.source.dynamic.b$c r1 = new com.sumsub.sns.core.data.source.dynamic.b$c
                r1.<init>(r0, r9)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.source.dynamic.c.a0.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H@"}, d2 = {"", "id", "Lcom/sumsub/sns/core/data/model/g;", "<anonymous parameter 1>", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.data.source.dynamic.DataRepositoryImpl$applicantKeeper$1", f = "DataRepositoryImpl.kt", l = {65}, m = "invokeSuspend")
    static final class b extends kotlin.coroutines.jvm.internal.l implements cl.n<String, com.sumsub.sns.core.data.model.g, kotlin.coroutines.d<? super com.sumsub.sns.core.data.model.g>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f34368a;

        /* renamed from: b  reason: collision with root package name */
        /* synthetic */ Object f34369b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ c f34370c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(c cVar, kotlin.coroutines.d<? super b> dVar) {
            super(3, dVar);
            this.f34370c = cVar;
        }

        /* renamed from: a */
        public final Object invoke(String str, com.sumsub.sns.core.data.model.g gVar, kotlin.coroutines.d<? super com.sumsub.sns.core.data.model.g> dVar) {
            b bVar = new b(this.f34370c, dVar);
            bVar.f34369b = str;
            return bVar.invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f34368a;
            if (i10 == 0) {
                sk.u.b(obj);
                String str = (String) this.f34369b;
                com.sumsub.sns.core.data.source.common.b b10 = this.f34370c.f34348c;
                if (str == null) {
                    str = this.f34370c.f34346a.d();
                }
                this.f34368a = 1;
                obj = b10.e(str, this);
                if (obj == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                sk.u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return com.sumsub.sns.core.data.model.remote.response.e.a((d.c.C0561d) obj);
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.data.source.dynamic.DataRepositoryImpl", f = "DataRepositoryImpl.kt", l = {241}, m = "updateApplicant")
    static final class b0 extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f34371a;

        /* renamed from: b  reason: collision with root package name */
        /* synthetic */ Object f34372b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ c f34373c;

        /* renamed from: d  reason: collision with root package name */
        int f34374d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b0(c cVar, kotlin.coroutines.d<? super b0> dVar) {
            super(dVar);
            this.f34373c = cVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f34372b = obj;
            this.f34374d |= Integer.MIN_VALUE;
            return this.f34373c.a((com.sumsub.sns.core.data.model.g) null, (kotlin.coroutines.d<? super Unit>) this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H@"}, d2 = {"", "reinit", "Lcom/sumsub/sns/core/data/model/e;", "current", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.data.source.dynamic.DataRepositoryImpl$configKeeper$1", f = "DataRepositoryImpl.kt", l = {90, 111}, m = "invokeSuspend")
    /* renamed from: com.sumsub.sns.core.data.source.dynamic.c$c  reason: collision with other inner class name */
    static final class C0577c extends kotlin.coroutines.jvm.internal.l implements cl.n<Boolean, com.sumsub.sns.core.data.model.e, kotlin.coroutines.d<? super com.sumsub.sns.core.data.model.e>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f34375a;

        /* renamed from: b  reason: collision with root package name */
        /* synthetic */ Object f34376b;

        /* renamed from: c  reason: collision with root package name */
        /* synthetic */ Object f34377c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ c f34378d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0577c(c cVar, kotlin.coroutines.d<? super C0577c> dVar) {
            super(3, dVar);
            this.f34378d = cVar;
        }

        /* renamed from: a */
        public final Object invoke(Boolean bool, com.sumsub.sns.core.data.model.e eVar, kotlin.coroutines.d<? super com.sumsub.sns.core.data.model.e> dVar) {
            C0577c cVar = new C0577c(this.f34378d, dVar);
            cVar.f34376b = bool;
            cVar.f34377c = eVar;
            return cVar.invokeSuspend(Unit.f39065a);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:232:0x038e, code lost:
            if (r0 == null) goto L_0x0397;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:343:0x054c, code lost:
            if (r0 != null) goto L_0x055b;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:96:0x018b, code lost:
            if (r3 == null) goto L_0x018d;
         */
        /* JADX WARNING: Removed duplicated region for block: B:100:0x0195  */
        /* JADX WARNING: Removed duplicated region for block: B:103:0x019c  */
        /* JADX WARNING: Removed duplicated region for block: B:109:0x01ac  */
        /* JADX WARNING: Removed duplicated region for block: B:115:0x01bc  */
        /* JADX WARNING: Removed duplicated region for block: B:121:0x01cc  */
        /* JADX WARNING: Removed duplicated region for block: B:129:0x01e2  */
        /* JADX WARNING: Removed duplicated region for block: B:130:0x01e7  */
        /* JADX WARNING: Removed duplicated region for block: B:133:0x01ee  */
        /* JADX WARNING: Removed duplicated region for block: B:179:0x02ac  */
        /* JADX WARNING: Removed duplicated region for block: B:229:0x0383  */
        /* JADX WARNING: Removed duplicated region for block: B:233:0x0391  */
        /* JADX WARNING: Removed duplicated region for block: B:235:0x0399  */
        /* JADX WARNING: Removed duplicated region for block: B:236:0x039e  */
        /* JADX WARNING: Removed duplicated region for block: B:242:0x03ad  */
        /* JADX WARNING: Removed duplicated region for block: B:243:0x03b2  */
        /* JADX WARNING: Removed duplicated region for block: B:246:0x03b9  */
        /* JADX WARNING: Removed duplicated region for block: B:290:0x046f  */
        /* JADX WARNING: Removed duplicated region for block: B:29:0x00a4  */
        /* JADX WARNING: Removed duplicated region for block: B:340:0x0541  */
        /* JADX WARNING: Removed duplicated region for block: B:344:0x054f  */
        /* JADX WARNING: Removed duplicated region for block: B:346:0x0555  */
        /* JADX WARNING: Removed duplicated region for block: B:347:0x055a  */
        /* JADX WARNING: Removed duplicated region for block: B:350:0x0567  */
        /* JADX WARNING: Removed duplicated region for block: B:363:0x0182 A[SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:36:0x00b7  */
        /* JADX WARNING: Removed duplicated region for block: B:372:0x02af A[SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:381:0x0386 A[SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:390:0x0472 A[SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:399:0x0544 A[SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:43:0x00ca  */
        /* JADX WARNING: Removed duplicated region for block: B:49:0x00da  */
        /* JADX WARNING: Removed duplicated region for block: B:93:0x017f  */
        /* JADX WARNING: Removed duplicated region for block: B:98:0x018f  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r26) {
            /*
                r25 = this;
                r0 = r25
                java.lang.Object r1 = vk.d.f()
                int r2 = r0.f34375a
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L_0x0029
                if (r2 == r4) goto L_0x001f
                if (r2 != r3) goto L_0x0017
                sk.u.b(r26)
                r2 = r26
                goto L_0x05aa
            L_0x0017:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r1
            L_0x001f:
                java.lang.Object r1 = r0.f34376b
                com.sumsub.sns.core.data.model.e r1 = (com.sumsub.sns.core.data.model.e) r1
                sk.u.b(r26)
                r2 = r26
                goto L_0x0079
            L_0x0029:
                sk.u.b(r26)
                java.lang.Object r2 = r0.f34376b
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                java.lang.Object r6 = r0.f34377c
                com.sumsub.sns.core.data.model.e r6 = (com.sumsub.sns.core.data.model.e) r6
                com.sumsub.sns.core.common.b0 r7 = com.sumsub.sns.core.common.b0.f33428a
                java.util.Locale r8 = r7.getLocale()
                java.lang.String r8 = r8.getLanguage()
                com.sumsub.log.a r9 = com.sumsub.log.a.f32454a
                com.sumsub.sns.core.data.source.dynamic.c r10 = r0.f34378d
                java.lang.String r10 = com.sumsub.log.c.a(r10)
                java.lang.StringBuilder r11 = new java.lang.StringBuilder
                r11.<init>()
                java.lang.String r12 = "updating config, reinit="
                r11.append(r12)
                r11.append(r2)
                java.lang.String r11 = r11.toString()
                r12 = 0
                r13 = 4
                r14 = 0
                wg.a.c(r9, r10, r11, r12, r13, r14)
                java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.b.a(r4)
                boolean r2 = kotlin.jvm.internal.Intrinsics.a(r2, r9)
                if (r2 == 0) goto L_0x0587
                com.sumsub.sns.core.data.source.dynamic.c r2 = r0.f34378d
                com.sumsub.sns.core.data.source.common.b r2 = r2.f34348c
                r0.f34376b = r6
                r0.f34375a = r4
                java.lang.Object r2 = r2.a((java.lang.String) r8, (kotlin.coroutines.d<? super com.sumsub.sns.core.data.model.remote.i>) r0)
                if (r2 != r1) goto L_0x0078
                return r1
            L_0x0078:
                r1 = r6
            L_0x0079:
                com.sumsub.sns.core.data.model.remote.i r2 = (com.sumsub.sns.core.data.model.remote.i) r2
                java.lang.String r3 = r2.t()
                if (r3 != 0) goto L_0x008d
                if (r1 == 0) goto L_0x0088
                java.lang.String r3 = r1.r()
                goto L_0x0089
            L_0x0088:
                r3 = 0
            L_0x0089:
                if (r3 != 0) goto L_0x008d
                java.lang.String r3 = "<unknown>"
            L_0x008d:
                r7 = r3
                java.lang.String r3 = r2.p()
                if (r3 != 0) goto L_0x009d
                if (r1 == 0) goto L_0x009b
                java.lang.String r3 = r1.p()
                goto L_0x009d
            L_0x009b:
                r10 = 0
                goto L_0x009e
            L_0x009d:
                r10 = r3
            L_0x009e:
                com.sumsub.sns.core.data.model.FlowActionType r3 = r2.r()
                if (r3 != 0) goto L_0x00b0
                if (r1 == 0) goto L_0x00ab
                com.sumsub.sns.core.data.model.FlowActionType r3 = r1.q()
                goto L_0x00ac
            L_0x00ab:
                r3 = 0
            L_0x00ac:
                if (r3 != 0) goto L_0x00b0
                com.sumsub.sns.core.data.model.FlowActionType r3 = com.sumsub.sns.core.data.model.FlowActionType.None
            L_0x00b0:
                r11 = r3
                com.sumsub.sns.core.data.model.FlowType r3 = r2.F()
                if (r3 != 0) goto L_0x00c3
                if (r1 == 0) goto L_0x00be
                com.sumsub.sns.core.data.model.FlowType r3 = r1.x()
                goto L_0x00bf
            L_0x00be:
                r3 = 0
            L_0x00bf:
                if (r3 != 0) goto L_0x00c3
                com.sumsub.sns.core.data.model.FlowType r3 = com.sumsub.sns.core.data.model.FlowType.Standalone
            L_0x00c3:
                r8 = r3
                java.lang.String r3 = r2.H()
                if (r3 != 0) goto L_0x00d3
                if (r1 == 0) goto L_0x00d1
                java.lang.String r3 = r1.y()
                goto L_0x00d3
            L_0x00d1:
                r9 = 0
                goto L_0x00d4
            L_0x00d3:
                r9 = r3
            L_0x00d4:
                java.util.Map r3 = r2.N()
                if (r3 == 0) goto L_0x018d
                java.util.ArrayList r6 = new java.util.ArrayList
                r6.<init>()
                java.util.Set r3 = r3.entrySet()
                java.util.Iterator r3 = r3.iterator()
            L_0x00e7:
                boolean r12 = r3.hasNext()
                if (r12 == 0) goto L_0x0187
                java.lang.Object r12 = r3.next()
                java.util.Map$Entry r12 = (java.util.Map.Entry) r12
                java.lang.Object r13 = r12.getKey()
                boolean r14 = r13 instanceof java.lang.String
                if (r14 != 0) goto L_0x00fc
                r13 = 0
            L_0x00fc:
                java.lang.String r13 = (java.lang.String) r13
                if (r13 != 0) goto L_0x0104
            L_0x0100:
                r26 = r3
                goto L_0x017c
            L_0x0104:
                java.lang.Object r12 = r12.getValue()
                boolean r14 = r12 instanceof java.util.Map
                if (r14 == 0) goto L_0x010f
                java.util.Map r12 = (java.util.Map) r12
                goto L_0x0110
            L_0x010f:
                r12 = 0
            L_0x0110:
                if (r12 == 0) goto L_0x0100
                java.util.Set r14 = r12.keySet()
                if (r14 == 0) goto L_0x0100
                java.util.ArrayList r15 = new java.util.ArrayList
                r15.<init>()
                java.util.Iterator r14 = r14.iterator()
            L_0x0121:
                boolean r16 = r14.hasNext()
                if (r16 == 0) goto L_0x0134
                java.lang.Object r5 = r14.next()
                boolean r4 = r5 instanceof java.lang.Object
                if (r4 == 0) goto L_0x0132
                r15.add(r5)
            L_0x0132:
                r4 = 1
                goto L_0x0121
            L_0x0134:
                java.util.ArrayList r4 = new java.util.ArrayList
                r4.<init>()
                java.util.Iterator r5 = r15.iterator()
            L_0x013d:
                boolean r14 = r5.hasNext()
                if (r14 == 0) goto L_0x0163
                java.lang.Object r14 = r5.next()
                java.lang.Object r15 = r12.get(r14)
                r26 = r3
                boolean r3 = r15 instanceof java.lang.Object
                if (r3 == 0) goto L_0x0152
                goto L_0x0153
            L_0x0152:
                r15 = 0
            L_0x0153:
                if (r15 == 0) goto L_0x015a
                kotlin.Pair r3 = sk.y.a(r14, r15)
                goto L_0x015b
            L_0x015a:
                r3 = 0
            L_0x015b:
                if (r3 == 0) goto L_0x0160
                r4.add(r3)
            L_0x0160:
                r3 = r26
                goto L_0x013d
            L_0x0163:
                r26 = r3
                boolean r3 = r4.isEmpty()
                r5 = 1
                r3 = r3 ^ r5
                if (r3 == 0) goto L_0x016e
                goto L_0x016f
            L_0x016e:
                r4 = 0
            L_0x016f:
                if (r4 == 0) goto L_0x017c
                java.util.Map r3 = kotlin.collections.n0.t(r4)
                if (r3 == 0) goto L_0x017c
                kotlin.Pair r3 = sk.y.a(r13, r3)
                goto L_0x017d
            L_0x017c:
                r3 = 0
            L_0x017d:
                if (r3 == 0) goto L_0x0182
                r6.add(r3)
            L_0x0182:
                r3 = r26
                r4 = 1
                goto L_0x00e7
            L_0x0187:
                java.util.Map r3 = kotlin.collections.n0.t(r6)
                if (r3 != 0) goto L_0x0193
            L_0x018d:
                if (r1 == 0) goto L_0x0195
                java.util.Map r3 = r1.B()
            L_0x0193:
                r12 = r3
                goto L_0x0196
            L_0x0195:
                r12 = 0
            L_0x0196:
                java.util.Map r3 = r2.v()
                if (r3 != 0) goto L_0x01a5
                if (r1 == 0) goto L_0x01a3
                java.util.Map r3 = r1.u()
                goto L_0x01a5
            L_0x01a3:
                r13 = 0
                goto L_0x01a6
            L_0x01a5:
                r13 = r3
            L_0x01a6:
                java.util.Map r3 = r2.R()
                if (r3 != 0) goto L_0x01b5
                if (r1 == 0) goto L_0x01b3
                java.util.Map r3 = r1.D()
                goto L_0x01b5
            L_0x01b3:
                r14 = 0
                goto L_0x01b6
            L_0x01b5:
                r14 = r3
            L_0x01b6:
                java.util.Map r3 = r2.L()
                if (r3 != 0) goto L_0x01c5
                if (r1 == 0) goto L_0x01c3
                java.util.Map r3 = r1.A()
                goto L_0x01c5
            L_0x01c3:
                r15 = 0
                goto L_0x01c6
            L_0x01c5:
                r15 = r3
            L_0x01c6:
                java.util.Map r3 = r2.J()
                if (r3 != 0) goto L_0x01d4
                if (r1 == 0) goto L_0x01d3
                java.util.Map r3 = r1.z()
                goto L_0x01d4
            L_0x01d3:
                r3 = 0
            L_0x01d4:
                java.util.Map r4 = r2.P()
                if (r4 == 0) goto L_0x01e0
                java.util.Map r4 = com.sumsub.sns.core.common.h.c((java.util.Map<java.lang.String, ? extends java.lang.Object>) r4)
                if (r4 != 0) goto L_0x01e8
            L_0x01e0:
                if (r1 == 0) goto L_0x01e7
                java.util.Map r4 = r1.C()
                goto L_0x01e8
            L_0x01e7:
                r4 = 0
            L_0x01e8:
                java.util.Map r5 = r2.N()
                if (r5 == 0) goto L_0x0391
                java.util.ArrayList r6 = new java.util.ArrayList
                r6.<init>()
                java.util.Set r5 = r5.entrySet()
                java.util.Iterator r5 = r5.iterator()
            L_0x01fb:
                boolean r18 = r5.hasNext()
                if (r18 == 0) goto L_0x02bb
                java.lang.Object r18 = r5.next()
                java.util.Map$Entry r18 = (java.util.Map.Entry) r18
                r26 = r5
                java.lang.Object r5 = r18.getKey()
                boolean r0 = r5 instanceof java.lang.String
                if (r0 != 0) goto L_0x0212
                r5 = 0
            L_0x0212:
                java.lang.String r5 = (java.lang.String) r5
                if (r5 != 0) goto L_0x021e
                r19 = r3
                r18 = r4
            L_0x021a:
                r20 = r15
                goto L_0x02a9
            L_0x021e:
                java.lang.Object r0 = r18.getValue()
                r18 = r4
                boolean r4 = r0 instanceof java.util.Map
                if (r4 == 0) goto L_0x022b
                java.util.Map r0 = (java.util.Map) r0
                goto L_0x022c
            L_0x022b:
                r0 = 0
            L_0x022c:
                if (r0 == 0) goto L_0x02a5
                java.util.Set r4 = r0.keySet()
                if (r4 == 0) goto L_0x02a5
                r19 = r3
                java.util.ArrayList r3 = new java.util.ArrayList
                r3.<init>()
                java.util.Iterator r4 = r4.iterator()
            L_0x023f:
                boolean r20 = r4.hasNext()
                if (r20 == 0) goto L_0x0259
                r20 = r15
                java.lang.Object r15 = r4.next()
                r21 = r4
                boolean r4 = r15 instanceof java.lang.Object
                if (r4 == 0) goto L_0x0254
                r3.add(r15)
            L_0x0254:
                r15 = r20
                r4 = r21
                goto L_0x023f
            L_0x0259:
                r20 = r15
                java.util.ArrayList r4 = new java.util.ArrayList
                r4.<init>()
                java.util.Iterator r3 = r3.iterator()
            L_0x0264:
                boolean r15 = r3.hasNext()
                if (r15 == 0) goto L_0x028e
                java.lang.Object r15 = r3.next()
                r21 = r3
                java.lang.Object r3 = r0.get(r15)
                r22 = r0
                boolean r0 = r3 instanceof java.lang.Object
                if (r0 == 0) goto L_0x027b
                goto L_0x027c
            L_0x027b:
                r3 = 0
            L_0x027c:
                if (r3 == 0) goto L_0x0283
                kotlin.Pair r0 = sk.y.a(r15, r3)
                goto L_0x0284
            L_0x0283:
                r0 = 0
            L_0x0284:
                if (r0 == 0) goto L_0x0289
                r4.add(r0)
            L_0x0289:
                r3 = r21
                r0 = r22
                goto L_0x0264
            L_0x028e:
                boolean r0 = r4.isEmpty()
                r3 = 1
                r0 = r0 ^ r3
                if (r0 == 0) goto L_0x0297
                goto L_0x0298
            L_0x0297:
                r4 = 0
            L_0x0298:
                if (r4 == 0) goto L_0x02a9
                java.util.Map r0 = kotlin.collections.n0.t(r4)
                if (r0 == 0) goto L_0x02a9
                kotlin.Pair r0 = sk.y.a(r5, r0)
                goto L_0x02aa
            L_0x02a5:
                r19 = r3
                goto L_0x021a
            L_0x02a9:
                r0 = 0
            L_0x02aa:
                if (r0 == 0) goto L_0x02af
                r6.add(r0)
            L_0x02af:
                r0 = r25
                r5 = r26
                r4 = r18
                r3 = r19
                r15 = r20
                goto L_0x01fb
            L_0x02bb:
                r19 = r3
                r18 = r4
                r20 = r15
                java.util.Map r0 = kotlin.collections.n0.t(r6)
                if (r0 == 0) goto L_0x0397
                java.lang.String r3 = "countryStates"
                java.lang.Object r0 = r0.get(r3)
                java.util.Map r0 = (java.util.Map) r0
                if (r0 == 0) goto L_0x0397
                java.util.ArrayList r3 = new java.util.ArrayList
                r3.<init>()
                java.util.Set r0 = r0.entrySet()
                java.util.Iterator r0 = r0.iterator()
            L_0x02de:
                boolean r4 = r0.hasNext()
                if (r4 == 0) goto L_0x038a
                java.lang.Object r4 = r0.next()
                java.util.Map$Entry r4 = (java.util.Map.Entry) r4
                java.lang.Object r5 = r4.getKey()
                boolean r6 = r5 instanceof java.lang.String
                if (r6 != 0) goto L_0x02f3
                r5 = 0
            L_0x02f3:
                java.lang.String r5 = (java.lang.String) r5
                if (r5 != 0) goto L_0x02fb
            L_0x02f7:
                r26 = r0
                goto L_0x0380
            L_0x02fb:
                java.lang.Object r4 = r4.getValue()
                boolean r6 = r4 instanceof java.util.Map
                if (r6 == 0) goto L_0x0306
                java.util.Map r4 = (java.util.Map) r4
                goto L_0x0307
            L_0x0306:
                r4 = 0
            L_0x0307:
                if (r4 == 0) goto L_0x02f7
                java.util.Set r6 = r4.keySet()
                if (r6 == 0) goto L_0x02f7
                java.util.ArrayList r15 = new java.util.ArrayList
                r15.<init>()
                java.util.Iterator r6 = r6.iterator()
            L_0x0318:
                boolean r21 = r6.hasNext()
                if (r21 == 0) goto L_0x0332
                r26 = r0
                java.lang.Object r0 = r6.next()
                r21 = r6
                boolean r6 = r0 instanceof java.lang.String
                if (r6 == 0) goto L_0x032d
                r15.add(r0)
            L_0x032d:
                r0 = r26
                r6 = r21
                goto L_0x0318
            L_0x0332:
                r26 = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                java.util.Iterator r6 = r15.iterator()
            L_0x033d:
                boolean r15 = r6.hasNext()
                if (r15 == 0) goto L_0x0369
                java.lang.Object r15 = r6.next()
                r21 = r6
                java.lang.Object r6 = r4.get(r15)
                r22 = r4
                boolean r4 = r6 instanceof java.lang.String
                if (r4 == 0) goto L_0x0354
                goto L_0x0355
            L_0x0354:
                r6 = 0
            L_0x0355:
                if (r6 == 0) goto L_0x035e
                java.lang.String r6 = (java.lang.String) r6
                kotlin.Pair r4 = sk.y.a(r15, r6)
                goto L_0x035f
            L_0x035e:
                r4 = 0
            L_0x035f:
                if (r4 == 0) goto L_0x0364
                r0.add(r4)
            L_0x0364:
                r6 = r21
                r4 = r22
                goto L_0x033d
            L_0x0369:
                boolean r4 = r0.isEmpty()
                r6 = 1
                r4 = r4 ^ r6
                if (r4 == 0) goto L_0x0372
                goto L_0x0373
            L_0x0372:
                r0 = 0
            L_0x0373:
                if (r0 == 0) goto L_0x0380
                java.util.Map r0 = kotlin.collections.n0.t(r0)
                if (r0 == 0) goto L_0x0380
                kotlin.Pair r0 = sk.y.a(r5, r0)
                goto L_0x0381
            L_0x0380:
                r0 = 0
            L_0x0381:
                if (r0 == 0) goto L_0x0386
                r3.add(r0)
            L_0x0386:
                r0 = r26
                goto L_0x02de
            L_0x038a:
                java.util.Map r0 = kotlin.collections.n0.t(r3)
                if (r0 != 0) goto L_0x039f
                goto L_0x0397
            L_0x0391:
                r19 = r3
                r18 = r4
                r20 = r15
            L_0x0397:
                if (r1 == 0) goto L_0x039e
                java.util.Map r0 = r1.t()
                goto L_0x039f
            L_0x039e:
                r0 = 0
            L_0x039f:
                com.sumsub.sns.core.data.model.remote.a r3 = r2.x()
                if (r3 == 0) goto L_0x03ab
                java.util.Map r3 = com.sumsub.sns.core.data.model.f.a((com.sumsub.sns.core.data.model.remote.a) r3)
                if (r3 != 0) goto L_0x03b3
            L_0x03ab:
                if (r1 == 0) goto L_0x03b2
                java.util.Map r3 = r1.v()
                goto L_0x03b3
            L_0x03b2:
                r3 = 0
            L_0x03b3:
                java.util.Map r4 = r2.N()
                if (r4 == 0) goto L_0x054f
                java.util.ArrayList r5 = new java.util.ArrayList
                r5.<init>()
                java.util.Set r4 = r4.entrySet()
                java.util.Iterator r4 = r4.iterator()
            L_0x03c6:
                boolean r6 = r4.hasNext()
                if (r6 == 0) goto L_0x047a
                java.lang.Object r6 = r4.next()
                java.util.Map$Entry r6 = (java.util.Map.Entry) r6
                java.lang.Object r15 = r6.getKey()
                r26 = r4
                boolean r4 = r15 instanceof java.lang.String
                if (r4 != 0) goto L_0x03dd
                r15 = 0
            L_0x03dd:
                java.lang.String r15 = (java.lang.String) r15
                if (r15 != 0) goto L_0x03e7
            L_0x03e1:
                r22 = r0
                r21 = r3
                goto L_0x046c
            L_0x03e7:
                java.lang.Object r4 = r6.getValue()
                boolean r6 = r4 instanceof java.util.Map
                if (r6 == 0) goto L_0x03f2
                java.util.Map r4 = (java.util.Map) r4
                goto L_0x03f3
            L_0x03f2:
                r4 = 0
            L_0x03f3:
                if (r4 == 0) goto L_0x03e1
                java.util.Set r6 = r4.keySet()
                if (r6 == 0) goto L_0x03e1
                r21 = r3
                java.util.ArrayList r3 = new java.util.ArrayList
                r3.<init>()
                java.util.Iterator r6 = r6.iterator()
            L_0x0406:
                boolean r22 = r6.hasNext()
                if (r22 == 0) goto L_0x0420
                r22 = r0
                java.lang.Object r0 = r6.next()
                r23 = r6
                boolean r6 = r0 instanceof java.lang.Object
                if (r6 == 0) goto L_0x041b
                r3.add(r0)
            L_0x041b:
                r0 = r22
                r6 = r23
                goto L_0x0406
            L_0x0420:
                r22 = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                java.util.Iterator r3 = r3.iterator()
            L_0x042b:
                boolean r6 = r3.hasNext()
                if (r6 == 0) goto L_0x0455
                java.lang.Object r6 = r3.next()
                r23 = r3
                java.lang.Object r3 = r4.get(r6)
                r24 = r4
                boolean r4 = r3 instanceof java.lang.Object
                if (r4 == 0) goto L_0x0442
                goto L_0x0443
            L_0x0442:
                r3 = 0
            L_0x0443:
                if (r3 == 0) goto L_0x044a
                kotlin.Pair r3 = sk.y.a(r6, r3)
                goto L_0x044b
            L_0x044a:
                r3 = 0
            L_0x044b:
                if (r3 == 0) goto L_0x0450
                r0.add(r3)
            L_0x0450:
                r3 = r23
                r4 = r24
                goto L_0x042b
            L_0x0455:
                boolean r3 = r0.isEmpty()
                r4 = 1
                r3 = r3 ^ r4
                if (r3 == 0) goto L_0x045e
                goto L_0x045f
            L_0x045e:
                r0 = 0
            L_0x045f:
                if (r0 == 0) goto L_0x046c
                java.util.Map r0 = kotlin.collections.n0.t(r0)
                if (r0 == 0) goto L_0x046c
                kotlin.Pair r0 = sk.y.a(r15, r0)
                goto L_0x046d
            L_0x046c:
                r0 = 0
            L_0x046d:
                if (r0 == 0) goto L_0x0472
                r5.add(r0)
            L_0x0472:
                r4 = r26
                r3 = r21
                r0 = r22
                goto L_0x03c6
            L_0x047a:
                r22 = r0
                r21 = r3
                java.util.Map r0 = kotlin.collections.n0.t(r5)
                if (r0 == 0) goto L_0x0553
                java.lang.String r3 = "countryDependingFields"
                java.lang.Object r0 = r0.get(r3)
                java.util.Map r0 = (java.util.Map) r0
                if (r0 == 0) goto L_0x0553
                java.util.ArrayList r3 = new java.util.ArrayList
                r3.<init>()
                java.util.Set r0 = r0.entrySet()
                java.util.Iterator r0 = r0.iterator()
            L_0x049b:
                boolean r4 = r0.hasNext()
                if (r4 == 0) goto L_0x0548
                java.lang.Object r4 = r0.next()
                java.util.Map$Entry r4 = (java.util.Map.Entry) r4
                java.lang.Object r5 = r4.getKey()
                boolean r6 = r5 instanceof java.lang.String
                if (r6 != 0) goto L_0x04b0
                r5 = 0
            L_0x04b0:
                java.lang.String r5 = (java.lang.String) r5
                if (r5 != 0) goto L_0x04b9
            L_0x04b4:
                r26 = r0
                r6 = 1
                goto L_0x053e
            L_0x04b9:
                java.lang.Object r4 = r4.getValue()
                boolean r6 = r4 instanceof java.util.Map
                if (r6 == 0) goto L_0x04c4
                java.util.Map r4 = (java.util.Map) r4
                goto L_0x04c5
            L_0x04c4:
                r4 = 0
            L_0x04c5:
                if (r4 == 0) goto L_0x04b4
                java.util.Set r6 = r4.keySet()
                if (r6 == 0) goto L_0x04b4
                java.util.ArrayList r15 = new java.util.ArrayList
                r15.<init>()
                java.util.Iterator r6 = r6.iterator()
            L_0x04d6:
                boolean r23 = r6.hasNext()
                if (r23 == 0) goto L_0x04f0
                r26 = r0
                java.lang.Object r0 = r6.next()
                r23 = r6
                boolean r6 = r0 instanceof java.lang.String
                if (r6 == 0) goto L_0x04eb
                r15.add(r0)
            L_0x04eb:
                r0 = r26
                r6 = r23
                goto L_0x04d6
            L_0x04f0:
                r26 = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                java.util.Iterator r6 = r15.iterator()
            L_0x04fb:
                boolean r15 = r6.hasNext()
                if (r15 == 0) goto L_0x0527
                java.lang.Object r15 = r6.next()
                r23 = r6
                java.lang.Object r6 = r4.get(r15)
                r24 = r4
                boolean r4 = r6 instanceof java.lang.String
                if (r4 == 0) goto L_0x0512
                goto L_0x0513
            L_0x0512:
                r6 = 0
            L_0x0513:
                if (r6 == 0) goto L_0x051c
                java.lang.String r6 = (java.lang.String) r6
                kotlin.Pair r4 = sk.y.a(r15, r6)
                goto L_0x051d
            L_0x051c:
                r4 = 0
            L_0x051d:
                if (r4 == 0) goto L_0x0522
                r0.add(r4)
            L_0x0522:
                r6 = r23
                r4 = r24
                goto L_0x04fb
            L_0x0527:
                boolean r4 = r0.isEmpty()
                r6 = 1
                r4 = r4 ^ r6
                if (r4 == 0) goto L_0x0530
                goto L_0x0531
            L_0x0530:
                r0 = 0
            L_0x0531:
                if (r0 == 0) goto L_0x053e
                java.util.Map r0 = kotlin.collections.n0.t(r0)
                if (r0 == 0) goto L_0x053e
                kotlin.Pair r0 = sk.y.a(r5, r0)
                goto L_0x053f
            L_0x053e:
                r0 = 0
            L_0x053f:
                if (r0 == 0) goto L_0x0544
                r3.add(r0)
            L_0x0544:
                r0 = r26
                goto L_0x049b
            L_0x0548:
                java.util.Map r0 = kotlin.collections.n0.t(r3)
                if (r0 == 0) goto L_0x0553
                goto L_0x055b
            L_0x054f:
                r22 = r0
                r21 = r3
            L_0x0553:
                if (r1 == 0) goto L_0x055a
                java.util.Map r0 = r1.s()
                goto L_0x055b
            L_0x055a:
                r0 = 0
            L_0x055b:
                com.sumsub.sns.core.data.model.v$a r3 = com.sumsub.sns.core.data.model.v.f34127c
                java.util.Map r2 = r2.N()
                java.util.Map r2 = r3.b(r2)
                if (r2 != 0) goto L_0x0570
                if (r1 == 0) goto L_0x056f
                java.util.Map r5 = r1.w()
                r2 = r5
                goto L_0x0570
            L_0x056f:
                r2 = 0
            L_0x0570:
                com.sumsub.sns.core.data.model.e r1 = new com.sumsub.sns.core.data.model.e
                r6 = r1
                r15 = r20
                r16 = r19
                r17 = r18
                r18 = r22
                r19 = r21
                r20 = r0
                r21 = r2
                r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
                r0 = r25
                goto L_0x05b0
            L_0x0587:
                com.sumsub.sns.core.data.source.dynamic.c r2 = r0.f34378d
                com.sumsub.sns.core.data.source.common.b r2 = r2.f34348c
                com.sumsub.sns.core.data.model.SNSInitConfig r4 = r7.getConf()
                if (r4 != 0) goto L_0x059e
                com.sumsub.sns.core.data.model.SNSInitConfig r4 = new com.sumsub.sns.core.data.model.SNSInitConfig
                r10 = 0
                r11 = 0
                r12 = 0
                r13 = 7
                r14 = 0
                r9 = r4
                r9.<init>((java.lang.String) r10, (java.lang.String) r11, (java.util.Map) r12, (int) r13, (kotlin.jvm.internal.DefaultConstructorMarker) r14)
            L_0x059e:
                r5 = 0
                r0.f34376b = r5
                r0.f34375a = r3
                java.lang.Object r2 = r2.a((com.sumsub.sns.core.data.model.SNSInitConfig) r4, (java.lang.String) r8, (kotlin.coroutines.d<? super com.sumsub.sns.core.data.model.remote.i>) r0)
                if (r2 != r1) goto L_0x05aa
                return r1
            L_0x05aa:
                com.sumsub.sns.core.data.model.remote.i r2 = (com.sumsub.sns.core.data.model.remote.i) r2
                com.sumsub.sns.core.data.model.e r1 = com.sumsub.sns.core.data.model.remote.j.a(r2)
            L_0x05b0:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.source.dynamic.c.C0577c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.data.source.dynamic.DataRepositoryImpl", f = "DataRepositoryImpl.kt", l = {269, 270}, m = "updateDataPart")
    static final class c0<T> extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f34379a;

        /* renamed from: b  reason: collision with root package name */
        Object f34380b;

        /* renamed from: c  reason: collision with root package name */
        Object f34381c;

        /* renamed from: d  reason: collision with root package name */
        /* synthetic */ Object f34382d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ c f34383e;

        /* renamed from: f  reason: collision with root package name */
        int f34384f;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c0(c cVar, kotlin.coroutines.d<? super c0> dVar) {
            super(dVar);
            this.f34383e = cVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f34382d = obj;
            this.f34384f |= Integer.MIN_VALUE;
            return this.f34383e.a(null, (Function1) null, this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H@"}, d2 = {"", "<anonymous parameter 0>", "Lcom/sumsub/sns/core/data/model/s;", "<anonymous parameter 1>", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.data.source.dynamic.DataRepositoryImpl$documentsKeeper$1", f = "DataRepositoryImpl.kt", l = {73}, m = "invokeSuspend")
    static final class d extends kotlin.coroutines.jvm.internal.l implements cl.n<Unit, com.sumsub.sns.core.data.model.s, kotlin.coroutines.d<? super com.sumsub.sns.core.data.model.s>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f34385a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c f34386b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(c cVar, kotlin.coroutines.d<? super d> dVar) {
            super(3, dVar);
            this.f34386b = cVar;
        }

        /* renamed from: a */
        public final Object invoke(Unit unit, com.sumsub.sns.core.data.model.s sVar, kotlin.coroutines.d<? super com.sumsub.sns.core.data.model.s> dVar) {
            return new d(this.f34386b, dVar).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Document.b bVar;
            Object f10 = d.f();
            int i10 = this.f34385a;
            if (i10 == 0) {
                sk.u.b(obj);
                com.sumsub.sns.core.data.source.common.b b10 = this.f34386b.f34348c;
                this.f34385a = 1;
                obj = b10.c(this);
                if (obj == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                sk.u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            com.sumsub.sns.core.data.model.remote.response.f fVar = (com.sumsub.sns.core.data.model.remote.response.f) obj;
            Map<DocumentType, com.sumsub.sns.core.data.model.remote.l> f11 = fVar.f();
            ArrayList arrayList = new ArrayList(f11.size());
            for (Map.Entry next : f11.entrySet()) {
                DocumentType documentType = (DocumentType) next.getKey();
                com.sumsub.sns.core.data.model.remote.l lVar = (com.sumsub.sns.core.data.model.remote.l) next.getValue();
                if (lVar != null) {
                    bVar = com.sumsub.sns.core.data.model.remote.m.a(lVar);
                } else {
                    bVar = null;
                }
                arrayList.add(new Document(documentType, bVar));
            }
            return new com.sumsub.sns.core.data.model.s(fVar.d(), z.T0(arrayList), fVar.h());
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.data.source.dynamic.DataRepositoryImpl", f = "DataRepositoryImpl.kt", l = {293}, m = "updateDocumentStatusAndApplicant")
    static final class d0 extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f34387a;

        /* renamed from: b  reason: collision with root package name */
        Object f34388b;

        /* renamed from: c  reason: collision with root package name */
        /* synthetic */ Object f34389c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ c f34390d;

        /* renamed from: e  reason: collision with root package name */
        int f34391e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d0(c cVar, kotlin.coroutines.d<? super d0> dVar) {
            super(dVar);
            this.f34390d = cVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f34389c = obj;
            this.f34391e |= Integer.MIN_VALUE;
            return this.f34390d.a((m0) null, (kotlin.coroutines.d<? super Unit>) this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H@"}, d2 = {"", "<anonymous parameter 0>", "Lcom/sumsub/sns/core/data/source/dynamic/b$b;", "<anonymous parameter 1>", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.data.source.dynamic.DataRepositoryImpl$featureFlagsKeeper$1", f = "DataRepositoryImpl.kt", l = {143}, m = "invokeSuspend")
    static final class e extends kotlin.coroutines.jvm.internal.l implements cl.n<Unit, b.C0575b, kotlin.coroutines.d<? super b.C0575b>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f34392a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c f34393b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(c cVar, kotlin.coroutines.d<? super e> dVar) {
            super(3, dVar);
            this.f34393b = cVar;
        }

        /* renamed from: a */
        public final Object invoke(Unit unit, b.C0575b bVar, kotlin.coroutines.d<? super b.C0575b> dVar) {
            return new e(this.f34393b, dVar).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f34392a;
            if (i10 == 0) {
                sk.u.b(obj);
                com.sumsub.sns.core.data.source.common.b b10 = this.f34393b.f34348c;
                com.sumsub.ff.model.a q10 = com.sumsub.ff.a.f32415a.q();
                this.f34392a = 1;
                obj = b10.a(q10, (kotlin.coroutines.d<? super Map<String, com.sumsub.ff.model.b>>) this);
                if (obj == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                try {
                    sk.u.b(obj);
                } catch (Exception e10) {
                    com.sumsub.log.b.b(com.sumsub.log.a.f32454a, com.sumsub.log.c.a(this.f34393b), "Failed to parse remote FFs", e10);
                    return new b.C0575b(r.j());
                }
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Set<Map.Entry> entrySet = ((Map) obj).entrySet();
            ArrayList arrayList = new ArrayList(s.u(entrySet, 10));
            for (Map.Entry entry : entrySet) {
                arrayList.add(new b.C0575b.a((String) entry.getKey(), ((com.sumsub.ff.model.b) entry.getValue()).d(), ((com.sumsub.ff.model.b) entry.getValue()).h()));
            }
            return new b.C0575b(arrayList);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.data.source.dynamic.DataRepositoryImpl$updateDocumentStatusAndApplicant$2", f = "DataRepositoryImpl.kt", l = {296, 298, 302, 306}, m = "invokeSuspend")
    static final class e0 extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        Object f34394a;

        /* renamed from: b  reason: collision with root package name */
        int f34395b;

        /* renamed from: c  reason: collision with root package name */
        private /* synthetic */ Object f34396c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ c f34397d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ m0 f34398e;

        @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.data.source.dynamic.DataRepositoryImpl$updateDocumentStatusAndApplicant$2$1", f = "DataRepositoryImpl.kt", l = {299}, m = "invokeSuspend")
        static final class a extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

            /* renamed from: a  reason: collision with root package name */
            int f34399a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ c f34400b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(c cVar, kotlin.coroutines.d<? super a> dVar) {
                super(2, dVar);
                this.f34400b = cVar;
            }

            /* renamed from: a */
            public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
                return ((a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                return new a(this.f34400b, dVar);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object f10 = d.f();
                int i10 = this.f34399a;
                if (i10 == 0) {
                    sk.u.b(obj);
                    a a10 = this.f34400b.f34354i;
                    this.f34399a = 1;
                    if (a.a(a10, (Object) null, this, 1, (Object) null) == f10) {
                        return f10;
                    }
                } else if (i10 == 1) {
                    sk.u.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.f39065a;
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.data.source.dynamic.DataRepositoryImpl$updateDocumentStatusAndApplicant$2$2", f = "DataRepositoryImpl.kt", l = {300}, m = "invokeSuspend")
        static final class b extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

            /* renamed from: a  reason: collision with root package name */
            int f34401a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ c f34402b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(c cVar, kotlin.coroutines.d<? super b> dVar) {
                super(2, dVar);
                this.f34402b = cVar;
            }

            /* renamed from: a */
            public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
                return ((b) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                return new b(this.f34402b, dVar);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object f10 = d.f();
                int i10 = this.f34401a;
                if (i10 == 0) {
                    sk.u.b(obj);
                    a e10 = this.f34402b.f34355j;
                    this.f34401a = 1;
                    if (a.a(e10, (Object) null, this, 1, (Object) null) == f10) {
                        return f10;
                    }
                } else if (i10 == 1) {
                    sk.u.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.f39065a;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e0(c cVar, m0 m0Var, kotlin.coroutines.d<? super e0> dVar) {
            super(2, dVar);
            this.f34397d = cVar;
            this.f34398e = m0Var;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((e0) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            e0 e0Var = new e0(this.f34397d, this.f34398e, dVar);
            e0Var.f34396c = obj;
            return e0Var;
        }

        /* JADX WARNING: Removed duplicated region for block: B:42:0x00e1 A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:43:0x00e2  */
        /* JADX WARNING: Removed duplicated region for block: B:47:0x00eb A[Catch:{ all -> 0x003a }] */
        /* JADX WARNING: Removed duplicated region for block: B:48:0x00f0 A[Catch:{ all -> 0x003a }] */
        /* JADX WARNING: Removed duplicated region for block: B:55:0x011c A[Catch:{ all -> 0x003a }] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r22) {
            /*
                r21 = this;
                r7 = r21
                java.lang.Object r0 = vk.d.f()
                int r1 = r7.f34395b
                r8 = 0
                r9 = 4
                r10 = 3
                r11 = 2
                r12 = 0
                r13 = 1
                if (r1 == 0) goto L_0x005a
                if (r1 == r13) goto L_0x004c
                if (r1 == r11) goto L_0x003d
                if (r1 == r10) goto L_0x002a
                if (r1 != r9) goto L_0x0022
                java.lang.Object r0 = r7.f34396c
                r1 = r0
                ln.m0 r1 = (ln.m0) r1
                sk.u.b(r22)     // Catch:{ all -> 0x0057 }
                goto L_0x0134
            L_0x0022:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L_0x002a:
                java.lang.Object r1 = r7.f34394a
                java.lang.String r1 = (java.lang.String) r1
                java.lang.Object r2 = r7.f34396c
                ln.m0 r2 = (ln.m0) r2
                sk.u.b(r22)     // Catch:{ all -> 0x003a }
                r11 = r1
                r1 = r22
                goto L_0x00e3
            L_0x003a:
                r0 = move-exception
                goto L_0x0140
            L_0x003d:
                java.lang.Object r1 = r7.f34394a
                java.lang.String r1 = (java.lang.String) r1
                java.lang.Object r2 = r7.f34396c
                ln.m0 r2 = (ln.m0) r2
                sk.u.b(r22)     // Catch:{ all -> 0x003a }
                r11 = r1
                r14 = r2
                goto L_0x00c9
            L_0x004c:
                java.lang.Object r1 = r7.f34396c
                ln.m0 r1 = (ln.m0) r1
                sk.u.b(r22)     // Catch:{ all -> 0x0057 }
                r14 = r1
                r1 = r22
                goto L_0x0079
            L_0x0057:
                r0 = move-exception
                goto L_0x013f
            L_0x005a:
                sk.u.b(r22)
                java.lang.Object r1 = r7.f34396c
                r14 = r1
                ln.m0 r14 = (ln.m0) r14
                com.sumsub.sns.core.data.source.dynamic.c r1 = r7.f34397d     // Catch:{ all -> 0x013d }
                com.sumsub.sns.core.data.source.dynamic.a r1 = r1.f34355j     // Catch:{ all -> 0x013d }
                r2 = 0
                r3 = 0
                r5 = 2
                r6 = 0
                r7.f34396c = r14     // Catch:{ all -> 0x013d }
                r7.f34395b = r13     // Catch:{ all -> 0x013d }
                r4 = r21
                java.lang.Object r1 = com.sumsub.sns.core.data.source.dynamic.a.a(r1, r2, r3, r4, r5, r6)     // Catch:{ all -> 0x013d }
                if (r1 != r0) goto L_0x0079
                return r0
            L_0x0079:
                com.sumsub.sns.core.data.model.s r1 = (com.sumsub.sns.core.data.model.s) r1     // Catch:{ all -> 0x013a }
                com.sumsub.sns.core.data.model.remote.response.c r1 = r1.e()     // Catch:{ all -> 0x013a }
                if (r1 == 0) goto L_0x0086
                java.lang.String r1 = r1.b()     // Catch:{ all -> 0x013a }
                goto L_0x0087
            L_0x0086:
                r1 = r12
            L_0x0087:
                ln.t0[] r2 = new ln.t0[r11]     // Catch:{ all -> 0x013a }
                ln.m0 r15 = r7.f34398e     // Catch:{ all -> 0x013a }
                r16 = 0
                r17 = 0
                com.sumsub.sns.core.data.source.dynamic.c$e0$a r3 = new com.sumsub.sns.core.data.source.dynamic.c$e0$a     // Catch:{ all -> 0x013a }
                com.sumsub.sns.core.data.source.dynamic.c r4 = r7.f34397d     // Catch:{ all -> 0x013a }
                r3.<init>(r4, r12)     // Catch:{ all -> 0x013a }
                r19 = 3
                r20 = 0
                r18 = r3
                ln.t0 r3 = ln.k.b(r15, r16, r17, r18, r19, r20)     // Catch:{ all -> 0x013a }
                r2[r8] = r3     // Catch:{ all -> 0x013a }
                ln.m0 r15 = r7.f34398e     // Catch:{ all -> 0x013a }
                r16 = 0
                r17 = 0
                com.sumsub.sns.core.data.source.dynamic.c$e0$b r3 = new com.sumsub.sns.core.data.source.dynamic.c$e0$b     // Catch:{ all -> 0x013a }
                com.sumsub.sns.core.data.source.dynamic.c r4 = r7.f34397d     // Catch:{ all -> 0x013a }
                r3.<init>(r4, r12)     // Catch:{ all -> 0x013a }
                r19 = 3
                r20 = 0
                r18 = r3
                ln.t0 r3 = ln.k.b(r15, r16, r17, r18, r19, r20)     // Catch:{ all -> 0x013a }
                r2[r13] = r3     // Catch:{ all -> 0x013a }
                r7.f34396c = r14     // Catch:{ all -> 0x013a }
                r7.f34394a = r1     // Catch:{ all -> 0x013a }
                r7.f34395b = r11     // Catch:{ all -> 0x013a }
                java.lang.Object r2 = ln.f.b(r2, r7)     // Catch:{ all -> 0x013a }
                if (r2 != r0) goto L_0x00c8
                return r0
            L_0x00c8:
                r11 = r1
            L_0x00c9:
                com.sumsub.sns.core.data.source.dynamic.c r1 = r7.f34397d     // Catch:{ all -> 0x013d }
                com.sumsub.sns.core.data.source.dynamic.a r1 = r1.f34355j     // Catch:{ all -> 0x013d }
                r2 = 0
                r3 = 0
                r5 = 2
                r6 = 0
                r7.f34396c = r14     // Catch:{ all -> 0x013d }
                r7.f34394a = r11     // Catch:{ all -> 0x013d }
                r7.f34395b = r10     // Catch:{ all -> 0x013d }
                r4 = r21
                java.lang.Object r1 = com.sumsub.sns.core.data.source.dynamic.a.a(r1, r2, r3, r4, r5, r6)     // Catch:{ all -> 0x013d }
                if (r1 != r0) goto L_0x00e2
                return r0
            L_0x00e2:
                r2 = r14
            L_0x00e3:
                com.sumsub.sns.core.data.model.s r1 = (com.sumsub.sns.core.data.model.s) r1     // Catch:{ all -> 0x003a }
                com.sumsub.sns.core.data.model.remote.response.c r1 = r1.e()     // Catch:{ all -> 0x003a }
                if (r1 == 0) goto L_0x00f0
                java.lang.String r1 = r1.b()     // Catch:{ all -> 0x003a }
                goto L_0x00f1
            L_0x00f0:
                r1 = r12
            L_0x00f1:
                boolean r3 = kotlin.jvm.internal.Intrinsics.a(r1, r11)     // Catch:{ all -> 0x003a }
                if (r3 != 0) goto L_0x00fa
                if (r1 == 0) goto L_0x00fa
                r8 = 1
            L_0x00fa:
                com.sumsub.log.a r14 = com.sumsub.log.a.f32454a     // Catch:{ all -> 0x003a }
                java.lang.String r15 = com.sumsub.log.c.a(r2)     // Catch:{ all -> 0x003a }
                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x003a }
                r1.<init>()     // Catch:{ all -> 0x003a }
                java.lang.String r3 = "level changed "
                r1.append(r3)     // Catch:{ all -> 0x003a }
                r1.append(r8)     // Catch:{ all -> 0x003a }
                java.lang.String r16 = r1.toString()     // Catch:{ all -> 0x003a }
                r17 = 0
                r18 = 4
                r19 = 0
                wg.a.c(r14, r15, r16, r17, r18, r19)     // Catch:{ all -> 0x003a }
                if (r8 == 0) goto L_0x0133
                com.sumsub.sns.core.data.source.dynamic.c r1 = r7.f34397d     // Catch:{ all -> 0x003a }
                com.sumsub.sns.core.data.source.dynamic.a r1 = r1.f34356k     // Catch:{ all -> 0x003a }
                java.lang.Boolean r3 = kotlin.coroutines.jvm.internal.b.a(r13)     // Catch:{ all -> 0x003a }
                r7.f34396c = r2     // Catch:{ all -> 0x003a }
                r7.f34394a = r12     // Catch:{ all -> 0x003a }
                r7.f34395b = r9     // Catch:{ all -> 0x003a }
                java.lang.Object r1 = r1.a(r3, r7)     // Catch:{ all -> 0x003a }
                if (r1 != r0) goto L_0x0133
                return r0
            L_0x0133:
                r1 = r2
            L_0x0134:
                com.sumsub.sns.core.data.source.dynamic.c r0 = r7.f34397d     // Catch:{ all -> 0x0057 }
                r0.h()     // Catch:{ all -> 0x0057 }
                goto L_0x015d
            L_0x013a:
                r0 = move-exception
                r2 = r14
                goto L_0x0140
            L_0x013d:
                r0 = move-exception
                r1 = r14
            L_0x013f:
                r2 = r1
            L_0x0140:
                com.sumsub.log.a r8 = com.sumsub.log.a.f32454a
                java.lang.String r9 = com.sumsub.log.c.a(r2)
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r2 = "update exception: "
                r1.append(r2)
                r1.append(r0)
                java.lang.String r10 = r1.toString()
                r11 = 0
                r12 = 4
                r13 = 0
                wg.a.d(r8, r9, r10, r11, r12, r13)
            L_0x015d:
                kotlin.Unit r0 = kotlin.Unit.f39065a
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.source.dynamic.c.e0.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.data.source.dynamic.DataRepositoryImpl", f = "DataRepositoryImpl.kt", l = {216, 218}, m = "getAll")
    static final class f extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f34403a;

        /* renamed from: b  reason: collision with root package name */
        /* synthetic */ Object f34404b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ c f34405c;

        /* renamed from: d  reason: collision with root package name */
        int f34406d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(c cVar, kotlin.coroutines.d<? super f> dVar) {
            super(dVar);
            this.f34405c = cVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f34404b = obj;
            this.f34406d |= Integer.MIN_VALUE;
            return this.f34405c.d((kotlin.coroutines.d<? super Unit>) this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.data.source.dynamic.DataRepositoryImpl$getAll$2", f = "DataRepositoryImpl.kt", l = {219}, m = "invokeSuspend")
    static final class g extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f34407a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c f34408b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(c cVar, kotlin.coroutines.d<? super g> dVar) {
            super(2, dVar);
            this.f34408b = cVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((g) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new g(this.f34408b, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f34407a;
            if (i10 == 0) {
                sk.u.b(obj);
                a a10 = this.f34408b.f34354i;
                this.f34407a = 1;
                if (a10.a((kotlin.coroutines.d<? super Unit>) this) == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                sk.u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.data.source.dynamic.DataRepositoryImpl$getAll$3", f = "DataRepositoryImpl.kt", l = {220}, m = "invokeSuspend")
    static final class h extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f34409a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c f34410b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        h(c cVar, kotlin.coroutines.d<? super h> dVar) {
            super(2, dVar);
            this.f34410b = cVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((h) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new h(this.f34410b, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f34409a;
            if (i10 == 0) {
                sk.u.b(obj);
                a c10 = this.f34410b.f34356k;
                this.f34409a = 1;
                if (c10.a((kotlin.coroutines.d<? super Unit>) this) == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                sk.u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.data.source.dynamic.DataRepositoryImpl$getAll$4", f = "DataRepositoryImpl.kt", l = {221}, m = "invokeSuspend")
    static final class i extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f34411a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c f34412b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        i(c cVar, kotlin.coroutines.d<? super i> dVar) {
            super(2, dVar);
            this.f34412b = cVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((i) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new i(this.f34412b, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f34411a;
            if (i10 == 0) {
                sk.u.b(obj);
                a j10 = this.f34412b.f34357l;
                this.f34411a = 1;
                if (j10.a((kotlin.coroutines.d<? super Unit>) this) == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                sk.u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.data.source.dynamic.DataRepositoryImpl$getAll$5", f = "DataRepositoryImpl.kt", l = {222}, m = "invokeSuspend")
    static final class j extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f34413a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c f34414b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        j(c cVar, kotlin.coroutines.d<? super j> dVar) {
            super(2, dVar);
            this.f34414b = cVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((j) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new j(this.f34414b, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f34413a;
            if (i10 == 0) {
                sk.u.b(obj);
                a e10 = this.f34414b.f34355j;
                this.f34413a = 1;
                if (e10.a((kotlin.coroutines.d<? super Unit>) this) == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                sk.u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.data.source.dynamic.DataRepositoryImpl$getAll$6", f = "DataRepositoryImpl.kt", l = {223}, m = "invokeSuspend")
    static final class k extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f34415a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c f34416b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        k(c cVar, kotlin.coroutines.d<? super k> dVar) {
            super(2, dVar);
            this.f34416b = cVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((k) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new k(this.f34416b, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f34415a;
            if (i10 == 0) {
                sk.u.b(obj);
                a f11 = this.f34416b.f34358m;
                this.f34415a = 1;
                if (f11.a((kotlin.coroutines.d<? super Unit>) this) == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                sk.u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.data.source.dynamic.DataRepositoryImpl$getAll$7", f = "DataRepositoryImpl.kt", l = {}, m = "invokeSuspend")
    static final class l extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f34417a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c f34418b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        l(c cVar, kotlin.coroutines.d<? super l> dVar) {
            super(2, dVar);
            this.f34418b = cVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((l) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new l(this.f34418b, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f34417a == 0) {
                sk.u.b(obj);
                this.f34418b.h();
                return Unit.f39065a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.data.source.dynamic.DataRepositoryImpl", f = "DataRepositoryImpl.kt", l = {232}, m = "getApplicant")
    static final class m extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        /* synthetic */ Object f34419a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c f34420b;

        /* renamed from: c  reason: collision with root package name */
        int f34421c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        m(c cVar, kotlin.coroutines.d<? super m> dVar) {
            super(dVar);
            this.f34420b = cVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f34419a = obj;
            this.f34421c |= Integer.MIN_VALUE;
            return this.f34420b.a((String) null, false, (kotlin.coroutines.d<? super com.sumsub.sns.core.data.model.g>) this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H@"}, d2 = {"Lcom/sumsub/sns/core/data/source/dynamic/d;", "Lcom/sumsub/sns/core/data/model/g;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.data.source.dynamic.DataRepositoryImpl$getApplicantAsResult$2", f = "DataRepositoryImpl.kt", l = {236}, m = "invokeSuspend")
    static final class n extends kotlin.coroutines.jvm.internal.l implements Function1<kotlin.coroutines.d<? super d<com.sumsub.sns.core.data.model.g>>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f34422a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c f34423b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f34424c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ String f34425d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        n(c cVar, boolean z10, String str, kotlin.coroutines.d<? super n> dVar) {
            super(1, dVar);
            this.f34423b = cVar;
            this.f34424c = z10;
            this.f34425d = str;
        }

        /* renamed from: a */
        public final Object invoke(kotlin.coroutines.d<? super d<com.sumsub.sns.core.data.model.g>> dVar) {
            return ((n) create(dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(@NotNull kotlin.coroutines.d<?> dVar) {
            return new n(this.f34423b, this.f34424c, this.f34425d, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f34422a;
            if (i10 == 0) {
                sk.u.b(obj);
                a a10 = this.f34423b.f34354i;
                boolean z10 = this.f34424c;
                String str = this.f34425d;
                this.f34422a = 1;
                obj = a10.b(z10, str, this);
                if (obj == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                sk.u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return obj;
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.data.source.dynamic.DataRepositoryImpl", f = "DataRepositoryImpl.kt", l = {250}, m = "getConfig")
    static final class o extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        /* synthetic */ Object f34426a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c f34427b;

        /* renamed from: c  reason: collision with root package name */
        int f34428c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        o(c cVar, kotlin.coroutines.d<? super o> dVar) {
            super(dVar);
            this.f34427b = cVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f34426a = obj;
            this.f34428c |= Integer.MIN_VALUE;
            return this.f34427b.c(false, this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H@"}, d2 = {"Lcom/sumsub/sns/core/data/source/dynamic/d;", "Lcom/sumsub/sns/core/data/model/e;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.data.source.dynamic.DataRepositoryImpl$getConfigAsResult$2", f = "DataRepositoryImpl.kt", l = {252}, m = "invokeSuspend")
    static final class p extends kotlin.coroutines.jvm.internal.l implements Function1<kotlin.coroutines.d<? super d<com.sumsub.sns.core.data.model.e>>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f34429a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c f34430b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f34431c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        p(c cVar, boolean z10, kotlin.coroutines.d<? super p> dVar) {
            super(1, dVar);
            this.f34430b = cVar;
            this.f34431c = z10;
        }

        /* renamed from: a */
        public final Object invoke(kotlin.coroutines.d<? super d<com.sumsub.sns.core.data.model.e>> dVar) {
            return ((p) create(dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(@NotNull kotlin.coroutines.d<?> dVar) {
            return new p(this.f34430b, this.f34431c, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f34429a;
            if (i10 == 0) {
                sk.u.b(obj);
                a c10 = this.f34430b.f34356k;
                boolean z10 = this.f34431c;
                this.f34429a = 1;
                obj = a.b(c10, z10, (Object) null, this, 2, (Object) null);
                if (obj == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                sk.u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return obj;
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.data.source.dynamic.DataRepositoryImpl", f = "DataRepositoryImpl.kt", l = {260}, m = "getFeatureFlags")
    static final class q extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        /* synthetic */ Object f34432a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c f34433b;

        /* renamed from: c  reason: collision with root package name */
        int f34434c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        q(c cVar, kotlin.coroutines.d<? super q> dVar) {
            super(dVar);
            this.f34433b = cVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f34432a = obj;
            this.f34434c |= Integer.MIN_VALUE;
            return this.f34433b.c((kotlin.coroutines.d<? super b.C0575b>) this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H@"}, d2 = {"Lcom/sumsub/sns/core/data/source/dynamic/d;", "Lcom/sumsub/sns/core/data/source/dynamic/b$b;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.data.source.dynamic.DataRepositoryImpl$getFeatureFlagsAsResult$2", f = "DataRepositoryImpl.kt", l = {262}, m = "invokeSuspend")
    static final class r extends kotlin.coroutines.jvm.internal.l implements Function1<kotlin.coroutines.d<? super d<b.C0575b>>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f34435a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c f34436b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        r(c cVar, kotlin.coroutines.d<? super r> dVar) {
            super(1, dVar);
            this.f34436b = cVar;
        }

        /* renamed from: a */
        public final Object invoke(kotlin.coroutines.d<? super d<b.C0575b>> dVar) {
            return ((r) create(dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(@NotNull kotlin.coroutines.d<?> dVar) {
            return new r(this.f34436b, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f34435a;
            if (i10 == 0) {
                sk.u.b(obj);
                a f11 = this.f34436b.f34358m;
                this.f34435a = 1;
                obj = a.b(f11, false, (Object) null, this, 2, (Object) null);
                if (obj == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                sk.u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return obj;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H@"}, d2 = {"Lcom/sumsub/sns/core/data/source/dynamic/d;", "Lcom/sumsub/sns/core/data/model/s;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.data.source.dynamic.DataRepositoryImpl$getRequiredIdDocStatus$2", f = "DataRepositoryImpl.kt", l = {247}, m = "invokeSuspend")
    static final class s extends kotlin.coroutines.jvm.internal.l implements Function1<kotlin.coroutines.d<? super d<com.sumsub.sns.core.data.model.s>>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f34437a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c f34438b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f34439c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        s(c cVar, boolean z10, kotlin.coroutines.d<? super s> dVar) {
            super(1, dVar);
            this.f34438b = cVar;
            this.f34439c = z10;
        }

        /* renamed from: a */
        public final Object invoke(kotlin.coroutines.d<? super d<com.sumsub.sns.core.data.model.s>> dVar) {
            return ((s) create(dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(@NotNull kotlin.coroutines.d<?> dVar) {
            return new s(this.f34438b, this.f34439c, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f34437a;
            if (i10 == 0) {
                sk.u.b(obj);
                a e10 = this.f34438b.f34355j;
                boolean z10 = this.f34439c;
                this.f34437a = 1;
                obj = a.b(e10, z10, (Object) null, this, 2, (Object) null);
                if (obj == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                sk.u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return obj;
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.data.source.dynamic.DataRepositoryImpl", f = "DataRepositoryImpl.kt", l = {255}, m = "getStrings")
    static final class t extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        /* synthetic */ Object f34440a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c f34441b;

        /* renamed from: c  reason: collision with root package name */
        int f34442c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        t(c cVar, kotlin.coroutines.d<? super t> dVar) {
            super(dVar);
            this.f34441b = cVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f34440a = obj;
            this.f34442c |= Integer.MIN_VALUE;
            return this.f34441b.a((kotlin.coroutines.d<? super b.c>) this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H@"}, d2 = {"Lcom/sumsub/sns/core/data/source/dynamic/d;", "Lcom/sumsub/sns/core/data/source/dynamic/b$c;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.data.source.dynamic.DataRepositoryImpl$getStringsAsResult$2", f = "DataRepositoryImpl.kt", l = {257}, m = "invokeSuspend")
    static final class u extends kotlin.coroutines.jvm.internal.l implements Function1<kotlin.coroutines.d<? super d<b.c>>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f34443a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c f34444b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        u(c cVar, kotlin.coroutines.d<? super u> dVar) {
            super(1, dVar);
            this.f34444b = cVar;
        }

        /* renamed from: a */
        public final Object invoke(kotlin.coroutines.d<? super d<b.c>> dVar) {
            return ((u) create(dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(@NotNull kotlin.coroutines.d<?> dVar) {
            return new u(this.f34444b, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f34443a;
            if (i10 == 0) {
                sk.u.b(obj);
                a j10 = this.f34444b.f34357l;
                this.f34443a = 1;
                obj = a.b(j10, false, (Object) null, this, 2, (Object) null);
                if (obj == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                sk.u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return obj;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.data.source.dynamic.DataRepositoryImpl$restartManualUpdate$1", f = "DataRepositoryImpl.kt", l = {282}, m = "invokeSuspend")
    static final class v extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f34445a;

        /* renamed from: b  reason: collision with root package name */
        private /* synthetic */ Object f34446b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ c f34447c;

        @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.data.source.dynamic.DataRepositoryImpl$restartManualUpdate$1$1", f = "DataRepositoryImpl.kt", l = {286}, m = "invokeSuspend")
        static final class a extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

            /* renamed from: a  reason: collision with root package name */
            int f34448a;

            /* renamed from: b  reason: collision with root package name */
            private /* synthetic */ Object f34449b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ c f34450c;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(c cVar, kotlin.coroutines.d<? super a> dVar) {
                super(2, dVar);
                this.f34450c = cVar;
            }

            /* renamed from: a */
            public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
                return ((a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                a aVar = new a(this.f34450c, dVar);
                aVar.f34449b = obj;
                return aVar;
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object f10 = d.f();
                int i10 = this.f34448a;
                if (i10 == 0) {
                    sk.u.b(obj);
                    c cVar = this.f34450c;
                    this.f34448a = 1;
                    if (cVar.a((m0) this.f34449b, (kotlin.coroutines.d<? super Unit>) this) == f10) {
                        return f10;
                    }
                } else if (i10 == 1) {
                    sk.u.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.f39065a;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        v(c cVar, kotlin.coroutines.d<? super v> dVar) {
            super(2, dVar);
            this.f34447c = cVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((v) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            v vVar = new v(this.f34447c, dVar);
            vVar.f34446b = obj;
            return vVar;
        }

        /* JADX WARNING: Removed duplicated region for block: B:9:0x002b  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r9.f34445a
                r2 = 1
                if (r1 == 0) goto L_0x001c
                if (r1 != r2) goto L_0x0014
                java.lang.Object r1 = r9.f34446b
                ln.m0 r1 = (ln.m0) r1
                sk.u.b(r10)
                r10 = r9
                goto L_0x0039
            L_0x0014:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L_0x001c:
                sk.u.b(r10)
                java.lang.Object r10 = r9.f34446b
                ln.m0 r10 = (ln.m0) r10
                r1 = r10
                r10 = r9
            L_0x0025:
                boolean r3 = ln.n0.h(r1)
                if (r3 == 0) goto L_0x0059
                r10.f34446b = r1
                r10.f34445a = r2
                r3 = 120000(0x1d4c0, double:5.9288E-319)
                java.lang.Object r3 = ln.w0.a(r3, r10)
                if (r3 != r0) goto L_0x0039
                return r0
            L_0x0039:
                ln.n0.g(r1)
                com.sumsub.log.a r3 = com.sumsub.log.a.f32454a
                java.lang.String r4 = com.sumsub.log.c.a(r1)
                r6 = 0
                r7 = 4
                r8 = 0
                java.lang.String r5 = "Manually update data"
                wg.a.c(r3, r4, r5, r6, r7, r8)
                com.sumsub.sns.core.data.source.dynamic.c$v$a r6 = new com.sumsub.sns.core.data.source.dynamic.c$v$a
                com.sumsub.sns.core.data.source.dynamic.c r3 = r10.f34447c
                r4 = 0
                r6.<init>(r3, r4)
                r5 = 0
                r7 = 3
                r3 = r1
                ln.y1 unused = ln.k.d(r3, r4, r5, r6, r7, r8)
                goto L_0x0025
            L_0x0059:
                kotlin.Unit r10 = kotlin.Unit.f39065a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.source.dynamic.c.v.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage;", "msg", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.data.source.dynamic.DataRepositoryImpl$socketEventsFlow$1", f = "DataRepositoryImpl.kt", l = {}, m = "invokeSuspend")
    static final class w extends kotlin.coroutines.jvm.internal.l implements Function2<SNSMessage.ServerMessage, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f34451a;

        /* renamed from: b  reason: collision with root package name */
        /* synthetic */ Object f34452b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ c f34453c;

        @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.data.source.dynamic.DataRepositoryImpl$socketEventsFlow$1$2", f = "DataRepositoryImpl.kt", l = {172}, m = "invokeSuspend")
        static final class a extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

            /* renamed from: a  reason: collision with root package name */
            int f34454a;

            /* renamed from: b  reason: collision with root package name */
            private /* synthetic */ Object f34455b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ c f34456c;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(c cVar, kotlin.coroutines.d<? super a> dVar) {
                super(2, dVar);
                this.f34456c = cVar;
            }

            /* renamed from: a */
            public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
                return ((a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                a aVar = new a(this.f34456c, dVar);
                aVar.f34455b = obj;
                return aVar;
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object f10 = d.f();
                int i10 = this.f34454a;
                if (i10 == 0) {
                    sk.u.b(obj);
                    c cVar = this.f34456c;
                    this.f34454a = 1;
                    if (cVar.a((m0) this.f34455b, (kotlin.coroutines.d<? super Unit>) this) == f10) {
                        return f10;
                    }
                } else if (i10 == 1) {
                    sk.u.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.f39065a;
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.data.source.dynamic.DataRepositoryImpl$socketEventsFlow$1$4", f = "DataRepositoryImpl.kt", l = {178}, m = "invokeSuspend")
        static final class b extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

            /* renamed from: a  reason: collision with root package name */
            int f34457a;

            /* renamed from: b  reason: collision with root package name */
            private /* synthetic */ Object f34458b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ c f34459c;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(c cVar, kotlin.coroutines.d<? super b> dVar) {
                super(2, dVar);
                this.f34459c = cVar;
            }

            /* renamed from: a */
            public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
                return ((b) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
            }

            @NotNull
            public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
                b bVar = new b(this.f34459c, dVar);
                bVar.f34458b = obj;
                return bVar;
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object f10 = d.f();
                int i10 = this.f34457a;
                if (i10 == 0) {
                    sk.u.b(obj);
                    c cVar = this.f34459c;
                    this.f34457a = 1;
                    if (cVar.a((m0) this.f34458b, (kotlin.coroutines.d<? super Unit>) this) == f10) {
                        return f10;
                    }
                } else if (i10 == 1) {
                    sk.u.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.f39065a;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        w(c cVar, kotlin.coroutines.d<? super w> dVar) {
            super(2, dVar);
            this.f34453c = cVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull SNSMessage.ServerMessage serverMessage, kotlin.coroutines.d<? super Unit> dVar) {
            return ((w) create(serverMessage, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            w wVar = new w(this.f34453c, dVar);
            wVar.f34452b = obj;
            return wVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            String d10;
            String d11;
            String e10;
            Object unused = d.f();
            if (this.f34451a == 0) {
                sk.u.b(obj);
                SNSMessage.ServerMessage serverMessage = (SNSMessage.ServerMessage) this.f34452b;
                com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
                String a10 = com.sumsub.log.c.a(this.f34453c);
                wg.a.c(aVar, a10, "Socket event: " + serverMessage, (Throwable) null, 4, (Object) null);
                if (serverMessage instanceof SNSMessage.ServerMessage.e) {
                    SNSMessage.ServerMessage.e.c c10 = ((SNSMessage.ServerMessage.e) serverMessage).c();
                    if (!(c10 == null || (e10 = c10.e()) == null)) {
                        this.f34453c.f34351f.a(e10);
                    }
                    y1 unused2 = k.d(this.f34453c.f34349d, this.f34453c.f34350e, (o0) null, new a(this.f34453c, (kotlin.coroutines.d<? super a>) null), 2, (Object) null);
                } else if (serverMessage instanceof SNSMessage.ServerMessage.g) {
                    SNSMessage.ServerMessage.g.c c11 = ((SNSMessage.ServerMessage.g) serverMessage).c();
                    if (!(c11 == null || (d11 = c11.d()) == null)) {
                        this.f34453c.f34351f.a(d11);
                    }
                    y1 unused3 = k.d(this.f34453c.f34349d, this.f34453c.f34350e, (o0) null, new b(this.f34453c, (kotlin.coroutines.d<? super b>) null), 2, (Object) null);
                    this.f34453c.g();
                } else if (serverMessage instanceof SNSMessage.ServerMessage.c) {
                    SNSMessage.ServerMessage.c.C0547c c12 = ((SNSMessage.ServerMessage.c) serverMessage).c();
                    if (!(c12 == null || (d10 = c12.d()) == null)) {
                        this.f34453c.f34351f.a(d10);
                    }
                    this.f34453c.g();
                } else if (serverMessage instanceof SNSMessage.ServerMessage.b) {
                    this.f34453c.g();
                } else if (!(serverMessage instanceof SNSMessage.ServerMessage.f)) {
                    wg.a.a(aVar, com.sumsub.log.c.a(this.f34453c), "Dropped", (Throwable) null, 4, (Object) null);
                }
                return Unit.f39065a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H@"}, d2 = {"Lon/g;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.data.source.dynamic.DataRepositoryImpl$socketEventsFlow$2", f = "DataRepositoryImpl.kt", l = {}, m = "invokeSuspend")
    static final class x extends kotlin.coroutines.jvm.internal.l implements Function2<on.g<? super SNSMessage.ServerMessage>, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f34460a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c f34461b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        x(c cVar, kotlin.coroutines.d<? super x> dVar) {
            super(2, dVar);
            this.f34461b = cVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull on.g<? super SNSMessage.ServerMessage> gVar, kotlin.coroutines.d<? super Unit> dVar) {
            return ((x) create(gVar, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new x(this.f34461b, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f34460a == 0) {
                sk.u.b(obj);
                this.f34461b.g();
                return Unit.f39065a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H@"}, d2 = {"Lon/g;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage;", "", "it", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.data.source.dynamic.DataRepositoryImpl$socketEventsFlow$3", f = "DataRepositoryImpl.kt", l = {}, m = "invokeSuspend")
    static final class y extends kotlin.coroutines.jvm.internal.l implements cl.n<on.g<? super SNSMessage.ServerMessage>, Throwable, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f34462a;

        /* renamed from: b  reason: collision with root package name */
        private /* synthetic */ Object f34463b;

        /* renamed from: c  reason: collision with root package name */
        /* synthetic */ Object f34464c;

        y(kotlin.coroutines.d<? super y> dVar) {
            super(3, dVar);
        }

        /* renamed from: a */
        public final Object invoke(@NotNull on.g<? super SNSMessage.ServerMessage> gVar, @NotNull Throwable th2, kotlin.coroutines.d<? super Unit> dVar) {
            y yVar = new y(dVar);
            yVar.f34463b = gVar;
            yVar.f34464c = th2;
            return yVar.invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f34462a == 0) {
                sk.u.b(obj);
                wg.a.b(com.sumsub.log.a.f32454a, com.sumsub.log.c.a((on.g) this.f34463b), String.valueOf(((Throwable) this.f34464c).getMessage()), (Throwable) null, 4, (Object) null);
                return Unit.f39065a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H@"}, d2 = {"Lon/g;", "Lcom/sumsub/sns/core/data/model/SNSMessage$ServerMessage;", "", "it", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.data.source.dynamic.DataRepositoryImpl$socketEventsFlow$4", f = "DataRepositoryImpl.kt", l = {}, m = "invokeSuspend")
    static final class z extends kotlin.coroutines.jvm.internal.l implements cl.n<on.g<? super SNSMessage.ServerMessage>, Throwable, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f34465a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c f34466b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        z(c cVar, kotlin.coroutines.d<? super z> dVar) {
            super(3, dVar);
            this.f34466b = cVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull on.g<? super SNSMessage.ServerMessage> gVar, Throwable th2, kotlin.coroutines.d<? super Unit> dVar) {
            return new z(this.f34466b, dVar).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f34465a == 0) {
                sk.u.b(obj);
                y1 g10 = this.f34466b.f34352g;
                if (g10 != null) {
                    y1.a.a(g10, (CancellationException) null, 1, (Object) null);
                }
                return Unit.f39065a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public c(@NotNull com.sumsub.sns.core.data.source.settings.b bVar, @NotNull com.sumsub.sns.core.data.source.applicant.a aVar, @NotNull com.sumsub.sns.core.data.source.common.b bVar2, @NotNull m0 m0Var, @NotNull j0 j0Var, @NotNull com.sumsub.sns.core.b<String> bVar3) {
        this.f34346a = bVar;
        this.f34347b = aVar;
        this.f34348c = bVar2;
        this.f34349d = m0Var;
        this.f34350e = j0Var;
        this.f34351f = bVar3;
        b bVar4 = new b(this, (kotlin.coroutines.d<? super b>) null);
        this.f34354i = new a<>(m0Var, j0Var, bVar4, com.sumsub.log.c.a(this) + " Applicant");
        d dVar = new d(this, (kotlin.coroutines.d<? super d>) null);
        this.f34355j = new a<>(m0Var, j0Var, dVar, com.sumsub.log.c.a(this) + " Documents");
        C0577c cVar = new C0577c(this, (kotlin.coroutines.d<? super C0577c>) null);
        this.f34356k = new a<>(m0Var, j0Var, cVar, com.sumsub.log.c.a(this) + " Config");
        a0 a0Var = new a0(this, (kotlin.coroutines.d<? super a0>) null);
        this.f34357l = new a<>(m0Var, j0Var, a0Var, com.sumsub.log.c.a(this) + " Strings");
        e eVar = new e(this, (kotlin.coroutines.d<? super e>) null);
        this.f34358m = new a<>(m0Var, j0Var, eVar, com.sumsub.log.c.a(this) + " FeatureFlags");
        this.f34359n = t.g(on.h.F(on.h.f(on.h.H(on.h.G(on.h.n(aVar.a(bVar3.a())), new w(this, (kotlin.coroutines.d<? super w>) null)), new x(this, (kotlin.coroutines.d<? super x>) null)), new y((kotlin.coroutines.d<? super y>) null)), new z(this, (kotlin.coroutines.d<? super z>) null)), m0Var, h0.a.b(h0.f44413a, 5000, 0, 2, (Object) null), 0, 4, (Object) null);
        on.x<b.a> a10 = n0.a(null);
        this.f34360o = a10;
        this.f34361p = a10;
    }

    /* access modifiers changed from: private */
    public final void g() {
        y1 y1Var = this.f34352g;
        if (y1Var != null) {
            y1.a.a(y1Var, (CancellationException) null, 1, (Object) null);
        }
        this.f34352g = k.d(this.f34349d, this.f34350e, (o0) null, new v(this, (kotlin.coroutines.d<? super v>) null), 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void h() {
        d dVar = (d) z.j0(this.f34354i.a().b());
        d dVar2 = (d) z.j0(this.f34355j.a().b());
        d dVar3 = (d) z.j0(this.f34356k.a().b());
        d dVar4 = (d) z.j0(this.f34357l.a().b());
        d dVar5 = (d) z.j0(this.f34358m.a().b());
        if (dVar == null || dVar2 == null || dVar3 == null || dVar4 == null || dVar5 == null) {
            wg.a.c(com.sumsub.log.a.f32454a, com.sumsub.log.c.a(this), "updateDataFlow: skipping ...", (Throwable) null, 4, (Object) null);
        } else {
            b().setValue(new b.a(dVar, dVar2, dVar3, dVar4, dVar5));
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0043  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00c4 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00c5  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object d(@org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r15) {
        /*
            r14 = this;
            boolean r0 = r15 instanceof com.sumsub.sns.core.data.source.dynamic.c.f
            if (r0 == 0) goto L_0x0013
            r0 = r15
            com.sumsub.sns.core.data.source.dynamic.c$f r0 = (com.sumsub.sns.core.data.source.dynamic.c.f) r0
            int r1 = r0.f34406d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f34406d = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.core.data.source.dynamic.c$f r0 = new com.sumsub.sns.core.data.source.dynamic.c$f
            r0.<init>(r14, r15)
        L_0x0018:
            java.lang.Object r15 = r0.f34404b
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f34406d
            r3 = 0
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L_0x0043
            if (r2 == r5) goto L_0x003b
            if (r2 != r4) goto L_0x0033
            java.lang.Object r0 = r0.f34403a
            com.sumsub.sns.core.data.source.dynamic.c r0 = (com.sumsub.sns.core.data.source.dynamic.c) r0
            sk.u.b(r15)
            goto L_0x00c6
        L_0x0033:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L_0x003b:
            java.lang.Object r2 = r0.f34403a
            com.sumsub.sns.core.data.source.dynamic.c r2 = (com.sumsub.sns.core.data.source.dynamic.c) r2
            sk.u.b(r15)
            goto L_0x006a
        L_0x0043:
            sk.u.b(r15)
            com.sumsub.sns.core.data.source.settings.b r15 = r14.f34346a
            java.lang.String r15 = r15.d()
            int r15 = r15.length()
            if (r15 != 0) goto L_0x0054
            r15 = 1
            goto L_0x0055
        L_0x0054:
            r15 = 0
        L_0x0055:
            if (r15 == 0) goto L_0x005a
            kotlin.Unit r15 = kotlin.Unit.f39065a
            return r15
        L_0x005a:
            ln.y1 r15 = r14.f34353h
            if (r15 == 0) goto L_0x0069
            r0.f34403a = r14
            r0.f34406d = r5
            java.lang.Object r15 = r15.q0(r0)
            if (r15 != r1) goto L_0x0069
            return r1
        L_0x0069:
            r2 = r14
        L_0x006a:
            r15 = 5
            ln.t0[] r15 = new ln.t0[r15]
            ln.m0 r7 = r2.f34349d
            com.sumsub.sns.core.data.source.dynamic.c$g r10 = new com.sumsub.sns.core.data.source.dynamic.c$g
            r10.<init>(r2, r6)
            r8 = 0
            r9 = 0
            r11 = 3
            r12 = 0
            ln.t0 r7 = ln.k.b(r7, r8, r9, r10, r11, r12)
            r15[r3] = r7
            ln.m0 r8 = r2.f34349d
            com.sumsub.sns.core.data.source.dynamic.c$h r11 = new com.sumsub.sns.core.data.source.dynamic.c$h
            r11.<init>(r2, r6)
            r10 = 0
            r12 = 3
            r13 = 0
            ln.t0 r3 = ln.k.b(r8, r9, r10, r11, r12, r13)
            r15[r5] = r3
            ln.m0 r7 = r2.f34349d
            com.sumsub.sns.core.data.source.dynamic.c$i r10 = new com.sumsub.sns.core.data.source.dynamic.c$i
            r10.<init>(r2, r6)
            r8 = 0
            r11 = 3
            r12 = 0
            ln.t0 r3 = ln.k.b(r7, r8, r9, r10, r11, r12)
            r15[r4] = r3
            ln.m0 r7 = r2.f34349d
            com.sumsub.sns.core.data.source.dynamic.c$j r10 = new com.sumsub.sns.core.data.source.dynamic.c$j
            r10.<init>(r2, r6)
            ln.t0 r3 = ln.k.b(r7, r8, r9, r10, r11, r12)
            r5 = 3
            r15[r5] = r3
            ln.m0 r7 = r2.f34349d
            com.sumsub.sns.core.data.source.dynamic.c$k r10 = new com.sumsub.sns.core.data.source.dynamic.c$k
            r10.<init>(r2, r6)
            ln.t0 r3 = ln.k.b(r7, r8, r9, r10, r11, r12)
            r5 = 4
            r15[r5] = r3
            r0.f34403a = r2
            r0.f34406d = r4
            java.lang.Object r15 = ln.f.b(r15, r0)
            if (r15 != r1) goto L_0x00c5
            return r1
        L_0x00c5:
            r0 = r2
        L_0x00c6:
            ln.m0 r7 = r0.f34349d
            com.sumsub.sns.core.data.source.dynamic.c$l r10 = new com.sumsub.sns.core.data.source.dynamic.c$l
            r10.<init>(r0, r6)
            r8 = 0
            r9 = 0
            r11 = 3
            r12 = 0
            ln.y1 unused = ln.k.d(r7, r8, r9, r10, r11, r12)
            kotlin.Unit r15 = kotlin.Unit.f39065a
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.source.dynamic.c.d(kotlin.coroutines.d):java.lang.Object");
    }

    @NotNull
    /* renamed from: e */
    public on.x<b.a> b() {
        return this.f34361p;
    }

    @NotNull
    /* renamed from: f */
    public on.b0<SNSMessage.ServerMessage> a() {
        return this.f34359n;
    }

    public Object b(String str, boolean z10, @NotNull kotlin.coroutines.d<? super d<com.sumsub.sns.core.data.model.g>> dVar) {
        return a(z.j0(this.f34354i.a().b()), new n(this, z10, str, (kotlin.coroutines.d<? super n>) null), dVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object c(boolean r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super com.sumsub.sns.core.data.model.e> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.sumsub.sns.core.data.source.dynamic.c.o
            if (r0 == 0) goto L_0x0013
            r0 = r6
            com.sumsub.sns.core.data.source.dynamic.c$o r0 = (com.sumsub.sns.core.data.source.dynamic.c.o) r0
            int r1 = r0.f34428c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f34428c = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.core.data.source.dynamic.c$o r0 = new com.sumsub.sns.core.data.source.dynamic.c$o
            r0.<init>(r4, r6)
        L_0x0018:
            java.lang.Object r6 = r0.f34426a
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f34428c
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            sk.u.b(r6)
            goto L_0x003d
        L_0x0029:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0031:
            sk.u.b(r6)
            r0.f34428c = r3
            java.lang.Object r6 = r4.a((boolean) r5, (kotlin.coroutines.d<? super com.sumsub.sns.core.data.source.dynamic.d<com.sumsub.sns.core.data.model.e>>) r0)
            if (r6 != r1) goto L_0x003d
            return r1
        L_0x003d:
            com.sumsub.sns.core.data.source.dynamic.d r6 = (com.sumsub.sns.core.data.source.dynamic.d) r6
            java.lang.Object r5 = r6.e()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.source.dynamic.c.c(boolean, kotlin.coroutines.d):java.lang.Object");
    }

    public Object e(@NotNull kotlin.coroutines.d<? super d<b.c>> dVar) {
        return a(z.j0(this.f34357l.a().b()), new u(this, (kotlin.coroutines.d<? super u>) null), dVar);
    }

    public Object b(boolean z10, @NotNull kotlin.coroutines.d<? super d<com.sumsub.sns.core.data.model.s>> dVar) {
        return a(z.j0(this.f34355j.a().b()), new s(this, z10, (kotlin.coroutines.d<? super s>) null), dVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object c(@org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super com.sumsub.sns.core.data.source.dynamic.b.C0575b> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.sumsub.sns.core.data.source.dynamic.c.q
            if (r0 == 0) goto L_0x0013
            r0 = r5
            com.sumsub.sns.core.data.source.dynamic.c$q r0 = (com.sumsub.sns.core.data.source.dynamic.c.q) r0
            int r1 = r0.f34434c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f34434c = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.core.data.source.dynamic.c$q r0 = new com.sumsub.sns.core.data.source.dynamic.c$q
            r0.<init>(r4, r5)
        L_0x0018:
            java.lang.Object r5 = r0.f34432a
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f34434c
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            sk.u.b(r5)
            goto L_0x003d
        L_0x0029:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L_0x0031:
            sk.u.b(r5)
            r0.f34434c = r3
            java.lang.Object r5 = r4.b((kotlin.coroutines.d<? super com.sumsub.sns.core.data.source.dynamic.d<com.sumsub.sns.core.data.source.dynamic.b.C0575b>>) r0)
            if (r5 != r1) goto L_0x003d
            return r1
        L_0x003d:
            com.sumsub.sns.core.data.source.dynamic.d r5 = (com.sumsub.sns.core.data.source.dynamic.d) r5
            java.lang.Object r5 = r5.e()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.source.dynamic.c.c(kotlin.coroutines.d):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object a(java.lang.String r5, boolean r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super com.sumsub.sns.core.data.model.g> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.sumsub.sns.core.data.source.dynamic.c.m
            if (r0 == 0) goto L_0x0013
            r0 = r7
            com.sumsub.sns.core.data.source.dynamic.c$m r0 = (com.sumsub.sns.core.data.source.dynamic.c.m) r0
            int r1 = r0.f34421c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f34421c = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.core.data.source.dynamic.c$m r0 = new com.sumsub.sns.core.data.source.dynamic.c$m
            r0.<init>(r4, r7)
        L_0x0018:
            java.lang.Object r7 = r0.f34419a
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f34421c
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            sk.u.b(r7)
            goto L_0x003d
        L_0x0029:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0031:
            sk.u.b(r7)
            r0.f34421c = r3
            java.lang.Object r7 = r4.b(r5, r6, r0)
            if (r7 != r1) goto L_0x003d
            return r1
        L_0x003d:
            com.sumsub.sns.core.data.source.dynamic.d r7 = (com.sumsub.sns.core.data.source.dynamic.d) r7
            java.lang.Object r5 = r7.e()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.source.dynamic.c.a(java.lang.String, boolean, kotlin.coroutines.d):java.lang.Object");
    }

    public Object b(@NotNull kotlin.coroutines.d<? super d<b.C0575b>> dVar) {
        return a(z.j0(this.f34358m.a().b()), new r(this, (kotlin.coroutines.d<? super r>) null), dVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object a(com.sumsub.sns.core.data.model.g r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super kotlin.Unit> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.sumsub.sns.core.data.source.dynamic.c.b0
            if (r0 == 0) goto L_0x0013
            r0 = r6
            com.sumsub.sns.core.data.source.dynamic.c$b0 r0 = (com.sumsub.sns.core.data.source.dynamic.c.b0) r0
            int r1 = r0.f34374d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f34374d = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.core.data.source.dynamic.c$b0 r0 = new com.sumsub.sns.core.data.source.dynamic.c$b0
            r0.<init>(r4, r6)
        L_0x0018:
            java.lang.Object r6 = r0.f34372b
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f34374d
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            java.lang.Object r5 = r0.f34371a
            com.sumsub.sns.core.data.source.dynamic.c r5 = (com.sumsub.sns.core.data.source.dynamic.c) r5
            sk.u.b(r6)
            goto L_0x0048
        L_0x002d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0035:
            sk.u.b(r6)
            if (r5 == 0) goto L_0x004b
            com.sumsub.sns.core.data.source.dynamic.a<com.sumsub.sns.core.data.model.g, java.lang.String> r6 = r4.f34354i
            r0.f34371a = r4
            r0.f34374d = r3
            java.lang.Object r5 = r6.b(r5, r0)
            if (r5 != r1) goto L_0x0047
            return r1
        L_0x0047:
            r5 = r4
        L_0x0048:
            r5.h()
        L_0x004b:
            kotlin.Unit r5 = kotlin.Unit.f39065a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.source.dynamic.c.a(com.sumsub.sns.core.data.model.g, kotlin.coroutines.d):java.lang.Object");
    }

    public Object a(boolean z10, @NotNull kotlin.coroutines.d<? super d<com.sumsub.sns.core.data.model.e>> dVar) {
        return a(z.j0(this.f34356k.a().b()), new p(this, z10, (kotlin.coroutines.d<? super p>) null), dVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object a(@org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super com.sumsub.sns.core.data.source.dynamic.b.c> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.sumsub.sns.core.data.source.dynamic.c.t
            if (r0 == 0) goto L_0x0013
            r0 = r5
            com.sumsub.sns.core.data.source.dynamic.c$t r0 = (com.sumsub.sns.core.data.source.dynamic.c.t) r0
            int r1 = r0.f34442c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f34442c = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.core.data.source.dynamic.c$t r0 = new com.sumsub.sns.core.data.source.dynamic.c$t
            r0.<init>(r4, r5)
        L_0x0018:
            java.lang.Object r5 = r0.f34440a
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f34442c
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            sk.u.b(r5)
            goto L_0x003d
        L_0x0029:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L_0x0031:
            sk.u.b(r5)
            r0.f34442c = r3
            java.lang.Object r5 = r4.e((kotlin.coroutines.d<? super com.sumsub.sns.core.data.source.dynamic.d<com.sumsub.sns.core.data.source.dynamic.b.c>>) r0)
            if (r5 != r1) goto L_0x003d
            return r1
        L_0x003d:
            com.sumsub.sns.core.data.source.dynamic.d r5 = (com.sumsub.sns.core.data.source.dynamic.d) r5
            java.lang.Object r5 = r5.e()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.source.dynamic.c.a(kotlin.coroutines.d):java.lang.Object");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v4, resolved type: kotlin.jvm.functions.Function1<? super kotlin.coroutines.d<? super T>, ? extends java.lang.Object>} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x004b  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0072 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0079  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final <T> java.lang.Object a(T r6, kotlin.jvm.functions.Function1<? super kotlin.coroutines.d<? super T>, ? extends java.lang.Object> r7, kotlin.coroutines.d<? super T> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.sumsub.sns.core.data.source.dynamic.c.c0
            if (r0 == 0) goto L_0x0013
            r0 = r8
            com.sumsub.sns.core.data.source.dynamic.c$c0 r0 = (com.sumsub.sns.core.data.source.dynamic.c.c0) r0
            int r1 = r0.f34384f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f34384f = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.core.data.source.dynamic.c$c0 r0 = new com.sumsub.sns.core.data.source.dynamic.c$c0
            r0.<init>(r5, r8)
        L_0x0018:
            java.lang.Object r8 = r0.f34382d
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f34384f
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x004b
            if (r2 == r4) goto L_0x003a
            if (r2 != r3) goto L_0x0032
            java.lang.Object r6 = r0.f34380b
            java.lang.Object r7 = r0.f34379a
            com.sumsub.sns.core.data.source.dynamic.c r7 = (com.sumsub.sns.core.data.source.dynamic.c) r7
            sk.u.b(r8)
            goto L_0x0073
        L_0x0032:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x003a:
            java.lang.Object r6 = r0.f34381c
            r7 = r6
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            java.lang.Object r6 = r0.f34380b
            java.lang.Object r2 = r0.f34379a
            com.sumsub.sns.core.data.source.dynamic.c r2 = (com.sumsub.sns.core.data.source.dynamic.c) r2
            sk.u.b(r8)
            r8 = r7
            r7 = r2
            goto L_0x0063
        L_0x004b:
            sk.u.b(r8)
            ln.y1 r8 = r5.f34353h
            if (r8 == 0) goto L_0x0061
            r0.f34379a = r5
            r0.f34380b = r6
            r0.f34381c = r7
            r0.f34384f = r4
            java.lang.Object r8 = r8.q0(r0)
            if (r8 != r1) goto L_0x0061
            return r1
        L_0x0061:
            r8 = r7
            r7 = r5
        L_0x0063:
            r0.f34379a = r7
            r0.f34380b = r6
            r2 = 0
            r0.f34381c = r2
            r0.f34384f = r3
            java.lang.Object r8 = r8.invoke(r0)
            if (r8 != r1) goto L_0x0073
            return r1
        L_0x0073:
            boolean r6 = kotlin.jvm.internal.Intrinsics.a(r6, r8)
            if (r6 != 0) goto L_0x007c
            r7.h()
        L_0x007c:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.source.dynamic.c.a(java.lang.Object, kotlin.jvm.functions.Function1, kotlin.coroutines.d):java.lang.Object");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(ln.m0 r9, kotlin.coroutines.d<? super kotlin.Unit> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.sumsub.sns.core.data.source.dynamic.c.d0
            if (r0 == 0) goto L_0x0013
            r0 = r10
            com.sumsub.sns.core.data.source.dynamic.c$d0 r0 = (com.sumsub.sns.core.data.source.dynamic.c.d0) r0
            int r1 = r0.f34391e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f34391e = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.core.data.source.dynamic.c$d0 r0 = new com.sumsub.sns.core.data.source.dynamic.c$d0
            r0.<init>(r8, r10)
        L_0x0018:
            java.lang.Object r10 = r0.f34389c
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f34391e
            r3 = 1
            if (r2 == 0) goto L_0x0039
            if (r2 != r3) goto L_0x0031
            java.lang.Object r9 = r0.f34388b
            ln.m0 r9 = (ln.m0) r9
            java.lang.Object r0 = r0.f34387a
            com.sumsub.sns.core.data.source.dynamic.c r0 = (com.sumsub.sns.core.data.source.dynamic.c) r0
            sk.u.b(r10)
            goto L_0x004e
        L_0x0031:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L_0x0039:
            sk.u.b(r10)
            ln.y1 r10 = r8.f34353h
            if (r10 == 0) goto L_0x004d
            r0.f34387a = r8
            r0.f34388b = r9
            r0.f34391e = r3
            java.lang.Object r10 = r10.q0(r0)
            if (r10 != r1) goto L_0x004d
            return r1
        L_0x004d:
            r0 = r8
        L_0x004e:
            r2 = r9
            ln.j0 r3 = r0.f34350e
            com.sumsub.sns.core.data.source.dynamic.c$e0 r5 = new com.sumsub.sns.core.data.source.dynamic.c$e0
            r9 = 0
            r5.<init>(r0, r2, r9)
            r4 = 0
            r6 = 2
            r7 = 0
            ln.y1 r9 = ln.k.d(r2, r3, r4, r5, r6, r7)
            r0.f34353h = r9
            kotlin.Unit r9 = kotlin.Unit.f39065a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.source.dynamic.c.a(ln.m0, kotlin.coroutines.d):java.lang.Object");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(com.sumsub.sns.core.data.source.settings.b bVar, com.sumsub.sns.core.data.source.applicant.a aVar, com.sumsub.sns.core.data.source.common.b bVar2, m0 m0Var, j0 j0Var, com.sumsub.sns.core.b bVar3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, aVar, bVar2, m0Var, (i10 & 16) != 0 ? c1.b() : j0Var, bVar3);
    }
}
