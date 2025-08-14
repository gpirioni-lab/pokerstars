package com.sumsub.sns.core.data.source.applicant.remote;

import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.pokerstars.mpsrv.mpsrvConstants;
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

@Metadata(bv = {}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 *2\u00020\u0001:\u0002\b\u0016B7\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b$\u0010%BK\b\u0017\u0012\u0006\u0010&\u001a\u00020\u000b\u0012\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0001\u0010\u001b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u001f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0001\u0010#\u001a\u0004\u0018\u00010\t\u0012\b\u0010(\u001a\u0004\u0018\u00010'¢\u0006\u0004\b$\u0010)J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0015\u001a\u0004\u0018\u00010\u000b8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u0010\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\u001b\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u0012\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u0018\u0010\u0019R\"\u0010\u001f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010\u0010\u0012\u0004\b\u001e\u0010\u0014\u001a\u0004\b\u001d\u0010\u0012R\"\u0010#\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b \u0010\u0017\u0012\u0004\b\"\u0010\u0014\u001a\u0004\b!\u0010\u0019¨\u0006+"}, d2 = {"Lcom/sumsub/sns/core/data/source/applicant/remote/e;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/Integer;", "k", "()Ljava/lang/Integer;", "getOk$annotations", "()V", "ok", "b", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "getDescription$annotations", "description", "c", "e", "getCode$annotations", "code", "d", "g", "getCorrelationId$annotations", "correlationId", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public final class e {
    @NotNull
    public static final b Companion = new b((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Integer f34189a;

    /* renamed from: b  reason: collision with root package name */
    private final String f34190b;

    /* renamed from: c  reason: collision with root package name */
    private final Integer f34191c;

    /* renamed from: d  reason: collision with root package name */
    private final String f34192d;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/source/applicant/remote/BasicResponse.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/source/applicant/remote/e;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements i0<e> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f34193a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f34194b;

        static {
            a aVar = new a();
            f34193a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.source.applicant.remote.BasicResponse", aVar, 4);
            pluginGeneratedSerialDescriptor.k(mpsrvConstants.PYRBEButtonNameOk, true);
            pluginGeneratedSerialDescriptor.k(OTUXParamsKeys.OT_UX_DESCRIPTION, true);
            pluginGeneratedSerialDescriptor.k("code", true);
            pluginGeneratedSerialDescriptor.k("correlationId", true);
            f34194b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        /* JADX WARNING: Multi-variable type inference failed */
        @org.jetbrains.annotations.NotNull
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.sumsub.sns.core.data.source.applicant.remote.e deserialize(@org.jetbrains.annotations.NotNull yn.e r14) {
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
                if (r1 == 0) goto L_0x002c
                kotlinx.serialization.internal.r0 r1 = kotlinx.serialization.internal.r0.f43577a
                java.lang.Object r5 = r14.p(r0, r5, r1, r4)
                kotlinx.serialization.internal.e2 r7 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r6 = r14.p(r0, r6, r7, r4)
                java.lang.Object r1 = r14.p(r0, r3, r1, r4)
                java.lang.Object r2 = r14.p(r0, r2, r7, r4)
                r3 = 15
                r4 = 15
                goto L_0x0073
            L_0x002c:
                r7 = r4
                r8 = r7
                r9 = r8
                r1 = 0
                r10 = 1
            L_0x0031:
                if (r10 == 0) goto L_0x006e
                int r11 = r14.n(r0)
                r12 = -1
                if (r11 == r12) goto L_0x006c
                if (r11 == 0) goto L_0x0063
                if (r11 == r6) goto L_0x005a
                if (r11 == r3) goto L_0x0051
                if (r11 != r2) goto L_0x004b
                kotlinx.serialization.internal.e2 r11 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r9 = r14.p(r0, r2, r11, r9)
                r1 = r1 | 8
                goto L_0x0031
            L_0x004b:
                wn.r r14 = new wn.r
                r14.<init>((int) r11)
                throw r14
            L_0x0051:
                kotlinx.serialization.internal.r0 r11 = kotlinx.serialization.internal.r0.f43577a
                java.lang.Object r8 = r14.p(r0, r3, r11, r8)
                r1 = r1 | 4
                goto L_0x0031
            L_0x005a:
                kotlinx.serialization.internal.e2 r11 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r7 = r14.p(r0, r6, r11, r7)
                r1 = r1 | 2
                goto L_0x0031
            L_0x0063:
                kotlinx.serialization.internal.r0 r11 = kotlinx.serialization.internal.r0.f43577a
                java.lang.Object r4 = r14.p(r0, r5, r11, r4)
                r1 = r1 | 1
                goto L_0x0031
            L_0x006c:
                r10 = 0
                goto L_0x0031
            L_0x006e:
                r5 = r4
                r6 = r7
                r2 = r9
                r4 = r1
                r1 = r8
            L_0x0073:
                r14.c(r0)
                com.sumsub.sns.core.data.source.applicant.remote.e r14 = new com.sumsub.sns.core.data.source.applicant.remote.e
                java.lang.Integer r5 = (java.lang.Integer) r5
                java.lang.String r6 = (java.lang.String) r6
                r7 = r1
                java.lang.Integer r7 = (java.lang.Integer) r7
                r8 = r2
                java.lang.String r8 = (java.lang.String) r8
                r9 = 0
                r3 = r14
                r3.<init>((int) r4, (java.lang.Integer) r5, (java.lang.String) r6, (java.lang.Integer) r7, (java.lang.String) r8, (kotlinx.serialization.internal.z1) r9)
                return r14
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.source.applicant.remote.e.a.deserialize(yn.e):com.sumsub.sns.core.data.source.applicant.remote.e");
        }

        @NotNull
        public c<?>[] childSerializers() {
            r0 r0Var = r0.f43577a;
            e2 e2Var = e2.f43502a;
            return new c[]{xn.a.t(r0Var), xn.a.t(e2Var), xn.a.t(r0Var), xn.a.t(e2Var)};
        }

        @NotNull
        public f getDescriptor() {
            return f34194b;
        }

        @NotNull
        public c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }

        /* renamed from: a */
        public void serialize(@NotNull yn.f fVar, @NotNull e eVar) {
            f descriptor = getDescriptor();
            d b10 = fVar.b(descriptor);
            e.a(eVar, b10, descriptor);
            b10.c(descriptor);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/source/applicant/remote/e$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/source/applicant/remote/e;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final c<e> serializer() {
            return a.f34193a;
        }
    }

    public e() {
        this((Integer) null, (String) null, (Integer) null, (String) null, 15, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ e(int i10, Integer num, String str, Integer num2, String str2, z1 z1Var) {
        if ((i10 & 0) != 0) {
            p1.a(i10, 0, a.f34193a.getDescriptor());
        }
        if ((i10 & 1) == 0) {
            this.f34189a = null;
        } else {
            this.f34189a = num;
        }
        if ((i10 & 2) == 0) {
            this.f34190b = null;
        } else {
            this.f34190b = str;
        }
        if ((i10 & 4) == 0) {
            this.f34191c = null;
        } else {
            this.f34191c = num2;
        }
        if ((i10 & 8) == 0) {
            this.f34192d = null;
        } else {
            this.f34192d = str2;
        }
    }

    public static final void a(@NotNull e eVar, @NotNull d dVar, @NotNull f fVar) {
        boolean z10 = false;
        if (dVar.z(fVar, 0) || eVar.f34189a != null) {
            dVar.i(fVar, 0, r0.f43577a, eVar.f34189a);
        }
        if (dVar.z(fVar, 1) || eVar.f34190b != null) {
            dVar.i(fVar, 1, e2.f43502a, eVar.f34190b);
        }
        if (dVar.z(fVar, 2) || eVar.f34191c != null) {
            dVar.i(fVar, 2, r0.f43577a, eVar.f34191c);
        }
        if (dVar.z(fVar, 3) || eVar.f34192d != null) {
            z10 = true;
        }
        if (z10) {
            dVar.i(fVar, 3, e2.f43502a, eVar.f34192d);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.a(this.f34189a, eVar.f34189a) && Intrinsics.a(this.f34190b, eVar.f34190b) && Intrinsics.a(this.f34191c, eVar.f34191c) && Intrinsics.a(this.f34192d, eVar.f34192d);
    }

    public int hashCode() {
        Integer num = this.f34189a;
        int i10 = 0;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.f34190b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.f34191c;
        int hashCode3 = (hashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.f34192d;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return hashCode3 + i10;
    }

    public final Integer k() {
        return this.f34189a;
    }

    @NotNull
    public String toString() {
        return "BasicResponse(ok=" + this.f34189a + ", description=" + this.f34190b + ", code=" + this.f34191c + ", correlationId=" + this.f34192d + ')';
    }

    public e(Integer num, String str, Integer num2, String str2) {
        this.f34189a = num;
        this.f34190b = str;
        this.f34191c = num2;
        this.f34192d = str2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(Integer num, String str, Integer num2, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : num2, (i10 & 8) != 0 ? null : str2);
    }
}
