package com.sumsub.sns.core.data.model;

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

@Metadata(bv = {}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 32\u00020\u0001:\u0002\b\u0016BU\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010$\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u001e\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b-\u0010.Bi\b\u0017\u0012\u0006\u0010/\u001a\u00020\u000b\u0012\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0019\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u001d\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0001\u0010$\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u001e\u0012\n\b\u0001\u0010(\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010,\u001a\u0004\u0018\u00010\t\u0012\b\u00101\u001a\u0004\u0018\u000100¢\u0006\u0004\b-\u00102J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0015\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u0010\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\u0019\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010\u0010\u0012\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0017\u0010\u0012R\"\u0010\u001d\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010\u0010\u0012\u0004\b\u001c\u0010\u0014\u001a\u0004\b\u001b\u0010\u0012R(\u0010$\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u001e8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010 \u0012\u0004\b#\u0010\u0014\u001a\u0004\b!\u0010\"R\"\u0010(\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b%\u0010\u0010\u0012\u0004\b'\u0010\u0014\u001a\u0004\b&\u0010\u0012R\"\u0010,\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b)\u0010\u0010\u0012\u0004\b+\u0010\u0014\u001a\u0004\b*\u0010\u0012¨\u00064"}, d2 = {"Lcom/sumsub/sns/core/data/model/b;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "getContent$annotations", "()V", "content", "b", "i", "getCreatedAt$annotations", "createdAt", "c", "m", "getSource$annotations", "source", "", "d", "Ljava/util/List;", "o", "()Ljava/util/List;", "getTargets$annotations", "targets", "e", "k", "getLink$annotations", "link", "f", "q", "getTitleKey$annotations", "titleKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public final class b {
    @NotNull
    public static final C0549b Companion = new C0549b((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final String f33745a;

    /* renamed from: b  reason: collision with root package name */
    private final String f33746b;

    /* renamed from: c  reason: collision with root package name */
    private final String f33747c;

    /* renamed from: d  reason: collision with root package name */
    private final List<String> f33748d;

    /* renamed from: e  reason: collision with root package name */
    private final String f33749e;

    /* renamed from: f  reason: collision with root package name */
    private final String f33750f;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/Agreement.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/b;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements i0<b> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f33751a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f33752b;

        static {
            a aVar = new a();
            f33751a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.Agreement", aVar, 6);
            pluginGeneratedSerialDescriptor.k("content", true);
            pluginGeneratedSerialDescriptor.k("createdAt", true);
            pluginGeneratedSerialDescriptor.k("source", true);
            pluginGeneratedSerialDescriptor.k("targets", true);
            pluginGeneratedSerialDescriptor.k("link", true);
            pluginGeneratedSerialDescriptor.k("titleKey", true);
            f33752b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        /* JADX WARNING: Multi-variable type inference failed */
        @org.jetbrains.annotations.NotNull
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.sumsub.sns.core.data.model.b deserialize(@org.jetbrains.annotations.NotNull yn.e r17) {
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
                if (r2 == 0) goto L_0x003d
                kotlinx.serialization.internal.e2 r2 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r7 = r1.p(r0, r7, r2, r9)
                java.lang.Object r8 = r1.p(r0, r8, r2, r9)
                java.lang.Object r6 = r1.p(r0, r6, r2, r9)
                kotlinx.serialization.internal.f r10 = new kotlinx.serialization.internal.f
                r10.<init>(r2)
                java.lang.Object r4 = r1.p(r0, r4, r10, r9)
                java.lang.Object r5 = r1.p(r0, r5, r2, r9)
                java.lang.Object r2 = r1.p(r0, r3, r2, r9)
                r3 = 63
                r12 = r4
                r4 = 63
                goto L_0x009b
            L_0x003d:
                r10 = r9
                r11 = r10
                r12 = r11
                r13 = r12
                r14 = r13
                r2 = 0
                r15 = 1
            L_0x0044:
                if (r15 == 0) goto L_0x0095
                int r7 = r1.n(r0)
                switch(r7) {
                    case -1: goto L_0x0092;
                    case 0: goto L_0x0087;
                    case 1: goto L_0x007c;
                    case 2: goto L_0x0073;
                    case 3: goto L_0x0065;
                    case 4: goto L_0x005c;
                    case 5: goto L_0x0053;
                    default: goto L_0x004d;
                }
            L_0x004d:
                wn.r r0 = new wn.r
                r0.<init>((int) r7)
                throw r0
            L_0x0053:
                kotlinx.serialization.internal.e2 r7 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r14 = r1.p(r0, r3, r7, r14)
                r2 = r2 | 32
                goto L_0x0085
            L_0x005c:
                kotlinx.serialization.internal.e2 r7 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r13 = r1.p(r0, r5, r7, r13)
                r2 = r2 | 16
                goto L_0x0085
            L_0x0065:
                kotlinx.serialization.internal.f r7 = new kotlinx.serialization.internal.f
                kotlinx.serialization.internal.e2 r3 = kotlinx.serialization.internal.e2.f43502a
                r7.<init>(r3)
                java.lang.Object r12 = r1.p(r0, r4, r7, r12)
                r2 = r2 | 8
                goto L_0x0084
            L_0x0073:
                kotlinx.serialization.internal.e2 r3 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r11 = r1.p(r0, r6, r3, r11)
                r2 = r2 | 4
                goto L_0x0084
            L_0x007c:
                kotlinx.serialization.internal.e2 r3 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r10 = r1.p(r0, r8, r3, r10)
                r2 = r2 | 2
            L_0x0084:
                r3 = 5
            L_0x0085:
                r7 = 0
                goto L_0x0044
            L_0x0087:
                kotlinx.serialization.internal.e2 r3 = kotlinx.serialization.internal.e2.f43502a
                r7 = 0
                java.lang.Object r9 = r1.p(r0, r7, r3, r9)
                r2 = r2 | 1
                r3 = 5
                goto L_0x0044
            L_0x0092:
                r7 = 0
                r15 = 0
                goto L_0x0044
            L_0x0095:
                r4 = r2
                r7 = r9
                r8 = r10
                r6 = r11
                r5 = r13
                r2 = r14
            L_0x009b:
                r1.c(r0)
                com.sumsub.sns.core.data.model.b r0 = new com.sumsub.sns.core.data.model.b
                r1 = r7
                java.lang.String r1 = (java.lang.String) r1
                r7 = r8
                java.lang.String r7 = (java.lang.String) r7
                r8 = r6
                java.lang.String r8 = (java.lang.String) r8
                r9 = r12
                java.util.List r9 = (java.util.List) r9
                r10 = r5
                java.lang.String r10 = (java.lang.String) r10
                java.lang.String r2 = (java.lang.String) r2
                r11 = 0
                r3 = r0
                r5 = r1
                r6 = r7
                r7 = r8
                r8 = r9
                r9 = r10
                r10 = r2
                r3.<init>((int) r4, (java.lang.String) r5, (java.lang.String) r6, (java.lang.String) r7, (java.util.List) r8, (java.lang.String) r9, (java.lang.String) r10, (kotlinx.serialization.internal.z1) r11)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.b.a.deserialize(yn.e):com.sumsub.sns.core.data.model.b");
        }

        @NotNull
        public c<?>[] childSerializers() {
            e2 e2Var = e2.f43502a;
            return new c[]{xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(new kotlinx.serialization.internal.f(e2Var)), xn.a.t(e2Var), xn.a.t(e2Var)};
        }

        @NotNull
        public f getDescriptor() {
            return f33752b;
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

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/b$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/b;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.sumsub.sns.core.data.model.b$b  reason: collision with other inner class name */
    public static final class C0549b {
        private C0549b() {
        }

        public /* synthetic */ C0549b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final c<b> serializer() {
            return a.f33751a;
        }
    }

    public b() {
        this((String) null, (String) null, (String) null, (List) null, (String) null, (String) null, 63, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ b(int i10, String str, String str2, String str3, List list, String str4, String str5, z1 z1Var) {
        if ((i10 & 0) != 0) {
            p1.a(i10, 0, a.f33751a.getDescriptor());
        }
        if ((i10 & 1) == 0) {
            this.f33745a = null;
        } else {
            this.f33745a = str;
        }
        if ((i10 & 2) == 0) {
            this.f33746b = null;
        } else {
            this.f33746b = str2;
        }
        if ((i10 & 4) == 0) {
            this.f33747c = "msdk";
        } else {
            this.f33747c = str3;
        }
        if ((i10 & 8) == 0) {
            this.f33748d = null;
        } else {
            this.f33748d = list;
        }
        if ((i10 & 16) == 0) {
            this.f33749e = null;
        } else {
            this.f33749e = str4;
        }
        if ((i10 & 32) == 0) {
            this.f33750f = null;
        } else {
            this.f33750f = str5;
        }
    }

    public static final void a(@NotNull b bVar, @NotNull d dVar, @NotNull f fVar) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15 = false;
        if (!dVar.z(fVar, 0) && bVar.f33745a == null) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            dVar.i(fVar, 0, e2.f43502a, bVar.f33745a);
        }
        if (!dVar.z(fVar, 1) && bVar.f33746b == null) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (z11) {
            dVar.i(fVar, 1, e2.f43502a, bVar.f33746b);
        }
        if (!dVar.z(fVar, 2) && Intrinsics.a(bVar.f33747c, "msdk")) {
            z12 = false;
        } else {
            z12 = true;
        }
        if (z12) {
            dVar.i(fVar, 2, e2.f43502a, bVar.f33747c);
        }
        if (!dVar.z(fVar, 3) && bVar.f33748d == null) {
            z13 = false;
        } else {
            z13 = true;
        }
        if (z13) {
            dVar.i(fVar, 3, new kotlinx.serialization.internal.f(e2.f43502a), bVar.f33748d);
        }
        if (!dVar.z(fVar, 4) && bVar.f33749e == null) {
            z14 = false;
        } else {
            z14 = true;
        }
        if (z14) {
            dVar.i(fVar, 4, e2.f43502a, bVar.f33749e);
        }
        if (dVar.z(fVar, 5) || bVar.f33750f != null) {
            z15 = true;
        }
        if (z15) {
            dVar.i(fVar, 5, e2.f43502a, bVar.f33750f);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.a(this.f33745a, bVar.f33745a) && Intrinsics.a(this.f33746b, bVar.f33746b) && Intrinsics.a(this.f33747c, bVar.f33747c) && Intrinsics.a(this.f33748d, bVar.f33748d) && Intrinsics.a(this.f33749e, bVar.f33749e) && Intrinsics.a(this.f33750f, bVar.f33750f);
    }

    public final String g() {
        return this.f33745a;
    }

    public int hashCode() {
        String str = this.f33745a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f33746b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f33747c;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list = this.f33748d;
        int hashCode4 = (hashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str4 = this.f33749e;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f33750f;
        if (str5 != null) {
            i10 = str5.hashCode();
        }
        return hashCode5 + i10;
    }

    public final String k() {
        return this.f33749e;
    }

    public final String q() {
        return this.f33750f;
    }

    @NotNull
    public String toString() {
        return "Agreement(content=" + this.f33745a + ", createdAt=" + this.f33746b + ", source=" + this.f33747c + ", targets=" + this.f33748d + ", link=" + this.f33749e + ", titleKey=" + this.f33750f + ')';
    }

    public b(String str, String str2, String str3, List<String> list, String str4, String str5) {
        this.f33745a = str;
        this.f33746b = str2;
        this.f33747c = str3;
        this.f33748d = list;
        this.f33749e = str4;
        this.f33750f = str5;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ b(java.lang.String r6, java.lang.String r7, java.lang.String r8, java.util.List r9, java.lang.String r10, java.lang.String r11, int r12, kotlin.jvm.internal.DefaultConstructorMarker r13) {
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
            java.lang.String r8 = "msdk"
        L_0x0015:
            r2 = r8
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
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.b.<init>(java.lang.String, java.lang.String, java.lang.String, java.util.List, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
