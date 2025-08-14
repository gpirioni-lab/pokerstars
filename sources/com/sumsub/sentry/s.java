package com.sumsub.sentry;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.sumsub.sentry.e0;
import com.urbanairship.json.matchers.VersionMatcher;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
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

@Metadata(bv = {}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 .2\u00020\u0001:\u0002\b\rB;\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000e¢\u0006\u0004\b(\u0010)BW\b\u0017\u0012\u0006\u0010*\u001a\u00020\u0015\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0001\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u0010\b\u0001\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000e\u0012\b\u0010,\u001a\u0004\u0018\u00010+¢\u0006\u0004\b(\u0010-J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\u0016\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tJ\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\tJ\t\u0010\b\u001a\u00020\tHÆ\u0003J\t\u0010\r\u001a\u00020\tHÆ\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000eHÆ\u0003JA\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000eHÆ\u0001J\t\u0010\u0014\u001a\u00020\tHÖ\u0001J\t\u0010\u0016\u001a\u00020\u0015HÖ\u0001J\u0013\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003R \u0010\n\u001a\u00020\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u001a\u0012\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR \u0010\u000b\u001a\u00020\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\r\u0010\u001a\u0012\u0004\b \u0010\u001e\u001a\u0004\b\u001f\u0010\u001cR0\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b\u0010\u0010!\u0012\u0004\b%\u0010\u001e\u001a\u0004\b\"\u0010#\"\u0004\b\r\u0010$R0\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000e8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b\u0011\u0010!\u0012\u0004\b'\u0010\u001e\u001a\u0004\b&\u0010#\"\u0004\b\b\u0010$¨\u0006/"}, d2 = {"Lcom/sumsub/sentry/s;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "name", "version", "integration", "b", "", "Lcom/sumsub/sentry/e0;", "c", "d", "packages", "integrations", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "getName$annotations", "()V", "k", "getVersion$annotations", "Ljava/util/List;", "i", "()Ljava/util/List;", "(Ljava/util/List;)V", "getPackages$annotations", "e", "getIntegrations$annotations", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public final class s {
    @NotNull
    public static final b Companion = new b((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f32974a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f32975b;

    /* renamed from: c  reason: collision with root package name */
    private List<e0> f32976c;

    /* renamed from: d  reason: collision with root package name */
    private List<String> f32977d;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sentry/SdkVersion.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sentry/s;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements i0<s> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f32978a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f32979b;

        static {
            a aVar = new a();
            f32978a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sentry.SdkVersion", aVar, 4);
            pluginGeneratedSerialDescriptor.k(AppMeasurementSdk.ConditionalUserProperty.NAME, false);
            pluginGeneratedSerialDescriptor.k(VersionMatcher.ALTERNATE_VERSION_KEY, false);
            pluginGeneratedSerialDescriptor.k("packages", true);
            pluginGeneratedSerialDescriptor.k("integrations", true);
            f32979b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        /* JADX WARNING: Multi-variable type inference failed */
        @org.jetbrains.annotations.NotNull
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.sumsub.sentry.s deserialize(@org.jetbrains.annotations.NotNull yn.e r20) {
            /*
                r19 = this;
                kotlinx.serialization.descriptors.f r0 = r19.getDescriptor()
                r1 = r20
                yn.c r1 = r1.b(r0)
                boolean r2 = r1.o()
                r3 = 3
                r4 = 2
                r5 = 0
                r6 = 0
                r7 = 1
                if (r2 == 0) goto L_0x003a
                java.lang.String r2 = r1.m(r0, r6)
                java.lang.String r6 = r1.m(r0, r7)
                kotlinx.serialization.internal.f r7 = new kotlinx.serialization.internal.f
                com.sumsub.sentry.e0$a r8 = com.sumsub.sentry.e0.a.f32810a
                r7.<init>(r8)
                java.lang.Object r4 = r1.p(r0, r4, r7, r5)
                kotlinx.serialization.internal.f r7 = new kotlinx.serialization.internal.f
                kotlinx.serialization.internal.e2 r8 = kotlinx.serialization.internal.e2.f43502a
                r7.<init>(r8)
                java.lang.Object r3 = r1.p(r0, r3, r7, r5)
                r5 = 15
                r14 = r2
                r15 = r6
                r13 = 15
                goto L_0x0088
            L_0x003a:
                r2 = r5
                r8 = r2
                r9 = r8
                r10 = r9
                r5 = 0
                r11 = 1
            L_0x0040:
                if (r11 == 0) goto L_0x0083
                int r12 = r1.n(r0)
                r13 = -1
                if (r12 == r13) goto L_0x0081
                if (r12 == 0) goto L_0x007a
                if (r12 == r7) goto L_0x0073
                if (r12 == r4) goto L_0x0065
                if (r12 != r3) goto L_0x005f
                kotlinx.serialization.internal.f r12 = new kotlinx.serialization.internal.f
                kotlinx.serialization.internal.e2 r13 = kotlinx.serialization.internal.e2.f43502a
                r12.<init>(r13)
                java.lang.Object r10 = r1.p(r0, r3, r12, r10)
                r5 = r5 | 8
                goto L_0x0040
            L_0x005f:
                wn.r r0 = new wn.r
                r0.<init>((int) r12)
                throw r0
            L_0x0065:
                kotlinx.serialization.internal.f r12 = new kotlinx.serialization.internal.f
                com.sumsub.sentry.e0$a r13 = com.sumsub.sentry.e0.a.f32810a
                r12.<init>(r13)
                java.lang.Object r9 = r1.p(r0, r4, r12, r9)
                r5 = r5 | 4
                goto L_0x0040
            L_0x0073:
                java.lang.String r8 = r1.m(r0, r7)
                r5 = r5 | 2
                goto L_0x0040
            L_0x007a:
                java.lang.String r2 = r1.m(r0, r6)
                r5 = r5 | 1
                goto L_0x0040
            L_0x0081:
                r11 = 0
                goto L_0x0040
            L_0x0083:
                r14 = r2
                r13 = r5
                r15 = r8
                r4 = r9
                r3 = r10
            L_0x0088:
                r1.c(r0)
                com.sumsub.sentry.s r0 = new com.sumsub.sentry.s
                r16 = r4
                java.util.List r16 = (java.util.List) r16
                r17 = r3
                java.util.List r17 = (java.util.List) r17
                r18 = 0
                r12 = r0
                r12.<init>((int) r13, (java.lang.String) r14, (java.lang.String) r15, (java.util.List) r16, (java.util.List) r17, (kotlinx.serialization.internal.z1) r18)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sentry.s.a.deserialize(yn.e):com.sumsub.sentry.s");
        }

        @NotNull
        public c<?>[] childSerializers() {
            e2 e2Var = e2.f43502a;
            return new c[]{e2Var, e2Var, xn.a.t(new kotlinx.serialization.internal.f(e0.a.f32810a)), xn.a.t(new kotlinx.serialization.internal.f(e2Var))};
        }

        @NotNull
        public f getDescriptor() {
            return f32979b;
        }

        @NotNull
        public c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }

        /* renamed from: a */
        public void serialize(@NotNull yn.f fVar, @NotNull s sVar) {
            f descriptor = getDescriptor();
            d b10 = fVar.b(descriptor);
            s.a(sVar, b10, descriptor);
            b10.c(descriptor);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sentry/s$b;", "", "Lwn/c;", "Lcom/sumsub/sentry/s;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final c<s> serializer() {
            return a.f32978a;
        }
    }

    public /* synthetic */ s(int i10, String str, String str2, List list, List list2, z1 z1Var) {
        if (3 != (i10 & 3)) {
            p1.a(i10, 3, a.f32978a.getDescriptor());
        }
        this.f32974a = str;
        this.f32975b = str2;
        if ((i10 & 4) == 0) {
            this.f32976c = null;
        } else {
            this.f32976c = list;
        }
        if ((i10 & 8) == 0) {
            this.f32977d = null;
        } else {
            this.f32977d = list2;
        }
    }

    public static /* synthetic */ s a(s sVar, String str, String str2, List<e0> list, List<String> list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = sVar.f32974a;
        }
        if ((i10 & 2) != 0) {
            str2 = sVar.f32975b;
        }
        if ((i10 & 4) != 0) {
            list = sVar.f32976c;
        }
        if ((i10 & 8) != 0) {
            list2 = sVar.f32977d;
        }
        return sVar.a(str, str2, list, list2);
    }

    public static final void a(@NotNull s sVar, @NotNull d dVar, @NotNull f fVar) {
        boolean z10 = false;
        dVar.y(fVar, 0, sVar.f32974a);
        dVar.y(fVar, 1, sVar.f32975b);
        if (dVar.z(fVar, 2) || sVar.f32976c != null) {
            dVar.i(fVar, 2, new kotlinx.serialization.internal.f(e0.a.f32810a), sVar.f32976c);
        }
        if (dVar.z(fVar, 3) || sVar.f32977d != null) {
            z10 = true;
        }
        if (z10) {
            dVar.i(fVar, 3, new kotlinx.serialization.internal.f(e2.f43502a), sVar.f32977d);
        }
    }

    public static /* synthetic */ void f() {
    }

    public static /* synthetic */ void h() {
    }

    public static /* synthetic */ void j() {
    }

    public static /* synthetic */ void l() {
    }

    @NotNull
    public final s a(@NotNull String str, @NotNull String str2, List<e0> list, List<String> list2) {
        return new s(str, str2, list, list2);
    }

    @NotNull
    public final String a() {
        return this.f32974a;
    }

    @NotNull
    public final String b() {
        return this.f32975b;
    }

    public final void b(List<e0> list) {
        this.f32976c = list;
    }

    public final List<e0> c() {
        return this.f32976c;
    }

    public final List<String> d() {
        return this.f32977d;
    }

    public final List<String> e() {
        return this.f32977d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Intrinsics.a(this.f32974a, sVar.f32974a) && Intrinsics.a(this.f32975b, sVar.f32975b) && Intrinsics.a(this.f32976c, sVar.f32976c) && Intrinsics.a(this.f32977d, sVar.f32977d);
    }

    @NotNull
    public final String g() {
        return this.f32974a;
    }

    public int hashCode() {
        int hashCode = ((this.f32974a.hashCode() * 31) + this.f32975b.hashCode()) * 31;
        List<e0> list = this.f32976c;
        int i10 = 0;
        int hashCode2 = (hashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.f32977d;
        if (list2 != null) {
            i10 = list2.hashCode();
        }
        return hashCode2 + i10;
    }

    public final List<e0> i() {
        return this.f32976c;
    }

    @NotNull
    public final String k() {
        return this.f32975b;
    }

    @NotNull
    public String toString() {
        return "SdkVersion(name=" + this.f32974a + ", version=" + this.f32975b + ", packages=" + this.f32976c + ", integrations=" + this.f32977d + ')';
    }

    public s(@NotNull String str, @NotNull String str2, List<e0> list, List<String> list2) {
        this.f32974a = str;
        this.f32975b = str2;
        this.f32976c = list;
        this.f32977d = list2;
    }

    public final void a(List<String> list) {
        this.f32977d = list;
    }

    public final void a(@NotNull String str, @NotNull String str2) {
        e0 e0Var = new e0(str, str2);
        if (this.f32976c == null) {
            this.f32976c = new ArrayList();
        }
        List<e0> list = this.f32976c;
        if (list != null) {
            list.add(e0Var);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s(String str, String str2, List list, List list2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i10 & 4) != 0 ? null : list, (i10 & 8) != 0 ? null : list2);
    }

    public final void a(@NotNull String str) {
        if (this.f32977d == null) {
            this.f32977d = new ArrayList();
        }
        List<String> list = this.f32977d;
        if (list != null) {
            list.add(str);
        }
    }
}
