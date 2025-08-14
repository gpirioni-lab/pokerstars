package com.sumsub.sns.core.analytics;

import com.sumsub.sns.core.common.u;
import com.sumsub.sns.core.data.model.SNSTrackEvents;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.internal.i0;
import kotlinx.serialization.internal.p1;
import kotlinx.serialization.internal.z1;
import ln.c1;
import ln.i;
import ln.m0;
import org.jetbrains.annotations.NotNull;
import wn.j;
import wn.r;

@Metadata(bv = {}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u001e2\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0002\u0005\u0015B\u001f\u0012\u0006\u0010\u0012\u001a\u00020\u0010\u0012\u000e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013¢\u0006\u0004\b\u001c\u0010\u001dJ\n\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J!\u0010\u0005\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\bJ)\u0010\u0005\u001a\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\n\u001a\u00020\tH@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\fJ\u001b\u0010\u0005\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u001c\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a\u0002\u0004\n\u0002\b\u0019¨\u0006\u001f"}, d2 = {"Lcom/sumsub/sns/core/analytics/k;", "Lcom/sumsub/log/cacher/a;", "", "Lcom/sumsub/sns/core/data/model/SNSTrackEvents;", "", "a", "value", "", "(Ljava/util/List;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Ljava/io/OutputStream;", "outputStream", "", "(Ljava/util/List;Ljava/io/OutputStream;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Ljava/io/InputStream;", "inputStream", "(Ljava/io/InputStream;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/sumsub/sns/core/data/source/analythic/b;", "Lcom/sumsub/sns/core/data/source/analythic/b;", "analyticService", "Lkotlin/Function0;", "Ljava/util/UUID;", "b", "Lkotlin/jvm/functions/Function0;", "sessionIdProvider", "Lzn/a;", "c", "Lzn/a;", "json", "<init>", "(Lcom/sumsub/sns/core/data/source/analythic/b;Lkotlin/jvm/functions/Function0;)V", "d", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class k implements com.sumsub.log.cacher.a<List<? extends SNSTrackEvents>> {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final b f33370d = new b((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final com.sumsub.sns.core.data.source.analythic.b f33371a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final Function0<UUID> f33372b;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final zn.a f33373c = u.a();

    @Metadata(bv = {}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u0000 \u001d2\u00020\u0001:\u0002\b\u0011B\u0017\u0012\u0006\u0010\u000f\u001a\u00020\t\u0012\u0006\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0017B3\b\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u0016\u0010\u001cJ!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001R \u0010\u000f\u001a\u00020\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\n\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR \u0010\u0015\u001a\u00020\u00108\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0014\u0010\u000e\u001a\u0004\b\b\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/sumsub/sns/core/analytics/k$a;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "getSessionId$annotations", "()V", "sessionId", "", "b", "[B", "()[B", "getData$annotations", "data", "<init>", "(Ljava/lang/String;[B)V", "", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/String;[BLkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    @j
    private static final class a {
        @NotNull
        public static final b Companion = new b((DefaultConstructorMarker) null);
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final String f33374a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final byte[] f33375b;

        @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/analytics/SNSAnalyticSink.CacheItem.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/analytics/k$a;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        /* renamed from: com.sumsub.sns.core.analytics.k$a$a  reason: collision with other inner class name */
        public static final class C0536a implements i0<a> {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            public static final C0536a f33376a;

            /* renamed from: b  reason: collision with root package name */
            public static final /* synthetic */ f f33377b;

            static {
                C0536a aVar = new C0536a();
                f33376a = aVar;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.analytics.SNSAnalyticSink.CacheItem", aVar, 2);
                pluginGeneratedSerialDescriptor.k("sessionId", false);
                pluginGeneratedSerialDescriptor.k("data", false);
                f33377b = pluginGeneratedSerialDescriptor;
            }

            private C0536a() {
            }

            @NotNull
            /* renamed from: a */
            public a deserialize(@NotNull yn.e eVar) {
                int i10;
                Object obj;
                String str;
                f descriptor = getDescriptor();
                yn.c b10 = eVar.b(descriptor);
                if (b10.o()) {
                    str = b10.m(descriptor, 0);
                    obj = b10.z(descriptor, 1, kotlinx.serialization.internal.k.f43544c, null);
                    i10 = 3;
                } else {
                    str = null;
                    Object obj2 = null;
                    int i11 = 0;
                    boolean z10 = true;
                    while (z10) {
                        int n10 = b10.n(descriptor);
                        if (n10 == -1) {
                            z10 = false;
                        } else if (n10 == 0) {
                            str = b10.m(descriptor, 0);
                            i11 |= 1;
                        } else if (n10 == 1) {
                            obj2 = b10.z(descriptor, 1, kotlinx.serialization.internal.k.f43544c, obj2);
                            i11 |= 2;
                        } else {
                            throw new r(n10);
                        }
                    }
                    obj = obj2;
                    i10 = i11;
                }
                b10.c(descriptor);
                return new a(i10, str, (byte[]) obj, (z1) null);
            }

            @NotNull
            public wn.c<?>[] childSerializers() {
                return new wn.c[]{e2.f43502a, kotlinx.serialization.internal.k.f43544c};
            }

            @NotNull
            public f getDescriptor() {
                return f33377b;
            }

            @NotNull
            public wn.c<?>[] typeParametersSerializers() {
                return i0.a.a(this);
            }

            /* renamed from: a */
            public void serialize(@NotNull yn.f fVar, @NotNull a aVar) {
                f descriptor = getDescriptor();
                yn.d b10 = fVar.b(descriptor);
                a.a(aVar, b10, descriptor);
                b10.c(descriptor);
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/analytics/k$a$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/analytics/k$a;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        public static final class b {
            private b() {
            }

            public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final wn.c<a> serializer() {
                return C0536a.f33376a;
            }
        }

        public /* synthetic */ a(int i10, String str, byte[] bArr, z1 z1Var) {
            if (3 != (i10 & 3)) {
                p1.a(i10, 3, C0536a.f33376a.getDescriptor());
            }
            this.f33374a = str;
            this.f33375b = bArr;
        }

        public static final void a(@NotNull a aVar, @NotNull yn.d dVar, @NotNull f fVar) {
            dVar.y(fVar, 0, aVar.f33374a);
            dVar.e(fVar, 1, kotlinx.serialization.internal.k.f43544c, aVar.f33375b);
        }

        @NotNull
        public final String c() {
            return this.f33374a;
        }

        public a(@NotNull String str, @NotNull byte[] bArr) {
            this.f33374a = str;
            this.f33375b = bArr;
        }

        @NotNull
        public final byte[] a() {
            return this.f33375b;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00078\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/sumsub/sns/core/analytics/k$b;", "", "", "CLIENT_ERROR_LOWER", "I", "CLIENT_ERROR_UPPER", "KEY_LENGTH", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    private static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.analytics.SNSAnalyticSink$prepareForCache$2", f = "SNSAnalyticSink.kt", l = {}, m = "invokeSuspend")
    static final class c extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f33378a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ k f33379b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ List<SNSTrackEvents> f33380c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ OutputStream f33381d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(k kVar, List<SNSTrackEvents> list, OutputStream outputStream, kotlin.coroutines.d<? super c> dVar) {
            super(2, dVar);
            this.f33379b = kVar;
            this.f33380c = list;
            this.f33381d = outputStream;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((c) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new c(this.f33379b, this.f33380c, this.f33381d, dVar);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:18:0x008c, code lost:
            r1 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:19:0x008d, code lost:
            al.c.a(r6, r0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:20:0x0090, code lost:
            throw r1;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object unused = vk.d.f()
                int r0 = r5.f33378a
                if (r0 != 0) goto L_0x0094
                sk.u.b(r6)
                com.sumsub.sns.core.analytics.k r6 = r5.f33379b
                zn.a r6 = r6.f33373c
                java.util.List<com.sumsub.sns.core.data.model.SNSTrackEvents> r0 = r5.f33380c
                bo.d r1 = r6.a()
                kotlin.reflect.KTypeProjection$a r2 = kotlin.reflect.KTypeProjection.f39176c
                java.lang.Class<com.sumsub.sns.core.data.model.SNSTrackEvents> r3 = com.sumsub.sns.core.data.model.SNSTrackEvents.class
                kotlin.reflect.p r3 = kotlin.jvm.internal.n0.n(r3)
                kotlin.reflect.KTypeProjection r2 = r2.d(r3)
                java.lang.Class<java.util.List> r3 = java.util.List.class
                kotlin.reflect.p r2 = kotlin.jvm.internal.n0.o(r3, r2)
                wn.c r1 = wn.n.c(r1, r2)
                java.lang.String r6 = r6.c(r1, r0)
                com.sumsub.sns.core.analytics.k r0 = r5.f33379b
                kotlin.jvm.functions.Function0 r0 = r0.f33372b
                java.lang.Object r0 = r0.invoke()
                java.util.UUID r0 = (java.util.UUID) r0
                if (r0 == 0) goto L_0x0091
                java.lang.String r0 = r0.toString()
                if (r0 != 0) goto L_0x0045
                goto L_0x0091
            L_0x0045:
                com.sumsub.sns.core.analytics.k r1 = r5.f33379b
                byte[] r1 = r1.a()
                if (r1 != 0) goto L_0x0050
                kotlin.Unit r6 = kotlin.Unit.f39065a
                return r6
            L_0x0050:
                com.sumsub.sns.core.analytics.k$a r2 = new com.sumsub.sns.core.analytics.k$a
                java.nio.charset.Charset r3 = kotlin.text.b.f43366b
                byte[] r6 = r6.getBytes(r3)
                byte[] r6 = com.sumsub.sns.core.common.j.b(r6, r1)
                r2.<init>(r0, r6)
                java.io.OutputStreamWriter r6 = new java.io.OutputStreamWriter
                java.io.OutputStream r0 = r5.f33381d
                r6.<init>(r0)
                com.sumsub.sns.core.analytics.k r0 = r5.f33379b
                r1 = 0
                zn.a r0 = r0.f33373c     // Catch:{ all -> 0x008a }
                bo.d r3 = r0.a()     // Catch:{ all -> 0x008a }
                java.lang.Class<com.sumsub.sns.core.analytics.k$a> r4 = com.sumsub.sns.core.analytics.k.a.class
                kotlin.reflect.p r4 = kotlin.jvm.internal.n0.n(r4)     // Catch:{ all -> 0x008a }
                wn.c r3 = wn.n.c(r3, r4)     // Catch:{ all -> 0x008a }
                java.lang.String r0 = r0.c(r3, r2)     // Catch:{ all -> 0x008a }
                r6.write(r0)     // Catch:{ all -> 0x008a }
                kotlin.Unit r0 = kotlin.Unit.f39065a     // Catch:{ all -> 0x008a }
                al.c.a(r6, r1)
                kotlin.Unit r6 = kotlin.Unit.f39065a
                return r6
            L_0x008a:
                r0 = move-exception
                throw r0     // Catch:{ all -> 0x008c }
            L_0x008c:
                r1 = move-exception
                al.c.a(r6, r0)
                throw r1
            L_0x0091:
                kotlin.Unit r6 = kotlin.Unit.f39065a
                return r6
            L_0x0094:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.analytics.k.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.analytics.SNSAnalyticSink", f = "SNSAnalyticSink.kt", l = {83}, m = "resendFromCache")
    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        Object f33382a;

        /* renamed from: b  reason: collision with root package name */
        /* synthetic */ Object f33383b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ k f33384c;

        /* renamed from: d  reason: collision with root package name */
        int f33385d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(k kVar, kotlin.coroutines.d<? super d> dVar) {
            super(dVar);
            this.f33384c = kVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f33383b = obj;
            this.f33385d |= Integer.MIN_VALUE;
            return this.f33384c.a((InputStream) null, (kotlin.coroutines.d<? super Boolean>) this);
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.sns.core.analytics.SNSAnalyticSink", f = "SNSAnalyticSink.kt", l = {43}, m = "send")
    static final class e extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: a  reason: collision with root package name */
        /* synthetic */ Object f33386a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ k f33387b;

        /* renamed from: c  reason: collision with root package name */
        int f33388c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(k kVar, kotlin.coroutines.d<? super e> dVar) {
            super(dVar);
            this.f33387b = kVar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f33386a = obj;
            this.f33388c |= Integer.MIN_VALUE;
            return this.f33387b.a((List<SNSTrackEvents>) null, (kotlin.coroutines.d<? super Boolean>) this);
        }
    }

    public k(@NotNull com.sumsub.sns.core.data.source.analythic.b bVar, @NotNull Function0<UUID> function0) {
        this.f33371a = bVar;
        this.f33372b = function0;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00a0 A[Catch:{ all -> 0x002a }] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00a1 A[Catch:{ all -> 0x002a }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object a(@org.jetbrains.annotations.NotNull java.util.List<com.sumsub.sns.core.data.model.SNSTrackEvents> r13, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super java.lang.Boolean> r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof com.sumsub.sns.core.analytics.k.e
            if (r0 == 0) goto L_0x0013
            r0 = r14
            com.sumsub.sns.core.analytics.k$e r0 = (com.sumsub.sns.core.analytics.k.e) r0
            int r1 = r0.f33388c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f33388c = r1
            goto L_0x0018
        L_0x0013:
            com.sumsub.sns.core.analytics.k$e r0 = new com.sumsub.sns.core.analytics.k$e
            r0.<init>(r12, r14)
        L_0x0018:
            java.lang.Object r14 = r0.f33386a
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f33388c
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r4) goto L_0x002d
            sk.u.b(r14)     // Catch:{ all -> 0x002a }
            goto L_0x0098
        L_0x002a:
            r13 = move-exception
            goto L_0x00a9
        L_0x002d:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L_0x0035:
            sk.u.b(r14)
            kotlin.jvm.functions.Function0<java.util.UUID> r14 = r12.f33372b
            java.lang.Object r14 = r14.invoke()
            java.util.UUID r14 = (java.util.UUID) r14
            if (r14 == 0) goto L_0x0047
            java.lang.String r14 = r14.toString()
            goto L_0x0048
        L_0x0047:
            r14 = 0
        L_0x0048:
            byte[] r2 = r12.a()
            if (r14 == 0) goto L_0x00b7
            if (r2 != 0) goto L_0x0051
            goto L_0x00b7
        L_0x0051:
            zn.a r5 = r12.f33373c     // Catch:{ all -> 0x002a }
            bo.d r6 = r5.a()     // Catch:{ all -> 0x002a }
            java.lang.Class<java.util.List> r7 = java.util.List.class
            kotlin.reflect.KTypeProjection$a r8 = kotlin.reflect.KTypeProjection.f39176c     // Catch:{ all -> 0x002a }
            java.lang.Class<com.sumsub.sns.core.data.model.SNSTrackEvents> r9 = com.sumsub.sns.core.data.model.SNSTrackEvents.class
            kotlin.reflect.p r9 = kotlin.jvm.internal.n0.n(r9)     // Catch:{ all -> 0x002a }
            kotlin.reflect.KTypeProjection r8 = r8.d(r9)     // Catch:{ all -> 0x002a }
            kotlin.reflect.p r7 = kotlin.jvm.internal.n0.o(r7, r8)     // Catch:{ all -> 0x002a }
            wn.c r6 = wn.n.c(r6, r7)     // Catch:{ all -> 0x002a }
            java.lang.String r13 = r5.c(r6, r13)     // Catch:{ all -> 0x002a }
            java.nio.charset.Charset r5 = kotlin.text.b.f43366b     // Catch:{ all -> 0x002a }
            byte[] r13 = r13.getBytes(r5)     // Catch:{ all -> 0x002a }
            byte[] r6 = com.sumsub.sns.core.common.j.b(r13, r2)     // Catch:{ all -> 0x002a }
            okhttp3.RequestBody$Companion r5 = okhttp3.RequestBody.Companion     // Catch:{ all -> 0x002a }
            okhttp3.MediaType$Companion r13 = okhttp3.MediaType.Companion     // Catch:{ all -> 0x002a }
            java.lang.String r2 = "application/octet-stream"
            okhttp3.MediaType r7 = r13.get(r2)     // Catch:{ all -> 0x002a }
            r8 = 0
            r9 = 0
            r10 = 6
            r11 = 0
            okhttp3.RequestBody r13 = okhttp3.RequestBody.Companion.create$default((okhttp3.RequestBody.Companion) r5, (byte[]) r6, (okhttp3.MediaType) r7, (int) r8, (int) r9, (int) r10, (java.lang.Object) r11)     // Catch:{ all -> 0x002a }
            com.sumsub.sns.core.data.source.analythic.b r2 = r12.f33371a     // Catch:{ all -> 0x002a }
            r0.f33388c = r4     // Catch:{ all -> 0x002a }
            java.lang.Object r14 = r2.a(r14, r13, r0)     // Catch:{ all -> 0x002a }
            if (r14 != r1) goto L_0x0098
            return r1
        L_0x0098:
            com.sumsub.sns.core.data.source.applicant.remote.e r14 = (com.sumsub.sns.core.data.source.applicant.remote.e) r14     // Catch:{ all -> 0x002a }
            java.lang.Integer r13 = r14.k()     // Catch:{ all -> 0x002a }
            if (r13 != 0) goto L_0x00a1
            goto L_0x00b2
        L_0x00a1:
            int r13 = r13.intValue()     // Catch:{ all -> 0x002a }
            if (r13 != r4) goto L_0x00b2
            r3 = 1
            goto L_0x00b2
        L_0x00a9:
            com.sumsub.log.a r14 = com.sumsub.log.a.f32454a
            java.lang.String r0 = "RealAnalyticsRepository"
            java.lang.String r1 = "send failed "
            r14.w(r0, r1, r13)
        L_0x00b2:
            java.lang.Boolean r13 = kotlin.coroutines.jvm.internal.b.a(r3)
            return r13
        L_0x00b7:
            java.lang.Boolean r13 = kotlin.coroutines.jvm.internal.b.a(r3)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.analytics.k.a(java.util.List, kotlin.coroutines.d):java.lang.Object");
    }

    public Object a(@NotNull List<SNSTrackEvents> list, @NotNull OutputStream outputStream, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
        Object g10 = i.g(c1.b(), new c(this, list, outputStream, (kotlin.coroutines.d<? super c>) null), dVar);
        return g10 == d.f() ? g10 : Unit.f39065a;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v28, resolved type: java.io.Closeable} */
    /* JADX WARNING: type inference failed for: r2v2, types: [java.io.Closeable] */
    /* JADX WARNING: type inference failed for: r4v4, types: [java.io.Closeable, java.lang.Object, java.io.Reader, java.io.InputStreamReader] */
    /* JADX WARNING: type inference failed for: r2v11 */
    /* JADX WARNING: type inference failed for: r2v37 */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00a3, code lost:
        if (r0.intValue() == 1) goto L_0x00dc;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0048  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x009e A[Catch:{ Api -> 0x003d, Exception -> 0x003b }] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x009f A[Catch:{ Api -> 0x003d, Exception -> 0x003b }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002d  */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object a(@org.jetbrains.annotations.NotNull java.io.InputStream r19, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super java.lang.Boolean> r20) {
        /*
            r18 = this;
            r1 = r18
            r0 = r20
            boolean r2 = r0 instanceof com.sumsub.sns.core.analytics.k.d
            if (r2 == 0) goto L_0x0017
            r2 = r0
            com.sumsub.sns.core.analytics.k$d r2 = (com.sumsub.sns.core.analytics.k.d) r2
            int r3 = r2.f33385d
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0017
            int r3 = r3 - r4
            r2.f33385d = r3
            goto L_0x001c
        L_0x0017:
            com.sumsub.sns.core.analytics.k$d r2 = new com.sumsub.sns.core.analytics.k$d
            r2.<init>(r1, r0)
        L_0x001c:
            java.lang.Object r0 = r2.f33383b
            java.lang.Object r3 = vk.d.f()
            int r4 = r2.f33385d
            java.lang.String r5 = "resendFromCache failed "
            r6 = 0
            r7 = 0
            java.lang.String r8 = "RealAnalyticsRepository"
            r9 = 1
            if (r4 == 0) goto L_0x0048
            if (r4 != r9) goto L_0x0040
            java.lang.Object r2 = r2.f33382a
            java.io.Closeable r2 = (java.io.Closeable) r2
            sk.u.b(r0)     // Catch:{ Api -> 0x003d, Exception -> 0x003b }
            goto L_0x0096
        L_0x0037:
            r0 = move-exception
            r3 = r0
            goto L_0x011e
        L_0x003b:
            r0 = move-exception
            goto L_0x00a8
        L_0x003d:
            r0 = move-exception
            goto L_0x00b0
        L_0x0040:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x0048:
            sk.u.b(r0)
            java.io.InputStreamReader r4 = new java.io.InputStreamReader
            r0 = r19
            r4.<init>(r0)
            zn.a r0 = r1.f33373c     // Catch:{ k -> 0x00ff, Exception -> 0x00ef }
            java.lang.String r10 = al.m.f(r4)     // Catch:{ k -> 0x00ff, Exception -> 0x00ef }
            bo.d r11 = r0.a()     // Catch:{ k -> 0x00ff, Exception -> 0x00ef }
            java.lang.Class<com.sumsub.sns.core.analytics.k$a> r12 = com.sumsub.sns.core.analytics.k.a.class
            kotlin.reflect.p r12 = kotlin.jvm.internal.n0.n(r12)     // Catch:{ k -> 0x00ff, Exception -> 0x00ef }
            wn.c r11 = wn.n.c(r11, r12)     // Catch:{ k -> 0x00ff, Exception -> 0x00ef }
            java.lang.Object r0 = r0.b(r11, r10)     // Catch:{ k -> 0x00ff, Exception -> 0x00ef }
            com.sumsub.sns.core.analytics.k$a r0 = (com.sumsub.sns.core.analytics.k.a) r0     // Catch:{ k -> 0x00ff, Exception -> 0x00ef }
            java.lang.String r10 = r0.c()     // Catch:{ Api -> 0x00ae, Exception -> 0x00a6 }
            byte[] r12 = r0.a()     // Catch:{ Api -> 0x00ae, Exception -> 0x00a6 }
            okhttp3.RequestBody$Companion r11 = okhttp3.RequestBody.Companion     // Catch:{ Api -> 0x00ae, Exception -> 0x00a6 }
            okhttp3.MediaType$Companion r0 = okhttp3.MediaType.Companion     // Catch:{ Api -> 0x00ae, Exception -> 0x00a6 }
            java.lang.String r13 = "application/octet-stream"
            okhttp3.MediaType r13 = r0.get(r13)     // Catch:{ Api -> 0x00ae, Exception -> 0x00a6 }
            r14 = 0
            r15 = 0
            r16 = 6
            r17 = 0
            okhttp3.RequestBody r0 = okhttp3.RequestBody.Companion.create$default((okhttp3.RequestBody.Companion) r11, (byte[]) r12, (okhttp3.MediaType) r13, (int) r14, (int) r15, (int) r16, (java.lang.Object) r17)     // Catch:{ Api -> 0x00ae, Exception -> 0x00a6 }
            com.sumsub.sns.core.data.source.analythic.b r11 = r1.f33371a     // Catch:{ Api -> 0x00ae, Exception -> 0x00a6 }
            r2.f33382a = r4     // Catch:{ Api -> 0x00ae, Exception -> 0x00a6 }
            r2.f33385d = r9     // Catch:{ Api -> 0x00ae, Exception -> 0x00a6 }
            java.lang.Object r0 = r11.a(r10, r0, r2)     // Catch:{ Api -> 0x00ae, Exception -> 0x00a6 }
            if (r0 != r3) goto L_0x0095
            return r3
        L_0x0095:
            r2 = r4
        L_0x0096:
            com.sumsub.sns.core.data.source.applicant.remote.e r0 = (com.sumsub.sns.core.data.source.applicant.remote.e) r0     // Catch:{ Api -> 0x003d, Exception -> 0x003b }
            java.lang.Integer r0 = r0.k()     // Catch:{ Api -> 0x003d, Exception -> 0x003b }
            if (r0 != 0) goto L_0x009f
            goto L_0x00e3
        L_0x009f:
            int r0 = r0.intValue()     // Catch:{ Api -> 0x003d, Exception -> 0x003b }
            if (r0 != r9) goto L_0x00e3
            goto L_0x00dc
        L_0x00a6:
            r0 = move-exception
            r2 = r4
        L_0x00a8:
            com.sumsub.log.a r3 = com.sumsub.log.a.f32454a     // Catch:{ all -> 0x0037 }
            r3.w(r8, r5, r0)     // Catch:{ all -> 0x0037 }
            goto L_0x00e3
        L_0x00ae:
            r0 = move-exception
            r2 = r4
        L_0x00b0:
            java.lang.Integer r3 = r0.getCode()     // Catch:{ all -> 0x0037 }
            if (r3 == 0) goto L_0x00bb
            int r3 = r3.intValue()     // Catch:{ all -> 0x0037 }
            goto L_0x00bc
        L_0x00bb:
            r3 = 0
        L_0x00bc:
            r4 = 400(0x190, float:5.6E-43)
            if (r3 < r4) goto L_0x00de
            java.lang.Integer r3 = r0.getCode()     // Catch:{ all -> 0x0037 }
            if (r3 == 0) goto L_0x00cb
            int r3 = r3.intValue()     // Catch:{ all -> 0x0037 }
            goto L_0x00cc
        L_0x00cb:
            r3 = 0
        L_0x00cc:
            r4 = 499(0x1f3, float:6.99E-43)
            if (r3 > r4) goto L_0x00de
            com.sumsub.log.a r10 = com.sumsub.log.a.f32454a     // Catch:{ all -> 0x0037 }
            java.lang.String r11 = "RealAnalyticsRepository"
            java.lang.String r12 = "Unauthorized, drop packet"
            r13 = 0
            r14 = 4
            r15 = 0
            wg.a.c(r10, r11, r12, r13, r14, r15)     // Catch:{ all -> 0x0037 }
        L_0x00dc:
            r7 = 1
            goto L_0x00e3
        L_0x00de:
            com.sumsub.log.a r3 = com.sumsub.log.a.f32454a     // Catch:{ all -> 0x0037 }
            r3.w(r8, r5, r0)     // Catch:{ all -> 0x0037 }
        L_0x00e3:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.b.a(r7)     // Catch:{ all -> 0x0037 }
            al.c.a(r2, r6)
            return r0
        L_0x00eb:
            r0 = move-exception
            r3 = r0
            r2 = r4
            goto L_0x011e
        L_0x00ef:
            r0 = move-exception
            com.sumsub.log.a r2 = com.sumsub.log.a.f32454a     // Catch:{ all -> 0x00eb }
            java.lang.String r3 = "resendFromCache parsing cache failed"
            r2.w(r8, r3, r0)     // Catch:{ all -> 0x00eb }
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.b.a(r7)     // Catch:{ all -> 0x00eb }
            al.c.a(r4, r6)
            return r0
        L_0x00ff:
            r0 = move-exception
            com.sumsub.log.a r2 = com.sumsub.log.a.f32454a     // Catch:{ all -> 0x00eb }
            java.lang.String r3 = "resendFromCache: parsing cache failed. This data won't be sent"
            r2.w(r8, r3, r0)     // Catch:{ all -> 0x00eb }
            com.sumsub.log.LoggerType[] r3 = new com.sumsub.log.LoggerType[r9]     // Catch:{ all -> 0x00eb }
            com.sumsub.log.LoggerType r5 = com.sumsub.log.LoggerType.KIBANA     // Catch:{ all -> 0x00eb }
            r3[r7] = r5     // Catch:{ all -> 0x00eb }
            com.sumsub.log.logger.Logger r2 = r2.a((com.sumsub.log.LoggerType[]) r3)     // Catch:{ all -> 0x00eb }
            java.lang.String r3 = "resendFromCache parsing cache failed. This data won't be sent"
            r2.w(r8, r3, r0)     // Catch:{ all -> 0x00eb }
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.b.a(r9)     // Catch:{ all -> 0x00eb }
            al.c.a(r4, r6)
            return r0
        L_0x011e:
            throw r3     // Catch:{ all -> 0x011f }
        L_0x011f:
            r0 = move-exception
            r4 = r0
            al.c.a(r2, r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.analytics.k.a(java.io.InputStream, kotlin.coroutines.d):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public final byte[] a() {
        UUID invoke = this.f33372b.invoke();
        String uuid = invoke != null ? invoke.toString() : null;
        if (!(uuid == null || uuid.length() == 0)) {
            return m.e0(Arrays.copyOf(uuid.getBytes(kotlin.text.b.f43366b), 16));
        }
        com.sumsub.log.b.b(com.sumsub.log.a.f32454a, "RealAnalyticsRepository", "Got empty session id", (Throwable) null, 4, (Object) null);
        return null;
    }
}
