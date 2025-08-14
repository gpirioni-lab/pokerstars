package com.sumsub.sentry;

import com.urbanairship.util.Attributes;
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

@Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \"2\u00020\u0001:\u0002\b\u000fB7\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u001b\u0010\u001cBK\b\u0017\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0013\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0016\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u001a\u001a\u0004\u0018\u00010\t\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b\u001b\u0010!J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001R\"\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\n\u0012\u0004\b\f\u0010\r\u001a\u0004\b\b\u0010\u000bR*\u0010\u0013\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b\u000f\u0010\n\u0012\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\b\u0010\u0011R\"\u0010\u0016\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\n\u0012\u0004\b\u0015\u0010\r\u001a\u0004\b\u0014\u0010\u000bR\"\u0010\u001a\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0017\u0010\n\u0012\u0004\b\u0019\u0010\r\u001a\u0004\b\u0018\u0010\u000b¨\u0006#"}, d2 = {"Lcom/sumsub/sentry/q0;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "Ljava/lang/String;", "()Ljava/lang/String;", "getEmail$annotations", "()V", "email", "b", "c", "(Ljava/lang/String;)V", "getId$annotations", "id", "g", "getUsername$annotations", "username", "d", "e", "getIpAddress$annotations", "ipAddress", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public final class q0 {
    @NotNull
    public static final b Companion = new b((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final String f32962a;

    /* renamed from: b  reason: collision with root package name */
    private String f32963b;

    /* renamed from: c  reason: collision with root package name */
    private final String f32964c;

    /* renamed from: d  reason: collision with root package name */
    private final String f32965d;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sentry/User.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sentry/q0;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements i0<q0> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f32966a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f32967b;

        static {
            a aVar = new a();
            f32966a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sentry.User", aVar, 4);
            pluginGeneratedSerialDescriptor.k("email", true);
            pluginGeneratedSerialDescriptor.k(TtmlNode.ATTR_ID, true);
            pluginGeneratedSerialDescriptor.k(Attributes.USERNAME, true);
            pluginGeneratedSerialDescriptor.k("ip_address", true);
            f32967b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        /* JADX WARNING: Multi-variable type inference failed */
        @org.jetbrains.annotations.NotNull
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.sumsub.sentry.q0 deserialize(@org.jetbrains.annotations.NotNull yn.e r14) {
            /*
                r13 = this;
                kotlinx.serialization.descriptors.f r0 = r13.getDescriptor()
                yn.c r14 = r14.b(r0)
                boolean r1 = r14.o()
                r2 = 3
                r3 = 2
                r4 = 0
                r5 = 0
                r6 = 1
                if (r1 == 0) goto L_0x002b
                kotlinx.serialization.internal.e2 r1 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r5 = r14.p(r0, r5, r1, r4)
                java.lang.Object r6 = r14.p(r0, r6, r1, r4)
                java.lang.Object r3 = r14.p(r0, r3, r1, r4)
                java.lang.Object r1 = r14.p(r0, r2, r1, r4)
                r2 = 15
                r8 = r3
                r3 = 15
                goto L_0x0071
            L_0x002b:
                r7 = r4
                r8 = r7
                r9 = r8
                r1 = 0
                r10 = 1
            L_0x0030:
                if (r10 == 0) goto L_0x006d
                int r11 = r14.n(r0)
                r12 = -1
                if (r11 == r12) goto L_0x006b
                if (r11 == 0) goto L_0x0062
                if (r11 == r6) goto L_0x0059
                if (r11 == r3) goto L_0x0050
                if (r11 != r2) goto L_0x004a
                kotlinx.serialization.internal.e2 r11 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r9 = r14.p(r0, r2, r11, r9)
                r1 = r1 | 8
                goto L_0x0030
            L_0x004a:
                wn.r r14 = new wn.r
                r14.<init>((int) r11)
                throw r14
            L_0x0050:
                kotlinx.serialization.internal.e2 r11 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r8 = r14.p(r0, r3, r11, r8)
                r1 = r1 | 4
                goto L_0x0030
            L_0x0059:
                kotlinx.serialization.internal.e2 r11 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r7 = r14.p(r0, r6, r11, r7)
                r1 = r1 | 2
                goto L_0x0030
            L_0x0062:
                kotlinx.serialization.internal.e2 r11 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r4 = r14.p(r0, r5, r11, r4)
                r1 = r1 | 1
                goto L_0x0030
            L_0x006b:
                r10 = 0
                goto L_0x0030
            L_0x006d:
                r3 = r1
                r5 = r4
                r6 = r7
                r1 = r9
            L_0x0071:
                r14.c(r0)
                com.sumsub.sentry.q0 r14 = new com.sumsub.sentry.q0
                r4 = r5
                java.lang.String r4 = (java.lang.String) r4
                r5 = r6
                java.lang.String r5 = (java.lang.String) r5
                r6 = r8
                java.lang.String r6 = (java.lang.String) r6
                r7 = r1
                java.lang.String r7 = (java.lang.String) r7
                r8 = 0
                r2 = r14
                r2.<init>((int) r3, (java.lang.String) r4, (java.lang.String) r5, (java.lang.String) r6, (java.lang.String) r7, (kotlinx.serialization.internal.z1) r8)
                return r14
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sentry.q0.a.deserialize(yn.e):com.sumsub.sentry.q0");
        }

        @NotNull
        public c<?>[] childSerializers() {
            e2 e2Var = e2.f43502a;
            return new c[]{xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var)};
        }

        @NotNull
        public f getDescriptor() {
            return f32967b;
        }

        @NotNull
        public c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }

        /* renamed from: a */
        public void serialize(@NotNull yn.f fVar, @NotNull q0 q0Var) {
            f descriptor = getDescriptor();
            d b10 = fVar.b(descriptor);
            q0.a(q0Var, b10, descriptor);
            b10.c(descriptor);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sentry/q0$b;", "", "Lwn/c;", "Lcom/sumsub/sentry/q0;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final c<q0> serializer() {
            return a.f32966a;
        }
    }

    public q0() {
        this((String) null, (String) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ q0(int i10, String str, String str2, String str3, String str4, z1 z1Var) {
        if ((i10 & 0) != 0) {
            p1.a(i10, 0, a.f32966a.getDescriptor());
        }
        if ((i10 & 1) == 0) {
            this.f32962a = null;
        } else {
            this.f32962a = str;
        }
        if ((i10 & 2) == 0) {
            this.f32963b = null;
        } else {
            this.f32963b = str2;
        }
        if ((i10 & 4) == 0) {
            this.f32964c = null;
        } else {
            this.f32964c = str3;
        }
        if ((i10 & 8) == 0) {
            this.f32965d = null;
        } else {
            this.f32965d = str4;
        }
    }

    public static final void a(@NotNull q0 q0Var, @NotNull d dVar, @NotNull f fVar) {
        boolean z10 = false;
        if (dVar.z(fVar, 0) || q0Var.f32962a != null) {
            dVar.i(fVar, 0, e2.f43502a, q0Var.f32962a);
        }
        if (dVar.z(fVar, 1) || q0Var.f32963b != null) {
            dVar.i(fVar, 1, e2.f43502a, q0Var.f32963b);
        }
        if (dVar.z(fVar, 2) || q0Var.f32964c != null) {
            dVar.i(fVar, 2, e2.f43502a, q0Var.f32964c);
        }
        if (dVar.z(fVar, 3) || q0Var.f32965d != null) {
            z10 = true;
        }
        if (z10) {
            dVar.i(fVar, 3, e2.f43502a, q0Var.f32965d);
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

    public final String c() {
        return this.f32963b;
    }

    public final String e() {
        return this.f32965d;
    }

    public final String g() {
        return this.f32964c;
    }

    public q0(String str, String str2, String str3, String str4) {
        this.f32962a = str;
        this.f32963b = str2;
        this.f32964c = str3;
        this.f32965d = str4;
    }

    public final String a() {
        return this.f32962a;
    }

    public final void a(String str) {
        this.f32963b = str;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q0(String str, String str2, String str3, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4);
    }
}
