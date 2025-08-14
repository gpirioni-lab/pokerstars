package com.sumsub.sentry;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.urbanairship.json.matchers.VersionMatcher;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.i0;
import kotlinx.serialization.internal.p1;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import wn.c;
import yn.d;

@Metadata(bv = {}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 92\u00020\u0001:\u0002\b\u0011Bs\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010$\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b1\u00102B\u0011\b\u0010\u0012\u0006\u00103\u001a\u00020\u0000¢\u0006\u0004\b1\u00104B\u0001\b\u0017\u0012\u0006\u00105\u001a\u00020\u0010\u0012\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0016\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0001\u0010\u0019\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0001\u0010\u001d\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010 \u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0001\u0010#\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010)\u001a\u0004\u0018\u00010$\u0012\n\b\u0001\u0010-\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u00100\u001a\u0004\u0018\u00010\t\u0012\b\u00107\u001a\u0004\u0018\u000106¢\u0006\u0004\b1\u00108J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001R\"\u0010\u000f\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\n\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\"\u0010\u0016\u001a\u0004\u0018\u00010\u00108\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0015\u0010\u000e\u001a\u0004\b\u0013\u0010\u0014R\"\u0010\u0019\u001a\u0004\u0018\u00010\u00108\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\u0012\u0012\u0004\b\u0018\u0010\u000e\u001a\u0004\b\u0017\u0010\u0014R\"\u0010\u001d\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010\n\u0012\u0004\b\u001c\u0010\u000e\u001a\u0004\b\u001b\u0010\fR\"\u0010 \u001a\u0004\u0018\u00010\u00108\u0006X\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010\u0012\u0012\u0004\b\u001f\u0010\u000e\u001a\u0004\b\u001e\u0010\u0014R\"\u0010#\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b!\u0010\n\u0012\u0004\b\"\u0010\u000e\u001a\u0004\b\b\u0010\fR\"\u0010)\u001a\u0004\u0018\u00010$8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010%\u0012\u0004\b(\u0010\u000e\u001a\u0004\b&\u0010'R\"\u0010-\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b*\u0010\n\u0012\u0004\b,\u0010\u000e\u001a\u0004\b+\u0010\fR\"\u00100\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b.\u0010\n\u0012\u0004\b/\u0010\u000e\u001a\u0004\b.\u0010\f¨\u0006:"}, d2 = {"Lcom/sumsub/sentry/j;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "getName$annotations", "()V", "name", "", "b", "Ljava/lang/Integer;", "c", "()Ljava/lang/Integer;", "getId$annotations", "id", "k", "getVendorId$annotations", "vendorId", "d", "m", "getVendorName$annotations", "vendorName", "e", "getMemorySize$annotations", "memorySize", "f", "getApiType$annotations", "apiType", "", "Ljava/lang/Boolean;", "q", "()Ljava/lang/Boolean;", "isMultiThreadedRendering$annotations", "isMultiThreadedRendering", "h", "o", "getVersion$annotations", "version", "i", "getNpotSupport$annotations", "npotSupport", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "gpu", "(Lcom/sumsub/sentry/j;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@wn.j
public final class j {
    @NotNull
    public static final b Companion = new b((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public static final String f32871j = "gpu";

    /* renamed from: a  reason: collision with root package name */
    private final String f32872a;

    /* renamed from: b  reason: collision with root package name */
    private final Integer f32873b;

    /* renamed from: c  reason: collision with root package name */
    private final Integer f32874c;

    /* renamed from: d  reason: collision with root package name */
    private final String f32875d;

    /* renamed from: e  reason: collision with root package name */
    private final Integer f32876e;

    /* renamed from: f  reason: collision with root package name */
    private final String f32877f;

    /* renamed from: g  reason: collision with root package name */
    private final Boolean f32878g;

    /* renamed from: h  reason: collision with root package name */
    private final String f32879h;

    /* renamed from: i  reason: collision with root package name */
    private final String f32880i;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sentry/Gpu.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sentry/j;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements i0<j> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f32881a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f32882b;

        static {
            a aVar = new a();
            f32881a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sentry.Gpu", aVar, 9);
            pluginGeneratedSerialDescriptor.k(AppMeasurementSdk.ConditionalUserProperty.NAME, true);
            pluginGeneratedSerialDescriptor.k(TtmlNode.ATTR_ID, true);
            pluginGeneratedSerialDescriptor.k("vendor_id", true);
            pluginGeneratedSerialDescriptor.k("vendor_name", true);
            pluginGeneratedSerialDescriptor.k("memory_size", true);
            pluginGeneratedSerialDescriptor.k("api_type", true);
            pluginGeneratedSerialDescriptor.k("multi_threaded_rendering", true);
            pluginGeneratedSerialDescriptor.k(VersionMatcher.ALTERNATE_VERSION_KEY, true);
            pluginGeneratedSerialDescriptor.k("npot_support", true);
            f32882b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        /* JADX WARNING: Multi-variable type inference failed */
        @org.jetbrains.annotations.NotNull
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.sumsub.sentry.j deserialize(@org.jetbrains.annotations.NotNull yn.e r22) {
            /*
                r21 = this;
                kotlinx.serialization.descriptors.f r0 = r21.getDescriptor()
                r1 = r22
                yn.c r1 = r1.b(r0)
                boolean r2 = r1.o()
                r3 = 7
                r4 = 6
                r5 = 5
                r6 = 3
                r7 = 8
                r8 = 4
                r9 = 2
                r10 = 0
                r11 = 1
                r12 = 0
                if (r2 == 0) goto L_0x004d
                kotlinx.serialization.internal.e2 r2 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r10 = r1.p(r0, r10, r2, r12)
                kotlinx.serialization.internal.r0 r13 = kotlinx.serialization.internal.r0.f43577a
                java.lang.Object r11 = r1.p(r0, r11, r13, r12)
                java.lang.Object r9 = r1.p(r0, r9, r13, r12)
                java.lang.Object r6 = r1.p(r0, r6, r2, r12)
                java.lang.Object r8 = r1.p(r0, r8, r13, r12)
                java.lang.Object r5 = r1.p(r0, r5, r2, r12)
                kotlinx.serialization.internal.i r13 = kotlinx.serialization.internal.i.f43529a
                java.lang.Object r4 = r1.p(r0, r4, r13, r12)
                java.lang.Object r3 = r1.p(r0, r3, r2, r12)
                java.lang.Object r2 = r1.p(r0, r7, r2, r12)
                r7 = 511(0x1ff, float:7.16E-43)
                r12 = r10
                r10 = r8
                r8 = 511(0x1ff, float:7.16E-43)
                goto L_0x00d6
            L_0x004d:
                r6 = r12
                r8 = r6
                r9 = r8
                r10 = r9
                r11 = r10
                r13 = r11
                r14 = r13
                r15 = r14
                r2 = 0
                r19 = 1
            L_0x0058:
                if (r19 == 0) goto L_0x00cb
                int r5 = r1.n(r0)
                switch(r5) {
                    case -1: goto L_0x00c5;
                    case 0: goto L_0x00b8;
                    case 1: goto L_0x00ad;
                    case 2: goto L_0x00a2;
                    case 3: goto L_0x0097;
                    case 4: goto L_0x008c;
                    case 5: goto L_0x0082;
                    case 6: goto L_0x0079;
                    case 7: goto L_0x0070;
                    case 8: goto L_0x0067;
                    default: goto L_0x0061;
                }
            L_0x0061:
                wn.r r0 = new wn.r
                r0.<init>((int) r5)
                throw r0
            L_0x0067:
                kotlinx.serialization.internal.e2 r5 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r8 = r1.p(r0, r7, r5, r8)
                r2 = r2 | 256(0x100, float:3.59E-43)
                goto L_0x00c3
            L_0x0070:
                kotlinx.serialization.internal.e2 r5 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r6 = r1.p(r0, r3, r5, r6)
                r2 = r2 | 128(0x80, float:1.794E-43)
                goto L_0x00c3
            L_0x0079:
                kotlinx.serialization.internal.i r5 = kotlinx.serialization.internal.i.f43529a
                java.lang.Object r9 = r1.p(r0, r4, r5, r9)
                r2 = r2 | 64
                goto L_0x00c3
            L_0x0082:
                kotlinx.serialization.internal.e2 r5 = kotlinx.serialization.internal.e2.f43502a
                r3 = 5
                java.lang.Object r11 = r1.p(r0, r3, r5, r11)
                r2 = r2 | 32
                goto L_0x00c2
            L_0x008c:
                r3 = 5
                kotlinx.serialization.internal.r0 r5 = kotlinx.serialization.internal.r0.f43577a
                r3 = 4
                java.lang.Object r10 = r1.p(r0, r3, r5, r10)
                r2 = r2 | 16
                goto L_0x00c2
            L_0x0097:
                r3 = 4
                kotlinx.serialization.internal.e2 r5 = kotlinx.serialization.internal.e2.f43502a
                r3 = 3
                java.lang.Object r15 = r1.p(r0, r3, r5, r15)
                r2 = r2 | 8
                goto L_0x00c2
            L_0x00a2:
                r3 = 3
                kotlinx.serialization.internal.r0 r5 = kotlinx.serialization.internal.r0.f43577a
                r3 = 2
                java.lang.Object r14 = r1.p(r0, r3, r5, r14)
                r2 = r2 | 4
                goto L_0x00c2
            L_0x00ad:
                r3 = 2
                kotlinx.serialization.internal.r0 r5 = kotlinx.serialization.internal.r0.f43577a
                r3 = 1
                java.lang.Object r13 = r1.p(r0, r3, r5, r13)
                r2 = r2 | 2
                goto L_0x00c2
            L_0x00b8:
                r3 = 1
                kotlinx.serialization.internal.e2 r5 = kotlinx.serialization.internal.e2.f43502a
                r3 = 0
                java.lang.Object r12 = r1.p(r0, r3, r5, r12)
                r2 = r2 | 1
            L_0x00c2:
                r3 = 7
            L_0x00c3:
                r5 = 5
                goto L_0x0058
            L_0x00c5:
                r3 = 0
                r3 = 7
                r5 = 5
                r19 = 0
                goto L_0x0058
            L_0x00cb:
                r3 = r6
                r4 = r9
                r5 = r11
                r11 = r13
                r9 = r14
                r6 = r15
                r20 = r8
                r8 = r2
                r2 = r20
            L_0x00d6:
                r1.c(r0)
                com.sumsub.sentry.j r0 = new com.sumsub.sentry.j
                r1 = r12
                java.lang.String r1 = (java.lang.String) r1
                java.lang.Integer r11 = (java.lang.Integer) r11
                r12 = r9
                java.lang.Integer r12 = (java.lang.Integer) r12
                java.lang.String r6 = (java.lang.String) r6
                r13 = r10
                java.lang.Integer r13 = (java.lang.Integer) r13
                r14 = r5
                java.lang.String r14 = (java.lang.String) r14
                r15 = r4
                java.lang.Boolean r15 = (java.lang.Boolean) r15
                r16 = r3
                java.lang.String r16 = (java.lang.String) r16
                r17 = r2
                java.lang.String r17 = (java.lang.String) r17
                r18 = 0
                r7 = r0
                r9 = r1
                r10 = r11
                r11 = r12
                r12 = r6
                r7.<init>((int) r8, (java.lang.String) r9, (java.lang.Integer) r10, (java.lang.Integer) r11, (java.lang.String) r12, (java.lang.Integer) r13, (java.lang.String) r14, (java.lang.Boolean) r15, (java.lang.String) r16, (java.lang.String) r17, (kotlinx.serialization.internal.z1) r18)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sentry.j.a.deserialize(yn.e):com.sumsub.sentry.j");
        }

        @NotNull
        public c<?>[] childSerializers() {
            e2 e2Var = e2.f43502a;
            r0 r0Var = r0.f43577a;
            return new c[]{xn.a.t(e2Var), xn.a.t(r0Var), xn.a.t(r0Var), xn.a.t(e2Var), xn.a.t(r0Var), xn.a.t(e2Var), xn.a.t(i.f43529a), xn.a.t(e2Var), xn.a.t(e2Var)};
        }

        @NotNull
        public f getDescriptor() {
            return f32882b;
        }

        @NotNull
        public c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }

        /* renamed from: a */
        public void serialize(@NotNull yn.f fVar, @NotNull j jVar) {
            f descriptor = getDescriptor();
            d b10 = fVar.b(descriptor);
            j.a(jVar, b10, descriptor);
            b10.c(descriptor);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001R\u0014\u0010\u0006\u001a\u00020\u00058\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/sumsub/sentry/j$b;", "", "Lwn/c;", "Lcom/sumsub/sentry/j;", "serializer", "", "TYPE", "Ljava/lang/String;", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final c<j> serializer() {
            return a.f32881a;
        }
    }

    public j() {
        this((String) null, (Integer) null, (Integer) null, (String) null, (Integer) null, (String) null, (Boolean) null, (String) null, (String) null, 511, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ j(int i10, String str, Integer num, Integer num2, String str2, Integer num3, String str3, Boolean bool, String str4, String str5, z1 z1Var) {
        if ((i10 & 0) != 0) {
            p1.a(i10, 0, a.f32881a.getDescriptor());
        }
        if ((i10 & 1) == 0) {
            this.f32872a = null;
        } else {
            this.f32872a = str;
        }
        if ((i10 & 2) == 0) {
            this.f32873b = null;
        } else {
            this.f32873b = num;
        }
        if ((i10 & 4) == 0) {
            this.f32874c = null;
        } else {
            this.f32874c = num2;
        }
        if ((i10 & 8) == 0) {
            this.f32875d = null;
        } else {
            this.f32875d = str2;
        }
        if ((i10 & 16) == 0) {
            this.f32876e = null;
        } else {
            this.f32876e = num3;
        }
        if ((i10 & 32) == 0) {
            this.f32877f = null;
        } else {
            this.f32877f = str3;
        }
        if ((i10 & 64) == 0) {
            this.f32878g = null;
        } else {
            this.f32878g = bool;
        }
        if ((i10 & 128) == 0) {
            this.f32879h = null;
        } else {
            this.f32879h = str4;
        }
        if ((i10 & 256) == 0) {
            this.f32880i = null;
        } else {
            this.f32880i = str5;
        }
    }

    public static final void a(@NotNull j jVar, @NotNull d dVar, @NotNull f fVar) {
        boolean z10 = false;
        if (dVar.z(fVar, 0) || jVar.f32872a != null) {
            dVar.i(fVar, 0, e2.f43502a, jVar.f32872a);
        }
        if (dVar.z(fVar, 1) || jVar.f32873b != null) {
            dVar.i(fVar, 1, r0.f43577a, jVar.f32873b);
        }
        if (dVar.z(fVar, 2) || jVar.f32874c != null) {
            dVar.i(fVar, 2, r0.f43577a, jVar.f32874c);
        }
        if (dVar.z(fVar, 3) || jVar.f32875d != null) {
            dVar.i(fVar, 3, e2.f43502a, jVar.f32875d);
        }
        if (dVar.z(fVar, 4) || jVar.f32876e != null) {
            dVar.i(fVar, 4, r0.f43577a, jVar.f32876e);
        }
        if (dVar.z(fVar, 5) || jVar.f32877f != null) {
            dVar.i(fVar, 5, e2.f43502a, jVar.f32877f);
        }
        if (dVar.z(fVar, 6) || jVar.f32878g != null) {
            dVar.i(fVar, 6, i.f43529a, jVar.f32878g);
        }
        if (dVar.z(fVar, 7) || jVar.f32879h != null) {
            dVar.i(fVar, 7, e2.f43502a, jVar.f32879h);
        }
        if (dVar.z(fVar, 8) || jVar.f32880i != null) {
            z10 = true;
        }
        if (z10) {
            dVar.i(fVar, 8, e2.f43502a, jVar.f32880i);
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

    public static /* synthetic */ void n() {
    }

    public static /* synthetic */ void p() {
    }

    public static /* synthetic */ void r() {
    }

    public final Integer c() {
        return this.f32873b;
    }

    public final Integer e() {
        return this.f32876e;
    }

    public final String g() {
        return this.f32872a;
    }

    public final String i() {
        return this.f32880i;
    }

    public final Integer k() {
        return this.f32874c;
    }

    public final String m() {
        return this.f32875d;
    }

    public final String o() {
        return this.f32879h;
    }

    public final Boolean q() {
        return this.f32878g;
    }

    public j(String str, Integer num, Integer num2, String str2, Integer num3, String str3, Boolean bool, String str4, String str5) {
        this.f32872a = str;
        this.f32873b = num;
        this.f32874c = num2;
        this.f32875d = str2;
        this.f32876e = num3;
        this.f32877f = str3;
        this.f32878g = bool;
        this.f32879h = str4;
        this.f32880i = str5;
    }

    public final String a() {
        return this.f32877f;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ j(java.lang.String r11, java.lang.Integer r12, java.lang.Integer r13, java.lang.String r14, java.lang.Integer r15, java.lang.String r16, java.lang.Boolean r17, java.lang.String r18, java.lang.String r19, int r20, kotlin.jvm.internal.DefaultConstructorMarker r21) {
        /*
            r10 = this;
            r0 = r20
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r11
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r12
        L_0x0011:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0017
            r4 = r2
            goto L_0x0018
        L_0x0017:
            r4 = r13
        L_0x0018:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x001e
            r5 = r2
            goto L_0x001f
        L_0x001e:
            r5 = r14
        L_0x001f:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0025
            r6 = r2
            goto L_0x0026
        L_0x0025:
            r6 = r15
        L_0x0026:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x002c
            r7 = r2
            goto L_0x002e
        L_0x002c:
            r7 = r16
        L_0x002e:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0034
            r8 = r2
            goto L_0x0036
        L_0x0034:
            r8 = r17
        L_0x0036:
            r9 = r0 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x003c
            r9 = r2
            goto L_0x003e
        L_0x003c:
            r9 = r18
        L_0x003e:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L_0x0043
            goto L_0x0045
        L_0x0043:
            r2 = r19
        L_0x0045:
            r11 = r10
            r12 = r1
            r13 = r3
            r14 = r4
            r15 = r5
            r16 = r6
            r17 = r7
            r18 = r8
            r19 = r9
            r20 = r2
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sentry.j.<init>(java.lang.String, java.lang.Integer, java.lang.Integer, java.lang.String, java.lang.Integer, java.lang.String, java.lang.Boolean, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public j(@NotNull j jVar) {
        this(jVar.f32872a, jVar.f32873b, jVar.f32874c, jVar.f32875d, jVar.f32876e, jVar.f32877f, jVar.f32878g, jVar.f32879h, jVar.f32880i);
    }
}
