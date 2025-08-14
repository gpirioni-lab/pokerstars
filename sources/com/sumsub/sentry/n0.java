package com.sumsub.sentry;

import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.sumsub.sentry.SpanStatus;
import com.sumsub.sentry.d0;
import com.sumsub.sentry.o0;
import com.urbanairship.actions.FetchDeviceInfoAction;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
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

@Metadata(bv = {}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 A2\u00020\u0001:\u0002\b\u0013B\u0011\b\u0016\u0012\u0006\u00107\u001a\u00020\u0000¢\u0006\u0004\b8\u00109B\u0011\b\u0016\u0012\u0006\u0010:\u001a\u00020\u001e¢\u0006\u0004\b8\u0010\"Bf\u0012\u0006\u0010\u0011\u001a\u00020\u000b\u0012\u0006\u0010\u0016\u001a\u00020\u0012\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010 \u001a\u00020\u001e\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010%\u0012\u0014\b\u0002\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e0,ø\u0001\u0000¢\u0006\u0004\b8\u0010;B~\b\u0017\u0012\u0006\u0010=\u001a\u00020<\u0012\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0001\u0010\u0016\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0001\u0010\u001a\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0001\u0010 \u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0001\u0010$\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0001\u0010+\u001a\u0004\u0018\u00010%\u0012\u0016\b\u0001\u00102\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e\u0018\u00010,\u0012\b\u0010?\u001a\u0004\u0018\u00010>ø\u0001\u0000¢\u0006\u0004\b8\u0010@J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\u0010\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tR)\u0010\u0011\u001a\u00020\u000b8\u0006X\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0012\n\u0004\b\b\u0010\f\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR)\u0010\u0016\u001a\u00020\u00128\u0006X\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\f\u0012\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0014\u0010\u000eR+\u0010\u001a\u001a\u0004\u0018\u00010\u00128\u0006X\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\f\u0012\u0004\b\u0019\u0010\u0010\u001a\u0004\b\u0018\u0010\u000eR\u001e\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u000e¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u0012\u0004\b\u001d\u0010\u0010R \u0010 \u001a\u00020\u001e8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0018\u0010\f\u0012\u0004\b\u001f\u0010\u0010\u001a\u0004\b\u0017\u0010\u000eR*\u0010$\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b!\u0010\f\u0012\u0004\b#\u0010\u0010\u001a\u0004\b\b\u0010\u000e\"\u0004\b\b\u0010\"R\"\u0010+\u001a\u0004\u0018\u00010%8\u0006X\u0004¢\u0006\u0012\n\u0004\b&\u0010'\u0012\u0004\b*\u0010\u0010\u001a\u0004\b(\u0010)R,\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e0,8\u0006X\u0004¢\u0006\u0012\n\u0004\b-\u0010.\u0012\u0004\b1\u0010\u0010\u001a\u0004\b/\u00100R(\u00104\u001a\u0004\u0018\u0001032\b\u00104\u001a\u0004\u0018\u0001038F@FX\u000e¢\u0006\f\u001a\u0004\b&\u00105\"\u0004\b\b\u00106\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006B"}, d2 = {"Lcom/sumsub/sentry/n0;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "Lcom/sumsub/sentry/p0;", "samplingDecision", "Lcom/sumsub/sentry/d0;", "Ljava/lang/String;", "o", "()Ljava/lang/String;", "getTraceId-uFNw5ug$annotations", "()V", "traceId", "Lcom/sumsub/sentry/o0;", "b", "i", "getSpanId-L6urO5c$annotations", "spanId", "c", "e", "getParentSpanId-CrewFg8$annotations", "parentSpanId", "d", "Lcom/sumsub/sentry/p0;", "getSamplingDecision$annotations", "", "getOp$annotations", "op", "f", "(Ljava/lang/String;)V", "getDescription$annotations", "description", "Lcom/sumsub/sentry/SpanStatus;", "g", "Lcom/sumsub/sentry/SpanStatus;", "k", "()Lcom/sumsub/sentry/SpanStatus;", "getStatus$annotations", "status", "", "h", "Ljava/util/Map;", "m", "()Ljava/util/Map;", "getTags$annotations", "tags", "", "sampled", "()Ljava/lang/Boolean;", "(Ljava/lang/Boolean;)V", "spanContext", "<init>", "(Lcom/sumsub/sentry/n0;)V", "operation", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/sumsub/sentry/p0;Ljava/lang/String;Ljava/lang/String;Lcom/sumsub/sentry/SpanStatus;Ljava/util/Map;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/sumsub/sentry/SpanStatus;Ljava/util/Map;Lkotlinx/serialization/internal/z1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public final class n0 {
    @NotNull
    public static final b Companion = new b((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final String f32921i = "trace";
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f32922a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f32923b;

    /* renamed from: c  reason: collision with root package name */
    private final String f32924c;

    /* renamed from: d  reason: collision with root package name */
    private p0 f32925d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final String f32926e;

    /* renamed from: f  reason: collision with root package name */
    private String f32927f;

    /* renamed from: g  reason: collision with root package name */
    private final SpanStatus f32928g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final Map<String, String> f32929h;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sentry/SpanContext.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sentry/n0;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements i0<n0> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f32930a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f32931b;

        static {
            a aVar = new a();
            f32930a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sentry.SpanContext", aVar, 7);
            pluginGeneratedSerialDescriptor.k("trace_id", false);
            pluginGeneratedSerialDescriptor.k("span_id", false);
            pluginGeneratedSerialDescriptor.k("parent_span_id", false);
            pluginGeneratedSerialDescriptor.k("op", false);
            pluginGeneratedSerialDescriptor.k(OTUXParamsKeys.OT_UX_DESCRIPTION, true);
            pluginGeneratedSerialDescriptor.k("status", true);
            pluginGeneratedSerialDescriptor.k(FetchDeviceInfoAction.TAGS_KEY, true);
            f32931b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        /* JADX WARNING: Multi-variable type inference failed */
        @org.jetbrains.annotations.NotNull
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.sumsub.sentry.n0 deserialize(@org.jetbrains.annotations.NotNull yn.e r19) {
            /*
                r18 = this;
                kotlinx.serialization.descriptors.f r0 = r18.getDescriptor()
                r1 = r19
                yn.c r1 = r1.b(r0)
                boolean r2 = r1.o()
                r3 = 6
                r4 = 5
                r5 = 3
                r6 = 4
                r7 = 2
                r8 = 0
                r9 = 1
                r10 = 0
                if (r2 == 0) goto L_0x0048
                com.sumsub.sentry.d0$a r2 = com.sumsub.sentry.d0.a.f32801a
                java.lang.Object r2 = r1.z(r0, r8, r2, r10)
                com.sumsub.sentry.o0$a r8 = com.sumsub.sentry.o0.a.f32944a
                java.lang.Object r9 = r1.z(r0, r9, r8, r10)
                java.lang.Object r7 = r1.p(r0, r7, r8, r10)
                java.lang.String r5 = r1.m(r0, r5)
                kotlinx.serialization.internal.e2 r8 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r6 = r1.p(r0, r6, r8, r10)
                com.sumsub.sentry.SpanStatus$a r11 = com.sumsub.sentry.SpanStatus.a.f32724a
                java.lang.Object r4 = r1.p(r0, r4, r11, r10)
                kotlinx.serialization.internal.v0 r11 = new kotlinx.serialization.internal.v0
                r11.<init>(r8, r8)
                java.lang.Object r3 = r1.z(r0, r3, r11, r10)
                r8 = 127(0x7f, float:1.78E-43)
                r10 = r5
                r16 = 127(0x7f, float:1.78E-43)
                goto L_0x00b5
            L_0x0048:
                r2 = r10
                r11 = r2
                r12 = r11
                r13 = r12
                r14 = r13
                r15 = r14
                r16 = 0
                r17 = 1
            L_0x0052:
                if (r17 == 0) goto L_0x00af
                int r8 = r1.n(r0)
                switch(r8) {
                    case -1: goto L_0x00a9;
                    case 0: goto L_0x009d;
                    case 1: goto L_0x0093;
                    case 2: goto L_0x0088;
                    case 3: goto L_0x0081;
                    case 4: goto L_0x0078;
                    case 5: goto L_0x006f;
                    case 6: goto L_0x0061;
                    default: goto L_0x005b;
                }
            L_0x005b:
                wn.r r0 = new wn.r
                r0.<init>((int) r8)
                throw r0
            L_0x0061:
                kotlinx.serialization.internal.v0 r8 = new kotlinx.serialization.internal.v0
                kotlinx.serialization.internal.e2 r9 = kotlinx.serialization.internal.e2.f43502a
                r8.<init>(r9, r9)
                java.lang.Object r11 = r1.z(r0, r3, r8, r11)
                r16 = r16 | 64
                goto L_0x0090
            L_0x006f:
                com.sumsub.sentry.SpanStatus$a r8 = com.sumsub.sentry.SpanStatus.a.f32724a
                java.lang.Object r12 = r1.p(r0, r4, r8, r12)
                r16 = r16 | 32
                goto L_0x0090
            L_0x0078:
                kotlinx.serialization.internal.e2 r8 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r14 = r1.p(r0, r6, r8, r14)
                r16 = r16 | 16
                goto L_0x0090
            L_0x0081:
                java.lang.String r13 = r1.m(r0, r5)
                r16 = r16 | 8
                goto L_0x0090
            L_0x0088:
                com.sumsub.sentry.o0$a r8 = com.sumsub.sentry.o0.a.f32944a
                java.lang.Object r15 = r1.p(r0, r7, r8, r15)
                r16 = r16 | 4
            L_0x0090:
                r8 = 0
                r9 = 1
                goto L_0x0052
            L_0x0093:
                com.sumsub.sentry.o0$a r8 = com.sumsub.sentry.o0.a.f32944a
                r9 = 1
                java.lang.Object r10 = r1.z(r0, r9, r8, r10)
                r16 = r16 | 2
                goto L_0x00a7
            L_0x009d:
                com.sumsub.sentry.d0$a r8 = com.sumsub.sentry.d0.a.f32801a
                r3 = 0
                java.lang.Object r2 = r1.z(r0, r3, r8, r2)
                r16 = r16 | 1
                r3 = 6
            L_0x00a7:
                r8 = 0
                goto L_0x0052
            L_0x00a9:
                r3 = 0
                r3 = 6
                r8 = 0
                r17 = 0
                goto L_0x0052
            L_0x00af:
                r9 = r10
                r3 = r11
                r4 = r12
                r10 = r13
                r6 = r14
                r7 = r15
            L_0x00b5:
                r1.c(r0)
                com.sumsub.sentry.n0 r0 = new com.sumsub.sentry.n0
                com.sumsub.sentry.d0 r2 = (com.sumsub.sentry.d0) r2
                if (r2 == 0) goto L_0x00c3
                java.lang.String r1 = r2.b()
                goto L_0x00c4
            L_0x00c3:
                r1 = 0
            L_0x00c4:
                com.sumsub.sentry.o0 r9 = (com.sumsub.sentry.o0) r9
                if (r9 == 0) goto L_0x00ce
                java.lang.String r2 = r9.c()
                r8 = r2
                goto L_0x00cf
            L_0x00ce:
                r8 = 0
            L_0x00cf:
                com.sumsub.sentry.o0 r7 = (com.sumsub.sentry.o0) r7
                if (r7 == 0) goto L_0x00d9
                java.lang.String r2 = r7.c()
                r9 = r2
                goto L_0x00da
            L_0x00d9:
                r9 = 0
            L_0x00da:
                r11 = r6
                java.lang.String r11 = (java.lang.String) r11
                r12 = r4
                com.sumsub.sentry.SpanStatus r12 = (com.sumsub.sentry.SpanStatus) r12
                r13 = r3
                java.util.Map r13 = (java.util.Map) r13
                r14 = 0
                r15 = 0
                r5 = r0
                r6 = r16
                r7 = r1
                r5.<init>((int) r6, (java.lang.String) r7, (java.lang.String) r8, (java.lang.String) r9, (java.lang.String) r10, (java.lang.String) r11, (com.sumsub.sentry.SpanStatus) r12, (java.util.Map) r13, (kotlinx.serialization.internal.z1) r14, (kotlin.jvm.internal.DefaultConstructorMarker) r15)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sentry.n0.a.deserialize(yn.e):com.sumsub.sentry.n0");
        }

        @NotNull
        public c<?>[] childSerializers() {
            o0.a aVar = o0.a.f32944a;
            e2 e2Var = e2.f43502a;
            return new c[]{d0.a.f32801a, aVar, xn.a.t(aVar), e2Var, xn.a.t(e2Var), xn.a.t(SpanStatus.a.f32724a), new v0(e2Var, e2Var)};
        }

        @NotNull
        public f getDescriptor() {
            return f32931b;
        }

        @NotNull
        public c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }

        /* renamed from: a */
        public void serialize(@NotNull yn.f fVar, @NotNull n0 n0Var) {
            f descriptor = getDescriptor();
            d b10 = fVar.b(descriptor);
            n0.a(n0Var, b10, descriptor);
            b10.c(descriptor);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001R\u0014\u0010\u0006\u001a\u00020\u00058\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/sumsub/sentry/n0$b;", "", "Lwn/c;", "Lcom/sumsub/sentry/n0;", "serializer", "", "TYPE", "Ljava/lang/String;", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final c<n0> serializer() {
            return a.f32930a;
        }
    }

    private n0(int i10, String str, String str2, String str3, String str4, String str5, SpanStatus spanStatus, Map<String, String> map, z1 z1Var) {
        if (15 != (i10 & 15)) {
            p1.a(i10, 15, a.f32930a.getDescriptor());
        }
        this.f32922a = str;
        this.f32923b = str2;
        this.f32924c = str3;
        this.f32925d = null;
        this.f32926e = str4;
        if ((i10 & 16) == 0) {
            this.f32927f = null;
        } else {
            this.f32927f = str5;
        }
        if ((i10 & 32) == 0) {
            this.f32928g = null;
        } else {
            this.f32928g = spanStatus;
        }
        if ((i10 & 64) == 0) {
            this.f32929h = new ConcurrentHashMap();
        } else {
            this.f32929h = map;
        }
    }

    public /* synthetic */ n0(int i10, String str, String str2, String str3, String str4, String str5, SpanStatus spanStatus, Map map, z1 z1Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, str, str2, str3, str4, str5, spanStatus, (Map<String, String>) map, z1Var);
    }

    public /* synthetic */ n0(String str, String str2, String str3, p0 p0Var, String str4, String str5, SpanStatus spanStatus, Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, p0Var, str4, str5, spanStatus, map);
    }

    public static final void a(@NotNull n0 n0Var, @NotNull d dVar, @NotNull f fVar) {
        boolean z10 = false;
        dVar.e(fVar, 0, d0.a.f32801a, d0.a(n0Var.f32922a));
        o0.a aVar = o0.a.f32944a;
        dVar.e(fVar, 1, aVar, o0.a(n0Var.f32923b));
        String str = n0Var.f32924c;
        dVar.i(fVar, 2, aVar, str != null ? o0.a(str) : null);
        dVar.y(fVar, 3, n0Var.f32926e);
        if (dVar.z(fVar, 4) || n0Var.f32927f != null) {
            dVar.i(fVar, 4, e2.f43502a, n0Var.f32927f);
        }
        if (dVar.z(fVar, 5) || n0Var.f32928g != null) {
            dVar.i(fVar, 5, SpanStatus.a.f32724a, n0Var.f32928g);
        }
        if (dVar.z(fVar, 6) || !Intrinsics.a(n0Var.f32929h, new ConcurrentHashMap())) {
            z10 = true;
        }
        if (z10) {
            e2 e2Var = e2.f43502a;
            dVar.e(fVar, 6, new v0(e2Var, e2Var), n0Var.f32929h);
        }
    }

    public static /* synthetic */ void b() {
    }

    public static /* synthetic */ void d() {
    }

    public static /* synthetic */ void f() {
    }

    private static /* synthetic */ void h() {
    }

    public static /* synthetic */ void j() {
    }

    public static /* synthetic */ void l() {
    }

    public static /* synthetic */ void n() {
    }

    public static /* synthetic */ void p() {
    }

    @NotNull
    public final String c() {
        return this.f32926e;
    }

    public final String e() {
        return this.f32924c;
    }

    public final Boolean g() {
        p0 p0Var = this.f32925d;
        if (p0Var != null) {
            return Boolean.valueOf(p0Var.b());
        }
        return null;
    }

    @NotNull
    public final String i() {
        return this.f32923b;
    }

    public final SpanStatus k() {
        return this.f32928g;
    }

    @NotNull
    public final Map<String, String> m() {
        return this.f32929h;
    }

    @NotNull
    public final String o() {
        return this.f32922a;
    }

    private n0(String str, String str2, String str3, p0 p0Var, String str4, String str5, SpanStatus spanStatus, Map<String, String> map) {
        this.f32922a = str;
        this.f32923b = str2;
        this.f32924c = str3;
        this.f32925d = p0Var;
        this.f32926e = str4;
        this.f32927f = str5;
        this.f32928g = spanStatus;
        this.f32929h = map;
    }

    public final String a() {
        return this.f32927f;
    }

    public final void a(String str) {
        this.f32927f = str;
    }

    public final void a(Boolean bool) {
        if (bool == null) {
            a((p0) null);
        } else {
            a(new p0(bool.booleanValue(), (Double) null, 2, (DefaultConstructorMarker) null));
        }
    }

    public final void a(p0 p0Var) {
        this.f32925d = p0Var;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ n0(java.lang.String r14, java.lang.String r15, java.lang.String r16, com.sumsub.sentry.p0 r17, java.lang.String r18, java.lang.String r19, com.sumsub.sentry.SpanStatus r20, java.util.Map r21, int r22, kotlin.jvm.internal.DefaultConstructorMarker r23) {
        /*
            r13 = this;
            r0 = r22
            r1 = r0 & 8
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r7 = r2
            goto L_0x000b
        L_0x0009:
            r7 = r17
        L_0x000b:
            r1 = r0 & 32
            if (r1 == 0) goto L_0x0011
            r9 = r2
            goto L_0x0013
        L_0x0011:
            r9 = r19
        L_0x0013:
            r1 = r0 & 64
            if (r1 == 0) goto L_0x0019
            r10 = r2
            goto L_0x001b
        L_0x0019:
            r10 = r20
        L_0x001b:
            r0 = r0 & 128(0x80, float:1.794E-43)
            if (r0 == 0) goto L_0x0026
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            r11 = r0
            goto L_0x0028
        L_0x0026:
            r11 = r21
        L_0x0028:
            r12 = 0
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r8 = r18
            r3.<init>((java.lang.String) r4, (java.lang.String) r5, (java.lang.String) r6, (com.sumsub.sentry.p0) r7, (java.lang.String) r8, (java.lang.String) r9, (com.sumsub.sentry.SpanStatus) r10, (java.util.Map) r11, (kotlin.jvm.internal.DefaultConstructorMarker) r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sentry.n0.<init>(java.lang.String, java.lang.String, java.lang.String, com.sumsub.sentry.p0, java.lang.String, java.lang.String, com.sumsub.sentry.SpanStatus, java.util.Map, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public n0(@NotNull n0 n0Var) {
        this(n0Var.f32922a, n0Var.f32923b, n0Var.f32924c, (p0) null, n0Var.f32926e, n0Var.f32927f, n0Var.f32928g, (Map) new ConcurrentHashMap(n0Var.f32929h), 8, (DefaultConstructorMarker) null);
    }

    public n0(@NotNull String str) {
        this(d0.a((String) null, 1, (DefaultConstructorMarker) null), o0.a((String) null, 1, (DefaultConstructorMarker) null), (String) null, (p0) null, str, (String) null, (SpanStatus) null, (Map) null, 224, (DefaultConstructorMarker) null);
    }
}
