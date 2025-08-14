package com.sumsub.sns.core.data.source.applicant.remote;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.internal.i0;
import kotlinx.serialization.internal.p1;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import wn.j;
import yn.d;

@Metadata(bv = {}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 G2\u00020\u0001:\u0002\b\u001cBs\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010@\u001a\u0004\u0018\u00010:¢\u0006\u0004\bA\u0010BB\u0001\b\u0017\u0012\u0006\u0010C\u001a\u00020\u000b\u0012\n\b\u0001\u0010\u001b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u001f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010#\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010'\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010+\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010/\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u00103\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u00109\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0001\u0010@\u001a\u0004\u0018\u00010:\u0012\b\u0010E\u001a\u0004\u0018\u00010D¢\u0006\u0004\bA\u0010FJ!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u0011\u001a\u00020\u000bHÖ\u0001J\u0019\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000bHÖ\u0001R\"\u0010\u001b\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u0016\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018R\"\u0010\u001f\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010\u0016\u0012\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001d\u0010\u0018R\"\u0010#\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b \u0010\u0016\u0012\u0004\b\"\u0010\u001a\u001a\u0004\b!\u0010\u0018R\"\u0010'\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b$\u0010\u0016\u0012\u0004\b&\u0010\u001a\u001a\u0004\b%\u0010\u0018R\"\u0010+\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b(\u0010\u0016\u0012\u0004\b*\u0010\u001a\u001a\u0004\b)\u0010\u0018R\"\u0010/\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b,\u0010\u0016\u0012\u0004\b.\u0010\u001a\u001a\u0004\b-\u0010\u0018R\"\u00103\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b0\u0010\u0016\u0012\u0004\b2\u0010\u001a\u001a\u0004\b1\u0010\u0018R\"\u00109\u001a\u0004\u0018\u00010\u000b8\u0006X\u0004¢\u0006\u0012\n\u0004\b4\u00105\u0012\u0004\b8\u0010\u001a\u001a\u0004\b6\u00107R\"\u0010@\u001a\u0004\u0018\u00010:8\u0006X\u0004¢\u0006\u0012\n\u0004\b;\u0010<\u0012\u0004\b?\u0010\u001a\u001a\u0004\b=\u0010>¨\u0006H"}, d2 = {"Lcom/sumsub/sns/core/data/source/applicant/remote/v;", "Landroid/os/Parcelable;", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "writeToParcel", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "getId$annotations", "()V", "id", "b", "j", "getCreatedAt$annotations", "createdAt", "c", "n", "getIdentifier$annotations", "identifier", "d", "p", "getIdentifierType$annotations", "identifierType", "e", "v", "getTargetType$annotations", "targetType", "f", "r", "getStatus$annotations", "status", "g", "t", "getTargetId$annotations", "targetId", "h", "Ljava/lang/Integer;", "z", "()Ljava/lang/Integer;", "getVerificationCodeLength$annotations", "verificationCodeLength", "", "i", "Ljava/lang/Long;", "x", "()Ljava/lang/Long;", "getTimeToResendInSec$annotations", "timeToResendInSec", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public final class v implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<v> CREATOR = new c();
    @NotNull
    public static final b Companion = new b((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final String f34257a;

    /* renamed from: b  reason: collision with root package name */
    private final String f34258b;

    /* renamed from: c  reason: collision with root package name */
    private final String f34259c;

    /* renamed from: d  reason: collision with root package name */
    private final String f34260d;

    /* renamed from: e  reason: collision with root package name */
    private final String f34261e;

    /* renamed from: f  reason: collision with root package name */
    private final String f34262f;

    /* renamed from: g  reason: collision with root package name */
    private final String f34263g;

    /* renamed from: h  reason: collision with root package name */
    private final Integer f34264h;

    /* renamed from: i  reason: collision with root package name */
    private final Long f34265i;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/source/applicant/remote/RequestCodeResponse.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/source/applicant/remote/v;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements i0<v> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f34266a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f34267b;

        static {
            a aVar = new a();
            f34266a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.source.applicant.remote.RequestCodeResponse", aVar, 9);
            pluginGeneratedSerialDescriptor.k(TtmlNode.ATTR_ID, true);
            pluginGeneratedSerialDescriptor.k("createdAt", true);
            pluginGeneratedSerialDescriptor.k("identifier", true);
            pluginGeneratedSerialDescriptor.k("identifierType", true);
            pluginGeneratedSerialDescriptor.k("targetType", true);
            pluginGeneratedSerialDescriptor.k("status", true);
            pluginGeneratedSerialDescriptor.k("targetId", true);
            pluginGeneratedSerialDescriptor.k("verificationCodeLength", true);
            pluginGeneratedSerialDescriptor.k("timeToResendInSec", true);
            f34267b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        /* JADX WARNING: Multi-variable type inference failed */
        @org.jetbrains.annotations.NotNull
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.sumsub.sns.core.data.source.applicant.remote.v deserialize(@org.jetbrains.annotations.NotNull yn.e r21) {
            /*
                r20 = this;
                kotlinx.serialization.descriptors.f r0 = r20.getDescriptor()
                r1 = r21
                yn.c r1 = r1.b(r0)
                boolean r2 = r1.o()
                r3 = 7
                r4 = 6
                r5 = 5
                r6 = 3
                r7 = 8
                r8 = 4
                r9 = 2
                r10 = 0
                r11 = 1
                r12 = 0
                if (r2 == 0) goto L_0x004d
                kotlinx.serialization.internal.e2 r2 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r10 = r1.p(r0, r10, r2, r12)
                java.lang.Object r11 = r1.p(r0, r11, r2, r12)
                java.lang.Object r9 = r1.p(r0, r9, r2, r12)
                java.lang.Object r6 = r1.p(r0, r6, r2, r12)
                java.lang.Object r8 = r1.p(r0, r8, r2, r12)
                java.lang.Object r5 = r1.p(r0, r5, r2, r12)
                java.lang.Object r2 = r1.p(r0, r4, r2, r12)
                kotlinx.serialization.internal.r0 r4 = kotlinx.serialization.internal.r0.f43577a
                java.lang.Object r3 = r1.p(r0, r3, r4, r12)
                kotlinx.serialization.internal.b1 r4 = kotlinx.serialization.internal.b1.f43468a
                java.lang.Object r4 = r1.p(r0, r7, r4, r12)
                r7 = 511(0x1ff, float:7.16E-43)
                r12 = r10
                r10 = r8
                r8 = 511(0x1ff, float:7.16E-43)
                goto L_0x00d3
            L_0x004d:
                r6 = r12
                r8 = r6
                r9 = r8
                r10 = r9
                r11 = r10
                r13 = r11
                r14 = r13
                r15 = r14
                r2 = 0
                r19 = 1
            L_0x0058:
                if (r19 == 0) goto L_0x00cb
                int r5 = r1.n(r0)
                switch(r5) {
                    case -1: goto L_0x00c5;
                    case 0: goto L_0x00b8;
                    case 1: goto L_0x00ad;
                    case 2: goto L_0x00a2;
                    case 3: goto L_0x0097;
                    case 4: goto L_0x008c;
                    case 5: goto L_0x0082;
                    case 6: goto L_0x0079;
                    case 7: goto L_0x0070;
                    case 8: goto L_0x0067;
                    default: goto L_0x0061;
                }
            L_0x0061:
                wn.r r0 = new wn.r
                r0.<init>((int) r5)
                throw r0
            L_0x0067:
                kotlinx.serialization.internal.b1 r5 = kotlinx.serialization.internal.b1.f43468a
                java.lang.Object r8 = r1.p(r0, r7, r5, r8)
                r2 = r2 | 256(0x100, float:3.59E-43)
                goto L_0x00c3
            L_0x0070:
                kotlinx.serialization.internal.r0 r5 = kotlinx.serialization.internal.r0.f43577a
                java.lang.Object r6 = r1.p(r0, r3, r5, r6)
                r2 = r2 | 128(0x80, float:1.794E-43)
                goto L_0x00c3
            L_0x0079:
                kotlinx.serialization.internal.e2 r5 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r9 = r1.p(r0, r4, r5, r9)
                r2 = r2 | 64
                goto L_0x00c3
            L_0x0082:
                kotlinx.serialization.internal.e2 r5 = kotlinx.serialization.internal.e2.f43502a
                r3 = 5
                java.lang.Object r11 = r1.p(r0, r3, r5, r11)
                r2 = r2 | 32
                goto L_0x00c2
            L_0x008c:
                r3 = 5
                kotlinx.serialization.internal.e2 r5 = kotlinx.serialization.internal.e2.f43502a
                r3 = 4
                java.lang.Object r10 = r1.p(r0, r3, r5, r10)
                r2 = r2 | 16
                goto L_0x00c2
            L_0x0097:
                r3 = 4
                kotlinx.serialization.internal.e2 r5 = kotlinx.serialization.internal.e2.f43502a
                r3 = 3
                java.lang.Object r15 = r1.p(r0, r3, r5, r15)
                r2 = r2 | 8
                goto L_0x00c2
            L_0x00a2:
                r3 = 3
                kotlinx.serialization.internal.e2 r5 = kotlinx.serialization.internal.e2.f43502a
                r3 = 2
                java.lang.Object r14 = r1.p(r0, r3, r5, r14)
                r2 = r2 | 4
                goto L_0x00c2
            L_0x00ad:
                r3 = 2
                kotlinx.serialization.internal.e2 r5 = kotlinx.serialization.internal.e2.f43502a
                r3 = 1
                java.lang.Object r13 = r1.p(r0, r3, r5, r13)
                r2 = r2 | 2
                goto L_0x00c2
            L_0x00b8:
                r3 = 1
                kotlinx.serialization.internal.e2 r5 = kotlinx.serialization.internal.e2.f43502a
                r3 = 0
                java.lang.Object r12 = r1.p(r0, r3, r5, r12)
                r2 = r2 | 1
            L_0x00c2:
                r3 = 7
            L_0x00c3:
                r5 = 5
                goto L_0x0058
            L_0x00c5:
                r3 = 0
                r3 = 7
                r5 = 5
                r19 = 0
                goto L_0x0058
            L_0x00cb:
                r3 = r6
                r4 = r8
                r5 = r11
                r11 = r13
                r6 = r15
                r8 = r2
                r2 = r9
                r9 = r14
            L_0x00d3:
                r1.c(r0)
                com.sumsub.sns.core.data.source.applicant.remote.v r0 = new com.sumsub.sns.core.data.source.applicant.remote.v
                r1 = r12
                java.lang.String r1 = (java.lang.String) r1
                java.lang.String r11 = (java.lang.String) r11
                r12 = r9
                java.lang.String r12 = (java.lang.String) r12
                java.lang.String r6 = (java.lang.String) r6
                r13 = r10
                java.lang.String r13 = (java.lang.String) r13
                r14 = r5
                java.lang.String r14 = (java.lang.String) r14
                r15 = r2
                java.lang.String r15 = (java.lang.String) r15
                r16 = r3
                java.lang.Integer r16 = (java.lang.Integer) r16
                r17 = r4
                java.lang.Long r17 = (java.lang.Long) r17
                r18 = 0
                r7 = r0
                r9 = r1
                r10 = r11
                r11 = r12
                r12 = r6
                r7.<init>((int) r8, (java.lang.String) r9, (java.lang.String) r10, (java.lang.String) r11, (java.lang.String) r12, (java.lang.String) r13, (java.lang.String) r14, (java.lang.String) r15, (java.lang.Integer) r16, (java.lang.Long) r17, (kotlinx.serialization.internal.z1) r18)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.source.applicant.remote.v.a.deserialize(yn.e):com.sumsub.sns.core.data.source.applicant.remote.v");
        }

        @NotNull
        public wn.c<?>[] childSerializers() {
            e2 e2Var = e2.f43502a;
            return new wn.c[]{xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(r0.f43577a), xn.a.t(b1.f43468a)};
        }

        @NotNull
        public f getDescriptor() {
            return f34267b;
        }

        @NotNull
        public wn.c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }

        /* renamed from: a */
        public void serialize(@NotNull yn.f fVar, @NotNull v vVar) {
            f descriptor = getDescriptor();
            d b10 = fVar.b(descriptor);
            v.a(vVar, b10, descriptor);
            b10.c(descriptor);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/source/applicant/remote/v$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/source/applicant/remote/v;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final wn.c<v> serializer() {
            return a.f34266a;
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class c implements Parcelable.Creator<v> {
        @NotNull
        /* renamed from: a */
        public final v createFromParcel(@NotNull Parcel parcel) {
            return new v(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()));
        }

        @NotNull
        /* renamed from: a */
        public final v[] newArray(int i10) {
            return new v[i10];
        }
    }

    public v() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (Long) null, 511, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ v(int i10, String str, String str2, String str3, String str4, String str5, String str6, String str7, Integer num, Long l10, z1 z1Var) {
        if ((i10 & 0) != 0) {
            p1.a(i10, 0, a.f34266a.getDescriptor());
        }
        if ((i10 & 1) == 0) {
            this.f34257a = null;
        } else {
            this.f34257a = str;
        }
        if ((i10 & 2) == 0) {
            this.f34258b = null;
        } else {
            this.f34258b = str2;
        }
        if ((i10 & 4) == 0) {
            this.f34259c = null;
        } else {
            this.f34259c = str3;
        }
        if ((i10 & 8) == 0) {
            this.f34260d = null;
        } else {
            this.f34260d = str4;
        }
        if ((i10 & 16) == 0) {
            this.f34261e = null;
        } else {
            this.f34261e = str5;
        }
        if ((i10 & 32) == 0) {
            this.f34262f = null;
        } else {
            this.f34262f = str6;
        }
        if ((i10 & 64) == 0) {
            this.f34263g = null;
        } else {
            this.f34263g = str7;
        }
        if ((i10 & 128) == 0) {
            this.f34264h = null;
        } else {
            this.f34264h = num;
        }
        if ((i10 & 256) == 0) {
            this.f34265i = null;
        } else {
            this.f34265i = l10;
        }
    }

    public static final void a(@NotNull v vVar, @NotNull d dVar, @NotNull f fVar) {
        boolean z10 = false;
        if (dVar.z(fVar, 0) || vVar.f34257a != null) {
            dVar.i(fVar, 0, e2.f43502a, vVar.f34257a);
        }
        if (dVar.z(fVar, 1) || vVar.f34258b != null) {
            dVar.i(fVar, 1, e2.f43502a, vVar.f34258b);
        }
        if (dVar.z(fVar, 2) || vVar.f34259c != null) {
            dVar.i(fVar, 2, e2.f43502a, vVar.f34259c);
        }
        if (dVar.z(fVar, 3) || vVar.f34260d != null) {
            dVar.i(fVar, 3, e2.f43502a, vVar.f34260d);
        }
        if (dVar.z(fVar, 4) || vVar.f34261e != null) {
            dVar.i(fVar, 4, e2.f43502a, vVar.f34261e);
        }
        if (dVar.z(fVar, 5) || vVar.f34262f != null) {
            dVar.i(fVar, 5, e2.f43502a, vVar.f34262f);
        }
        if (dVar.z(fVar, 6) || vVar.f34263g != null) {
            dVar.i(fVar, 6, e2.f43502a, vVar.f34263g);
        }
        if (dVar.z(fVar, 7) || vVar.f34264h != null) {
            dVar.i(fVar, 7, r0.f43577a, vVar.f34264h);
        }
        if (dVar.z(fVar, 8) || vVar.f34265i != null) {
            z10 = true;
        }
        if (z10) {
            dVar.i(fVar, 8, b1.f43468a, vVar.f34265i);
        }
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return Intrinsics.a(this.f34257a, vVar.f34257a) && Intrinsics.a(this.f34258b, vVar.f34258b) && Intrinsics.a(this.f34259c, vVar.f34259c) && Intrinsics.a(this.f34260d, vVar.f34260d) && Intrinsics.a(this.f34261e, vVar.f34261e) && Intrinsics.a(this.f34262f, vVar.f34262f) && Intrinsics.a(this.f34263g, vVar.f34263g) && Intrinsics.a(this.f34264h, vVar.f34264h) && Intrinsics.a(this.f34265i, vVar.f34265i);
    }

    public int hashCode() {
        String str = this.f34257a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f34258b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f34259c;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f34260d;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f34261e;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f34262f;
        int hashCode6 = (hashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f34263g;
        int hashCode7 = (hashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num = this.f34264h;
        int hashCode8 = (hashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        Long l10 = this.f34265i;
        if (l10 != null) {
            i10 = l10.hashCode();
        }
        return hashCode8 + i10;
    }

    public final String l() {
        return this.f34257a;
    }

    public final String n() {
        return this.f34259c;
    }

    public final String p() {
        return this.f34260d;
    }

    public final String r() {
        return this.f34262f;
    }

    @NotNull
    public String toString() {
        return "RequestCodeResponse(id=" + this.f34257a + ", createdAt=" + this.f34258b + ", identifier=" + this.f34259c + ", identifierType=" + this.f34260d + ", targetType=" + this.f34261e + ", status=" + this.f34262f + ", targetId=" + this.f34263g + ", verificationCodeLength=" + this.f34264h + ", timeToResendInSec=" + this.f34265i + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        parcel.writeString(this.f34257a);
        parcel.writeString(this.f34258b);
        parcel.writeString(this.f34259c);
        parcel.writeString(this.f34260d);
        parcel.writeString(this.f34261e);
        parcel.writeString(this.f34262f);
        parcel.writeString(this.f34263g);
        Integer num = this.f34264h;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        Long l10 = this.f34265i;
        if (l10 == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeLong(l10.longValue());
    }

    public final Long x() {
        return this.f34265i;
    }

    public final Integer z() {
        return this.f34264h;
    }

    public v(String str, String str2, String str3, String str4, String str5, String str6, String str7, Integer num, Long l10) {
        this.f34257a = str;
        this.f34258b = str2;
        this.f34259c = str3;
        this.f34260d = str4;
        this.f34261e = str5;
        this.f34262f = str6;
        this.f34263g = str7;
        this.f34264h = num;
        this.f34265i = l10;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ v(java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.Integer r18, java.lang.Long r19, int r20, kotlin.jvm.internal.DefaultConstructorMarker r21) {
        /*
            r10 = this;
            r0 = r20
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r11
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r12
        L_0x0011:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0017
            r4 = r2
            goto L_0x0018
        L_0x0017:
            r4 = r13
        L_0x0018:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x001e
            r5 = r2
            goto L_0x001f
        L_0x001e:
            r5 = r14
        L_0x001f:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0025
            r6 = r2
            goto L_0x0026
        L_0x0025:
            r6 = r15
        L_0x0026:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x002c
            r7 = r2
            goto L_0x002e
        L_0x002c:
            r7 = r16
        L_0x002e:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0034
            r8 = r2
            goto L_0x0036
        L_0x0034:
            r8 = r17
        L_0x0036:
            r9 = r0 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x003c
            r9 = r2
            goto L_0x003e
        L_0x003c:
            r9 = r18
        L_0x003e:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L_0x0043
            goto L_0x0045
        L_0x0043:
            r2 = r19
        L_0x0045:
            r11 = r10
            r12 = r1
            r13 = r3
            r14 = r4
            r15 = r5
            r16 = r6
            r17 = r7
            r18 = r8
            r19 = r9
            r20 = r2
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.source.applicant.remote.v.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, java.lang.Long, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
