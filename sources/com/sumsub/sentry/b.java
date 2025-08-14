package com.sumsub.sentry;

import com.google.android.gms.actions.SearchIntents;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.sumsub.sentry.SentryLevel;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.internal.i0;
import kotlinx.serialization.internal.p1;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import wn.c;
import wn.j;
import yn.d;

@Metadata(bv = {}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010%\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 52\u00020\u0001:\u0002\b\u0011BW\u0012\b\b\u0002\u0010\u000f\u001a\u00020\t\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0010\u0012\u0014\b\u0002\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u001c\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010%¢\u0006\u0004\b,\u0010-B\u0011\b\u0010\u0012\u0006\u0010.\u001a\u00020\u0000¢\u0006\u0004\b,\u0010/B\u0011\b\u0010\u0012\u0006\u0010\u0017\u001a\u00020\u0010¢\u0006\u0004\b,\u0010\u0015Bo\b\u0017\u0012\u0006\u00101\u001a\u000200\u0012\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0017\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0001\u0010\u001b\u001a\u0004\u0018\u00010\u0010\u0012\u0016\b\u0001\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001c\u0012\n\b\u0001\u0010$\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0001\u0010+\u001a\u0004\u0018\u00010%\u0012\b\u00103\u001a\u0004\u0018\u000102¢\u0006\u0004\b,\u00104J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001R \u0010\u000f\u001a\u00020\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\n\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR*\u0010\u0017\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0016\u0010\u000e\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0011\u0010\u0015R*\u0010\u001b\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b\u0018\u0010\u0012\u0012\u0004\b\u001a\u0010\u000e\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u0018\u0010\u0015R,\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u001c8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u0012\u0004\b \u0010\u000e\u001a\u0004\b\u0018\u0010\u001fR*\u0010$\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b\"\u0010\u0012\u0012\u0004\b#\u0010\u000e\u001a\u0004\b\b\u0010\u0014\"\u0004\b\b\u0010\u0015R*\u0010+\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b&\u0010'\u0012\u0004\b*\u0010\u000e\u001a\u0004\b\"\u0010(\"\u0004\b\b\u0010)¨\u00066"}, d2 = {"Lcom/sumsub/sentry/b;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "Ljava/util/Date;", "Ljava/util/Date;", "i", "()Ljava/util/Date;", "getTimestamp$annotations", "()V", "timestamp", "", "b", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "(Ljava/lang/String;)V", "getMessage$annotations", "message", "c", "k", "getType$annotations", "type", "", "d", "Ljava/util/Map;", "()Ljava/util/Map;", "getData$annotations", "data", "e", "getCategory$annotations", "category", "Lcom/sumsub/sentry/SentryLevel;", "f", "Lcom/sumsub/sentry/SentryLevel;", "()Lcom/sumsub/sentry/SentryLevel;", "(Lcom/sumsub/sentry/SentryLevel;)V", "getLevel$annotations", "level", "<init>", "(Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Lcom/sumsub/sentry/SentryLevel;)V", "breadcrumb", "(Lcom/sumsub/sentry/b;)V", "", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/util/Date;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Lcom/sumsub/sentry/SentryLevel;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public final class b {
    @NotNull
    public static final C0515b Companion = new C0515b((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Date f32773a;

    /* renamed from: b  reason: collision with root package name */
    private String f32774b;

    /* renamed from: c  reason: collision with root package name */
    private String f32775c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Map<String, Object> f32776d;

    /* renamed from: e  reason: collision with root package name */
    private String f32777e;

    /* renamed from: f  reason: collision with root package name */
    private SentryLevel f32778f;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sentry/Breadcrumb.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sentry/b;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements i0<b> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f32779a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f32780b;

        static {
            a aVar = new a();
            f32779a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sentry.Breadcrumb", aVar, 6);
            pluginGeneratedSerialDescriptor.k("timestamp", true);
            pluginGeneratedSerialDescriptor.k(WebComponentsConstants.StarsWebConstants.MESSAGE, true);
            pluginGeneratedSerialDescriptor.k(SessionDescription.ATTR_TYPE, true);
            pluginGeneratedSerialDescriptor.k("data", true);
            pluginGeneratedSerialDescriptor.k("category", true);
            pluginGeneratedSerialDescriptor.k(FirebaseAnalytics.Param.LEVEL, true);
            f32780b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        /* JADX WARNING: Code restructure failed: missing block: B:13:0x00a8, code lost:
            r4 = 5;
            r6 = 4;
            r15 = r15;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:17:0x00d6, code lost:
            r4 = 5;
            r6 = 4;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:22:0x0063, code lost:
            r15 = r15;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:25:0x0063, code lost:
            r15 = r15;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:26:0x0063, code lost:
            r15 = r15;
         */
        /* JADX WARNING: Multi-variable type inference failed */
        @org.jetbrains.annotations.NotNull
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.sumsub.sentry.b deserialize(@org.jetbrains.annotations.NotNull yn.e r19) {
            /*
                r18 = this;
                java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
                kotlinx.serialization.descriptors.f r1 = r18.getDescriptor()
                r2 = r19
                yn.c r2 = r2.b(r1)
                boolean r3 = r2.o()
                r4 = 5
                r5 = 3
                r6 = 4
                r7 = 2
                r8 = 1
                r9 = 0
                r10 = 0
                if (r3 == 0) goto L_0x0059
                wn.a r3 = new wn.a
                java.lang.Class<java.util.Date> r11 = java.util.Date.class
                kotlin.reflect.d r11 = kotlin.jvm.internal.n0.b(r11)
                wn.c[] r12 = new wn.c[r9]
                r3.<init>(r11, r10, r12)
                java.lang.Object r3 = r2.z(r1, r9, r3, r10)
                kotlinx.serialization.internal.e2 r11 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r8 = r2.p(r1, r8, r11, r10)
                java.lang.Object r7 = r2.p(r1, r7, r11, r10)
                kotlinx.serialization.internal.v0 r12 = new kotlinx.serialization.internal.v0
                wn.a r13 = new wn.a
                kotlin.reflect.d r0 = kotlin.jvm.internal.n0.b(r0)
                wn.c[] r9 = new wn.c[r9]
                r13.<init>(r0, r10, r9)
                r12.<init>(r11, r13)
                java.lang.Object r0 = r2.z(r1, r5, r12, r10)
                java.lang.Object r5 = r2.p(r1, r6, r11, r10)
                com.sumsub.sentry.SentryLevel$a r6 = com.sumsub.sentry.SentryLevel.a.f32722a
                java.lang.Object r4 = r2.p(r1, r4, r6, r10)
                r6 = 63
                r15 = r7
                r7 = 63
                goto L_0x00ea
            L_0x0059:
                r3 = r10
                r11 = r3
                r12 = r11
                r13 = r12
                r15 = r13
                r16 = r15
                r14 = 0
                r17 = 1
            L_0x0063:
                if (r17 == 0) goto L_0x00e2
                int r8 = r2.n(r1)
                switch(r8) {
                    case -1: goto L_0x00db;
                    case 0: goto L_0x00bc;
                    case 1: goto L_0x00ae;
                    case 2: goto L_0x009e;
                    case 3: goto L_0x0084;
                    case 4: goto L_0x007b;
                    case 5: goto L_0x0072;
                    default: goto L_0x006c;
                }
            L_0x006c:
                wn.r r0 = new wn.r
                r0.<init>((int) r8)
                throw r0
            L_0x0072:
                com.sumsub.sentry.SentryLevel$a r8 = com.sumsub.sentry.SentryLevel.a.f32722a
                java.lang.Object r12 = r2.p(r1, r4, r8, r12)
                r14 = r14 | 32
                goto L_0x00ac
            L_0x007b:
                kotlinx.serialization.internal.e2 r8 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r13 = r2.p(r1, r6, r8, r13)
                r14 = r14 | 16
                goto L_0x00ac
            L_0x0084:
                kotlinx.serialization.internal.v0 r8 = new kotlinx.serialization.internal.v0
                kotlinx.serialization.internal.e2 r4 = kotlinx.serialization.internal.e2.f43502a
                wn.a r6 = new wn.a
                kotlin.reflect.d r7 = kotlin.jvm.internal.n0.b(r0)
                wn.c[] r5 = new wn.c[r9]
                r6.<init>(r7, r10, r5)
                r8.<init>(r4, r6)
                r4 = 3
                java.lang.Object r3 = r2.z(r1, r4, r8, r3)
                r14 = r14 | 8
                goto L_0x00a8
            L_0x009e:
                r4 = 3
                kotlinx.serialization.internal.e2 r5 = kotlinx.serialization.internal.e2.f43502a
                r6 = 2
                java.lang.Object r15 = r2.p(r1, r6, r5, r15)
                r14 = r14 | 4
            L_0x00a8:
                r4 = 5
                r5 = 3
                r6 = 4
                r7 = 2
            L_0x00ac:
                r8 = 1
                goto L_0x0063
            L_0x00ae:
                r4 = 3
                r6 = 2
                kotlinx.serialization.internal.e2 r5 = kotlinx.serialization.internal.e2.f43502a
                r7 = r16
                r8 = 1
                java.lang.Object r16 = r2.p(r1, r8, r5, r7)
                r14 = r14 | 2
                goto L_0x00d6
            L_0x00bc:
                r7 = r16
                r4 = 3
                r6 = 2
                r8 = 1
                wn.a r5 = new wn.a
                java.lang.Class<java.util.Date> r16 = java.util.Date.class
                kotlin.reflect.d r4 = kotlin.jvm.internal.n0.b(r16)
                wn.c[] r6 = new wn.c[r9]
                r5.<init>(r4, r10, r6)
                java.lang.Object r11 = r2.z(r1, r9, r5, r11)
                r14 = r14 | 1
                r16 = r7
            L_0x00d6:
                r4 = 5
                r5 = 3
                r6 = 4
                r7 = 2
                goto L_0x0063
            L_0x00db:
                r7 = r16
                r7 = 2
                r8 = 1
                r17 = 0
                goto L_0x0063
            L_0x00e2:
                r7 = r16
                r0 = r3
                r8 = r7
                r3 = r11
                r4 = r12
                r5 = r13
                r7 = r14
            L_0x00ea:
                r2.c(r1)
                com.sumsub.sentry.b r1 = new com.sumsub.sentry.b
                r2 = r3
                java.util.Date r2 = (java.util.Date) r2
                r9 = r8
                java.lang.String r9 = (java.lang.String) r9
                r10 = r15
                java.lang.String r10 = (java.lang.String) r10
                r11 = r0
                java.util.Map r11 = (java.util.Map) r11
                r12 = r5
                java.lang.String r12 = (java.lang.String) r12
                r13 = r4
                com.sumsub.sentry.SentryLevel r13 = (com.sumsub.sentry.SentryLevel) r13
                r14 = 0
                r6 = r1
                r8 = r2
                r6.<init>((int) r7, (java.util.Date) r8, (java.lang.String) r9, (java.lang.String) r10, (java.util.Map) r11, (java.lang.String) r12, (com.sumsub.sentry.SentryLevel) r13, (kotlinx.serialization.internal.z1) r14)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sentry.b.a.deserialize(yn.e):com.sumsub.sentry.b");
        }

        @NotNull
        public c<?>[] childSerializers() {
            e2 e2Var = e2.f43502a;
            return new c[]{new wn.a(n0.b(Date.class), (c) null, new c[0]), xn.a.t(e2Var), xn.a.t(e2Var), new v0(e2Var, new wn.a(n0.b(Object.class), (c) null, new c[0])), xn.a.t(e2Var), xn.a.t(SentryLevel.a.f32722a)};
        }

        @NotNull
        public f getDescriptor() {
            return f32780b;
        }

        @NotNull
        public c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }

        /* renamed from: a */
        public void serialize(@NotNull yn.f fVar, @NotNull b bVar) {
            f descriptor = getDescriptor();
            d b10 = fVar.b(descriptor);
            b.a(bVar, b10, descriptor);
            b10.c(descriptor);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0016\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002J'\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0006\u0010\tJ\u0016\u0010\f\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0002J\u000e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0002J\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0002J\u000e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0002J\u000e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0002J\u0016\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002J\u0016\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002J:\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0015H\u0007J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u0017HÆ\u0001¨\u0006\u001b"}, d2 = {"Lcom/sumsub/sentry/b$b;", "", "", "url", "method", "Lcom/sumsub/sentry/b;", "a", "", "code", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/sumsub/sentry/b;", "from", "to", "b", "message", "e", "c", "d", "category", "subCategory", "viewId", "viewClass", "", "additionalData", "Lwn/c;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.sumsub.sentry.b$b  reason: collision with other inner class name */
    public static final class C0515b {
        private C0515b() {
        }

        public /* synthetic */ C0515b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final b a(@NotNull String str, @NotNull String str2) {
            b bVar = new b((Date) null, (String) null, "http", (Map) null, "http", (SentryLevel) null, 43, (DefaultConstructorMarker) null);
            bVar.c().put(ImagesContract.URL, str);
            bVar.c().put(FirebaseAnalytics.Param.METHOD, str2.toUpperCase(Locale.ROOT));
            return bVar;
        }

        @NotNull
        public final b a(@NotNull String str, String str2, String str3) {
            return a(this, str, str2, str3, (Map) null, 8, (Object) null);
        }

        @NotNull
        public final b b(@NotNull String str, @NotNull String str2) {
            b bVar = new b((Date) null, (String) null, "navigation", (Map) null, "navigation", (SentryLevel) null, 43, (DefaultConstructorMarker) null);
            bVar.c().put(Constants.MessagePayloadKeys.FROM, str);
            bVar.c().put("to", str2);
            return bVar;
        }

        @NotNull
        public final b c(@NotNull String str) {
            return new b((Date) null, str, "info", (Map) null, (String) null, SentryLevel.INFO, 25, (DefaultConstructorMarker) null);
        }

        @NotNull
        public final b d(@NotNull String str) {
            return new b((Date) null, str, SearchIntents.EXTRA_QUERY, (Map) null, (String) null, (SentryLevel) null, 57, (DefaultConstructorMarker) null);
        }

        @NotNull
        public final b e(@NotNull String str) {
            return new b((Date) null, str, StyleConstants.SystemFontNames.DEFAULT, (Map) null, "sentry.transaction", (SentryLevel) null, 41, (DefaultConstructorMarker) null);
        }

        @NotNull
        public final c<b> serializer() {
            return a.f32779a;
        }

        @NotNull
        public final b d(@NotNull String str, @NotNull String str2) {
            return new b((Date) null, str2, "user", (Map) null, str, (SentryLevel) null, 41, (DefaultConstructorMarker) null);
        }

        @NotNull
        public final b c(@NotNull String str, @NotNull String str2) {
            return new b((Date) null, str2, StyleConstants.SystemFontNames.DEFAULT, (Map) null, "ui." + str, (SentryLevel) null, 41, (DefaultConstructorMarker) null);
        }

        @NotNull
        public final b a(@NotNull String str, @NotNull String str2, Integer num) {
            b a10 = a(str, str2);
            if (num != null) {
                a10.c().put("status_code", num);
            }
            return a10;
        }

        @NotNull
        public final b b(@NotNull String str) {
            return new b((Date) null, str, Constants.IPC_BUNDLE_KEY_SEND_ERROR, (Map) null, (String) null, SentryLevel.ERROR, 25, (DefaultConstructorMarker) null);
        }

        @NotNull
        public final b a(@NotNull String str) {
            return new b((Date) null, str, "debug", (Map) null, (String) null, SentryLevel.DEBUG, 25, (DefaultConstructorMarker) null);
        }

        public static /* synthetic */ b a(C0515b bVar, String str, String str2, String str3, Map map, int i10, Object obj) {
            if ((i10 & 8) != 0) {
                map = n0.i();
            }
            return bVar.a(str, str2, str3, map);
        }

        @NotNull
        public final b a(@NotNull String str, String str2, String str3, @NotNull Map<String, ? extends Object> map) {
            b bVar = new b((Date) null, (String) null, "user", (Map) null, "ui." + str, SentryLevel.INFO, 11, (DefaultConstructorMarker) null);
            if (str2 != null) {
                bVar.c().put("view.id", str2);
            }
            if (str3 != null) {
                bVar.c().put("view.class", str3);
            }
            for (Map.Entry entry : map.entrySet()) {
                Object value = entry.getValue();
                bVar.c().put((String) entry.getKey(), value);
            }
            return bVar;
        }
    }

    public b() {
        this((Date) null, (String) null, (String) null, (Map) null, (String) null, (SentryLevel) null, 63, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ b(int i10, Date date, String str, String str2, Map map, String str3, SentryLevel sentryLevel, z1 z1Var) {
        if ((i10 & 0) != 0) {
            p1.a(i10, 0, a.f32779a.getDescriptor());
        }
        this.f32773a = (i10 & 1) == 0 ? e.f32803a.a() : date;
        if ((i10 & 2) == 0) {
            this.f32774b = null;
        } else {
            this.f32774b = str;
        }
        if ((i10 & 4) == 0) {
            this.f32775c = null;
        } else {
            this.f32775c = str2;
        }
        if ((i10 & 8) == 0) {
            this.f32776d = new ConcurrentHashMap();
        } else {
            this.f32776d = map;
        }
        if ((i10 & 16) == 0) {
            this.f32777e = null;
        } else {
            this.f32777e = str3;
        }
        if ((i10 & 32) == 0) {
            this.f32778f = null;
        } else {
            this.f32778f = sentryLevel;
        }
    }

    public static final void a(@NotNull b bVar, @NotNull d dVar, @NotNull f fVar) {
        boolean z10 = false;
        if (dVar.z(fVar, 0) || !Intrinsics.a(bVar.f32773a, e.f32803a.a())) {
            dVar.e(fVar, 0, new wn.a(n0.b(Date.class), (c) null, new c[0]), bVar.f32773a);
        }
        if (dVar.z(fVar, 1) || bVar.f32774b != null) {
            dVar.i(fVar, 1, e2.f43502a, bVar.f32774b);
        }
        if (dVar.z(fVar, 2) || bVar.f32775c != null) {
            dVar.i(fVar, 2, e2.f43502a, bVar.f32775c);
        }
        if (dVar.z(fVar, 3) || !Intrinsics.a(bVar.f32776d, new ConcurrentHashMap())) {
            dVar.e(fVar, 3, new v0(e2.f43502a, new wn.a(n0.b(Object.class), (c) null, new c[0])), bVar.f32776d);
        }
        if (dVar.z(fVar, 4) || bVar.f32777e != null) {
            dVar.i(fVar, 4, e2.f43502a, bVar.f32777e);
        }
        if (dVar.z(fVar, 5) || bVar.f32778f != null) {
            z10 = true;
        }
        if (z10) {
            dVar.i(fVar, 5, SentryLevel.a.f32722a, bVar.f32778f);
        }
    }

    public static /* synthetic */ void b() {
    }

    public static /* synthetic */ void d() {
    }

    public static /* synthetic */ void f() {
    }

    public static /* synthetic */ void h() {
    }

    public static /* synthetic */ void j() {
    }

    public static /* synthetic */ void l() {
    }

    public final void b(String str) {
        this.f32774b = str;
    }

    public final void c(String str) {
        this.f32775c = str;
    }

    public final SentryLevel e() {
        return this.f32778f;
    }

    public final String g() {
        return this.f32774b;
    }

    @NotNull
    public final Date i() {
        return this.f32773a;
    }

    public final String k() {
        return this.f32775c;
    }

    @NotNull
    public final Map<String, Object> c() {
        return this.f32776d;
    }

    public b(@NotNull Date date, String str, String str2, @NotNull Map<String, Object> map, String str3, SentryLevel sentryLevel) {
        this.f32773a = date;
        this.f32774b = str;
        this.f32775c = str2;
        this.f32776d = map;
        this.f32777e = str3;
        this.f32778f = sentryLevel;
    }

    public final String a() {
        return this.f32777e;
    }

    public final void a(String str) {
        this.f32777e = str;
    }

    public final void a(SentryLevel sentryLevel) {
        this.f32778f = sentryLevel;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ b(java.util.Date r5, java.lang.String r6, java.lang.String r7, java.util.Map r8, java.lang.String r9, com.sumsub.sentry.SentryLevel r10, int r11, kotlin.jvm.internal.DefaultConstructorMarker r12) {
        /*
            r4 = this;
            r12 = r11 & 1
            if (r12 == 0) goto L_0x000a
            com.sumsub.sentry.e r5 = com.sumsub.sentry.e.f32803a
            java.util.Date r5 = r5.a()
        L_0x000a:
            r12 = r11 & 2
            r0 = 0
            if (r12 == 0) goto L_0x0011
            r12 = r0
            goto L_0x0012
        L_0x0011:
            r12 = r6
        L_0x0012:
            r6 = r11 & 4
            if (r6 == 0) goto L_0x0018
            r1 = r0
            goto L_0x0019
        L_0x0018:
            r1 = r7
        L_0x0019:
            r6 = r11 & 8
            if (r6 == 0) goto L_0x0022
            java.util.concurrent.ConcurrentHashMap r8 = new java.util.concurrent.ConcurrentHashMap
            r8.<init>()
        L_0x0022:
            r2 = r8
            r6 = r11 & 16
            if (r6 == 0) goto L_0x0029
            r3 = r0
            goto L_0x002a
        L_0x0029:
            r3 = r9
        L_0x002a:
            r6 = r11 & 32
            if (r6 == 0) goto L_0x002f
            goto L_0x0030
        L_0x002f:
            r0 = r10
        L_0x0030:
            r6 = r4
            r7 = r5
            r8 = r12
            r9 = r1
            r10 = r2
            r11 = r3
            r12 = r0
            r6.<init>(r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sentry.b.<init>(java.util.Date, java.lang.String, java.lang.String, java.util.Map, java.lang.String, com.sumsub.sentry.SentryLevel, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public b(@NotNull b bVar) {
        this(bVar.f32773a, bVar.f32774b, bVar.f32775c, new ConcurrentHashMap(bVar.f32776d), bVar.f32777e, bVar.f32778f);
    }

    public b(@NotNull String str) {
        this(e.f32803a.a(), str, (String) null, (Map) null, (String) null, (SentryLevel) null, 60, (DefaultConstructorMarker) null);
    }
}
