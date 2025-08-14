package com.sumsub.sns.core.data.model.remote;

import com.sumsub.sns.core.data.model.remote.e;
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

@Metadata(bv = {}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 ,2\u00020\u0001:\u0002\b\nB7\u0012\u0006\u0010\u000f\u001a\u00020\t\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b&\u0010'BQ\b\u0017\u0012\u0006\u0010(\u001a\u00020\u0014\u0012\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0001\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\b\u0010*\u001a\u0004\u0018\u00010)¢\u0006\u0004\b&\u0010+J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\t\u0010\b\u001a\u00020\tHÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J;\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u000f\u001a\u00020\t2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0001J\t\u0010\u0013\u001a\u00020\tHÖ\u0001J\t\u0010\u0015\u001a\u00020\u0014HÖ\u0001J\u0013\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003R \u0010\u000f\u001a\u00020\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u0019\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001bR\"\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u0019\u0012\u0004\b\u001f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001bR\"\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010\u0019\u0012\u0004\b!\u0010\u001d\u001a\u0004\b \u0010\u001bR&\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u000e\u0010\"\u0012\u0004\b%\u0010\u001d\u001a\u0004\b#\u0010$¨\u0006-"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/d;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "b", "c", "", "Lcom/sumsub/sns/core/data/model/remote/e;", "d", "id", "email", "phone", "metadata", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "getId$annotations", "()V", "e", "getEmail$annotations", "k", "getPhone$annotations", "Ljava/util/List;", "i", "()Ljava/util/List;", "getMetadata$annotations", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public final class d {
    @NotNull
    public static final b Companion = new b((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f33916a;

    /* renamed from: b  reason: collision with root package name */
    private final String f33917b;

    /* renamed from: c  reason: collision with root package name */
    private final String f33918c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final List<e> f33919d;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/remote/Metadata.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/remote/d;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements i0<d> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f33920a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f33921b;

        static {
            a aVar = new a();
            f33920a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.remote.Metadata", aVar, 4);
            pluginGeneratedSerialDescriptor.k(TtmlNode.ATTR_ID, false);
            pluginGeneratedSerialDescriptor.k("email", true);
            pluginGeneratedSerialDescriptor.k("phone", true);
            pluginGeneratedSerialDescriptor.k(TtmlNode.TAG_METADATA, true);
            f33921b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        /* JADX WARNING: Multi-variable type inference failed */
        @org.jetbrains.annotations.NotNull
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.sumsub.sns.core.data.model.remote.d deserialize(@org.jetbrains.annotations.NotNull yn.e r20) {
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
                if (r2 == 0) goto L_0x0034
                java.lang.String r2 = r1.m(r0, r6)
                kotlinx.serialization.internal.e2 r6 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r7 = r1.p(r0, r7, r6, r5)
                java.lang.Object r4 = r1.p(r0, r4, r6, r5)
                kotlinx.serialization.internal.f r6 = new kotlinx.serialization.internal.f
                com.sumsub.sns.core.data.model.remote.e$a r8 = com.sumsub.sns.core.data.model.remote.e.a.f33924a
                r6.<init>(r8)
                java.lang.Object r3 = r1.z(r0, r3, r6, r5)
                r5 = 15
                r14 = r2
                r13 = 15
                goto L_0x007f
            L_0x0034:
                r2 = r5
                r8 = r2
                r9 = r8
                r10 = r9
                r5 = 0
                r11 = 1
            L_0x003a:
                if (r11 == 0) goto L_0x007a
                int r12 = r1.n(r0)
                r13 = -1
                if (r12 == r13) goto L_0x0078
                if (r12 == 0) goto L_0x0071
                if (r12 == r7) goto L_0x0068
                if (r12 == r4) goto L_0x005f
                if (r12 != r3) goto L_0x0059
                kotlinx.serialization.internal.f r12 = new kotlinx.serialization.internal.f
                com.sumsub.sns.core.data.model.remote.e$a r13 = com.sumsub.sns.core.data.model.remote.e.a.f33924a
                r12.<init>(r13)
                java.lang.Object r10 = r1.z(r0, r3, r12, r10)
                r5 = r5 | 8
                goto L_0x003a
            L_0x0059:
                wn.r r0 = new wn.r
                r0.<init>((int) r12)
                throw r0
            L_0x005f:
                kotlinx.serialization.internal.e2 r12 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r9 = r1.p(r0, r4, r12, r9)
                r5 = r5 | 4
                goto L_0x003a
            L_0x0068:
                kotlinx.serialization.internal.e2 r12 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r8 = r1.p(r0, r7, r12, r8)
                r5 = r5 | 2
                goto L_0x003a
            L_0x0071:
                java.lang.String r2 = r1.m(r0, r6)
                r5 = r5 | 1
                goto L_0x003a
            L_0x0078:
                r11 = 0
                goto L_0x003a
            L_0x007a:
                r14 = r2
                r13 = r5
                r7 = r8
                r4 = r9
                r3 = r10
            L_0x007f:
                r1.c(r0)
                com.sumsub.sns.core.data.model.remote.d r0 = new com.sumsub.sns.core.data.model.remote.d
                r15 = r7
                java.lang.String r15 = (java.lang.String) r15
                r16 = r4
                java.lang.String r16 = (java.lang.String) r16
                r17 = r3
                java.util.List r17 = (java.util.List) r17
                r18 = 0
                r12 = r0
                r12.<init>((int) r13, (java.lang.String) r14, (java.lang.String) r15, (java.lang.String) r16, (java.util.List) r17, (kotlinx.serialization.internal.z1) r18)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.remote.d.a.deserialize(yn.e):com.sumsub.sns.core.data.model.remote.d");
        }

        @NotNull
        public c<?>[] childSerializers() {
            e2 e2Var = e2.f43502a;
            return new c[]{e2Var, xn.a.t(e2Var), xn.a.t(e2Var), new kotlinx.serialization.internal.f(e.a.f33924a)};
        }

        @NotNull
        public f getDescriptor() {
            return f33921b;
        }

        @NotNull
        public c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }

        /* renamed from: a */
        public void serialize(@NotNull yn.f fVar, @NotNull d dVar) {
            f descriptor = getDescriptor();
            yn.d b10 = fVar.b(descriptor);
            d.a(dVar, b10, descriptor);
            b10.c(descriptor);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/d$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/remote/d;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final c<d> serializer() {
            return a.f33920a;
        }
    }

    public /* synthetic */ d(int i10, String str, String str2, String str3, List list, z1 z1Var) {
        if (1 != (i10 & 1)) {
            p1.a(i10, 1, a.f33920a.getDescriptor());
        }
        this.f33916a = str;
        if ((i10 & 2) == 0) {
            this.f33917b = null;
        } else {
            this.f33917b = str2;
        }
        if ((i10 & 4) == 0) {
            this.f33918c = null;
        } else {
            this.f33918c = str3;
        }
        if ((i10 & 8) == 0) {
            this.f33919d = r.j();
        } else {
            this.f33919d = list;
        }
    }

    public static /* synthetic */ d a(d dVar, String str, String str2, String str3, List<e> list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = dVar.f33916a;
        }
        if ((i10 & 2) != 0) {
            str2 = dVar.f33917b;
        }
        if ((i10 & 4) != 0) {
            str3 = dVar.f33918c;
        }
        if ((i10 & 8) != 0) {
            list = dVar.f33919d;
        }
        return dVar.a(str, str2, str3, list);
    }

    public static final void a(@NotNull d dVar, @NotNull yn.d dVar2, @NotNull f fVar) {
        boolean z10;
        boolean z11;
        boolean z12 = false;
        dVar2.y(fVar, 0, dVar.f33916a);
        if (!dVar2.z(fVar, 1) && dVar.f33917b == null) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            dVar2.i(fVar, 1, e2.f43502a, dVar.f33917b);
        }
        if (!dVar2.z(fVar, 2) && dVar.f33918c == null) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (z11) {
            dVar2.i(fVar, 2, e2.f43502a, dVar.f33918c);
        }
        if (dVar2.z(fVar, 3) || !Intrinsics.a(dVar.f33919d, r.j())) {
            z12 = true;
        }
        if (z12) {
            dVar2.e(fVar, 3, new kotlinx.serialization.internal.f(e.a.f33924a), dVar.f33919d);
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
    public final d a(@NotNull String str, String str2, String str3, @NotNull List<e> list) {
        return new d(str, str2, str3, list);
    }

    @NotNull
    public final String a() {
        return this.f33916a;
    }

    public final String b() {
        return this.f33917b;
    }

    public final String c() {
        return this.f33918c;
    }

    @NotNull
    public final List<e> d() {
        return this.f33919d;
    }

    public final String e() {
        return this.f33917b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.a(this.f33916a, dVar.f33916a) && Intrinsics.a(this.f33917b, dVar.f33917b) && Intrinsics.a(this.f33918c, dVar.f33918c) && Intrinsics.a(this.f33919d, dVar.f33919d);
    }

    @NotNull
    public final String g() {
        return this.f33916a;
    }

    public int hashCode() {
        int hashCode = this.f33916a.hashCode() * 31;
        String str = this.f33917b;
        int i10 = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f33918c;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return ((hashCode2 + i10) * 31) + this.f33919d.hashCode();
    }

    @NotNull
    public final List<e> i() {
        return this.f33919d;
    }

    public final String k() {
        return this.f33918c;
    }

    @NotNull
    public String toString() {
        return "Metadata(id=" + this.f33916a + ", email=" + this.f33917b + ", phone=" + this.f33918c + ", metadata=" + this.f33919d + ')';
    }

    public d(@NotNull String str, String str2, String str3, @NotNull List<e> list) {
        this.f33916a = str;
        this.f33917b = str2;
        this.f33918c = str3;
        this.f33919d = list;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(String str, String str2, String str3, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? r.j() : list);
    }
}
