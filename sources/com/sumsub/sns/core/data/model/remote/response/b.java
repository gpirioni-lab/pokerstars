package com.sumsub.sns.core.data.model.remote.response;

import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.internal.i0;
import kotlinx.serialization.internal.p1;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import wn.c;
import wn.j;
import yn.d;

@Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 /2\u00020\u0001:\u0002\b\u000bBC\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b)\u0010*BW\b\u0017\u0012\u0006\u0010+\u001a\u00020\n\u0012\n\b\u0001\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\n\u0012\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0013\u001a\u0004\u0018\u00010\n\u0012\n\b\u0001\u0010\u0014\u001a\u0004\u0018\u00010\t\u0012\b\u0010-\u001a\u0004\u0018\u00010,¢\u0006\u0004\b)\u0010.J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\u000b\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\r\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\tHÆ\u0003JL\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\b\u0010\u0015J\t\u0010\u0016\u001a\u00020\tHÖ\u0001J\t\u0010\u0017\u001a\u00020\nHÖ\u0001J\u0013\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u001b\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001dR\"\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010 \u0012\u0004\b\"\u0010\u001f\u001a\u0004\b!\u0010\fR\"\u0010\u0012\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\r\u0010\u001b\u0012\u0004\b$\u0010\u001f\u001a\u0004\b#\u0010\u001dR\"\u0010\u0013\u001a\u0004\u0018\u00010\n8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u000e\u0010 \u0012\u0004\b&\u0010\u001f\u001a\u0004\b%\u0010\fR\"\u0010\u0014\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010\u001b\u0012\u0004\b(\u0010\u001f\u001a\u0004\b'\u0010\u001d¨\u00060"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/response/b;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "", "b", "()Ljava/lang/Integer;", "c", "d", "e", "description", "code", "correlationId", "errorCode", "errorName", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lcom/sumsub/sns/core/data/model/remote/response/b;", "toString", "hashCode", "other", "", "equals", "Ljava/lang/String;", "j", "()Ljava/lang/String;", "getDescription$annotations", "()V", "Ljava/lang/Integer;", "f", "getCode$annotations", "h", "getCorrelationId$annotations", "l", "getErrorCode$annotations", "n", "getErrorName$annotations", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public final class b {
    @NotNull
    public static final C0559b Companion = new C0559b((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final String f34001a;

    /* renamed from: b  reason: collision with root package name */
    private final Integer f34002b;

    /* renamed from: c  reason: collision with root package name */
    private final String f34003c;

    /* renamed from: d  reason: collision with root package name */
    private final Integer f34004d;

    /* renamed from: e  reason: collision with root package name */
    private final String f34005e;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/remote/response/ApiErrorResponse.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/remote/response/b;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements i0<b> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f34006a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f34007b;

        static {
            a aVar = new a();
            f34006a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.remote.response.ApiErrorResponse", aVar, 5);
            pluginGeneratedSerialDescriptor.k(OTUXParamsKeys.OT_UX_DESCRIPTION, true);
            pluginGeneratedSerialDescriptor.k("code", true);
            pluginGeneratedSerialDescriptor.k("correlationId", true);
            pluginGeneratedSerialDescriptor.k("errorCode", true);
            pluginGeneratedSerialDescriptor.k("errorName", true);
            f34007b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        /* JADX WARNING: Multi-variable type inference failed */
        @org.jetbrains.annotations.NotNull
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.sumsub.sns.core.data.model.remote.response.b deserialize(@org.jetbrains.annotations.NotNull yn.e r17) {
            /*
                r16 = this;
                kotlinx.serialization.descriptors.f r0 = r16.getDescriptor()
                r1 = r17
                yn.c r1 = r1.b(r0)
                boolean r2 = r1.o()
                r3 = 3
                r4 = 4
                r5 = 2
                r6 = 0
                r7 = 0
                r8 = 1
                if (r2 == 0) goto L_0x0034
                kotlinx.serialization.internal.e2 r2 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r6 = r1.p(r0, r6, r2, r7)
                kotlinx.serialization.internal.r0 r9 = kotlinx.serialization.internal.r0.f43577a
                java.lang.Object r8 = r1.p(r0, r8, r9, r7)
                java.lang.Object r5 = r1.p(r0, r5, r2, r7)
                java.lang.Object r3 = r1.p(r0, r3, r9, r7)
                java.lang.Object r2 = r1.p(r0, r4, r2, r7)
                r4 = 31
                r10 = r5
                r5 = 31
                goto L_0x0087
            L_0x0034:
                r9 = r7
                r10 = r9
                r11 = r10
                r12 = r11
                r2 = 0
                r13 = 1
            L_0x003a:
                if (r13 == 0) goto L_0x0082
                int r14 = r1.n(r0)
                r15 = -1
                if (r14 == r15) goto L_0x0080
                if (r14 == 0) goto L_0x0077
                if (r14 == r8) goto L_0x006e
                if (r14 == r5) goto L_0x0065
                if (r14 == r3) goto L_0x005c
                if (r14 != r4) goto L_0x0056
                kotlinx.serialization.internal.e2 r14 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r12 = r1.p(r0, r4, r14, r12)
                r2 = r2 | 16
                goto L_0x003a
            L_0x0056:
                wn.r r0 = new wn.r
                r0.<init>((int) r14)
                throw r0
            L_0x005c:
                kotlinx.serialization.internal.r0 r14 = kotlinx.serialization.internal.r0.f43577a
                java.lang.Object r11 = r1.p(r0, r3, r14, r11)
                r2 = r2 | 8
                goto L_0x003a
            L_0x0065:
                kotlinx.serialization.internal.e2 r14 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r10 = r1.p(r0, r5, r14, r10)
                r2 = r2 | 4
                goto L_0x003a
            L_0x006e:
                kotlinx.serialization.internal.r0 r14 = kotlinx.serialization.internal.r0.f43577a
                java.lang.Object r9 = r1.p(r0, r8, r14, r9)
                r2 = r2 | 2
                goto L_0x003a
            L_0x0077:
                kotlinx.serialization.internal.e2 r14 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r7 = r1.p(r0, r6, r14, r7)
                r2 = r2 | 1
                goto L_0x003a
            L_0x0080:
                r13 = 0
                goto L_0x003a
            L_0x0082:
                r5 = r2
                r6 = r7
                r8 = r9
                r3 = r11
                r2 = r12
            L_0x0087:
                r1.c(r0)
                com.sumsub.sns.core.data.model.remote.response.b r0 = new com.sumsub.sns.core.data.model.remote.response.b
                java.lang.String r6 = (java.lang.String) r6
                r7 = r8
                java.lang.Integer r7 = (java.lang.Integer) r7
                r8 = r10
                java.lang.String r8 = (java.lang.String) r8
                r9 = r3
                java.lang.Integer r9 = (java.lang.Integer) r9
                r10 = r2
                java.lang.String r10 = (java.lang.String) r10
                r11 = 0
                r4 = r0
                r4.<init>((int) r5, (java.lang.String) r6, (java.lang.Integer) r7, (java.lang.String) r8, (java.lang.Integer) r9, (java.lang.String) r10, (kotlinx.serialization.internal.z1) r11)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.remote.response.b.a.deserialize(yn.e):com.sumsub.sns.core.data.model.remote.response.b");
        }

        @NotNull
        public c<?>[] childSerializers() {
            e2 e2Var = e2.f43502a;
            r0 r0Var = r0.f43577a;
            return new c[]{xn.a.t(e2Var), xn.a.t(r0Var), xn.a.t(e2Var), xn.a.t(r0Var), xn.a.t(e2Var)};
        }

        @NotNull
        public f getDescriptor() {
            return f34007b;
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

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/response/b$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/remote/response/b;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.sumsub.sns.core.data.model.remote.response.b$b  reason: collision with other inner class name */
    public static final class C0559b {
        private C0559b() {
        }

        public /* synthetic */ C0559b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final c<b> serializer() {
            return a.f34006a;
        }
    }

    public b() {
        this((String) null, (Integer) null, (String) null, (Integer) null, (String) null, 31, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ b(int i10, String str, Integer num, String str2, Integer num2, String str3, z1 z1Var) {
        if ((i10 & 0) != 0) {
            p1.a(i10, 0, a.f34006a.getDescriptor());
        }
        if ((i10 & 1) == 0) {
            this.f34001a = null;
        } else {
            this.f34001a = str;
        }
        if ((i10 & 2) == 0) {
            this.f34002b = null;
        } else {
            this.f34002b = num;
        }
        if ((i10 & 4) == 0) {
            this.f34003c = null;
        } else {
            this.f34003c = str2;
        }
        if ((i10 & 8) == 0) {
            this.f34004d = null;
        } else {
            this.f34004d = num2;
        }
        if ((i10 & 16) == 0) {
            this.f34005e = null;
        } else {
            this.f34005e = str3;
        }
    }

    public static /* synthetic */ b a(b bVar, String str, Integer num, String str2, Integer num2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = bVar.f34001a;
        }
        if ((i10 & 2) != 0) {
            num = bVar.f34002b;
        }
        Integer num3 = num;
        if ((i10 & 4) != 0) {
            str2 = bVar.f34003c;
        }
        String str4 = str2;
        if ((i10 & 8) != 0) {
            num2 = bVar.f34004d;
        }
        Integer num4 = num2;
        if ((i10 & 16) != 0) {
            str3 = bVar.f34005e;
        }
        return bVar.a(str, num3, str4, num4, str3);
    }

    public static final void a(@NotNull b bVar, @NotNull d dVar, @NotNull f fVar) {
        boolean z10 = false;
        if (dVar.z(fVar, 0) || bVar.f34001a != null) {
            dVar.i(fVar, 0, e2.f43502a, bVar.f34001a);
        }
        if (dVar.z(fVar, 1) || bVar.f34002b != null) {
            dVar.i(fVar, 1, r0.f43577a, bVar.f34002b);
        }
        if (dVar.z(fVar, 2) || bVar.f34003c != null) {
            dVar.i(fVar, 2, e2.f43502a, bVar.f34003c);
        }
        if (dVar.z(fVar, 3) || bVar.f34004d != null) {
            dVar.i(fVar, 3, r0.f43577a, bVar.f34004d);
        }
        if (dVar.z(fVar, 4) || bVar.f34005e != null) {
            z10 = true;
        }
        if (z10) {
            dVar.i(fVar, 4, e2.f43502a, bVar.f34005e);
        }
    }

    public static /* synthetic */ void g() {
    }

    public static /* synthetic */ void i() {
    }

    public static /* synthetic */ void k() {
    }

    public static /* synthetic */ void m() {
    }

    public static /* synthetic */ void o() {
    }

    @NotNull
    public final b a(String str, Integer num, String str2, Integer num2, String str3) {
        return new b(str, num, str2, num2, str3);
    }

    public final String a() {
        return this.f34001a;
    }

    public final Integer b() {
        return this.f34002b;
    }

    public final String c() {
        return this.f34003c;
    }

    public final Integer d() {
        return this.f34004d;
    }

    public final String e() {
        return this.f34005e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.a(this.f34001a, bVar.f34001a) && Intrinsics.a(this.f34002b, bVar.f34002b) && Intrinsics.a(this.f34003c, bVar.f34003c) && Intrinsics.a(this.f34004d, bVar.f34004d) && Intrinsics.a(this.f34005e, bVar.f34005e);
    }

    public final Integer f() {
        return this.f34002b;
    }

    public final String h() {
        return this.f34003c;
    }

    public int hashCode() {
        String str = this.f34001a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.f34002b;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.f34003c;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.f34004d;
        int hashCode4 = (hashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.f34005e;
        if (str3 != null) {
            i10 = str3.hashCode();
        }
        return hashCode4 + i10;
    }

    public final String j() {
        return this.f34001a;
    }

    public final Integer l() {
        return this.f34004d;
    }

    public final String n() {
        return this.f34005e;
    }

    @NotNull
    public String toString() {
        return "ApiErrorResponse(description=" + this.f34001a + ", code=" + this.f34002b + ", correlationId=" + this.f34003c + ", errorCode=" + this.f34004d + ", errorName=" + this.f34005e + ')';
    }

    public b(String str, Integer num, String str2, Integer num2, String str3) {
        this.f34001a = str;
        this.f34002b = num;
        this.f34003c = str2;
        this.f34004d = num2;
        this.f34005e = str3;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ b(java.lang.String r5, java.lang.Integer r6, java.lang.String r7, java.lang.Integer r8, java.lang.String r9, int r10, kotlin.jvm.internal.DefaultConstructorMarker r11) {
        /*
            r4 = this;
            r11 = r10 & 1
            r0 = 0
            if (r11 == 0) goto L_0x0007
            r11 = r0
            goto L_0x0008
        L_0x0007:
            r11 = r5
        L_0x0008:
            r5 = r10 & 2
            if (r5 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r6
        L_0x000f:
            r5 = r10 & 4
            if (r5 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r7
        L_0x0016:
            r5 = r10 & 8
            if (r5 == 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r8
        L_0x001d:
            r5 = r10 & 16
            if (r5 == 0) goto L_0x0023
            r10 = r0
            goto L_0x0024
        L_0x0023:
            r10 = r9
        L_0x0024:
            r5 = r4
            r6 = r11
            r7 = r1
            r8 = r2
            r9 = r3
            r5.<init>(r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.remote.response.b.<init>(java.lang.String, java.lang.Integer, java.lang.String, java.lang.Integer, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
