package com.sumsub.sns.core.data.model.remote;

import com.sumsub.sns.core.data.model.h;
import com.sumsub.sns.core.data.source.applicant.remote.ConfirmationType;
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

@Metadata(bv = {}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 /2\u00020\u0001:\u0002\b\nB=\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0004\b)\u0010*BQ\b\u0017\u0012\u0006\u0010+\u001a\u00020\u0015\u0012\n\b\u0001\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\u000b\u0012\u0010\b\u0001\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\b\u0010-\u001a\u0004\u0018\u00010,¢\u0006\u0004\b)\u0010.J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\u000b\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0003J?\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0001J\t\u0010\u0014\u001a\u00020\tHÖ\u0001J\t\u0010\u0016\u001a\u00020\u0015HÖ\u0001J\u0013\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u001a\u0012\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\"\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u001a\u0012\u0004\b \u0010\u001e\u001a\u0004\b\u001f\u0010\u001cR\"\u0010\u0012\u001a\u0004\u0018\u00010\u000b8\u0006X\u0004¢\u0006\u0012\n\u0004\b\f\u0010!\u0012\u0004\b$\u0010\u001e\u001a\u0004\b\"\u0010#R(\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010%\u0012\u0004\b(\u0010\u001e\u001a\u0004\b&\u0010'¨\u00060"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/h;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "b", "Lcom/sumsub/sns/core/data/source/applicant/remote/ConfirmationType;", "c", "", "Lcom/sumsub/sns/core/data/model/h$d;", "d", "sourceId", "docType", "confirmationType", "fields", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "k", "()Ljava/lang/String;", "getSourceId$annotations", "()V", "g", "getDocType$annotations", "Lcom/sumsub/sns/core/data/source/applicant/remote/ConfirmationType;", "e", "()Lcom/sumsub/sns/core/data/source/applicant/remote/ConfirmationType;", "getConfirmationType$annotations", "Ljava/util/List;", "i", "()Ljava/util/List;", "getFields$annotations", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/sumsub/sns/core/data/source/applicant/remote/ConfirmationType;Ljava/util/List;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lcom/sumsub/sns/core/data/source/applicant/remote/ConfirmationType;Ljava/util/List;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public final class h {
    @NotNull
    public static final b Companion = new b((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final String f33950a;

    /* renamed from: b  reason: collision with root package name */
    private final String f33951b;

    /* renamed from: c  reason: collision with root package name */
    private final ConfirmationType f33952c;

    /* renamed from: d  reason: collision with root package name */
    private final List<h.d> f33953d;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/model/remote/RemoteApplicantDataSource.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/model/remote/h;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements i0<h> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f33954a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f33955b;

        static {
            a aVar = new a();
            f33954a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.model.remote.RemoteApplicantDataSource", aVar, 4);
            pluginGeneratedSerialDescriptor.k("sourceId", true);
            pluginGeneratedSerialDescriptor.k("docType", true);
            pluginGeneratedSerialDescriptor.k("confirmationType", true);
            pluginGeneratedSerialDescriptor.k("fields", true);
            f33955b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        /* JADX WARNING: Multi-variable type inference failed */
        @org.jetbrains.annotations.NotNull
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.sumsub.sns.core.data.model.remote.h deserialize(@org.jetbrains.annotations.NotNull yn.e r14) {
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
                if (r1 == 0) goto L_0x0034
                kotlinx.serialization.internal.e2 r1 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r5 = r14.p(r0, r5, r1, r4)
                java.lang.Object r1 = r14.p(r0, r6, r1, r4)
                com.sumsub.sns.core.data.source.applicant.remote.ConfirmationType$a r6 = com.sumsub.sns.core.data.source.applicant.remote.ConfirmationType.a.f34149a
                java.lang.Object r3 = r14.p(r0, r3, r6, r4)
                kotlinx.serialization.internal.f r6 = new kotlinx.serialization.internal.f
                com.sumsub.sns.core.data.model.h$d$a r7 = com.sumsub.sns.core.data.model.h.d.a.f33848a
                r6.<init>(r7)
                java.lang.Object r2 = r14.p(r0, r2, r6, r4)
                r4 = 15
                r4 = r5
                r5 = 15
                goto L_0x0081
            L_0x0034:
                r1 = r4
                r7 = r1
                r8 = r7
                r9 = r8
                r4 = 0
                r10 = 1
            L_0x003a:
                if (r10 == 0) goto L_0x007c
                int r11 = r14.n(r0)
                r12 = -1
                if (r11 == r12) goto L_0x007a
                if (r11 == 0) goto L_0x0071
                if (r11 == r6) goto L_0x0068
                if (r11 == r3) goto L_0x005f
                if (r11 != r2) goto L_0x0059
                kotlinx.serialization.internal.f r11 = new kotlinx.serialization.internal.f
                com.sumsub.sns.core.data.model.h$d$a r12 = com.sumsub.sns.core.data.model.h.d.a.f33848a
                r11.<init>(r12)
                java.lang.Object r9 = r14.p(r0, r2, r11, r9)
                r4 = r4 | 8
                goto L_0x003a
            L_0x0059:
                wn.r r14 = new wn.r
                r14.<init>((int) r11)
                throw r14
            L_0x005f:
                com.sumsub.sns.core.data.source.applicant.remote.ConfirmationType$a r11 = com.sumsub.sns.core.data.source.applicant.remote.ConfirmationType.a.f34149a
                java.lang.Object r8 = r14.p(r0, r3, r11, r8)
                r4 = r4 | 4
                goto L_0x003a
            L_0x0068:
                kotlinx.serialization.internal.e2 r11 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r7 = r14.p(r0, r6, r11, r7)
                r4 = r4 | 2
                goto L_0x003a
            L_0x0071:
                kotlinx.serialization.internal.e2 r11 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r1 = r14.p(r0, r5, r11, r1)
                r4 = r4 | 1
                goto L_0x003a
            L_0x007a:
                r10 = 0
                goto L_0x003a
            L_0x007c:
                r5 = r4
                r3 = r8
                r2 = r9
                r4 = r1
                r1 = r7
            L_0x0081:
                r14.c(r0)
                com.sumsub.sns.core.data.model.remote.h r14 = new com.sumsub.sns.core.data.model.remote.h
                r6 = r4
                java.lang.String r6 = (java.lang.String) r6
                r7 = r1
                java.lang.String r7 = (java.lang.String) r7
                r8 = r3
                com.sumsub.sns.core.data.source.applicant.remote.ConfirmationType r8 = (com.sumsub.sns.core.data.source.applicant.remote.ConfirmationType) r8
                r9 = r2
                java.util.List r9 = (java.util.List) r9
                r10 = 0
                r4 = r14
                r4.<init>((int) r5, (java.lang.String) r6, (java.lang.String) r7, (com.sumsub.sns.core.data.source.applicant.remote.ConfirmationType) r8, (java.util.List) r9, (kotlinx.serialization.internal.z1) r10)
                return r14
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.remote.h.a.deserialize(yn.e):com.sumsub.sns.core.data.model.remote.h");
        }

        @NotNull
        public c<?>[] childSerializers() {
            e2 e2Var = e2.f43502a;
            return new c[]{xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(ConfirmationType.a.f34149a), xn.a.t(new kotlinx.serialization.internal.f(h.d.a.f33848a))};
        }

        @NotNull
        public f getDescriptor() {
            return f33955b;
        }

        @NotNull
        public c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }

        /* renamed from: a */
        public void serialize(@NotNull yn.f fVar, @NotNull h hVar) {
            f descriptor = getDescriptor();
            d b10 = fVar.b(descriptor);
            h.a(hVar, b10, descriptor);
            b10.c(descriptor);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/h$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/model/remote/h;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final c<h> serializer() {
            return a.f33954a;
        }
    }

    public h() {
        this((String) null, (String) null, (ConfirmationType) null, (List) null, 15, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ h(int i10, String str, String str2, ConfirmationType confirmationType, List list, z1 z1Var) {
        if ((i10 & 0) != 0) {
            p1.a(i10, 0, a.f33954a.getDescriptor());
        }
        if ((i10 & 1) == 0) {
            this.f33950a = null;
        } else {
            this.f33950a = str;
        }
        if ((i10 & 2) == 0) {
            this.f33951b = null;
        } else {
            this.f33951b = str2;
        }
        if ((i10 & 4) == 0) {
            this.f33952c = null;
        } else {
            this.f33952c = confirmationType;
        }
        if ((i10 & 8) == 0) {
            this.f33953d = null;
        } else {
            this.f33953d = list;
        }
    }

    public static /* synthetic */ h a(h hVar, String str, String str2, ConfirmationType confirmationType, List<h.d> list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = hVar.f33950a;
        }
        if ((i10 & 2) != 0) {
            str2 = hVar.f33951b;
        }
        if ((i10 & 4) != 0) {
            confirmationType = hVar.f33952c;
        }
        if ((i10 & 8) != 0) {
            list = hVar.f33953d;
        }
        return hVar.a(str, str2, confirmationType, list);
    }

    public static final void a(@NotNull h hVar, @NotNull d dVar, @NotNull f fVar) {
        boolean z10 = false;
        if (dVar.z(fVar, 0) || hVar.f33950a != null) {
            dVar.i(fVar, 0, e2.f43502a, hVar.f33950a);
        }
        if (dVar.z(fVar, 1) || hVar.f33951b != null) {
            dVar.i(fVar, 1, e2.f43502a, hVar.f33951b);
        }
        if (dVar.z(fVar, 2) || hVar.f33952c != null) {
            dVar.i(fVar, 2, ConfirmationType.a.f34149a, hVar.f33952c);
        }
        if (dVar.z(fVar, 3) || hVar.f33953d != null) {
            z10 = true;
        }
        if (z10) {
            dVar.i(fVar, 3, new kotlinx.serialization.internal.f(h.d.a.f33848a), hVar.f33953d);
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
    public final h a(String str, String str2, ConfirmationType confirmationType, List<h.d> list) {
        return new h(str, str2, confirmationType, list);
    }

    public final String a() {
        return this.f33950a;
    }

    public final String b() {
        return this.f33951b;
    }

    public final ConfirmationType c() {
        return this.f33952c;
    }

    public final List<h.d> d() {
        return this.f33953d;
    }

    public final ConfirmationType e() {
        return this.f33952c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.a(this.f33950a, hVar.f33950a) && Intrinsics.a(this.f33951b, hVar.f33951b) && this.f33952c == hVar.f33952c && Intrinsics.a(this.f33953d, hVar.f33953d);
    }

    public final String g() {
        return this.f33951b;
    }

    public int hashCode() {
        String str = this.f33950a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f33951b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ConfirmationType confirmationType = this.f33952c;
        int hashCode3 = (hashCode2 + (confirmationType == null ? 0 : confirmationType.hashCode())) * 31;
        List<h.d> list = this.f33953d;
        if (list != null) {
            i10 = list.hashCode();
        }
        return hashCode3 + i10;
    }

    public final List<h.d> i() {
        return this.f33953d;
    }

    public final String k() {
        return this.f33950a;
    }

    @NotNull
    public String toString() {
        return "RemoteApplicantDataSource(sourceId=" + this.f33950a + ", docType=" + this.f33951b + ", confirmationType=" + this.f33952c + ", fields=" + this.f33953d + ')';
    }

    public h(String str, String str2, ConfirmationType confirmationType, List<h.d> list) {
        this.f33950a = str;
        this.f33951b = str2;
        this.f33952c = confirmationType;
        this.f33953d = list;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(String str, String str2, ConfirmationType confirmationType, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : confirmationType, (i10 & 8) != 0 ? null : list);
    }
}
