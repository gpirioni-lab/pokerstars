package com.sumsub.sns.core.data.source.applicant.remote;

import android.os.Parcel;
import android.os.Parcelable;
import com.sumsub.sns.core.data.source.applicant.remote.p;
import java.util.ArrayList;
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
import wn.j;
import wn.r;
import yn.d;
import yn.e;

@Metadata(bv = {}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 *2\u00020\u0001:\u0002\b\u001fB%\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b$\u0010%B9\b\u0017\u0012\u0006\u0010&\u001a\u00020\u000f\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0001\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\b\u0010(\u001a\u0004\u0018\u00010'¢\u0006\u0004\b$\u0010)J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J'\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0001J\t\u0010\u000e\u001a\u00020\tHÖ\u0001J\t\u0010\u0010\u001a\u00020\u000fHÖ\u0001J\u0013\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0015\u001a\u00020\u000fHÖ\u0001J\u0019\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u000fHÖ\u0001R\"\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u001a\u0012\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR(\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006X\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010 \u0012\u0004\b#\u0010\u001e\u001a\u0004\b!\u0010\"¨\u0006+"}, d2 = {"Lcom/sumsub/sns/core/data/source/applicant/remote/t;", "Landroid/os/Parcelable;", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "applicantId", "", "Lcom/sumsub/sns/core/data/source/applicant/remote/p;", "questionnaires", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "writeToParcel", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "getApplicantId$annotations", "()V", "b", "Ljava/util/List;", "e", "()Ljava/util/List;", "getQuestionnaires$annotations", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/util/List;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public final class t implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<t> CREATOR = new c();
    @NotNull
    public static final b Companion = new b((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final String f34248a;

    /* renamed from: b  reason: collision with root package name */
    private final List<p> f34249b;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/source/applicant/remote/QuestionnaireSubmitModel.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/source/applicant/remote/t;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements i0<t> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f34250a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f34251b;

        static {
            a aVar = new a();
            f34250a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.source.applicant.remote.QuestionnaireSubmitModel", aVar, 2);
            pluginGeneratedSerialDescriptor.k(TtmlNode.ATTR_ID, true);
            pluginGeneratedSerialDescriptor.k("questionnaires", true);
            f34251b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        @NotNull
        /* renamed from: a */
        public t deserialize(@NotNull e eVar) {
            int i10;
            Object obj;
            Object obj2;
            f descriptor = getDescriptor();
            yn.c b10 = eVar.b(descriptor);
            if (b10.o()) {
                obj2 = b10.p(descriptor, 0, e2.f43502a, null);
                obj = b10.p(descriptor, 1, new kotlinx.serialization.internal.f(p.a.f34229a), null);
                i10 = 3;
            } else {
                obj2 = null;
                Object obj3 = null;
                int i11 = 0;
                boolean z10 = true;
                while (z10) {
                    int n10 = b10.n(descriptor);
                    if (n10 == -1) {
                        z10 = false;
                    } else if (n10 == 0) {
                        obj2 = b10.p(descriptor, 0, e2.f43502a, obj2);
                        i11 |= 1;
                    } else if (n10 == 1) {
                        obj3 = b10.p(descriptor, 1, new kotlinx.serialization.internal.f(p.a.f34229a), obj3);
                        i11 |= 2;
                    } else {
                        throw new r(n10);
                    }
                }
                obj = obj3;
                i10 = i11;
            }
            b10.c(descriptor);
            return new t(i10, (String) obj2, (List) obj, (z1) null);
        }

        @NotNull
        public wn.c<?>[] childSerializers() {
            return new wn.c[]{xn.a.t(e2.f43502a), xn.a.t(new kotlinx.serialization.internal.f(p.a.f34229a))};
        }

        @NotNull
        public f getDescriptor() {
            return f34251b;
        }

        @NotNull
        public wn.c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }

        /* renamed from: a */
        public void serialize(@NotNull yn.f fVar, @NotNull t tVar) {
            f descriptor = getDescriptor();
            d b10 = fVar.b(descriptor);
            t.a(tVar, b10, descriptor);
            b10.c(descriptor);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/source/applicant/remote/t$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/source/applicant/remote/t;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final wn.c<t> serializer() {
            return a.f34250a;
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class c implements Parcelable.Creator<t> {
        @NotNull
        /* renamed from: a */
        public final t createFromParcel(@NotNull Parcel parcel) {
            ArrayList arrayList;
            String readString = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int readInt = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(readInt);
                for (int i10 = 0; i10 != readInt; i10++) {
                    arrayList2.add(p.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new t(readString, arrayList);
        }

        @NotNull
        /* renamed from: a */
        public final t[] newArray(int i10) {
            return new t[i10];
        }
    }

    public t() {
        this((String) null, (List) null, 3, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ t(int i10, String str, List list, z1 z1Var) {
        if ((i10 & 0) != 0) {
            p1.a(i10, 0, a.f34250a.getDescriptor());
        }
        this.f34248a = (i10 & 1) == 0 ? null : str;
        if ((i10 & 2) == 0) {
            this.f34249b = new ArrayList();
        } else {
            this.f34249b = list;
        }
    }

    public static /* synthetic */ t a(t tVar, String str, List<p> list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = tVar.f34248a;
        }
        if ((i10 & 2) != 0) {
            list = tVar.f34249b;
        }
        return tVar.a(str, list);
    }

    public static final void a(@NotNull t tVar, @NotNull d dVar, @NotNull f fVar) {
        boolean z10;
        boolean z11 = false;
        if (!dVar.z(fVar, 0) && tVar.f34248a == null) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            dVar.i(fVar, 0, e2.f43502a, tVar.f34248a);
        }
        if (dVar.z(fVar, 1) || !Intrinsics.a(tVar.f34249b, new ArrayList())) {
            z11 = true;
        }
        if (z11) {
            dVar.i(fVar, 1, new kotlinx.serialization.internal.f(p.a.f34229a), tVar.f34249b);
        }
    }

    @NotNull
    public final t a(String str, List<p> list) {
        return new t(str, list);
    }

    public int describeContents() {
        return 0;
    }

    public final List<p> e() {
        return this.f34249b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return Intrinsics.a(this.f34248a, tVar.f34248a) && Intrinsics.a(this.f34249b, tVar.f34249b);
    }

    public int hashCode() {
        String str = this.f34248a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<p> list = this.f34249b;
        if (list != null) {
            i10 = list.hashCode();
        }
        return hashCode + i10;
    }

    @NotNull
    public String toString() {
        return "QuestionnaireSubmitModel(applicantId=" + this.f34248a + ", questionnaires=" + this.f34249b + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        parcel.writeString(this.f34248a);
        List<p> list = this.f34249b;
        if (list == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(list.size());
        for (p writeToParcel : list) {
            writeToParcel.writeToParcel(parcel, i10);
        }
    }

    public t(String str, List<p> list) {
        this.f34248a = str;
        this.f34249b = list;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t(String str, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? new ArrayList() : list);
    }
}
