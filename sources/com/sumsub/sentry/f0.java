package com.sumsub.sentry;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.urbanairship.json.matchers.VersionMatcher;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.internal.i0;
import kotlinx.serialization.internal.p1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import wn.c;
import wn.j;
import yn.d;

@Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \u001f2\u00020\u0001:\u0002\b\u000fB+\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0016\u0010\u0017B\u0011\b\u0010\u0012\u0006\u0010\u0018\u001a\u00020\u0000¢\u0006\u0004\b\u0016\u0010\u0019B?\b\u0017\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u0016\u0010\u001eJ!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001R\"\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\n\u0012\u0004\b\f\u0010\r\u001a\u0004\b\b\u0010\u000bR\"\u0010\u0012\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010\n\u0012\u0004\b\u0011\u0010\r\u001a\u0004\b\u0010\u0010\u000bR\"\u0010\u0015\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\n\u0012\u0004\b\u0014\u0010\r\u001a\u0004\b\u0013\u0010\u000b¨\u0006 "}, d2 = {"Lcom/sumsub/sentry/f0;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "Ljava/lang/String;", "()Ljava/lang/String;", "getName$annotations", "()V", "name", "b", "e", "getVersion$annotations", "version", "c", "getRawDescription$annotations", "rawDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "sentryRuntime", "(Lcom/sumsub/sentry/f0;)V", "", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public final class f0 {
    @NotNull
    public static final b Companion = new b((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final String f32824d = "runtime";

    /* renamed from: a  reason: collision with root package name */
    private final String f32825a;

    /* renamed from: b  reason: collision with root package name */
    private final String f32826b;

    /* renamed from: c  reason: collision with root package name */
    private final String f32827c;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sentry/SentryRuntime.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sentry/f0;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements i0<f0> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f32828a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f32829b;

        static {
            a aVar = new a();
            f32828a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sentry.SentryRuntime", aVar, 3);
            pluginGeneratedSerialDescriptor.k(AppMeasurementSdk.ConditionalUserProperty.NAME, true);
            pluginGeneratedSerialDescriptor.k(VersionMatcher.ALTERNATE_VERSION_KEY, true);
            pluginGeneratedSerialDescriptor.k("raw_description", true);
            f32829b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        /* JADX WARNING: Multi-variable type inference failed */
        @org.jetbrains.annotations.NotNull
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.sumsub.sentry.f0 deserialize(@org.jetbrains.annotations.NotNull yn.e r12) {
            /*
                r11 = this;
                kotlinx.serialization.descriptors.f r0 = r11.getDescriptor()
                yn.c r12 = r12.b(r0)
                boolean r1 = r12.o()
                r2 = 0
                r3 = 2
                r4 = 0
                r5 = 1
                if (r1 == 0) goto L_0x0023
                kotlinx.serialization.internal.e2 r1 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r4 = r12.p(r0, r4, r1, r2)
                java.lang.Object r5 = r12.p(r0, r5, r1, r2)
                java.lang.Object r1 = r12.p(r0, r3, r1, r2)
                r2 = 7
                r3 = 7
                goto L_0x005e
            L_0x0023:
                r1 = r2
                r6 = r1
                r7 = r6
                r2 = 0
                r8 = 1
            L_0x0028:
                if (r8 == 0) goto L_0x005a
                int r9 = r12.n(r0)
                r10 = -1
                if (r9 == r10) goto L_0x0058
                if (r9 == 0) goto L_0x004f
                if (r9 == r5) goto L_0x0046
                if (r9 != r3) goto L_0x0040
                kotlinx.serialization.internal.e2 r9 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r7 = r12.p(r0, r3, r9, r7)
                r2 = r2 | 4
                goto L_0x0028
            L_0x0040:
                wn.r r12 = new wn.r
                r12.<init>((int) r9)
                throw r12
            L_0x0046:
                kotlinx.serialization.internal.e2 r9 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r6 = r12.p(r0, r5, r9, r6)
                r2 = r2 | 2
                goto L_0x0028
            L_0x004f:
                kotlinx.serialization.internal.e2 r9 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r1 = r12.p(r0, r4, r9, r1)
                r2 = r2 | 1
                goto L_0x0028
            L_0x0058:
                r8 = 0
                goto L_0x0028
            L_0x005a:
                r4 = r1
                r3 = r2
                r5 = r6
                r1 = r7
            L_0x005e:
                r12.c(r0)
                com.sumsub.sentry.f0 r12 = new com.sumsub.sentry.f0
                java.lang.String r4 = (java.lang.String) r4
                java.lang.String r5 = (java.lang.String) r5
                r6 = r1
                java.lang.String r6 = (java.lang.String) r6
                r7 = 0
                r2 = r12
                r2.<init>((int) r3, (java.lang.String) r4, (java.lang.String) r5, (java.lang.String) r6, (kotlinx.serialization.internal.z1) r7)
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sentry.f0.a.deserialize(yn.e):com.sumsub.sentry.f0");
        }

        @NotNull
        public c<?>[] childSerializers() {
            e2 e2Var = e2.f43502a;
            return new c[]{xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var)};
        }

        @NotNull
        public f getDescriptor() {
            return f32829b;
        }

        @NotNull
        public c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }

        /* renamed from: a */
        public void serialize(@NotNull yn.f fVar, @NotNull f0 f0Var) {
            f descriptor = getDescriptor();
            d b10 = fVar.b(descriptor);
            f0.a(f0Var, b10, descriptor);
            b10.c(descriptor);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001R\u0014\u0010\u0006\u001a\u00020\u00058\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/sumsub/sentry/f0$b;", "", "Lwn/c;", "Lcom/sumsub/sentry/f0;", "serializer", "", "TYPE", "Ljava/lang/String;", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final c<f0> serializer() {
            return a.f32828a;
        }
    }

    public f0() {
        this((String) null, (String) null, (String) null, 7, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ f0(int i10, String str, String str2, String str3, z1 z1Var) {
        if ((i10 & 0) != 0) {
            p1.a(i10, 0, a.f32828a.getDescriptor());
        }
        if ((i10 & 1) == 0) {
            this.f32825a = null;
        } else {
            this.f32825a = str;
        }
        if ((i10 & 2) == 0) {
            this.f32826b = null;
        } else {
            this.f32826b = str2;
        }
        if ((i10 & 4) == 0) {
            this.f32827c = null;
        } else {
            this.f32827c = str3;
        }
    }

    public static final void a(@NotNull f0 f0Var, @NotNull d dVar, @NotNull f fVar) {
        boolean z10 = false;
        if (dVar.z(fVar, 0) || f0Var.f32825a != null) {
            dVar.i(fVar, 0, e2.f43502a, f0Var.f32825a);
        }
        if (dVar.z(fVar, 1) || f0Var.f32826b != null) {
            dVar.i(fVar, 1, e2.f43502a, f0Var.f32826b);
        }
        if (dVar.z(fVar, 2) || f0Var.f32827c != null) {
            z10 = true;
        }
        if (z10) {
            dVar.i(fVar, 2, e2.f43502a, f0Var.f32827c);
        }
    }

    public static /* synthetic */ void b() {
    }

    public static /* synthetic */ void d() {
    }

    public static /* synthetic */ void f() {
    }

    public final String c() {
        return this.f32827c;
    }

    public final String e() {
        return this.f32826b;
    }

    public f0(String str, String str2, String str3) {
        this.f32825a = str;
        this.f32826b = str2;
        this.f32827c = str3;
    }

    public final String a() {
        return this.f32825a;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f0(String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3);
    }

    public f0(@NotNull f0 f0Var) {
        this(f0Var.f32825a, f0Var.f32826b, f0Var.f32827c);
    }
}
