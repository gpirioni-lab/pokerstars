package com.sumsub.sentry;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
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

@Metadata(bv = {}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 22\u00020\u0001:\u0002\b\rBg\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\t\u0012\u0016\b\u0002\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\"¢\u0006\u0004\b)\u0010*B\u0011\b\u0010\u0012\u0006\u0010+\u001a\u00020\u0000¢\u0006\u0004\b)\u0010,B{\b\u0017\u0012\u0006\u0010.\u001a\u00020-\u0012\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0014\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0017\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u001b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u001e\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010!\u001a\u0004\u0018\u00010\t\u0012\u0016\b\u0001\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\"\u0012\b\u00100\u001a\u0004\u0018\u00010/¢\u0006\u0004\b)\u00101J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001R*\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b\b\u0010\n\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0014\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\r\u0010\n\u0012\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0012\u0010\fR\"\u0010\u0017\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010\n\u0012\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0015\u0010\fR*\u0010\u001b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b\u0018\u0010\n\u0012\u0004\b\u001a\u0010\u0010\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u000b\u0010\u000eR*\u0010\u001e\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b\u0019\u0010\n\u0012\u0004\b\u001d\u0010\u0010\u001a\u0004\b\u001c\u0010\f\"\u0004\b\u0018\u0010\u000eR*\u0010!\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b\u001f\u0010\n\u0012\u0004\b \u0010\u0010\u001a\u0004\b\b\u0010\f\"\u0004\b\b\u0010\u000eR6\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\"8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b\u001c\u0010#\u0012\u0004\b'\u0010\u0010\u001a\u0004\b$\u0010%\"\u0004\b\b\u0010&¨\u00063"}, d2 = {"Lcom/sumsub/sentry/a;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "b", "(Ljava/lang/String;)V", "getAppIdentifier$annotations", "()V", "appIdentifier", "k", "getDeviceAppHash$annotations", "deviceAppHash", "i", "getBuildType$annotations", "buildType", "d", "e", "getAppName$annotations", "appName", "g", "getAppVersion$annotations", "appVersion", "f", "getAppBuild$annotations", "appBuild", "", "Ljava/util/Map;", "m", "()Ljava/util/Map;", "(Ljava/util/Map;)V", "getPermissions$annotations", "permissions", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "app", "(Lcom/sumsub/sentry/a;)V", "", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public final class a {
    @NotNull
    public static final b Companion = new b((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final String f32726h = "app";

    /* renamed from: a  reason: collision with root package name */
    private String f32727a;

    /* renamed from: b  reason: collision with root package name */
    private final String f32728b;

    /* renamed from: c  reason: collision with root package name */
    private final String f32729c;

    /* renamed from: d  reason: collision with root package name */
    private String f32730d;

    /* renamed from: e  reason: collision with root package name */
    private String f32731e;

    /* renamed from: f  reason: collision with root package name */
    private String f32732f;

    /* renamed from: g  reason: collision with root package name */
    private Map<String, String> f32733g;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sentry/App.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sentry/a;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.sumsub.sentry.a$a  reason: collision with other inner class name */
    public static final class C0514a implements i0<a> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final C0514a f32734a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f32735b;

        static {
            C0514a aVar = new C0514a();
            f32734a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sentry.App", aVar, 7);
            pluginGeneratedSerialDescriptor.k("app_identifier", true);
            pluginGeneratedSerialDescriptor.k("device_app_hash", true);
            pluginGeneratedSerialDescriptor.k("build_type", true);
            pluginGeneratedSerialDescriptor.k("app_name", true);
            pluginGeneratedSerialDescriptor.k("app_version", true);
            pluginGeneratedSerialDescriptor.k("app_build", true);
            pluginGeneratedSerialDescriptor.k("permissions", true);
            f32735b = pluginGeneratedSerialDescriptor;
        }

        private C0514a() {
        }

        /* JADX WARNING: Multi-variable type inference failed */
        @org.jetbrains.annotations.NotNull
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.sumsub.sentry.a deserialize(@org.jetbrains.annotations.NotNull yn.e r18) {
            /*
                r17 = this;
                kotlinx.serialization.descriptors.f r0 = r17.getDescriptor()
                r1 = r18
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
                if (r2 == 0) goto L_0x0042
                kotlinx.serialization.internal.e2 r2 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r8 = r1.p(r0, r8, r2, r10)
                java.lang.Object r9 = r1.p(r0, r9, r2, r10)
                java.lang.Object r7 = r1.p(r0, r7, r2, r10)
                java.lang.Object r5 = r1.p(r0, r5, r2, r10)
                java.lang.Object r6 = r1.p(r0, r6, r2, r10)
                java.lang.Object r4 = r1.p(r0, r4, r2, r10)
                kotlinx.serialization.internal.v0 r11 = new kotlinx.serialization.internal.v0
                r11.<init>(r2, r2)
                java.lang.Object r2 = r1.p(r0, r3, r11, r10)
                r3 = 127(0x7f, float:1.78E-43)
                r15 = r4
                r4 = 127(0x7f, float:1.78E-43)
                goto L_0x00b4
            L_0x0042:
                r8 = r10
                r11 = r8
                r12 = r11
                r13 = r12
                r14 = r13
                r15 = r14
                r2 = 0
                r16 = 1
            L_0x004b:
                if (r16 == 0) goto L_0x00ad
                int r9 = r1.n(r0)
                switch(r9) {
                    case -1: goto L_0x00a7;
                    case 0: goto L_0x0098;
                    case 1: goto L_0x008d;
                    case 2: goto L_0x0083;
                    case 3: goto L_0x007a;
                    case 4: goto L_0x0071;
                    case 5: goto L_0x0068;
                    case 6: goto L_0x005a;
                    default: goto L_0x0054;
                }
            L_0x0054:
                wn.r r0 = new wn.r
                r0.<init>((int) r9)
                throw r0
            L_0x005a:
                kotlinx.serialization.internal.v0 r9 = new kotlinx.serialization.internal.v0
                kotlinx.serialization.internal.e2 r7 = kotlinx.serialization.internal.e2.f43502a
                r9.<init>(r7, r7)
                java.lang.Object r8 = r1.p(r0, r3, r9, r8)
                r2 = r2 | 64
                goto L_0x00a4
            L_0x0068:
                kotlinx.serialization.internal.e2 r7 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r15 = r1.p(r0, r4, r7, r15)
                r2 = r2 | 32
                goto L_0x00a4
            L_0x0071:
                kotlinx.serialization.internal.e2 r7 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r14 = r1.p(r0, r6, r7, r14)
                r2 = r2 | 16
                goto L_0x00a4
            L_0x007a:
                kotlinx.serialization.internal.e2 r7 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r13 = r1.p(r0, r5, r7, r13)
                r2 = r2 | 8
                goto L_0x00a4
            L_0x0083:
                kotlinx.serialization.internal.e2 r7 = kotlinx.serialization.internal.e2.f43502a
                r9 = 2
                java.lang.Object r12 = r1.p(r0, r9, r7, r12)
                r2 = r2 | 4
                goto L_0x00a4
            L_0x008d:
                r9 = 2
                kotlinx.serialization.internal.e2 r7 = kotlinx.serialization.internal.e2.f43502a
                r3 = 1
                java.lang.Object r11 = r1.p(r0, r3, r7, r11)
                r2 = r2 | 2
                goto L_0x00a3
            L_0x0098:
                r3 = 1
                r9 = 2
                kotlinx.serialization.internal.e2 r7 = kotlinx.serialization.internal.e2.f43502a
                r3 = 0
                java.lang.Object r10 = r1.p(r0, r3, r7, r10)
                r2 = r2 | 1
            L_0x00a3:
                r3 = 6
            L_0x00a4:
                r7 = 2
                r9 = 1
                goto L_0x004b
            L_0x00a7:
                r3 = 0
                r3 = 6
                r9 = 1
                r16 = 0
                goto L_0x004b
            L_0x00ad:
                r4 = r2
                r2 = r8
                r8 = r10
                r9 = r11
                r7 = r12
                r5 = r13
                r6 = r14
            L_0x00b4:
                r1.c(r0)
                com.sumsub.sentry.a r0 = new com.sumsub.sentry.a
                r1 = r8
                java.lang.String r1 = (java.lang.String) r1
                r8 = r9
                java.lang.String r8 = (java.lang.String) r8
                java.lang.String r7 = (java.lang.String) r7
                r9 = r5
                java.lang.String r9 = (java.lang.String) r9
                r10 = r6
                java.lang.String r10 = (java.lang.String) r10
                r11 = r15
                java.lang.String r11 = (java.lang.String) r11
                java.util.Map r2 = (java.util.Map) r2
                r12 = 0
                r3 = r0
                r5 = r1
                r6 = r8
                r8 = r9
                r9 = r10
                r10 = r11
                r11 = r2
                r3.<init>((int) r4, (java.lang.String) r5, (java.lang.String) r6, (java.lang.String) r7, (java.lang.String) r8, (java.lang.String) r9, (java.lang.String) r10, (java.util.Map) r11, (kotlinx.serialization.internal.z1) r12)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sentry.a.C0514a.deserialize(yn.e):com.sumsub.sentry.a");
        }

        @NotNull
        public c<?>[] childSerializers() {
            e2 e2Var = e2.f43502a;
            return new c[]{xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(new v0(e2Var, e2Var))};
        }

        @NotNull
        public f getDescriptor() {
            return f32735b;
        }

        @NotNull
        public c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }

        /* renamed from: a */
        public void serialize(@NotNull yn.f fVar, @NotNull a aVar) {
            f descriptor = getDescriptor();
            d b10 = fVar.b(descriptor);
            a.a(aVar, b10, descriptor);
            b10.c(descriptor);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001R\u0014\u0010\u0006\u001a\u00020\u00058\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/sumsub/sentry/a$b;", "", "Lwn/c;", "Lcom/sumsub/sentry/a;", "serializer", "", "TYPE", "Ljava/lang/String;", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final c<a> serializer() {
            return C0514a.f32734a;
        }
    }

    public a() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Map) null, 127, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ a(int i10, String str, String str2, String str3, String str4, String str5, String str6, Map map, z1 z1Var) {
        if ((i10 & 0) != 0) {
            p1.a(i10, 0, C0514a.f32734a.getDescriptor());
        }
        if ((i10 & 1) == 0) {
            this.f32727a = null;
        } else {
            this.f32727a = str;
        }
        if ((i10 & 2) == 0) {
            this.f32728b = null;
        } else {
            this.f32728b = str2;
        }
        if ((i10 & 4) == 0) {
            this.f32729c = null;
        } else {
            this.f32729c = str3;
        }
        if ((i10 & 8) == 0) {
            this.f32730d = null;
        } else {
            this.f32730d = str4;
        }
        if ((i10 & 16) == 0) {
            this.f32731e = null;
        } else {
            this.f32731e = str5;
        }
        if ((i10 & 32) == 0) {
            this.f32732f = null;
        } else {
            this.f32732f = str6;
        }
        if ((i10 & 64) == 0) {
            this.f32733g = null;
        } else {
            this.f32733g = map;
        }
    }

    public static final void a(@NotNull a aVar, @NotNull d dVar, @NotNull f fVar) {
        boolean z10 = false;
        if (dVar.z(fVar, 0) || aVar.f32727a != null) {
            dVar.i(fVar, 0, e2.f43502a, aVar.f32727a);
        }
        if (dVar.z(fVar, 1) || aVar.f32728b != null) {
            dVar.i(fVar, 1, e2.f43502a, aVar.f32728b);
        }
        if (dVar.z(fVar, 2) || aVar.f32729c != null) {
            dVar.i(fVar, 2, e2.f43502a, aVar.f32729c);
        }
        if (dVar.z(fVar, 3) || aVar.f32730d != null) {
            dVar.i(fVar, 3, e2.f43502a, aVar.f32730d);
        }
        if (dVar.z(fVar, 4) || aVar.f32731e != null) {
            dVar.i(fVar, 4, e2.f43502a, aVar.f32731e);
        }
        if (dVar.z(fVar, 5) || aVar.f32732f != null) {
            dVar.i(fVar, 5, e2.f43502a, aVar.f32732f);
        }
        if (dVar.z(fVar, 6) || aVar.f32733g != null) {
            z10 = true;
        }
        if (z10) {
            e2 e2Var = e2.f43502a;
            dVar.i(fVar, 6, new v0(e2Var, e2Var), aVar.f32733g);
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

    public final void b(String str) {
        this.f32727a = str;
    }

    public final String c() {
        return this.f32727a;
    }

    public final void d(String str) {
        this.f32731e = str;
    }

    public final String e() {
        return this.f32730d;
    }

    public final String g() {
        return this.f32731e;
    }

    public final String i() {
        return this.f32729c;
    }

    public final String k() {
        return this.f32728b;
    }

    public final Map<String, String> m() {
        return this.f32733g;
    }

    public a(String str, String str2, String str3, String str4, String str5, String str6, Map<String, String> map) {
        this.f32727a = str;
        this.f32728b = str2;
        this.f32729c = str3;
        this.f32730d = str4;
        this.f32731e = str5;
        this.f32732f = str6;
        this.f32733g = map;
    }

    public final String a() {
        return this.f32732f;
    }

    public final void c(String str) {
        this.f32730d = str;
    }

    public final void a(String str) {
        this.f32732f = str;
    }

    public final void a(Map<String, String> map) {
        this.f32733g = map;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ a(java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, java.util.Map r13, int r14, kotlin.jvm.internal.DefaultConstructorMarker r15) {
        /*
            r6 = this;
            r15 = r14 & 1
            r0 = 0
            if (r15 == 0) goto L_0x0007
            r15 = r0
            goto L_0x0008
        L_0x0007:
            r15 = r7
        L_0x0008:
            r7 = r14 & 2
            if (r7 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r8
        L_0x000f:
            r7 = r14 & 4
            if (r7 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r9
        L_0x0016:
            r7 = r14 & 8
            if (r7 == 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r10
        L_0x001d:
            r7 = r14 & 16
            if (r7 == 0) goto L_0x0023
            r4 = r0
            goto L_0x0024
        L_0x0023:
            r4 = r11
        L_0x0024:
            r7 = r14 & 32
            if (r7 == 0) goto L_0x002a
            r5 = r0
            goto L_0x002b
        L_0x002a:
            r5 = r12
        L_0x002b:
            r7 = r14 & 64
            if (r7 == 0) goto L_0x0031
            r14 = r0
            goto L_0x0032
        L_0x0031:
            r14 = r13
        L_0x0032:
            r7 = r6
            r8 = r15
            r9 = r1
            r10 = r2
            r11 = r3
            r12 = r4
            r13 = r5
            r7.<init>(r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sentry.a.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.Map, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public a(@org.jetbrains.annotations.NotNull com.sumsub.sentry.a r9) {
        /*
            r8 = this;
            java.lang.String r6 = r9.f32732f
            java.lang.String r1 = r9.f32727a
            java.lang.String r4 = r9.f32730d
            java.lang.String r5 = r9.f32731e
            java.lang.String r3 = r9.f32729c
            java.lang.String r2 = r9.f32728b
            java.util.Map<java.lang.String, java.lang.String> r9 = r9.f32733g
            if (r9 == 0) goto L_0x0017
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>(r9)
            r7 = r0
            goto L_0x0019
        L_0x0017:
            r9 = 0
            r7 = r9
        L_0x0019:
            r0 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sentry.a.<init>(com.sumsub.sentry.a):void");
    }
}
