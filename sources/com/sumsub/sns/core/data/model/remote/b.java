package com.sumsub.sns.core.data.model.remote;

import com.urbanairship.util.Attributes;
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

@Metadata(bv = {}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 +2\u00020\u0001:\u0002\b\nB-\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\u0006\u0010\u000f\u001a\u00020\t\u0012\u0006\u0010\u0010\u001a\u00020\t\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\f¢\u0006\u0004\b%\u0010&BQ\b\u0017\u0012\u0006\u0010'\u001a\u00020\u0013\u0012\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0001\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\f\u0012\b\u0010)\u001a\u0004\u0018\u00010(¢\u0006\u0004\b%\u0010*J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\t\u0010\b\u001a\u00020\tHÆ\u0003J\t\u0010\n\u001a\u00020\tHÆ\u0003J\t\u0010\u000b\u001a\u00020\tHÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\fHÆ\u0003J7\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\u0010\u001a\u00020\t2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\fHÆ\u0001J\t\u0010\u0012\u001a\u00020\tHÖ\u0001J\t\u0010\u0014\u001a\u00020\u0013HÖ\u0001J\u0013\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003R \u0010\u000e\u001a\u00020\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u0018\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001aR \u0010\u000f\u001a\u00020\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u0018\u0012\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001d\u0010\u001aR \u0010\u0010\u001a\u00020\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010\u0018\u0012\u0004\b \u0010\u001c\u001a\u0004\b\u001f\u0010\u001aR&\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\f8\u0006X\u0004¢\u0006\u0012\n\u0004\b\r\u0010!\u0012\u0004\b$\u0010\u001c\u001a\u0004\b\"\u0010#¨\u0006,"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/b;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "b", "c", "", "d", "imageId", "country", "idDocType", "data", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "k", "()Ljava/lang/String;", "getImageId$annotations", "()V", "e", "getCountry$annotations", "i", "getIdDocType$annotations", "Ljava/util/List;", "g", "()Ljava/util/List;", "getData$annotations", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public final class b {
    @NotNull
    public static final C0555b Companion = new C0555b((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f33906a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f33907b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f33908c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final List<String> f33909d;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/remote/MRTDData.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/remote/b;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements i0<b> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f33910a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f33911b;

        static {
            a aVar = new a();
            f33910a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.remote.MRTDData", aVar, 4);
            pluginGeneratedSerialDescriptor.k("imageId", false);
            pluginGeneratedSerialDescriptor.k(Attributes.COUNTRY, false);
            pluginGeneratedSerialDescriptor.k("idDocType", false);
            pluginGeneratedSerialDescriptor.k("data", false);
            f33911b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        /* JADX WARNING: Multi-variable type inference failed */
        @org.jetbrains.annotations.NotNull
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.sumsub.sns.core.data.model.remote.b deserialize(@org.jetbrains.annotations.NotNull yn.e r20) {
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
                if (r2 == 0) goto L_0x0035
                java.lang.String r2 = r1.m(r0, r6)
                java.lang.String r6 = r1.m(r0, r7)
                java.lang.String r4 = r1.m(r0, r4)
                kotlinx.serialization.internal.f r7 = new kotlinx.serialization.internal.f
                kotlinx.serialization.internal.e2 r8 = kotlinx.serialization.internal.e2.f43502a
                r7.<init>(r8)
                java.lang.Object r3 = r1.z(r0, r3, r7, r5)
                r5 = 15
                r14 = r2
                r16 = r4
                r15 = r6
                r13 = 15
                goto L_0x007d
            L_0x0035:
                r2 = r5
                r8 = r2
                r9 = r8
                r10 = r9
                r5 = 0
                r11 = 1
            L_0x003b:
                if (r11 == 0) goto L_0x0077
                int r12 = r1.n(r0)
                r13 = -1
                if (r12 == r13) goto L_0x0075
                if (r12 == 0) goto L_0x006e
                if (r12 == r7) goto L_0x0067
                if (r12 == r4) goto L_0x0060
                if (r12 != r3) goto L_0x005a
                kotlinx.serialization.internal.f r12 = new kotlinx.serialization.internal.f
                kotlinx.serialization.internal.e2 r13 = kotlinx.serialization.internal.e2.f43502a
                r12.<init>(r13)
                java.lang.Object r10 = r1.z(r0, r3, r12, r10)
                r5 = r5 | 8
                goto L_0x003b
            L_0x005a:
                wn.r r0 = new wn.r
                r0.<init>((int) r12)
                throw r0
            L_0x0060:
                java.lang.String r9 = r1.m(r0, r4)
                r5 = r5 | 4
                goto L_0x003b
            L_0x0067:
                java.lang.String r8 = r1.m(r0, r7)
                r5 = r5 | 2
                goto L_0x003b
            L_0x006e:
                java.lang.String r2 = r1.m(r0, r6)
                r5 = r5 | 1
                goto L_0x003b
            L_0x0075:
                r11 = 0
                goto L_0x003b
            L_0x0077:
                r14 = r2
                r13 = r5
                r15 = r8
                r16 = r9
                r3 = r10
            L_0x007d:
                r1.c(r0)
                com.sumsub.sns.core.data.model.remote.b r0 = new com.sumsub.sns.core.data.model.remote.b
                r17 = r3
                java.util.List r17 = (java.util.List) r17
                r18 = 0
                r12 = r0
                r12.<init>(r13, r14, r15, r16, r17, r18)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.remote.b.a.deserialize(yn.e):com.sumsub.sns.core.data.model.remote.b");
        }

        @NotNull
        public c<?>[] childSerializers() {
            e2 e2Var = e2.f43502a;
            return new c[]{e2Var, e2Var, e2Var, new kotlinx.serialization.internal.f(e2Var)};
        }

        @NotNull
        public f getDescriptor() {
            return f33911b;
        }

        @NotNull
        public c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }

        /* renamed from: a */
        public void serialize(@NotNull yn.f fVar, @NotNull b bVar) {
            f descriptor = getDescriptor();
            d b10 = fVar.b(descriptor);
            b.a(bVar, b10, descriptor);
            b10.c(descriptor);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/b$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/remote/b;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.sumsub.sns.core.data.model.remote.b$b  reason: collision with other inner class name */
    public static final class C0555b {
        private C0555b() {
        }

        public /* synthetic */ C0555b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final c<b> serializer() {
            return a.f33910a;
        }
    }

    public /* synthetic */ b(int i10, String str, String str2, String str3, List list, z1 z1Var) {
        if (15 != (i10 & 15)) {
            p1.a(i10, 15, a.f33910a.getDescriptor());
        }
        this.f33906a = str;
        this.f33907b = str2;
        this.f33908c = str3;
        this.f33909d = list;
    }

    public static /* synthetic */ b a(b bVar, String str, String str2, String str3, List<String> list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = bVar.f33906a;
        }
        if ((i10 & 2) != 0) {
            str2 = bVar.f33907b;
        }
        if ((i10 & 4) != 0) {
            str3 = bVar.f33908c;
        }
        if ((i10 & 8) != 0) {
            list = bVar.f33909d;
        }
        return bVar.a(str, str2, str3, list);
    }

    public static final void a(@NotNull b bVar, @NotNull d dVar, @NotNull f fVar) {
        dVar.y(fVar, 0, bVar.f33906a);
        dVar.y(fVar, 1, bVar.f33907b);
        dVar.y(fVar, 2, bVar.f33908c);
        dVar.e(fVar, 3, new kotlinx.serialization.internal.f(e2.f43502a), bVar.f33909d);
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
    public final b a(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull List<String> list) {
        return new b(str, str2, str3, list);
    }

    @NotNull
    public final String a() {
        return this.f33906a;
    }

    @NotNull
    public final String b() {
        return this.f33907b;
    }

    @NotNull
    public final String c() {
        return this.f33908c;
    }

    @NotNull
    public final List<String> d() {
        return this.f33909d;
    }

    @NotNull
    public final String e() {
        return this.f33907b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.a(this.f33906a, bVar.f33906a) && Intrinsics.a(this.f33907b, bVar.f33907b) && Intrinsics.a(this.f33908c, bVar.f33908c) && Intrinsics.a(this.f33909d, bVar.f33909d);
    }

    @NotNull
    public final List<String> g() {
        return this.f33909d;
    }

    public int hashCode() {
        return (((((this.f33906a.hashCode() * 31) + this.f33907b.hashCode()) * 31) + this.f33908c.hashCode()) * 31) + this.f33909d.hashCode();
    }

    @NotNull
    public final String i() {
        return this.f33908c;
    }

    @NotNull
    public final String k() {
        return this.f33906a;
    }

    @NotNull
    public String toString() {
        return "MRTDData(imageId=" + this.f33906a + ", country=" + this.f33907b + ", idDocType=" + this.f33908c + ", data=" + this.f33909d + ')';
    }

    public b(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull List<String> list) {
        this.f33906a = str;
        this.f33907b = str2;
        this.f33908c = str3;
        this.f33909d = list;
    }
}
