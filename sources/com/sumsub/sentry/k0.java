package com.sumsub.sentry;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.sumsub.sentry.i0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.i0;
import kotlinx.serialization.internal.p1;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import wn.c;
import wn.j;
import yn.d;

@Metadata(bv = {}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 <2\u00020\u0001:\u0002\b\u0012Bg\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010#\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010#\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010#\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u00010/¢\u0006\u0004\b6\u00107B{\b\u0017\u0012\u0006\u00108\u001a\u00020\u0011\u0012\n\b\u0001\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0017\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0001\u0010\u001e\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0001\u0010\"\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0001\u0010(\u001a\u0004\u0018\u00010#\u0012\n\b\u0001\u0010,\u001a\u0004\u0018\u00010#\u0012\n\b\u0001\u0010.\u001a\u0004\u0018\u00010#\u0012\n\b\u0001\u00105\u001a\u0004\u0018\u00010/\u0012\b\u0010:\u001a\u0004\u0018\u000109¢\u0006\u0004\b6\u0010;J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001R*\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b\b\u0010\n\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\b\u0010\rR\"\u0010\u0017\u001a\u0004\u0018\u00010\u00118\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u0012\u0004\b\u0016\u0010\u000f\u001a\u0004\b\u0014\u0010\u0015R\"\u0010\u001e\u001a\u0004\u0018\u00010\u00188\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u0012\u0004\b\u001d\u0010\u000f\u001a\u0004\b\u001b\u0010\u001cR\"\u0010\"\u001a\u0004\u0018\u00010\u00188\u0006X\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010\u001a\u0012\u0004\b!\u0010\u000f\u001a\u0004\b \u0010\u001cR\"\u0010(\u001a\u0004\u0018\u00010#8\u0006X\u0004¢\u0006\u0012\n\u0004\b$\u0010%\u0012\u0004\b'\u0010\u000f\u001a\u0004\b\b\u0010&R*\u0010,\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b)\u0010%\u0012\u0004\b+\u0010\u000f\u001a\u0004\b\u0019\u0010&\"\u0004\b\b\u0010*R\"\u0010.\u001a\u0004\u0018\u00010#8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010%\u0012\u0004\b-\u0010\u000f\u001a\u0004\b$\u0010&R\"\u00105\u001a\u0004\u0018\u00010/8\u0006X\u0004¢\u0006\u0012\n\u0004\b0\u00101\u0012\u0004\b4\u0010\u000f\u001a\u0004\b2\u00103¨\u0006="}, d2 = {"Lcom/sumsub/sentry/k0;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "Ljava/lang/Long;", "g", "()Ljava/lang/Long;", "(Ljava/lang/Long;)V", "getId$annotations", "()V", "id", "", "b", "Ljava/lang/Integer;", "k", "()Ljava/lang/Integer;", "getPriority$annotations", "priority", "", "c", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "getName$annotations", "name", "d", "o", "getState$annotations", "state", "", "e", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "getCrashed$annotations", "crashed", "f", "(Ljava/lang/Boolean;)V", "getCurrent$annotations", "current", "getDaemon$annotations", "daemon", "Lcom/sumsub/sentry/i0;", "h", "Lcom/sumsub/sentry/i0;", "m", "()Lcom/sumsub/sentry/i0;", "getStacktrace$annotations", "stacktrace", "<init>", "(Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/sumsub/sentry/i0;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/sumsub/sentry/i0;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public final class k0 {
    @NotNull
    public static final b Companion = new b((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private Long f32899a;

    /* renamed from: b  reason: collision with root package name */
    private final Integer f32900b;

    /* renamed from: c  reason: collision with root package name */
    private final String f32901c;

    /* renamed from: d  reason: collision with root package name */
    private final String f32902d;

    /* renamed from: e  reason: collision with root package name */
    private final Boolean f32903e;

    /* renamed from: f  reason: collision with root package name */
    private Boolean f32904f;

    /* renamed from: g  reason: collision with root package name */
    private final Boolean f32905g;

    /* renamed from: h  reason: collision with root package name */
    private final i0 f32906h;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sentry/SentryThread.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sentry/k0;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements i0<k0> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f32907a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f32908b;

        static {
            a aVar = new a();
            f32907a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sentry.SentryThread", aVar, 8);
            pluginGeneratedSerialDescriptor.k(TtmlNode.ATTR_ID, true);
            pluginGeneratedSerialDescriptor.k("priority", true);
            pluginGeneratedSerialDescriptor.k(AppMeasurementSdk.ConditionalUserProperty.NAME, true);
            pluginGeneratedSerialDescriptor.k(RemoteConfigConstants.ResponseFieldKey.STATE, true);
            pluginGeneratedSerialDescriptor.k("crashed", true);
            pluginGeneratedSerialDescriptor.k("current", true);
            pluginGeneratedSerialDescriptor.k("daemon", true);
            pluginGeneratedSerialDescriptor.k("stacktrace", true);
            f32908b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        /* JADX WARNING: Multi-variable type inference failed */
        @org.jetbrains.annotations.NotNull
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.sumsub.sentry.k0 deserialize(@org.jetbrains.annotations.NotNull yn.e r23) {
            /*
                r22 = this;
                kotlinx.serialization.descriptors.f r0 = r22.getDescriptor()
                r1 = r23
                yn.c r1 = r1.b(r0)
                boolean r2 = r1.o()
                r3 = 7
                r4 = 6
                r5 = 5
                r6 = 3
                r7 = 4
                r8 = 2
                r9 = 0
                r10 = 1
                r11 = 0
                if (r2 == 0) goto L_0x0049
                kotlinx.serialization.internal.b1 r2 = kotlinx.serialization.internal.b1.f43468a
                java.lang.Object r2 = r1.p(r0, r9, r2, r11)
                kotlinx.serialization.internal.r0 r9 = kotlinx.serialization.internal.r0.f43577a
                java.lang.Object r9 = r1.p(r0, r10, r9, r11)
                kotlinx.serialization.internal.e2 r10 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r8 = r1.p(r0, r8, r10, r11)
                java.lang.Object r6 = r1.p(r0, r6, r10, r11)
                kotlinx.serialization.internal.i r10 = kotlinx.serialization.internal.i.f43529a
                java.lang.Object r7 = r1.p(r0, r7, r10, r11)
                java.lang.Object r5 = r1.p(r0, r5, r10, r11)
                java.lang.Object r4 = r1.p(r0, r4, r10, r11)
                com.sumsub.sentry.i0$a r10 = com.sumsub.sentry.i0.a.f32869a
                java.lang.Object r3 = r1.p(r0, r3, r10, r11)
                r10 = 255(0xff, float:3.57E-43)
                r11 = 255(0xff, float:3.57E-43)
                goto L_0x00c5
            L_0x0049:
                r8 = r11
                r9 = r8
                r10 = r9
                r12 = r10
                r13 = r12
                r14 = r13
                r15 = r14
                r2 = 0
                r18 = 1
            L_0x0053:
                if (r18 == 0) goto L_0x00b9
                int r6 = r1.n(r0)
                switch(r6) {
                    case -1: goto L_0x00b3;
                    case 0: goto L_0x00a6;
                    case 1: goto L_0x009b;
                    case 2: goto L_0x0090;
                    case 3: goto L_0x0086;
                    case 4: goto L_0x007d;
                    case 5: goto L_0x0074;
                    case 6: goto L_0x006b;
                    case 7: goto L_0x0062;
                    default: goto L_0x005c;
                }
            L_0x005c:
                wn.r r0 = new wn.r
                r0.<init>((int) r6)
                throw r0
            L_0x0062:
                com.sumsub.sentry.i0$a r6 = com.sumsub.sentry.i0.a.f32869a
                java.lang.Object r8 = r1.p(r0, r3, r6, r8)
                r2 = r2 | 128(0x80, float:1.794E-43)
                goto L_0x00b1
            L_0x006b:
                kotlinx.serialization.internal.i r6 = kotlinx.serialization.internal.i.f43529a
                java.lang.Object r10 = r1.p(r0, r4, r6, r10)
                r2 = r2 | 64
                goto L_0x00b1
            L_0x0074:
                kotlinx.serialization.internal.i r6 = kotlinx.serialization.internal.i.f43529a
                java.lang.Object r9 = r1.p(r0, r5, r6, r9)
                r2 = r2 | 32
                goto L_0x00b1
            L_0x007d:
                kotlinx.serialization.internal.i r6 = kotlinx.serialization.internal.i.f43529a
                java.lang.Object r15 = r1.p(r0, r7, r6, r15)
                r2 = r2 | 16
                goto L_0x00b1
            L_0x0086:
                kotlinx.serialization.internal.e2 r6 = kotlinx.serialization.internal.e2.f43502a
                r3 = 3
                java.lang.Object r14 = r1.p(r0, r3, r6, r14)
                r2 = r2 | 8
                goto L_0x00b0
            L_0x0090:
                r3 = 3
                kotlinx.serialization.internal.e2 r6 = kotlinx.serialization.internal.e2.f43502a
                r3 = 2
                java.lang.Object r13 = r1.p(r0, r3, r6, r13)
                r2 = r2 | 4
                goto L_0x00b0
            L_0x009b:
                r3 = 2
                kotlinx.serialization.internal.r0 r6 = kotlinx.serialization.internal.r0.f43577a
                r3 = 1
                java.lang.Object r12 = r1.p(r0, r3, r6, r12)
                r2 = r2 | 2
                goto L_0x00b0
            L_0x00a6:
                r3 = 1
                kotlinx.serialization.internal.b1 r6 = kotlinx.serialization.internal.b1.f43468a
                r3 = 0
                java.lang.Object r11 = r1.p(r0, r3, r6, r11)
                r2 = r2 | 1
            L_0x00b0:
                r3 = 7
            L_0x00b1:
                r6 = 3
                goto L_0x0053
            L_0x00b3:
                r3 = 0
                r3 = 7
                r6 = 3
                r18 = 0
                goto L_0x0053
            L_0x00b9:
                r3 = r8
                r5 = r9
                r4 = r10
                r9 = r12
                r8 = r13
                r6 = r14
                r7 = r15
                r21 = r11
                r11 = r2
                r2 = r21
            L_0x00c5:
                r1.c(r0)
                com.sumsub.sentry.k0 r0 = new com.sumsub.sentry.k0
                r12 = r2
                java.lang.Long r12 = (java.lang.Long) r12
                r13 = r9
                java.lang.Integer r13 = (java.lang.Integer) r13
                r14 = r8
                java.lang.String r14 = (java.lang.String) r14
                r15 = r6
                java.lang.String r15 = (java.lang.String) r15
                r16 = r7
                java.lang.Boolean r16 = (java.lang.Boolean) r16
                r17 = r5
                java.lang.Boolean r17 = (java.lang.Boolean) r17
                r18 = r4
                java.lang.Boolean r18 = (java.lang.Boolean) r18
                r19 = r3
                com.sumsub.sentry.i0 r19 = (com.sumsub.sentry.i0) r19
                r20 = 0
                r10 = r0
                r10.<init>((int) r11, (java.lang.Long) r12, (java.lang.Integer) r13, (java.lang.String) r14, (java.lang.String) r15, (java.lang.Boolean) r16, (java.lang.Boolean) r17, (java.lang.Boolean) r18, (com.sumsub.sentry.i0) r19, (kotlinx.serialization.internal.z1) r20)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sentry.k0.a.deserialize(yn.e):com.sumsub.sentry.k0");
        }

        @NotNull
        public c<?>[] childSerializers() {
            e2 e2Var = e2.f43502a;
            i iVar = i.f43529a;
            return new c[]{xn.a.t(b1.f43468a), xn.a.t(r0.f43577a), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(iVar), xn.a.t(iVar), xn.a.t(iVar), xn.a.t(i0.a.f32869a)};
        }

        @NotNull
        public f getDescriptor() {
            return f32908b;
        }

        @NotNull
        public c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }

        /* renamed from: a */
        public void serialize(@NotNull yn.f fVar, @NotNull k0 k0Var) {
            f descriptor = getDescriptor();
            d b10 = fVar.b(descriptor);
            k0.a(k0Var, b10, descriptor);
            b10.c(descriptor);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sentry/k0$b;", "", "Lwn/c;", "Lcom/sumsub/sentry/k0;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final c<k0> serializer() {
            return a.f32907a;
        }
    }

    public k0() {
        this((Long) null, (Integer) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (Boolean) null, (i0) null, 255, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ k0(int i10, Long l10, Integer num, String str, String str2, Boolean bool, Boolean bool2, Boolean bool3, i0 i0Var, z1 z1Var) {
        if ((i10 & 0) != 0) {
            p1.a(i10, 0, a.f32907a.getDescriptor());
        }
        if ((i10 & 1) == 0) {
            this.f32899a = null;
        } else {
            this.f32899a = l10;
        }
        if ((i10 & 2) == 0) {
            this.f32900b = null;
        } else {
            this.f32900b = num;
        }
        if ((i10 & 4) == 0) {
            this.f32901c = null;
        } else {
            this.f32901c = str;
        }
        if ((i10 & 8) == 0) {
            this.f32902d = null;
        } else {
            this.f32902d = str2;
        }
        if ((i10 & 16) == 0) {
            this.f32903e = null;
        } else {
            this.f32903e = bool;
        }
        if ((i10 & 32) == 0) {
            this.f32904f = null;
        } else {
            this.f32904f = bool2;
        }
        if ((i10 & 64) == 0) {
            this.f32905g = null;
        } else {
            this.f32905g = bool3;
        }
        if ((i10 & 128) == 0) {
            this.f32906h = null;
        } else {
            this.f32906h = i0Var;
        }
    }

    public static final void a(@NotNull k0 k0Var, @NotNull d dVar, @NotNull f fVar) {
        boolean z10 = false;
        if (dVar.z(fVar, 0) || k0Var.f32899a != null) {
            dVar.i(fVar, 0, b1.f43468a, k0Var.f32899a);
        }
        if (dVar.z(fVar, 1) || k0Var.f32900b != null) {
            dVar.i(fVar, 1, r0.f43577a, k0Var.f32900b);
        }
        if (dVar.z(fVar, 2) || k0Var.f32901c != null) {
            dVar.i(fVar, 2, e2.f43502a, k0Var.f32901c);
        }
        if (dVar.z(fVar, 3) || k0Var.f32902d != null) {
            dVar.i(fVar, 3, e2.f43502a, k0Var.f32902d);
        }
        if (dVar.z(fVar, 4) || k0Var.f32903e != null) {
            dVar.i(fVar, 4, i.f43529a, k0Var.f32903e);
        }
        if (dVar.z(fVar, 5) || k0Var.f32904f != null) {
            dVar.i(fVar, 5, i.f43529a, k0Var.f32904f);
        }
        if (dVar.z(fVar, 6) || k0Var.f32905g != null) {
            dVar.i(fVar, 6, i.f43529a, k0Var.f32905g);
        }
        if (dVar.z(fVar, 7) || k0Var.f32906h != null) {
            z10 = true;
        }
        if (z10) {
            dVar.i(fVar, 7, i0.a.f32869a, k0Var.f32906h);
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

    public final Boolean c() {
        return this.f32904f;
    }

    public final Boolean e() {
        return this.f32905g;
    }

    public final Long g() {
        return this.f32899a;
    }

    public final String i() {
        return this.f32901c;
    }

    public final Integer k() {
        return this.f32900b;
    }

    public final i0 m() {
        return this.f32906h;
    }

    public final String o() {
        return this.f32902d;
    }

    public k0(Long l10, Integer num, String str, String str2, Boolean bool, Boolean bool2, Boolean bool3, i0 i0Var) {
        this.f32899a = l10;
        this.f32900b = num;
        this.f32901c = str;
        this.f32902d = str2;
        this.f32903e = bool;
        this.f32904f = bool2;
        this.f32905g = bool3;
        this.f32906h = i0Var;
    }

    public final void a(Long l10) {
        this.f32899a = l10;
    }

    public final Boolean a() {
        return this.f32903e;
    }

    public final void a(Boolean bool) {
        this.f32904f = bool;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ k0(java.lang.Long r10, java.lang.Integer r11, java.lang.String r12, java.lang.String r13, java.lang.Boolean r14, java.lang.Boolean r15, java.lang.Boolean r16, com.sumsub.sentry.i0 r17, int r18, kotlin.jvm.internal.DefaultConstructorMarker r19) {
        /*
            r9 = this;
            r0 = r18
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r10
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r11
        L_0x0011:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0017
            r4 = r2
            goto L_0x0018
        L_0x0017:
            r4 = r12
        L_0x0018:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x001e
            r5 = r2
            goto L_0x001f
        L_0x001e:
            r5 = r13
        L_0x001f:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0025
            r6 = r2
            goto L_0x0026
        L_0x0025:
            r6 = r14
        L_0x0026:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x002c
            r7 = r2
            goto L_0x002d
        L_0x002c:
            r7 = r15
        L_0x002d:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0033
            r8 = r2
            goto L_0x0035
        L_0x0033:
            r8 = r16
        L_0x0035:
            r0 = r0 & 128(0x80, float:1.794E-43)
            if (r0 == 0) goto L_0x003a
            goto L_0x003c
        L_0x003a:
            r2 = r17
        L_0x003c:
            r10 = r9
            r11 = r1
            r12 = r3
            r13 = r4
            r14 = r5
            r15 = r6
            r16 = r7
            r17 = r8
            r18 = r2
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sentry.k0.<init>(java.lang.Long, java.lang.Integer, java.lang.String, java.lang.String, java.lang.Boolean, java.lang.Boolean, java.lang.Boolean, com.sumsub.sentry.i0, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
