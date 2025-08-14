package com.sumsub.sentry;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.internal.i0;
import kotlinx.serialization.internal.p1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import wn.c;
import wn.j;
import yn.d;

@Metadata(bv = {}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 62\u00020\u0001:\u0002\b\rBs\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010&\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b/\u00100B\u0001\b\u0017\u0012\u0006\u00102\u001a\u000201\u0012\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0014\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0018\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u001c\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u001f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\"\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010%\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010,\u001a\u0004\u0018\u00010&\u0012\n\b\u0001\u0010.\u001a\u0004\u0018\u00010\t\u0012\b\u00104\u001a\u0004\u0018\u000103¢\u0006\u0004\b/\u00105J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001R*\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b\b\u0010\n\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR*\u0010\u0014\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b\r\u0010\n\u0012\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0012\u0010\f\"\u0004\b\b\u0010\u000eR\"\u0010\u0018\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010\n\u0012\u0004\b\u0017\u0010\u0010\u001a\u0004\b\u0016\u0010\fR\"\u0010\u001c\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010\n\u0012\u0004\b\u001b\u0010\u0010\u001a\u0004\b\u001a\u0010\fR\"\u0010\u001f\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u001d\u0010\n\u0012\u0004\b\u001e\u0010\u0010\u001a\u0004\b\u001d\u0010\fR\"\u0010\"\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b \u0010\n\u0012\u0004\b!\u0010\u0010\u001a\u0004\b\u0015\u0010\fR\"\u0010%\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010\n\u0012\u0004\b$\u0010\u0010\u001a\u0004\b#\u0010\fR\"\u0010,\u001a\u0004\u0018\u00010&8\u0006X\u0004¢\u0006\u0012\n\u0004\b'\u0010(\u0012\u0004\b+\u0010\u0010\u001a\u0004\b)\u0010*R\"\u0010.\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010\n\u0012\u0004\b-\u0010\u0010\u001a\u0004\b\b\u0010\f¨\u00067"}, d2 = {"Lcom/sumsub/sentry/f;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "Ljava/lang/String;", "q", "()Ljava/lang/String;", "b", "(Ljava/lang/String;)V", "getUuid$annotations", "()V", "uuid", "o", "getType$annotations", "type", "c", "i", "getDebugId$annotations", "debugId", "d", "g", "getDebugFile$annotations", "debugFile", "e", "getCodeId$annotations", "codeId", "f", "getCodeFile$annotations", "codeFile", "k", "getImageAddr$annotations", "imageAddr", "", "h", "Ljava/lang/Long;", "m", "()Ljava/lang/Long;", "getImageSize$annotations", "imageSize", "getArch$annotations", "arch", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)V", "", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public final class f {
    @NotNull
    public static final b Companion = new b((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public static final String f32812j = "proguard";

    /* renamed from: a  reason: collision with root package name */
    private String f32813a;

    /* renamed from: b  reason: collision with root package name */
    private String f32814b;

    /* renamed from: c  reason: collision with root package name */
    private final String f32815c;

    /* renamed from: d  reason: collision with root package name */
    private final String f32816d;

    /* renamed from: e  reason: collision with root package name */
    private final String f32817e;

    /* renamed from: f  reason: collision with root package name */
    private final String f32818f;

    /* renamed from: g  reason: collision with root package name */
    private final String f32819g;

    /* renamed from: h  reason: collision with root package name */
    private final Long f32820h;

    /* renamed from: i  reason: collision with root package name */
    private final String f32821i;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sentry/DebugImage.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sentry/f;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements i0<f> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f32822a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ kotlinx.serialization.descriptors.f f32823b;

        static {
            a aVar = new a();
            f32822a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sentry.DebugImage", aVar, 9);
            pluginGeneratedSerialDescriptor.k("uuid", true);
            pluginGeneratedSerialDescriptor.k(SessionDescription.ATTR_TYPE, true);
            pluginGeneratedSerialDescriptor.k("debug_id", true);
            pluginGeneratedSerialDescriptor.k("debug_file", true);
            pluginGeneratedSerialDescriptor.k("code_id", true);
            pluginGeneratedSerialDescriptor.k("code_file", true);
            pluginGeneratedSerialDescriptor.k("image_addr", true);
            pluginGeneratedSerialDescriptor.k("image_size", true);
            pluginGeneratedSerialDescriptor.k("arch", true);
            f32823b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        /* JADX WARNING: Multi-variable type inference failed */
        @org.jetbrains.annotations.NotNull
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.sumsub.sentry.f deserialize(@org.jetbrains.annotations.NotNull yn.e r22) {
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
                if (r2 == 0) goto L_0x004b
                kotlinx.serialization.internal.e2 r2 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r10 = r1.p(r0, r10, r2, r12)
                java.lang.Object r11 = r1.p(r0, r11, r2, r12)
                java.lang.Object r9 = r1.p(r0, r9, r2, r12)
                java.lang.Object r6 = r1.p(r0, r6, r2, r12)
                java.lang.Object r8 = r1.p(r0, r8, r2, r12)
                java.lang.Object r5 = r1.p(r0, r5, r2, r12)
                java.lang.Object r4 = r1.p(r0, r4, r2, r12)
                kotlinx.serialization.internal.b1 r13 = kotlinx.serialization.internal.b1.f43468a
                java.lang.Object r3 = r1.p(r0, r3, r13, r12)
                java.lang.Object r2 = r1.p(r0, r7, r2, r12)
                r7 = 511(0x1ff, float:7.16E-43)
                r12 = r10
                r10 = r8
                r8 = 511(0x1ff, float:7.16E-43)
                goto L_0x00d4
            L_0x004b:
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
            L_0x0056:
                if (r19 == 0) goto L_0x00c9
                int r5 = r1.n(r0)
                switch(r5) {
                    case -1: goto L_0x00c3;
                    case 0: goto L_0x00b6;
                    case 1: goto L_0x00ab;
                    case 2: goto L_0x00a0;
                    case 3: goto L_0x0095;
                    case 4: goto L_0x008a;
                    case 5: goto L_0x0080;
                    case 6: goto L_0x0077;
                    case 7: goto L_0x006e;
                    case 8: goto L_0x0065;
                    default: goto L_0x005f;
                }
            L_0x005f:
                wn.r r0 = new wn.r
                r0.<init>((int) r5)
                throw r0
            L_0x0065:
                kotlinx.serialization.internal.e2 r5 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r8 = r1.p(r0, r7, r5, r8)
                r2 = r2 | 256(0x100, float:3.59E-43)
                goto L_0x00c1
            L_0x006e:
                kotlinx.serialization.internal.b1 r5 = kotlinx.serialization.internal.b1.f43468a
                java.lang.Object r6 = r1.p(r0, r3, r5, r6)
                r2 = r2 | 128(0x80, float:1.794E-43)
                goto L_0x00c1
            L_0x0077:
                kotlinx.serialization.internal.e2 r5 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r9 = r1.p(r0, r4, r5, r9)
                r2 = r2 | 64
                goto L_0x00c1
            L_0x0080:
                kotlinx.serialization.internal.e2 r5 = kotlinx.serialization.internal.e2.f43502a
                r3 = 5
                java.lang.Object r11 = r1.p(r0, r3, r5, r11)
                r2 = r2 | 32
                goto L_0x00c0
            L_0x008a:
                r3 = 5
                kotlinx.serialization.internal.e2 r5 = kotlinx.serialization.internal.e2.f43502a
                r3 = 4
                java.lang.Object r10 = r1.p(r0, r3, r5, r10)
                r2 = r2 | 16
                goto L_0x00c0
            L_0x0095:
                r3 = 4
                kotlinx.serialization.internal.e2 r5 = kotlinx.serialization.internal.e2.f43502a
                r3 = 3
                java.lang.Object r15 = r1.p(r0, r3, r5, r15)
                r2 = r2 | 8
                goto L_0x00c0
            L_0x00a0:
                r3 = 3
                kotlinx.serialization.internal.e2 r5 = kotlinx.serialization.internal.e2.f43502a
                r3 = 2
                java.lang.Object r14 = r1.p(r0, r3, r5, r14)
                r2 = r2 | 4
                goto L_0x00c0
            L_0x00ab:
                r3 = 2
                kotlinx.serialization.internal.e2 r5 = kotlinx.serialization.internal.e2.f43502a
                r3 = 1
                java.lang.Object r13 = r1.p(r0, r3, r5, r13)
                r2 = r2 | 2
                goto L_0x00c0
            L_0x00b6:
                r3 = 1
                kotlinx.serialization.internal.e2 r5 = kotlinx.serialization.internal.e2.f43502a
                r3 = 0
                java.lang.Object r12 = r1.p(r0, r3, r5, r12)
                r2 = r2 | 1
            L_0x00c0:
                r3 = 7
            L_0x00c1:
                r5 = 5
                goto L_0x0056
            L_0x00c3:
                r3 = 0
                r3 = 7
                r5 = 5
                r19 = 0
                goto L_0x0056
            L_0x00c9:
                r3 = r6
                r4 = r9
                r5 = r11
                r11 = r13
                r9 = r14
                r6 = r15
                r20 = r8
                r8 = r2
                r2 = r20
            L_0x00d4:
                r1.c(r0)
                com.sumsub.sentry.f r0 = new com.sumsub.sentry.f
                r1 = r12
                java.lang.String r1 = (java.lang.String) r1
                java.lang.String r11 = (java.lang.String) r11
                r12 = r9
                java.lang.String r12 = (java.lang.String) r12
                java.lang.String r6 = (java.lang.String) r6
                r13 = r10
                java.lang.String r13 = (java.lang.String) r13
                r14 = r5
                java.lang.String r14 = (java.lang.String) r14
                r15 = r4
                java.lang.String r15 = (java.lang.String) r15
                r16 = r3
                java.lang.Long r16 = (java.lang.Long) r16
                r17 = r2
                java.lang.String r17 = (java.lang.String) r17
                r18 = 0
                r7 = r0
                r9 = r1
                r10 = r11
                r11 = r12
                r12 = r6
                r7.<init>((int) r8, (java.lang.String) r9, (java.lang.String) r10, (java.lang.String) r11, (java.lang.String) r12, (java.lang.String) r13, (java.lang.String) r14, (java.lang.String) r15, (java.lang.Long) r16, (java.lang.String) r17, (kotlinx.serialization.internal.z1) r18)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sentry.f.a.deserialize(yn.e):com.sumsub.sentry.f");
        }

        @NotNull
        public c<?>[] childSerializers() {
            e2 e2Var = e2.f43502a;
            return new c[]{xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(b1.f43468a), xn.a.t(e2Var)};
        }

        @NotNull
        public kotlinx.serialization.descriptors.f getDescriptor() {
            return f32823b;
        }

        @NotNull
        public c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }

        /* renamed from: a */
        public void serialize(@NotNull yn.f fVar, @NotNull f fVar2) {
            kotlinx.serialization.descriptors.f descriptor = getDescriptor();
            d b10 = fVar.b(descriptor);
            f.a(fVar2, b10, descriptor);
            b10.c(descriptor);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001R\u0014\u0010\u0006\u001a\u00020\u00058\u0000XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/sumsub/sentry/f$b;", "", "Lwn/c;", "Lcom/sumsub/sentry/f;", "serializer", "", "PROGUARD", "Ljava/lang/String;", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final c<f> serializer() {
            return a.f32822a;
        }
    }

    public f() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Long) null, (String) null, 511, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ f(int i10, String str, String str2, String str3, String str4, String str5, String str6, String str7, Long l10, String str8, z1 z1Var) {
        if ((i10 & 0) != 0) {
            p1.a(i10, 0, a.f32822a.getDescriptor());
        }
        if ((i10 & 1) == 0) {
            this.f32813a = null;
        } else {
            this.f32813a = str;
        }
        if ((i10 & 2) == 0) {
            this.f32814b = null;
        } else {
            this.f32814b = str2;
        }
        if ((i10 & 4) == 0) {
            this.f32815c = null;
        } else {
            this.f32815c = str3;
        }
        if ((i10 & 8) == 0) {
            this.f32816d = null;
        } else {
            this.f32816d = str4;
        }
        if ((i10 & 16) == 0) {
            this.f32817e = null;
        } else {
            this.f32817e = str5;
        }
        if ((i10 & 32) == 0) {
            this.f32818f = null;
        } else {
            this.f32818f = str6;
        }
        if ((i10 & 64) == 0) {
            this.f32819g = null;
        } else {
            this.f32819g = str7;
        }
        if ((i10 & 128) == 0) {
            this.f32820h = null;
        } else {
            this.f32820h = l10;
        }
        if ((i10 & 256) == 0) {
            this.f32821i = null;
        } else {
            this.f32821i = str8;
        }
    }

    public static final void a(@NotNull f fVar, @NotNull d dVar, @NotNull kotlinx.serialization.descriptors.f fVar2) {
        boolean z10 = false;
        if (dVar.z(fVar2, 0) || fVar.f32813a != null) {
            dVar.i(fVar2, 0, e2.f43502a, fVar.f32813a);
        }
        if (dVar.z(fVar2, 1) || fVar.f32814b != null) {
            dVar.i(fVar2, 1, e2.f43502a, fVar.f32814b);
        }
        if (dVar.z(fVar2, 2) || fVar.f32815c != null) {
            dVar.i(fVar2, 2, e2.f43502a, fVar.f32815c);
        }
        if (dVar.z(fVar2, 3) || fVar.f32816d != null) {
            dVar.i(fVar2, 3, e2.f43502a, fVar.f32816d);
        }
        if (dVar.z(fVar2, 4) || fVar.f32817e != null) {
            dVar.i(fVar2, 4, e2.f43502a, fVar.f32817e);
        }
        if (dVar.z(fVar2, 5) || fVar.f32818f != null) {
            dVar.i(fVar2, 5, e2.f43502a, fVar.f32818f);
        }
        if (dVar.z(fVar2, 6) || fVar.f32819g != null) {
            dVar.i(fVar2, 6, e2.f43502a, fVar.f32819g);
        }
        if (dVar.z(fVar2, 7) || fVar.f32820h != null) {
            dVar.i(fVar2, 7, b1.f43468a, fVar.f32820h);
        }
        if (dVar.z(fVar2, 8) || fVar.f32821i != null) {
            z10 = true;
        }
        if (z10) {
            dVar.i(fVar2, 8, e2.f43502a, fVar.f32821i);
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

    public final void b(String str) {
        this.f32813a = str;
    }

    public final String c() {
        return this.f32818f;
    }

    public final String e() {
        return this.f32817e;
    }

    public final String g() {
        return this.f32816d;
    }

    public final String i() {
        return this.f32815c;
    }

    public final String k() {
        return this.f32819g;
    }

    public final Long m() {
        return this.f32820h;
    }

    public final String o() {
        return this.f32814b;
    }

    public final String q() {
        return this.f32813a;
    }

    public f(String str, String str2, String str3, String str4, String str5, String str6, String str7, Long l10, String str8) {
        this.f32813a = str;
        this.f32814b = str2;
        this.f32815c = str3;
        this.f32816d = str4;
        this.f32817e = str5;
        this.f32818f = str6;
        this.f32819g = str7;
        this.f32820h = l10;
        this.f32821i = str8;
    }

    public final void a(String str) {
        this.f32814b = str;
    }

    public final String a() {
        return this.f32821i;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ f(java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.Long r18, java.lang.String r19, int r20, kotlin.jvm.internal.DefaultConstructorMarker r21) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sentry.f.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Long, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
