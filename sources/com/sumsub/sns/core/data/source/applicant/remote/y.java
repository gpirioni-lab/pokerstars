package com.sumsub.sns.core.data.source.applicant.remote;

import com.sumsub.sns.core.data.source.applicant.remote.ConfirmationStatus;
import com.sumsub.sns.core.data.source.applicant.remote.ConfirmationType;
import com.sumsub.sns.core.data.source.applicant.remote.EKycFlowStatus;
import com.sumsub.sns.core.data.source.applicant.remote.k;
import com.sumsub.sns.core.data.source.applicant.remote.n;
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

@Metadata(bv = {}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 ?2\u00020\u0001:\u0002\b\u0018BO\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010$\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u00010+\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u000102¢\u0006\u0004\b9\u0010:Bc\b\u0017\u0012\u0006\u0010;\u001a\u00020\u000b\u0012\n\b\u0001\u0010\u0016\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0001\u0010\u001d\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0001\u0010#\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010*\u001a\u0004\u0018\u00010$\u0012\n\b\u0001\u00101\u001a\u0004\u0018\u00010+\u0012\n\b\u0001\u00108\u001a\u0004\u0018\u000102\u0012\b\u0010=\u001a\u0004\u0018\u00010<¢\u0006\u0004\b9\u0010>J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0016\u001a\u0004\u0018\u00010\u00108\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u0011\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\"\u0010\u001d\u001a\u0004\u0018\u00010\u00178\u0006X\u0004¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u0012\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001a\u0010\u001bR\"\u0010#\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b\"\u0010\u0015\u001a\u0004\b \u0010!R\"\u0010*\u001a\u0004\u0018\u00010$8\u0006X\u0004¢\u0006\u0012\n\u0004\b%\u0010&\u0012\u0004\b)\u0010\u0015\u001a\u0004\b'\u0010(R\"\u00101\u001a\u0004\u0018\u00010+8\u0006X\u0004¢\u0006\u0012\n\u0004\b,\u0010-\u0012\u0004\b0\u0010\u0015\u001a\u0004\b.\u0010/R\"\u00108\u001a\u0004\u0018\u0001028\u0006X\u0004¢\u0006\u0012\n\u0004\b3\u00104\u0012\u0004\b7\u0010\u0015\u001a\u0004\b5\u00106¨\u0006@"}, d2 = {"Lcom/sumsub/sns/core/data/source/applicant/remote/y;", "", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "toString", "", "hashCode", "other", "", "equals", "Lcom/sumsub/sns/core/data/source/applicant/remote/EKycFlowStatus;", "Lcom/sumsub/sns/core/data/source/applicant/remote/EKycFlowStatus;", "q", "()Lcom/sumsub/sns/core/data/source/applicant/remote/EKycFlowStatus;", "getStatus$annotations", "()V", "status", "Lcom/sumsub/sns/core/data/source/applicant/remote/ConfirmationType;", "b", "Lcom/sumsub/sns/core/data/source/applicant/remote/ConfirmationType;", "k", "()Lcom/sumsub/sns/core/data/source/applicant/remote/ConfirmationType;", "getConfirmationType$annotations", "confirmationType", "c", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "getConfirmationId$annotations", "confirmationId", "Lcom/sumsub/sns/core/data/source/applicant/remote/ConfirmationStatus;", "d", "Lcom/sumsub/sns/core/data/source/applicant/remote/ConfirmationStatus;", "i", "()Lcom/sumsub/sns/core/data/source/applicant/remote/ConfirmationStatus;", "getConfirmationStatus$annotations", "confirmationStatus", "Lcom/sumsub/sns/core/data/source/applicant/remote/n;", "e", "Lcom/sumsub/sns/core/data/source/applicant/remote/n;", "o", "()Lcom/sumsub/sns/core/data/source/applicant/remote/n;", "getOtpConfirmation$annotations", "otpConfirmation", "Lcom/sumsub/sns/core/data/source/applicant/remote/k;", "f", "Lcom/sumsub/sns/core/data/source/applicant/remote/k;", "m", "()Lcom/sumsub/sns/core/data/source/applicant/remote/k;", "getOAuthConfirmation$annotations", "oAuthConfirmation", "<init>", "(Lcom/sumsub/sns/core/data/source/applicant/remote/EKycFlowStatus;Lcom/sumsub/sns/core/data/source/applicant/remote/ConfirmationType;Ljava/lang/String;Lcom/sumsub/sns/core/data/source/applicant/remote/ConfirmationStatus;Lcom/sumsub/sns/core/data/source/applicant/remote/n;Lcom/sumsub/sns/core/data/source/applicant/remote/k;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILcom/sumsub/sns/core/data/source/applicant/remote/EKycFlowStatus;Lcom/sumsub/sns/core/data/source/applicant/remote/ConfirmationType;Ljava/lang/String;Lcom/sumsub/sns/core/data/source/applicant/remote/ConfirmationStatus;Lcom/sumsub/sns/core/data/source/applicant/remote/n;Lcom/sumsub/sns/core/data/source/applicant/remote/k;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public final class y {
    @NotNull
    public static final b Companion = new b((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final EKycFlowStatus f34280a;

    /* renamed from: b  reason: collision with root package name */
    private final ConfirmationType f34281b;

    /* renamed from: c  reason: collision with root package name */
    private final String f34282c;

    /* renamed from: d  reason: collision with root package name */
    private final ConfirmationStatus f34283d;

    /* renamed from: e  reason: collision with root package name */
    private final n f34284e;

    /* renamed from: f  reason: collision with root package name */
    private final k f34285f;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/source/applicant/remote/SubmitApplicantDataResponse.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/source/applicant/remote/y;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements i0<y> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f34286a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f34287b;

        static {
            a aVar = new a();
            f34286a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.source.applicant.remote.SubmitApplicantDataResponse", aVar, 6);
            pluginGeneratedSerialDescriptor.k("status", true);
            pluginGeneratedSerialDescriptor.k("confirmationType", true);
            pluginGeneratedSerialDescriptor.k("confirmationId", true);
            pluginGeneratedSerialDescriptor.k("confirmationStatus", true);
            pluginGeneratedSerialDescriptor.k("otpConfirmation", true);
            pluginGeneratedSerialDescriptor.k("oauthConfirmation", true);
            f34287b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        /* JADX WARNING: Multi-variable type inference failed */
        @org.jetbrains.annotations.NotNull
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.sumsub.sns.core.data.source.applicant.remote.y deserialize(@org.jetbrains.annotations.NotNull yn.e r19) {
            /*
                r18 = this;
                kotlinx.serialization.descriptors.f r0 = r18.getDescriptor()
                r1 = r19
                yn.c r1 = r1.b(r0)
                boolean r2 = r1.o()
                r3 = 5
                r4 = 3
                r5 = 4
                r6 = 2
                r7 = 0
                r8 = 1
                r9 = 0
                if (r2 == 0) goto L_0x0041
                com.sumsub.sns.core.data.source.applicant.remote.EKycFlowStatus$a r2 = com.sumsub.sns.core.data.source.applicant.remote.EKycFlowStatus.a.f34151a
                java.lang.Object r2 = r1.p(r0, r7, r2, r9)
                com.sumsub.sns.core.data.source.applicant.remote.ConfirmationType$a r7 = com.sumsub.sns.core.data.source.applicant.remote.ConfirmationType.a.f34149a
                java.lang.Object r7 = r1.p(r0, r8, r7, r9)
                kotlinx.serialization.internal.e2 r8 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r6 = r1.p(r0, r6, r8, r9)
                com.sumsub.sns.core.data.source.applicant.remote.ConfirmationStatus$a r8 = com.sumsub.sns.core.data.source.applicant.remote.ConfirmationStatus.a.f34147a
                java.lang.Object r4 = r1.p(r0, r4, r8, r9)
                com.sumsub.sns.core.data.source.applicant.remote.n$a r8 = com.sumsub.sns.core.data.source.applicant.remote.n.a.f34222a
                java.lang.Object r5 = r1.p(r0, r5, r8, r9)
                com.sumsub.sns.core.data.source.applicant.remote.k$a r8 = com.sumsub.sns.core.data.source.applicant.remote.k.a.f34212a
                java.lang.Object r3 = r1.p(r0, r3, r8, r9)
                r8 = 63
                r9 = 63
                goto L_0x009f
            L_0x0041:
                r10 = r9
                r11 = r10
                r12 = r11
                r13 = r12
                r14 = r13
                r2 = 0
                r15 = 1
            L_0x0048:
                if (r15 == 0) goto L_0x0095
                int r7 = r1.n(r0)
                switch(r7) {
                    case -1: goto L_0x0090;
                    case 0: goto L_0x0084;
                    case 1: goto L_0x007b;
                    case 2: goto L_0x0072;
                    case 3: goto L_0x0069;
                    case 4: goto L_0x0060;
                    case 5: goto L_0x0057;
                    default: goto L_0x0051;
                }
            L_0x0051:
                wn.r r0 = new wn.r
                r0.<init>((int) r7)
                throw r0
            L_0x0057:
                com.sumsub.sns.core.data.source.applicant.remote.k$a r7 = com.sumsub.sns.core.data.source.applicant.remote.k.a.f34212a
                java.lang.Object r14 = r1.p(r0, r3, r7, r14)
                r2 = r2 | 32
                goto L_0x008e
            L_0x0060:
                com.sumsub.sns.core.data.source.applicant.remote.n$a r7 = com.sumsub.sns.core.data.source.applicant.remote.n.a.f34222a
                java.lang.Object r13 = r1.p(r0, r5, r7, r13)
                r2 = r2 | 16
                goto L_0x008e
            L_0x0069:
                com.sumsub.sns.core.data.source.applicant.remote.ConfirmationStatus$a r7 = com.sumsub.sns.core.data.source.applicant.remote.ConfirmationStatus.a.f34147a
                java.lang.Object r12 = r1.p(r0, r4, r7, r12)
                r2 = r2 | 8
                goto L_0x008e
            L_0x0072:
                kotlinx.serialization.internal.e2 r7 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r11 = r1.p(r0, r6, r7, r11)
                r2 = r2 | 4
                goto L_0x008e
            L_0x007b:
                com.sumsub.sns.core.data.source.applicant.remote.ConfirmationType$a r7 = com.sumsub.sns.core.data.source.applicant.remote.ConfirmationType.a.f34149a
                java.lang.Object r10 = r1.p(r0, r8, r7, r10)
                r2 = r2 | 2
                goto L_0x008e
            L_0x0084:
                com.sumsub.sns.core.data.source.applicant.remote.EKycFlowStatus$a r7 = com.sumsub.sns.core.data.source.applicant.remote.EKycFlowStatus.a.f34151a
                r3 = 0
                java.lang.Object r9 = r1.p(r0, r3, r7, r9)
                r2 = r2 | 1
                r3 = 5
            L_0x008e:
                r7 = 0
                goto L_0x0048
            L_0x0090:
                r3 = 0
                r3 = 5
                r7 = 0
                r15 = 0
                goto L_0x0048
            L_0x0095:
                r7 = r10
                r6 = r11
                r4 = r12
                r5 = r13
                r3 = r14
                r17 = r9
                r9 = r2
                r2 = r17
            L_0x009f:
                r1.c(r0)
                com.sumsub.sns.core.data.source.applicant.remote.y r0 = new com.sumsub.sns.core.data.source.applicant.remote.y
                r10 = r2
                com.sumsub.sns.core.data.source.applicant.remote.EKycFlowStatus r10 = (com.sumsub.sns.core.data.source.applicant.remote.EKycFlowStatus) r10
                r11 = r7
                com.sumsub.sns.core.data.source.applicant.remote.ConfirmationType r11 = (com.sumsub.sns.core.data.source.applicant.remote.ConfirmationType) r11
                r12 = r6
                java.lang.String r12 = (java.lang.String) r12
                r13 = r4
                com.sumsub.sns.core.data.source.applicant.remote.ConfirmationStatus r13 = (com.sumsub.sns.core.data.source.applicant.remote.ConfirmationStatus) r13
                r14 = r5
                com.sumsub.sns.core.data.source.applicant.remote.n r14 = (com.sumsub.sns.core.data.source.applicant.remote.n) r14
                r15 = r3
                com.sumsub.sns.core.data.source.applicant.remote.k r15 = (com.sumsub.sns.core.data.source.applicant.remote.k) r15
                r16 = 0
                r8 = r0
                r8.<init>((int) r9, (com.sumsub.sns.core.data.source.applicant.remote.EKycFlowStatus) r10, (com.sumsub.sns.core.data.source.applicant.remote.ConfirmationType) r11, (java.lang.String) r12, (com.sumsub.sns.core.data.source.applicant.remote.ConfirmationStatus) r13, (com.sumsub.sns.core.data.source.applicant.remote.n) r14, (com.sumsub.sns.core.data.source.applicant.remote.k) r15, (kotlinx.serialization.internal.z1) r16)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.source.applicant.remote.y.a.deserialize(yn.e):com.sumsub.sns.core.data.source.applicant.remote.y");
        }

        @NotNull
        public c<?>[] childSerializers() {
            return new c[]{xn.a.t(EKycFlowStatus.a.f34151a), xn.a.t(ConfirmationType.a.f34149a), xn.a.t(e2.f43502a), xn.a.t(ConfirmationStatus.a.f34147a), xn.a.t(n.a.f34222a), xn.a.t(k.a.f34212a)};
        }

        @NotNull
        public f getDescriptor() {
            return f34287b;
        }

        @NotNull
        public c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }

        /* renamed from: a */
        public void serialize(@NotNull yn.f fVar, @NotNull y yVar) {
            f descriptor = getDescriptor();
            d b10 = fVar.b(descriptor);
            y.a(yVar, b10, descriptor);
            b10.c(descriptor);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/source/applicant/remote/y$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/source/applicant/remote/y;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final c<y> serializer() {
            return a.f34286a;
        }
    }

    public y() {
        this((EKycFlowStatus) null, (ConfirmationType) null, (String) null, (ConfirmationStatus) null, (n) null, (k) null, 63, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ y(int i10, EKycFlowStatus eKycFlowStatus, ConfirmationType confirmationType, String str, ConfirmationStatus confirmationStatus, n nVar, k kVar, z1 z1Var) {
        if ((i10 & 0) != 0) {
            p1.a(i10, 0, a.f34286a.getDescriptor());
        }
        if ((i10 & 1) == 0) {
            this.f34280a = null;
        } else {
            this.f34280a = eKycFlowStatus;
        }
        if ((i10 & 2) == 0) {
            this.f34281b = null;
        } else {
            this.f34281b = confirmationType;
        }
        if ((i10 & 4) == 0) {
            this.f34282c = null;
        } else {
            this.f34282c = str;
        }
        if ((i10 & 8) == 0) {
            this.f34283d = null;
        } else {
            this.f34283d = confirmationStatus;
        }
        if ((i10 & 16) == 0) {
            this.f34284e = null;
        } else {
            this.f34284e = nVar;
        }
        if ((i10 & 32) == 0) {
            this.f34285f = null;
        } else {
            this.f34285f = kVar;
        }
    }

    public static final void a(@NotNull y yVar, @NotNull d dVar, @NotNull f fVar) {
        boolean z10 = false;
        if (dVar.z(fVar, 0) || yVar.f34280a != null) {
            dVar.i(fVar, 0, EKycFlowStatus.a.f34151a, yVar.f34280a);
        }
        if (dVar.z(fVar, 1) || yVar.f34281b != null) {
            dVar.i(fVar, 1, ConfirmationType.a.f34149a, yVar.f34281b);
        }
        if (dVar.z(fVar, 2) || yVar.f34282c != null) {
            dVar.i(fVar, 2, e2.f43502a, yVar.f34282c);
        }
        if (dVar.z(fVar, 3) || yVar.f34283d != null) {
            dVar.i(fVar, 3, ConfirmationStatus.a.f34147a, yVar.f34283d);
        }
        if (dVar.z(fVar, 4) || yVar.f34284e != null) {
            dVar.i(fVar, 4, n.a.f34222a, yVar.f34284e);
        }
        if (dVar.z(fVar, 5) || yVar.f34285f != null) {
            z10 = true;
        }
        if (z10) {
            dVar.i(fVar, 5, k.a.f34212a, yVar.f34285f);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return this.f34280a == yVar.f34280a && this.f34281b == yVar.f34281b && Intrinsics.a(this.f34282c, yVar.f34282c) && this.f34283d == yVar.f34283d && Intrinsics.a(this.f34284e, yVar.f34284e) && Intrinsics.a(this.f34285f, yVar.f34285f);
    }

    public final String g() {
        return this.f34282c;
    }

    public int hashCode() {
        EKycFlowStatus eKycFlowStatus = this.f34280a;
        int i10 = 0;
        int hashCode = (eKycFlowStatus == null ? 0 : eKycFlowStatus.hashCode()) * 31;
        ConfirmationType confirmationType = this.f34281b;
        int hashCode2 = (hashCode + (confirmationType == null ? 0 : confirmationType.hashCode())) * 31;
        String str = this.f34282c;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        ConfirmationStatus confirmationStatus = this.f34283d;
        int hashCode4 = (hashCode3 + (confirmationStatus == null ? 0 : confirmationStatus.hashCode())) * 31;
        n nVar = this.f34284e;
        int hashCode5 = (hashCode4 + (nVar == null ? 0 : nVar.hashCode())) * 31;
        k kVar = this.f34285f;
        if (kVar != null) {
            i10 = kVar.hashCode();
        }
        return hashCode5 + i10;
    }

    public final ConfirmationStatus i() {
        return this.f34283d;
    }

    public final ConfirmationType k() {
        return this.f34281b;
    }

    public final k m() {
        return this.f34285f;
    }

    public final n o() {
        return this.f34284e;
    }

    public final EKycFlowStatus q() {
        return this.f34280a;
    }

    @NotNull
    public String toString() {
        return "SubmitApplicantDataResponse(status=" + this.f34280a + ", confirmationType=" + this.f34281b + ", confirmationId=" + this.f34282c + ", confirmationStatus=" + this.f34283d + ", otpConfirmation=" + this.f34284e + ", oAuthConfirmation=" + this.f34285f + ')';
    }

    public y(EKycFlowStatus eKycFlowStatus, ConfirmationType confirmationType, String str, ConfirmationStatus confirmationStatus, n nVar, k kVar) {
        this.f34280a = eKycFlowStatus;
        this.f34281b = confirmationType;
        this.f34282c = str;
        this.f34283d = confirmationStatus;
        this.f34284e = nVar;
        this.f34285f = kVar;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ y(com.sumsub.sns.core.data.source.applicant.remote.EKycFlowStatus r6, com.sumsub.sns.core.data.source.applicant.remote.ConfirmationType r7, java.lang.String r8, com.sumsub.sns.core.data.source.applicant.remote.ConfirmationStatus r9, com.sumsub.sns.core.data.source.applicant.remote.n r10, com.sumsub.sns.core.data.source.applicant.remote.k r11, int r12, kotlin.jvm.internal.DefaultConstructorMarker r13) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.source.applicant.remote.y.<init>(com.sumsub.sns.core.data.source.applicant.remote.EKycFlowStatus, com.sumsub.sns.core.data.source.applicant.remote.ConfirmationType, java.lang.String, com.sumsub.sns.core.data.source.applicant.remote.ConfirmationStatus, com.sumsub.sns.core.data.source.applicant.remote.n, com.sumsub.sns.core.data.source.applicant.remote.k, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
