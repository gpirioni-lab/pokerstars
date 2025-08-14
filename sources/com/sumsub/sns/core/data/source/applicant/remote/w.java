package com.sumsub.sns.core.data.source.applicant.remote;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.sumsub.sns.core.data.source.applicant.remote.g;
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

@Metadata(bv = {}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 @2\u00020\u0001:\u0002\b\u001cBa\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u000f\u0012\u0010\b\u0002\u00109\u001a\n\u0012\u0004\u0012\u000203\u0018\u000102¢\u0006\u0004\b:\u0010;Bu\b\u0017\u0012\u0006\u0010<\u001a\u00020\u000b\u0012\n\b\u0001\u0010\u001b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\u001f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010#\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010'\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010+\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u00101\u001a\u0004\u0018\u00010\u000f\u0012\u0010\b\u0001\u00109\u001a\n\u0012\u0004\u0012\u000203\u0018\u000102\u0012\b\u0010>\u001a\u0004\u0018\u00010=¢\u0006\u0004\b:\u0010?J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u0011\u001a\u00020\u000bHÖ\u0001J\u0019\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000bHÖ\u0001R\"\u0010\u001b\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u0016\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018R\"\u0010\u001f\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010\u0016\u0012\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001d\u0010\u0018R\"\u0010#\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b \u0010\u0016\u0012\u0004\b\"\u0010\u001a\u001a\u0004\b!\u0010\u0018R\"\u0010'\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b$\u0010\u0016\u0012\u0004\b&\u0010\u001a\u001a\u0004\b%\u0010\u0018R\"\u0010+\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b(\u0010\u0016\u0012\u0004\b*\u0010\u001a\u001a\u0004\b)\u0010\u0018R\"\u00101\u001a\u0004\u0018\u00010\u000f8\u0006X\u0004¢\u0006\u0012\n\u0004\b,\u0010-\u0012\u0004\b0\u0010\u001a\u001a\u0004\b.\u0010/R(\u00109\u001a\n\u0012\u0004\u0012\u000203\u0018\u0001028\u0006X\u0004¢\u0006\u0012\n\u0004\b4\u00105\u0012\u0004\b8\u0010\u001a\u001a\u0004\b6\u00107¨\u0006A"}, d2 = {"Lcom/sumsub/sns/core/data/source/applicant/remote/w;", "Landroid/os/Parcelable;", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "writeToParcel", "Ljava/lang/String;", "p", "()Ljava/lang/String;", "getId$annotations", "()V", "id", "b", "j", "getCreatedAt$annotations", "createdAt", "c", "t", "getTitle$annotations", "title", "d", "n", "getDesc$annotations", "desc", "e", "h", "getCondition$annotations", "condition", "f", "Ljava/lang/Boolean;", "l", "()Ljava/lang/Boolean;", "getDelimiter$annotations", "delimiter", "", "Lcom/sumsub/sns/core/data/source/applicant/remote/g;", "g", "Ljava/util/List;", "r", "()Ljava/util/List;", "getItems$annotations", "items", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public final class w implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<w> CREATOR = new c();
    @NotNull
    public static final b Companion = new b((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final String f34268a;

    /* renamed from: b  reason: collision with root package name */
    private final String f34269b;

    /* renamed from: c  reason: collision with root package name */
    private final String f34270c;

    /* renamed from: d  reason: collision with root package name */
    private final String f34271d;

    /* renamed from: e  reason: collision with root package name */
    private final String f34272e;

    /* renamed from: f  reason: collision with root package name */
    private final Boolean f34273f;

    /* renamed from: g  reason: collision with root package name */
    private final List<g> f34274g;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/source/applicant/remote/Section.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/source/applicant/remote/w;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements i0<w> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f34275a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f34276b;

        static {
            a aVar = new a();
            f34275a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.source.applicant.remote.Section", aVar, 7);
            pluginGeneratedSerialDescriptor.k(TtmlNode.ATTR_ID, true);
            pluginGeneratedSerialDescriptor.k("createdAt", true);
            pluginGeneratedSerialDescriptor.k("title", true);
            pluginGeneratedSerialDescriptor.k("desc", true);
            pluginGeneratedSerialDescriptor.k("condition", true);
            pluginGeneratedSerialDescriptor.k(TtmlNode.RUBY_DELIMITER, true);
            pluginGeneratedSerialDescriptor.k(FirebaseAnalytics.Param.ITEMS, true);
            f34276b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        /* JADX WARNING: Multi-variable type inference failed */
        @org.jetbrains.annotations.NotNull
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.sumsub.sns.core.data.source.applicant.remote.w deserialize(@org.jetbrains.annotations.NotNull yn.e r18) {
            /*
                r17 = this;
                kotlinx.serialization.descriptors.f r0 = r17.getDescriptor()
                r1 = r18
                yn.c r1 = r1.b(r0)
                boolean r2 = r1.o()
                r3 = 6
                r4 = 5
                r5 = 3
                r6 = 4
                r7 = 2
                r8 = 0
                r9 = 1
                r10 = 0
                if (r2 == 0) goto L_0x0046
                kotlinx.serialization.internal.e2 r2 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r8 = r1.p(r0, r8, r2, r10)
                java.lang.Object r9 = r1.p(r0, r9, r2, r10)
                java.lang.Object r7 = r1.p(r0, r7, r2, r10)
                java.lang.Object r5 = r1.p(r0, r5, r2, r10)
                java.lang.Object r2 = r1.p(r0, r6, r2, r10)
                kotlinx.serialization.internal.i r6 = kotlinx.serialization.internal.i.f43529a
                java.lang.Object r4 = r1.p(r0, r4, r6, r10)
                kotlinx.serialization.internal.f r6 = new kotlinx.serialization.internal.f
                com.sumsub.sns.core.data.source.applicant.remote.g$a r11 = com.sumsub.sns.core.data.source.applicant.remote.g.a.f34206a
                r6.<init>(r11)
                java.lang.Object r3 = r1.p(r0, r3, r6, r10)
                r6 = 127(0x7f, float:1.78E-43)
                r12 = r7
                r7 = 127(0x7f, float:1.78E-43)
                goto L_0x00b8
            L_0x0046:
                r8 = r10
                r11 = r8
                r12 = r11
                r13 = r12
                r14 = r13
                r15 = r14
                r2 = 0
                r16 = 1
            L_0x004f:
                if (r16 == 0) goto L_0x00b1
                int r9 = r1.n(r0)
                switch(r9) {
                    case -1: goto L_0x00ab;
                    case 0: goto L_0x009c;
                    case 1: goto L_0x0091;
                    case 2: goto L_0x0087;
                    case 3: goto L_0x007e;
                    case 4: goto L_0x0075;
                    case 5: goto L_0x006c;
                    case 6: goto L_0x005e;
                    default: goto L_0x0058;
                }
            L_0x0058:
                wn.r r0 = new wn.r
                r0.<init>((int) r9)
                throw r0
            L_0x005e:
                kotlinx.serialization.internal.f r9 = new kotlinx.serialization.internal.f
                com.sumsub.sns.core.data.source.applicant.remote.g$a r7 = com.sumsub.sns.core.data.source.applicant.remote.g.a.f34206a
                r9.<init>(r7)
                java.lang.Object r8 = r1.p(r0, r3, r9, r8)
                r2 = r2 | 64
                goto L_0x00a8
            L_0x006c:
                kotlinx.serialization.internal.i r7 = kotlinx.serialization.internal.i.f43529a
                java.lang.Object r15 = r1.p(r0, r4, r7, r15)
                r2 = r2 | 32
                goto L_0x00a8
            L_0x0075:
                kotlinx.serialization.internal.e2 r7 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r14 = r1.p(r0, r6, r7, r14)
                r2 = r2 | 16
                goto L_0x00a8
            L_0x007e:
                kotlinx.serialization.internal.e2 r7 = kotlinx.serialization.internal.e2.f43502a
                java.lang.Object r13 = r1.p(r0, r5, r7, r13)
                r2 = r2 | 8
                goto L_0x00a8
            L_0x0087:
                kotlinx.serialization.internal.e2 r7 = kotlinx.serialization.internal.e2.f43502a
                r9 = 2
                java.lang.Object r12 = r1.p(r0, r9, r7, r12)
                r2 = r2 | 4
                goto L_0x00a8
            L_0x0091:
                r9 = 2
                kotlinx.serialization.internal.e2 r7 = kotlinx.serialization.internal.e2.f43502a
                r3 = 1
                java.lang.Object r11 = r1.p(r0, r3, r7, r11)
                r2 = r2 | 2
                goto L_0x00a7
            L_0x009c:
                r3 = 1
                r9 = 2
                kotlinx.serialization.internal.e2 r7 = kotlinx.serialization.internal.e2.f43502a
                r3 = 0
                java.lang.Object r10 = r1.p(r0, r3, r7, r10)
                r2 = r2 | 1
            L_0x00a7:
                r3 = 6
            L_0x00a8:
                r7 = 2
                r9 = 1
                goto L_0x004f
            L_0x00ab:
                r3 = 0
                r3 = 6
                r9 = 1
                r16 = 0
                goto L_0x004f
            L_0x00b1:
                r7 = r2
                r3 = r8
                r8 = r10
                r9 = r11
                r5 = r13
                r2 = r14
                r4 = r15
            L_0x00b8:
                r1.c(r0)
                com.sumsub.sns.core.data.source.applicant.remote.w r0 = new com.sumsub.sns.core.data.source.applicant.remote.w
                java.lang.String r8 = (java.lang.String) r8
                java.lang.String r9 = (java.lang.String) r9
                r10 = r12
                java.lang.String r10 = (java.lang.String) r10
                r11 = r5
                java.lang.String r11 = (java.lang.String) r11
                r12 = r2
                java.lang.String r12 = (java.lang.String) r12
                r13 = r4
                java.lang.Boolean r13 = (java.lang.Boolean) r13
                r14 = r3
                java.util.List r14 = (java.util.List) r14
                r15 = 0
                r6 = r0
                r6.<init>((int) r7, (java.lang.String) r8, (java.lang.String) r9, (java.lang.String) r10, (java.lang.String) r11, (java.lang.String) r12, (java.lang.Boolean) r13, (java.util.List) r14, (kotlinx.serialization.internal.z1) r15)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.source.applicant.remote.w.a.deserialize(yn.e):com.sumsub.sns.core.data.source.applicant.remote.w");
        }

        @NotNull
        public wn.c<?>[] childSerializers() {
            e2 e2Var = e2.f43502a;
            return new wn.c[]{xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(e2Var), xn.a.t(i.f43529a), xn.a.t(new kotlinx.serialization.internal.f(g.a.f34206a))};
        }

        @NotNull
        public f getDescriptor() {
            return f34276b;
        }

        @NotNull
        public wn.c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }

        /* renamed from: a */
        public void serialize(@NotNull yn.f fVar, @NotNull w wVar) {
            f descriptor = getDescriptor();
            d b10 = fVar.b(descriptor);
            w.a(wVar, b10, descriptor);
            b10.c(descriptor);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/source/applicant/remote/w$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/source/applicant/remote/w;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final wn.c<w> serializer() {
            return a.f34275a;
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class c implements Parcelable.Creator<w> {
        @NotNull
        /* renamed from: a */
        public final w createFromParcel(@NotNull Parcel parcel) {
            Boolean bool;
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
            String readString5 = parcel.readString();
            ArrayList arrayList = null;
            if (parcel.readInt() == 0) {
                bool = null;
            } else {
                bool = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() != 0) {
                int readInt = parcel.readInt();
                arrayList = new ArrayList(readInt);
                for (int i10 = 0; i10 != readInt; i10++) {
                    arrayList.add(g.CREATOR.createFromParcel(parcel));
                }
            }
            return new w(readString, readString2, readString3, readString4, readString5, bool, arrayList);
        }

        @NotNull
        /* renamed from: a */
        public final w[] newArray(int i10) {
            return new w[i10];
        }
    }

    public w() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (Boolean) null, (List) null, 127, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ w(int i10, String str, String str2, String str3, String str4, String str5, Boolean bool, List list, z1 z1Var) {
        if ((i10 & 0) != 0) {
            p1.a(i10, 0, a.f34275a.getDescriptor());
        }
        if ((i10 & 1) == 0) {
            this.f34268a = null;
        } else {
            this.f34268a = str;
        }
        if ((i10 & 2) == 0) {
            this.f34269b = null;
        } else {
            this.f34269b = str2;
        }
        if ((i10 & 4) == 0) {
            this.f34270c = null;
        } else {
            this.f34270c = str3;
        }
        if ((i10 & 8) == 0) {
            this.f34271d = null;
        } else {
            this.f34271d = str4;
        }
        if ((i10 & 16) == 0) {
            this.f34272e = null;
        } else {
            this.f34272e = str5;
        }
        if ((i10 & 32) == 0) {
            this.f34273f = null;
        } else {
            this.f34273f = bool;
        }
        if ((i10 & 64) == 0) {
            this.f34274g = null;
        } else {
            this.f34274g = list;
        }
    }

    public static final void a(@NotNull w wVar, @NotNull d dVar, @NotNull f fVar) {
        boolean z10 = false;
        if (dVar.z(fVar, 0) || wVar.f34268a != null) {
            dVar.i(fVar, 0, e2.f43502a, wVar.f34268a);
        }
        if (dVar.z(fVar, 1) || wVar.f34269b != null) {
            dVar.i(fVar, 1, e2.f43502a, wVar.f34269b);
        }
        if (dVar.z(fVar, 2) || wVar.f34270c != null) {
            dVar.i(fVar, 2, e2.f43502a, wVar.f34270c);
        }
        if (dVar.z(fVar, 3) || wVar.f34271d != null) {
            dVar.i(fVar, 3, e2.f43502a, wVar.f34271d);
        }
        if (dVar.z(fVar, 4) || wVar.f34272e != null) {
            dVar.i(fVar, 4, e2.f43502a, wVar.f34272e);
        }
        if (dVar.z(fVar, 5) || wVar.f34273f != null) {
            dVar.i(fVar, 5, i.f43529a, wVar.f34273f);
        }
        if (dVar.z(fVar, 6) || wVar.f34274g != null) {
            z10 = true;
        }
        if (z10) {
            dVar.i(fVar, 6, new kotlinx.serialization.internal.f(g.a.f34206a), wVar.f34274g);
        }
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return Intrinsics.a(this.f34268a, wVar.f34268a) && Intrinsics.a(this.f34269b, wVar.f34269b) && Intrinsics.a(this.f34270c, wVar.f34270c) && Intrinsics.a(this.f34271d, wVar.f34271d) && Intrinsics.a(this.f34272e, wVar.f34272e) && Intrinsics.a(this.f34273f, wVar.f34273f) && Intrinsics.a(this.f34274g, wVar.f34274g);
    }

    public final String h() {
        return this.f34272e;
    }

    public int hashCode() {
        String str = this.f34268a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f34269b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f34270c;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f34271d;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f34272e;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool = this.f34273f;
        int hashCode6 = (hashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<g> list = this.f34274g;
        if (list != null) {
            i10 = list.hashCode();
        }
        return hashCode6 + i10;
    }

    public final Boolean l() {
        return this.f34273f;
    }

    public final String n() {
        return this.f34271d;
    }

    public final String p() {
        return this.f34268a;
    }

    public final List<g> r() {
        return this.f34274g;
    }

    public final String t() {
        return this.f34270c;
    }

    @NotNull
    public String toString() {
        return "Section(id=" + this.f34268a + ", createdAt=" + this.f34269b + ", title=" + this.f34270c + ", desc=" + this.f34271d + ", condition=" + this.f34272e + ", delimiter=" + this.f34273f + ", items=" + this.f34274g + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        parcel.writeString(this.f34268a);
        parcel.writeString(this.f34269b);
        parcel.writeString(this.f34270c);
        parcel.writeString(this.f34271d);
        parcel.writeString(this.f34272e);
        Boolean bool = this.f34273f;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        List<g> list = this.f34274g;
        if (list == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(list.size());
        for (g writeToParcel : list) {
            writeToParcel.writeToParcel(parcel, i10);
        }
    }

    public w(String str, String str2, String str3, String str4, String str5, Boolean bool, List<g> list) {
        this.f34268a = str;
        this.f34269b = str2;
        this.f34270c = str3;
        this.f34271d = str4;
        this.f34272e = str5;
        this.f34273f = bool;
        this.f34274g = list;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ w(java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.Boolean r12, java.util.List r13, int r14, kotlin.jvm.internal.DefaultConstructorMarker r15) {
        /*
            r6 = this;
            r15 = r14 & 1
            r0 = 0
            if (r15 == 0) goto L_0x0007
            r15 = r0
            goto L_0x0008
        L_0x0007:
            r15 = r7
        L_0x0008:
            r7 = r14 & 2
            if (r7 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r8
        L_0x000f:
            r7 = r14 & 4
            if (r7 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r9
        L_0x0016:
            r7 = r14 & 8
            if (r7 == 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r10
        L_0x001d:
            r7 = r14 & 16
            if (r7 == 0) goto L_0x0023
            r4 = r0
            goto L_0x0024
        L_0x0023:
            r4 = r11
        L_0x0024:
            r7 = r14 & 32
            if (r7 == 0) goto L_0x002a
            r5 = r0
            goto L_0x002b
        L_0x002a:
            r5 = r12
        L_0x002b:
            r7 = r14 & 64
            if (r7 == 0) goto L_0x0031
            r14 = r0
            goto L_0x0032
        L_0x0031:
            r14 = r13
        L_0x0032:
            r7 = r6
            r8 = r15
            r9 = r1
            r10 = r2
            r11 = r3
            r12 = r4
            r13 = r5
            r7.<init>(r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.source.applicant.remote.w.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Boolean, java.util.List, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
