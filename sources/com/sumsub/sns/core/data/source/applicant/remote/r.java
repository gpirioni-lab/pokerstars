package com.sumsub.sns.core.data.source.applicant.remote;

import android.os.Parcel;
import android.os.Parcelable;
import com.sumsub.sns.core.data.source.applicant.remote.w;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.i0;
import kotlinx.serialization.internal.p1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import wn.j;
import yn.d;

@Metadata(bv = {}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 D2\u00020\u0001:\u0002\b\u001cBm\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010=\u001a\n\u0012\u0004\u0012\u000207\u0018\u000106¢\u0006\u0004\b>\u0010?B\u0001\b\u0017\u0012\u0006\u0010@\u001a\u00020\u000b\u0012\n\b\u0001\u0010\u001b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u001f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010#\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010)\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0001\u0010-\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u00101\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u00105\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0001\u0010=\u001a\n\u0012\u0004\u0012\u000207\u0018\u000106\u0012\b\u0010B\u001a\u0004\u0018\u00010A¢\u0006\u0004\b>\u0010CJ!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u0011\u001a\u00020\u000bHÖ\u0001J\u0019\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000bHÖ\u0001R\"\u0010\u001b\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u0016\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018R\"\u0010\u001f\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010\u0016\u0012\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001d\u0010\u0018R\"\u0010#\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b \u0010\u0016\u0012\u0004\b\"\u0010\u001a\u001a\u0004\b!\u0010\u0018R\"\u0010)\u001a\u0004\u0018\u00010\u000f8\u0006X\u0004¢\u0006\u0012\n\u0004\b$\u0010%\u0012\u0004\b(\u0010\u001a\u001a\u0004\b&\u0010'R\"\u0010-\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b*\u0010\u0016\u0012\u0004\b,\u0010\u001a\u001a\u0004\b+\u0010\u0018R\"\u00101\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b.\u0010\u0016\u0012\u0004\b0\u0010\u001a\u001a\u0004\b/\u0010\u0018R\"\u00105\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b2\u0010\u0016\u0012\u0004\b4\u0010\u001a\u001a\u0004\b3\u0010\u0018R(\u0010=\u001a\n\u0012\u0004\u0012\u000207\u0018\u0001068\u0006X\u0004¢\u0006\u0012\n\u0004\b8\u00109\u0012\u0004\b<\u0010\u001a\u001a\u0004\b:\u0010;¨\u0006E"}, d2 = {"Lcom/sumsub/sns/core/data/source/applicant/remote/r;", "Landroid/os/Parcelable;", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "writeToParcel", "Ljava/lang/String;", "q", "()Ljava/lang/String;", "getInternalId$annotations", "()V", "internalId", "b", "o", "getId$annotations", "id", "c", "i", "getClientId$annotations", "clientId", "d", "Ljava/lang/Boolean;", "s", "()Ljava/lang/Boolean;", "getModifiable$annotations", "modifiable", "e", "k", "getCreatedAt$annotations", "createdAt", "f", "w", "getTitle$annotations", "title", "g", "m", "getDesc$annotations", "desc", "", "Lcom/sumsub/sns/core/data/source/applicant/remote/w;", "h", "Ljava/util/List;", "u", "()Ljava/util/List;", "getSections$annotations", "sections", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public final class r implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<r> CREATOR = new c();
    @NotNull
    public static final b Companion = new b((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final String f34235a;

    /* renamed from: b  reason: collision with root package name */
    private final String f34236b;

    /* renamed from: c  reason: collision with root package name */
    private final String f34237c;

    /* renamed from: d  reason: collision with root package name */
    private final Boolean f34238d;

    /* renamed from: e  reason: collision with root package name */
    private final String f34239e;

    /* renamed from: f  reason: collision with root package name */
    private final String f34240f;

    /* renamed from: g  reason: collision with root package name */
    private final String f34241g;

    /* renamed from: h  reason: collision with root package name */
    private final List<w> f34242h;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/source/applicant/remote/QuestionnaireResponse.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/source/applicant/remote/r;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements i0<r> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f34243a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f34244b;

        static {
            a aVar = new a();
            f34243a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.source.applicant.remote.QuestionnaireResponse", aVar, 8);
            pluginGeneratedSerialDescriptor.k("_id", true);
            pluginGeneratedSerialDescriptor.k(TtmlNode.ATTR_ID, true);
            pluginGeneratedSerialDescriptor.k("clientId", true);
            pluginGeneratedSerialDescriptor.k("modifiable", true);
            pluginGeneratedSerialDescriptor.k("createdAt", true);
            pluginGeneratedSerialDescriptor.k("title", true);
            pluginGeneratedSerialDescriptor.k("desc", true);
            pluginGeneratedSerialDescriptor.k("sections", true);
            f34244b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        /* JADX WARNING: Code restructure failed: missing block: B:18:0x00bb, code lost:
            r3 = 7;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:24:0x0056, code lost:
            r9 = r9;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:27:0x0056, code lost:
            r9 = r9;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:28:0x0056, code lost:
            r9 = r9;
         */
        /* JADX WARNING: Multi-variable type inference failed */
        @org.jetbrains.annotations.NotNull
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.sumsub.sns.core.data.source.applicant.remote.r deserialize(@org.jetbrains.annotations.NotNull yn.e r18) {
            /*
                r17 = this;
                kotlinx.serialization.descriptors.f r0 = r17.getDescriptor()
                r1 = r18
                yn.c r1 = r1.b(r0)
                boolean r2 = r1.o()
                r3 = 7
                r4 = 6
                r5 = 5
                r6 = 3
                r7 = 4
                r8 = 2
                r9 = 0
                r10 = 1
                r11 = 0
                if (r2 == 0) goto L_0x004c
                kotlinx.serialization.internal.e2 r2 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r9 = r1.p(r0, r9, r2, r11)
                java.lang.Object r10 = r1.p(r0, r10, r2, r11)
                java.lang.Object r8 = r1.p(r0, r8, r2, r11)
                kotlinx.serialization.internal.i r12 = kotlinx.serialization.internal.i.f43529a
                java.lang.Object r6 = r1.p(r0, r6, r12, r11)
                java.lang.Object r7 = r1.p(r0, r7, r2, r11)
                java.lang.Object r5 = r1.p(r0, r5, r2, r11)
                java.lang.Object r2 = r1.p(r0, r4, r2, r11)
                kotlinx.serialization.internal.f r4 = new kotlinx.serialization.internal.f
                com.sumsub.sns.core.data.source.applicant.remote.w$a r12 = com.sumsub.sns.core.data.source.applicant.remote.w.a.f34275a
                r4.<init>(r12)
                java.lang.Object r3 = r1.p(r0, r3, r4, r11)
                r4 = 255(0xff, float:3.57E-43)
                r11 = r9
                r9 = r5
                r5 = 255(0xff, float:3.57E-43)
                goto L_0x00cb
            L_0x004c:
                r8 = r11
                r9 = r8
                r10 = r9
                r12 = r10
                r13 = r12
                r14 = r13
                r15 = r14
                r2 = 0
                r16 = 1
            L_0x0056:
                if (r16 == 0) goto L_0x00c4
                int r6 = r1.n(r0)
                switch(r6) {
                    case -1: goto L_0x00be;
                    case 0: goto L_0x00b1;
                    case 1: goto L_0x00a6;
                    case 2: goto L_0x009b;
                    case 3: goto L_0x0091;
                    case 4: goto L_0x0087;
                    case 5: goto L_0x007c;
                    case 6: goto L_0x0073;
                    case 7: goto L_0x0065;
                    default: goto L_0x005f;
                }
            L_0x005f:
                wn.r r0 = new wn.r
                r0.<init>((int) r6)
                throw r0
            L_0x0065:
                kotlinx.serialization.internal.f r6 = new kotlinx.serialization.internal.f
                com.sumsub.sns.core.data.source.applicant.remote.w$a r7 = com.sumsub.sns.core.data.source.applicant.remote.w.a.f34275a
                r6.<init>(r7)
                java.lang.Object r8 = r1.p(r0, r3, r6, r8)
                r2 = r2 | 128(0x80, float:1.794E-43)
                goto L_0x0084
            L_0x0073:
                kotlinx.serialization.internal.e2 r6 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r10 = r1.p(r0, r4, r6, r10)
                r2 = r2 | 64
                goto L_0x0084
            L_0x007c:
                kotlinx.serialization.internal.e2 r6 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r9 = r1.p(r0, r5, r6, r9)
                r2 = r2 | 32
            L_0x0084:
                r6 = 3
                r7 = 4
                goto L_0x0056
            L_0x0087:
                kotlinx.serialization.internal.e2 r6 = kotlinx.serialization.internal.e2.f43502a
                r7 = 4
                java.lang.Object r15 = r1.p(r0, r7, r6, r15)
                r2 = r2 | 16
                goto L_0x00bc
            L_0x0091:
                kotlinx.serialization.internal.i r6 = kotlinx.serialization.internal.i.f43529a
                r3 = 3
                java.lang.Object r14 = r1.p(r0, r3, r6, r14)
                r2 = r2 | 8
                goto L_0x00bb
            L_0x009b:
                r3 = 3
                kotlinx.serialization.internal.e2 r6 = kotlinx.serialization.internal.e2.f43502a
                r3 = 2
                java.lang.Object r13 = r1.p(r0, r3, r6, r13)
                r2 = r2 | 4
                goto L_0x00bb
            L_0x00a6:
                r3 = 2
                kotlinx.serialization.internal.e2 r6 = kotlinx.serialization.internal.e2.f43502a
                r3 = 1
                java.lang.Object r12 = r1.p(r0, r3, r6, r12)
                r2 = r2 | 2
                goto L_0x00bb
            L_0x00b1:
                r3 = 1
                kotlinx.serialization.internal.e2 r6 = kotlinx.serialization.internal.e2.f43502a
                r3 = 0
                java.lang.Object r11 = r1.p(r0, r3, r6, r11)
                r2 = r2 | 1
            L_0x00bb:
                r3 = 7
            L_0x00bc:
                r6 = 3
                goto L_0x0056
            L_0x00be:
                r3 = 0
                r3 = 7
                r6 = 3
                r16 = 0
                goto L_0x0056
            L_0x00c4:
                r5 = r2
                r3 = r8
                r2 = r10
                r10 = r12
                r8 = r13
                r6 = r14
                r7 = r15
            L_0x00cb:
                r1.c(r0)
                com.sumsub.sns.core.data.source.applicant.remote.r r0 = new com.sumsub.sns.core.data.source.applicant.remote.r
                r1 = r11
                java.lang.String r1 = (java.lang.String) r1
                java.lang.String r10 = (java.lang.String) r10
                java.lang.String r8 = (java.lang.String) r8
                r11 = r6
                java.lang.Boolean r11 = (java.lang.Boolean) r11
                r12 = r7
                java.lang.String r12 = (java.lang.String) r12
                r13 = r9
                java.lang.String r13 = (java.lang.String) r13
                java.lang.String r2 = (java.lang.String) r2
                java.util.List r3 = (java.util.List) r3
                r14 = 0
                r4 = r0
                r6 = r1
                r7 = r10
                r9 = r11
                r10 = r12
                r11 = r13
                r12 = r2
                r13 = r3
                r4.<init>((int) r5, (java.lang.String) r6, (java.lang.String) r7, (java.lang.String) r8, (java.lang.Boolean) r9, (java.lang.String) r10, (java.lang.String) r11, (java.lang.String) r12, (java.util.List) r13, (kotlinx.serialization.internal.z1) r14)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.source.applicant.remote.r.a.deserialize(yn.e):com.sumsub.sns.core.data.source.applicant.remote.r");
        }

        @NotNull
        public wn.c<?>[] childSerializers() {
            e2 e2Var = e2.f43502a;
            return new wn.c[]{xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(i.f43529a), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(new kotlinx.serialization.internal.f(w.a.f34275a))};
        }

        @NotNull
        public f getDescriptor() {
            return f34244b;
        }

        @NotNull
        public wn.c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }

        /* renamed from: a */
        public void serialize(@NotNull yn.f fVar, @NotNull r rVar) {
            f descriptor = getDescriptor();
            d b10 = fVar.b(descriptor);
            r.a(rVar, b10, descriptor);
            b10.c(descriptor);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/source/applicant/remote/r$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/source/applicant/remote/r;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final wn.c<r> serializer() {
            return a.f34243a;
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class c implements Parcelable.Creator<r> {
        @NotNull
        /* renamed from: a */
        public final r createFromParcel(@NotNull Parcel parcel) {
            Boolean bool;
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            ArrayList arrayList = null;
            if (parcel.readInt() == 0) {
                bool = null;
            } else {
                bool = Boolean.valueOf(parcel.readInt() != 0);
            }
            String readString4 = parcel.readString();
            String readString5 = parcel.readString();
            String readString6 = parcel.readString();
            if (parcel.readInt() != 0) {
                int readInt = parcel.readInt();
                arrayList = new ArrayList(readInt);
                for (int i10 = 0; i10 != readInt; i10++) {
                    arrayList.add(w.CREATOR.createFromParcel(parcel));
                }
            }
            return new r(readString, readString2, readString3, bool, readString4, readString5, readString6, arrayList);
        }

        @NotNull
        /* renamed from: a */
        public final r[] newArray(int i10) {
            return new r[i10];
        }
    }

    public r() {
        this((String) null, (String) null, (String) null, (Boolean) null, (String) null, (String) null, (String) null, (List) null, 255, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ r(int i10, String str, String str2, String str3, Boolean bool, String str4, String str5, String str6, List list, z1 z1Var) {
        if ((i10 & 0) != 0) {
            p1.a(i10, 0, a.f34243a.getDescriptor());
        }
        if ((i10 & 1) == 0) {
            this.f34235a = null;
        } else {
            this.f34235a = str;
        }
        if ((i10 & 2) == 0) {
            this.f34236b = null;
        } else {
            this.f34236b = str2;
        }
        if ((i10 & 4) == 0) {
            this.f34237c = null;
        } else {
            this.f34237c = str3;
        }
        if ((i10 & 8) == 0) {
            this.f34238d = null;
        } else {
            this.f34238d = bool;
        }
        if ((i10 & 16) == 0) {
            this.f34239e = null;
        } else {
            this.f34239e = str4;
        }
        if ((i10 & 32) == 0) {
            this.f34240f = null;
        } else {
            this.f34240f = str5;
        }
        if ((i10 & 64) == 0) {
            this.f34241g = null;
        } else {
            this.f34241g = str6;
        }
        if ((i10 & 128) == 0) {
            this.f34242h = null;
        } else {
            this.f34242h = list;
        }
    }

    public static final void a(@NotNull r rVar, @NotNull d dVar, @NotNull f fVar) {
        boolean z10 = false;
        if (dVar.z(fVar, 0) || rVar.f34235a != null) {
            dVar.i(fVar, 0, e2.f43502a, rVar.f34235a);
        }
        if (dVar.z(fVar, 1) || rVar.f34236b != null) {
            dVar.i(fVar, 1, e2.f43502a, rVar.f34236b);
        }
        if (dVar.z(fVar, 2) || rVar.f34237c != null) {
            dVar.i(fVar, 2, e2.f43502a, rVar.f34237c);
        }
        if (dVar.z(fVar, 3) || rVar.f34238d != null) {
            dVar.i(fVar, 3, i.f43529a, rVar.f34238d);
        }
        if (dVar.z(fVar, 4) || rVar.f34239e != null) {
            dVar.i(fVar, 4, e2.f43502a, rVar.f34239e);
        }
        if (dVar.z(fVar, 5) || rVar.f34240f != null) {
            dVar.i(fVar, 5, e2.f43502a, rVar.f34240f);
        }
        if (dVar.z(fVar, 6) || rVar.f34241g != null) {
            dVar.i(fVar, 6, e2.f43502a, rVar.f34241g);
        }
        if (dVar.z(fVar, 7) || rVar.f34242h != null) {
            z10 = true;
        }
        if (z10) {
            dVar.i(fVar, 7, new kotlinx.serialization.internal.f(w.a.f34275a), rVar.f34242h);
        }
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Intrinsics.a(this.f34235a, rVar.f34235a) && Intrinsics.a(this.f34236b, rVar.f34236b) && Intrinsics.a(this.f34237c, rVar.f34237c) && Intrinsics.a(this.f34238d, rVar.f34238d) && Intrinsics.a(this.f34239e, rVar.f34239e) && Intrinsics.a(this.f34240f, rVar.f34240f) && Intrinsics.a(this.f34241g, rVar.f34241g) && Intrinsics.a(this.f34242h, rVar.f34242h);
    }

    public int hashCode() {
        String str = this.f34235a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f34236b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f34237c;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.f34238d;
        int hashCode4 = (hashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str4 = this.f34239e;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f34240f;
        int hashCode6 = (hashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f34241g;
        int hashCode7 = (hashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        List<w> list = this.f34242h;
        if (list != null) {
            i10 = list.hashCode();
        }
        return hashCode7 + i10;
    }

    public final String m() {
        return this.f34241g;
    }

    public final String o() {
        return this.f34236b;
    }

    @NotNull
    public String toString() {
        return "QuestionnaireResponse(internalId=" + this.f34235a + ", id=" + this.f34236b + ", clientId=" + this.f34237c + ", modifiable=" + this.f34238d + ", createdAt=" + this.f34239e + ", title=" + this.f34240f + ", desc=" + this.f34241g + ", sections=" + this.f34242h + ')';
    }

    public final List<w> u() {
        return this.f34242h;
    }

    public final String w() {
        return this.f34240f;
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        parcel.writeString(this.f34235a);
        parcel.writeString(this.f34236b);
        parcel.writeString(this.f34237c);
        Boolean bool = this.f34238d;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        parcel.writeString(this.f34239e);
        parcel.writeString(this.f34240f);
        parcel.writeString(this.f34241g);
        List<w> list = this.f34242h;
        if (list == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(list.size());
        for (w writeToParcel : list) {
            writeToParcel.writeToParcel(parcel, i10);
        }
    }

    public r(String str, String str2, String str3, Boolean bool, String str4, String str5, String str6, List<w> list) {
        this.f34235a = str;
        this.f34236b = str2;
        this.f34237c = str3;
        this.f34238d = bool;
        this.f34239e = str4;
        this.f34240f = str5;
        this.f34241g = str6;
        this.f34242h = list;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ r(java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.Boolean r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.util.List r17, int r18, kotlin.jvm.internal.DefaultConstructorMarker r19) {
        /*
            r9 = this;
            r0 = r18
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r10
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r11
        L_0x0011:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0017
            r4 = r2
            goto L_0x0018
        L_0x0017:
            r4 = r12
        L_0x0018:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x001e
            r5 = r2
            goto L_0x001f
        L_0x001e:
            r5 = r13
        L_0x001f:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0025
            r6 = r2
            goto L_0x0026
        L_0x0025:
            r6 = r14
        L_0x0026:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x002c
            r7 = r2
            goto L_0x002d
        L_0x002c:
            r7 = r15
        L_0x002d:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0033
            r8 = r2
            goto L_0x0035
        L_0x0033:
            r8 = r16
        L_0x0035:
            r0 = r0 & 128(0x80, float:1.794E-43)
            if (r0 == 0) goto L_0x003a
            goto L_0x003c
        L_0x003a:
            r2 = r17
        L_0x003c:
            r10 = r9
            r11 = r1
            r12 = r3
            r13 = r4
            r14 = r5
            r15 = r6
            r16 = r7
            r17 = r8
            r18 = r2
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.source.applicant.remote.r.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.Boolean, java.lang.String, java.lang.String, java.lang.String, java.util.List, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
