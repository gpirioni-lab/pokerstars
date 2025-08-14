package com.sumsub.sentry;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.sumsub.sentry.android.c;
import com.urbanairship.json.matchers.VersionMatcher;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.i0;
import kotlinx.serialization.internal.p1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import wn.j;
import yn.d;

@Metadata(bv = {}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 /2\u00020\u0001:\u0002\b\u0012BO\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b&\u0010'B\u0011\b\u0010\u0012\u0006\u0010(\u001a\u00020\u0000¢\u0006\u0004\b&\u0010)Bc\b\u0017\u0012\u0006\u0010+\u001a\u00020*\u0012\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0019\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u001b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u001d\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010%\u001a\u0004\u0018\u00010\u001e\u0012\b\u0010-\u001a\u0004\u0018\u00010,¢\u0006\u0004\b&\u0010.J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001R*\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b\b\u0010\n\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR*\u0010\u0015\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b\u0012\u0010\n\u0012\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u000b\u0010\u000eR*\u0010\u0019\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b\r\u0010\n\u0012\u0004\b\u0018\u0010\u0010\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000eR*\u0010\u001b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b\u0017\u0010\n\u0012\u0004\b\u001a\u0010\u0010\u001a\u0004\b\b\u0010\f\"\u0004\b\b\u0010\u000eR*\u0010\u001d\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b\u000b\u0010\n\u0012\u0004\b\u001c\u0010\u0010\u001a\u0004\b\r\u0010\f\"\u0004\b\u0012\u0010\u000eR*\u0010%\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b\u001f\u0010 \u0012\u0004\b$\u0010\u0010\u001a\u0004\b!\u0010\"\"\u0004\b\b\u0010#¨\u00060"}, d2 = {"Lcom/sumsub/sentry/q;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "c", "(Ljava/lang/String;)V", "getName$annotations", "()V", "name", "b", "i", "getVersion$annotations", "version", "g", "d", "getRawDescription$annotations", "rawDescription", "getBuild$annotations", "build", "getKernelVersion$annotations", "kernelVersion", "", "f", "Ljava/lang/Boolean;", "k", "()Ljava/lang/Boolean;", "(Ljava/lang/Boolean;)V", "isRooted$annotations", "isRooted", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "operatingSystem", "(Lcom/sumsub/sentry/q;)V", "", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public final class q {
    @NotNull
    public static final b Companion = new b((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final String f32953g = "os";

    /* renamed from: a  reason: collision with root package name */
    private String f32954a;

    /* renamed from: b  reason: collision with root package name */
    private String f32955b;

    /* renamed from: c  reason: collision with root package name */
    private String f32956c;

    /* renamed from: d  reason: collision with root package name */
    private String f32957d;

    /* renamed from: e  reason: collision with root package name */
    private String f32958e;

    /* renamed from: f  reason: collision with root package name */
    private Boolean f32959f;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sentry/OperatingSystem.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sentry/q;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements i0<q> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f32960a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f32961b;

        static {
            a aVar = new a();
            f32960a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sentry.OperatingSystem", aVar, 6);
            pluginGeneratedSerialDescriptor.k(AppMeasurementSdk.ConditionalUserProperty.NAME, true);
            pluginGeneratedSerialDescriptor.k(VersionMatcher.ALTERNATE_VERSION_KEY, true);
            pluginGeneratedSerialDescriptor.k("raw_description", true);
            pluginGeneratedSerialDescriptor.k("build", true);
            pluginGeneratedSerialDescriptor.k("kernel_version", true);
            pluginGeneratedSerialDescriptor.k(c.f32747i, true);
            f32961b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        /* JADX WARNING: Multi-variable type inference failed */
        @org.jetbrains.annotations.NotNull
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.sumsub.sentry.q deserialize(@org.jetbrains.annotations.NotNull yn.e r17) {
            /*
                r16 = this;
                kotlinx.serialization.descriptors.f r0 = r16.getDescriptor()
                r1 = r17
                yn.c r1 = r1.b(r0)
                boolean r2 = r1.o()
                r3 = 5
                r4 = 3
                r5 = 4
                r6 = 2
                r7 = 0
                r8 = 1
                r9 = 0
                if (r2 == 0) goto L_0x003a
                kotlinx.serialization.internal.e2 r2 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r7 = r1.p(r0, r7, r2, r9)
                java.lang.Object r8 = r1.p(r0, r8, r2, r9)
                java.lang.Object r6 = r1.p(r0, r6, r2, r9)
                java.lang.Object r4 = r1.p(r0, r4, r2, r9)
                java.lang.Object r2 = r1.p(r0, r5, r2, r9)
                kotlinx.serialization.internal.i r5 = kotlinx.serialization.internal.i.f43529a
                java.lang.Object r3 = r1.p(r0, r3, r5, r9)
                r5 = 63
                r11 = r6
                r6 = 63
                goto L_0x0094
            L_0x003a:
                r10 = r9
                r11 = r10
                r12 = r11
                r13 = r12
                r14 = r13
                r2 = 0
                r15 = 1
            L_0x0041:
                if (r15 == 0) goto L_0x008e
                int r7 = r1.n(r0)
                switch(r7) {
                    case -1: goto L_0x0089;
                    case 0: goto L_0x007d;
                    case 1: goto L_0x0074;
                    case 2: goto L_0x006b;
                    case 3: goto L_0x0062;
                    case 4: goto L_0x0059;
                    case 5: goto L_0x0050;
                    default: goto L_0x004a;
                }
            L_0x004a:
                wn.r r0 = new wn.r
                r0.<init>((int) r7)
                throw r0
            L_0x0050:
                kotlinx.serialization.internal.i r7 = kotlinx.serialization.internal.i.f43529a
                java.lang.Object r14 = r1.p(r0, r3, r7, r14)
                r2 = r2 | 32
                goto L_0x0087
            L_0x0059:
                kotlinx.serialization.internal.e2 r7 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r13 = r1.p(r0, r5, r7, r13)
                r2 = r2 | 16
                goto L_0x0087
            L_0x0062:
                kotlinx.serialization.internal.e2 r7 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r12 = r1.p(r0, r4, r7, r12)
                r2 = r2 | 8
                goto L_0x0087
            L_0x006b:
                kotlinx.serialization.internal.e2 r7 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r11 = r1.p(r0, r6, r7, r11)
                r2 = r2 | 4
                goto L_0x0087
            L_0x0074:
                kotlinx.serialization.internal.e2 r7 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r10 = r1.p(r0, r8, r7, r10)
                r2 = r2 | 2
                goto L_0x0087
            L_0x007d:
                kotlinx.serialization.internal.e2 r7 = kotlinx.serialization.internal.e2.f43502a
                r3 = 0
                java.lang.Object r9 = r1.p(r0, r3, r7, r9)
                r2 = r2 | 1
                r3 = 5
            L_0x0087:
                r7 = 0
                goto L_0x0041
            L_0x0089:
                r3 = 0
                r3 = 5
                r7 = 0
                r15 = 0
                goto L_0x0041
            L_0x008e:
                r6 = r2
                r7 = r9
                r8 = r10
                r4 = r12
                r2 = r13
                r3 = r14
            L_0x0094:
                r1.c(r0)
                com.sumsub.sentry.q r0 = new com.sumsub.sentry.q
                java.lang.String r7 = (java.lang.String) r7
                java.lang.String r8 = (java.lang.String) r8
                r9 = r11
                java.lang.String r9 = (java.lang.String) r9
                r10 = r4
                java.lang.String r10 = (java.lang.String) r10
                r11 = r2
                java.lang.String r11 = (java.lang.String) r11
                r12 = r3
                java.lang.Boolean r12 = (java.lang.Boolean) r12
                r13 = 0
                r5 = r0
                r5.<init>((int) r6, (java.lang.String) r7, (java.lang.String) r8, (java.lang.String) r9, (java.lang.String) r10, (java.lang.String) r11, (java.lang.Boolean) r12, (kotlinx.serialization.internal.z1) r13)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sentry.q.a.deserialize(yn.e):com.sumsub.sentry.q");
        }

        @NotNull
        public wn.c<?>[] childSerializers() {
            e2 e2Var = e2.f43502a;
            return new wn.c[]{xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(i.f43529a)};
        }

        @NotNull
        public f getDescriptor() {
            return f32961b;
        }

        @NotNull
        public wn.c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }

        /* renamed from: a */
        public void serialize(@NotNull yn.f fVar, @NotNull q qVar) {
            f descriptor = getDescriptor();
            d b10 = fVar.b(descriptor);
            q.a(qVar, b10, descriptor);
            b10.c(descriptor);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001R\u0014\u0010\u0006\u001a\u00020\u00058\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/sumsub/sentry/q$b;", "", "Lwn/c;", "Lcom/sumsub/sentry/q;", "serializer", "", "TYPE", "Ljava/lang/String;", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final wn.c<q> serializer() {
            return a.f32960a;
        }
    }

    public q() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (Boolean) null, 63, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ q(int i10, String str, String str2, String str3, String str4, String str5, Boolean bool, z1 z1Var) {
        if ((i10 & 0) != 0) {
            p1.a(i10, 0, a.f32960a.getDescriptor());
        }
        if ((i10 & 1) == 0) {
            this.f32954a = null;
        } else {
            this.f32954a = str;
        }
        if ((i10 & 2) == 0) {
            this.f32955b = null;
        } else {
            this.f32955b = str2;
        }
        if ((i10 & 4) == 0) {
            this.f32956c = null;
        } else {
            this.f32956c = str3;
        }
        if ((i10 & 8) == 0) {
            this.f32957d = null;
        } else {
            this.f32957d = str4;
        }
        if ((i10 & 16) == 0) {
            this.f32958e = null;
        } else {
            this.f32958e = str5;
        }
        if ((i10 & 32) == 0) {
            this.f32959f = null;
        } else {
            this.f32959f = bool;
        }
    }

    public static final void a(@NotNull q qVar, @NotNull d dVar, @NotNull f fVar) {
        boolean z10 = false;
        if (dVar.z(fVar, 0) || qVar.f32954a != null) {
            dVar.i(fVar, 0, e2.f43502a, qVar.f32954a);
        }
        if (dVar.z(fVar, 1) || qVar.f32955b != null) {
            dVar.i(fVar, 1, e2.f43502a, qVar.f32955b);
        }
        if (dVar.z(fVar, 2) || qVar.f32956c != null) {
            dVar.i(fVar, 2, e2.f43502a, qVar.f32956c);
        }
        if (dVar.z(fVar, 3) || qVar.f32957d != null) {
            dVar.i(fVar, 3, e2.f43502a, qVar.f32957d);
        }
        if (dVar.z(fVar, 4) || qVar.f32958e != null) {
            dVar.i(fVar, 4, e2.f43502a, qVar.f32958e);
        }
        if (dVar.z(fVar, 5) || qVar.f32959f != null) {
            z10 = true;
        }
        if (z10) {
            dVar.i(fVar, 5, i.f43529a, qVar.f32959f);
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
        this.f32958e = str;
    }

    public final void c(String str) {
        this.f32954a = str;
    }

    public final void d(String str) {
        this.f32956c = str;
    }

    public final String e() {
        return this.f32954a;
    }

    public final String g() {
        return this.f32956c;
    }

    public final String i() {
        return this.f32955b;
    }

    public final Boolean k() {
        return this.f32959f;
    }

    public q(String str, String str2, String str3, String str4, String str5, Boolean bool) {
        this.f32954a = str;
        this.f32955b = str2;
        this.f32956c = str3;
        this.f32957d = str4;
        this.f32958e = str5;
        this.f32959f = bool;
    }

    public final String a() {
        return this.f32957d;
    }

    public final String c() {
        return this.f32958e;
    }

    public final void e(String str) {
        this.f32955b = str;
    }

    public final void a(String str) {
        this.f32957d = str;
    }

    public final void a(Boolean bool) {
        this.f32959f = bool;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ q(java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.Boolean r11, int r12, kotlin.jvm.internal.DefaultConstructorMarker r13) {
        /*
            r5 = this;
            r13 = r12 & 1
            r0 = 0
            if (r13 == 0) goto L_0x0007
            r13 = r0
            goto L_0x0008
        L_0x0007:
            r13 = r6
        L_0x0008:
            r6 = r12 & 2
            if (r6 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r7
        L_0x000f:
            r6 = r12 & 4
            if (r6 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r8
        L_0x0016:
            r6 = r12 & 8
            if (r6 == 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r9
        L_0x001d:
            r6 = r12 & 16
            if (r6 == 0) goto L_0x0023
            r4 = r0
            goto L_0x0024
        L_0x0023:
            r4 = r10
        L_0x0024:
            r6 = r12 & 32
            if (r6 == 0) goto L_0x002a
            r12 = r0
            goto L_0x002b
        L_0x002a:
            r12 = r11
        L_0x002b:
            r6 = r5
            r7 = r13
            r8 = r1
            r9 = r2
            r10 = r3
            r11 = r4
            r6.<init>(r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sentry.q.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public q(@NotNull q qVar) {
        this(qVar.f32954a, qVar.f32955b, qVar.f32956c, qVar.f32957d, qVar.f32958e, qVar.f32959f);
    }
}
