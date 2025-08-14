package com.sumsub.sns.core.data.source.applicant.remote;

import android.os.Parcel;
import android.os.Parcelable;
import com.sumsub.sns.core.data.source.applicant.remote.s;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.internal.i0;
import kotlinx.serialization.internal.p1;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import wn.j;
import wn.r;
import yn.d;
import yn.e;

@Metadata(bv = {}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\b\u0018\u0000 +2\u00020\u0001:\u0002\b\u001eB)\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\t\u0012\u0014\b\u0002\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001d0\u001c¢\u0006\u0004\b%\u0010&B?\b\u0017\u0012\u0006\u0010'\u001a\u00020\u000b\u0012\n\b\u0001\u0010\u001b\u001a\u0004\u0018\u00010\t\u0012\u0016\b\u0001\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c\u0012\b\u0010)\u001a\u0004\u0018\u00010(¢\u0006\u0004\b%\u0010*J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u0011\u001a\u00020\u000bHÖ\u0001J\u0019\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000bHÖ\u0001R\"\u0010\u001b\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u0016\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018R4\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001d0\u001c8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b#\u0010\u001a\u001a\u0004\b \u0010!\"\u0004\b\b\u0010\"¨\u0006,"}, d2 = {"Lcom/sumsub/sns/core/data/source/applicant/remote/p;", "Landroid/os/Parcelable;", "self", "Lyn/d;", "output", "Lkotlinx/serialization/descriptors/f;", "serialDesc", "", "a", "", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "writeToParcel", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "getId$annotations", "()V", "id", "", "Lcom/sumsub/sns/core/data/source/applicant/remote/s;", "b", "Ljava/util/Map;", "e", "()Ljava/util/Map;", "(Ljava/util/Map;)V", "getSections$annotations", "sections", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "seen1", "Lkotlinx/serialization/internal/z1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/util/Map;Lkotlinx/serialization/internal/z1;)V", "Companion", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
@j
public final class p implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<p> CREATOR = new c();
    @NotNull
    public static final b Companion = new b((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final String f34227a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private Map<String, s> f34228b;

    @Metadata(bv = {}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0019\u0010\t\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0011\u001a\u00020\u000e8VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"com/sumsub/sns/core/data/source/applicant/remote/Questionnaire.$serializer", "Lkotlinx/serialization/internal/i0;", "Lcom/sumsub/sns/core/data/source/applicant/remote/p;", "", "Lwn/c;", "childSerializers", "()[Lwn/c;", "Lyn/e;", "decoder", "a", "Lyn/f;", "encoder", "value", "", "Lkotlinx/serialization/descriptors/f;", "getDescriptor", "()Lkotlinx/serialization/descriptors/f;", "descriptor", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements i0<p> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f34229a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f34230b;

        static {
            a aVar = new a();
            f34229a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.sumsub.sns.core.data.source.applicant.remote.Questionnaire", aVar, 2);
            pluginGeneratedSerialDescriptor.k(TtmlNode.ATTR_ID, true);
            pluginGeneratedSerialDescriptor.k("sections", true);
            f34230b = pluginGeneratedSerialDescriptor;
        }

        private a() {
        }

        @NotNull
        /* renamed from: a */
        public p deserialize(@NotNull e eVar) {
            int i10;
            Object obj;
            Object obj2;
            f descriptor = getDescriptor();
            yn.c b10 = eVar.b(descriptor);
            if (b10.o()) {
                e2 e2Var = e2.f43502a;
                obj = b10.p(descriptor, 0, e2Var, null);
                obj2 = b10.z(descriptor, 1, new v0(e2Var, s.a.f34246a), null);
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
                        obj3 = b10.p(descriptor, 0, e2.f43502a, obj3);
                        i11 |= 1;
                    } else if (n10 == 1) {
                        obj2 = b10.z(descriptor, 1, new v0(e2.f43502a, s.a.f34246a), obj2);
                        i11 |= 2;
                    } else {
                        throw new r(n10);
                    }
                }
                obj = obj3;
                i10 = i11;
            }
            b10.c(descriptor);
            return new p(i10, (String) obj, (Map) obj2, (z1) null);
        }

        @NotNull
        public wn.c<?>[] childSerializers() {
            e2 e2Var = e2.f43502a;
            return new wn.c[]{xn.a.t(e2Var), new v0(e2Var, s.a.f34246a)};
        }

        @NotNull
        public f getDescriptor() {
            return f34230b;
        }

        @NotNull
        public wn.c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }

        /* renamed from: a */
        public void serialize(@NotNull yn.f fVar, @NotNull p pVar) {
            f descriptor = getDescriptor();
            d b10 = fVar.b(descriptor);
            p.a(pVar, b10, descriptor);
            b10.c(descriptor);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/data/source/applicant/remote/p$b;", "", "Lwn/c;", "Lcom/sumsub/sns/core/data/source/applicant/remote/p;", "serializer", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final wn.c<p> serializer() {
            return a.f34229a;
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class c implements Parcelable.Creator<p> {
        @NotNull
        /* renamed from: a */
        public final p createFromParcel(@NotNull Parcel parcel) {
            String readString = parcel.readString();
            int readInt = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(readInt);
            for (int i10 = 0; i10 != readInt; i10++) {
                linkedHashMap.put(parcel.readString(), s.CREATOR.createFromParcel(parcel));
            }
            return new p(readString, linkedHashMap);
        }

        @NotNull
        /* renamed from: a */
        public final p[] newArray(int i10) {
            return new p[i10];
        }
    }

    public p() {
        this((String) null, (Map) null, 3, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ p(int i10, String str, Map map, z1 z1Var) {
        if ((i10 & 0) != 0) {
            p1.a(i10, 0, a.f34229a.getDescriptor());
        }
        this.f34227a = (i10 & 1) == 0 ? null : str;
        if ((i10 & 2) == 0) {
            this.f34228b = new LinkedHashMap();
        } else {
            this.f34228b = map;
        }
    }

    public static final void a(@NotNull p pVar, @NotNull d dVar, @NotNull f fVar) {
        boolean z10;
        boolean z11 = false;
        if (!dVar.z(fVar, 0) && pVar.f34227a == null) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            dVar.i(fVar, 0, e2.f43502a, pVar.f34227a);
        }
        if (dVar.z(fVar, 1) || !Intrinsics.a(pVar.f34228b, new LinkedHashMap())) {
            z11 = true;
        }
        if (z11) {
            dVar.e(fVar, 1, new v0(e2.f43502a, s.a.f34246a), pVar.f34228b);
        }
    }

    public final String c() {
        return this.f34227a;
    }

    public int describeContents() {
        return 0;
    }

    @NotNull
    public final Map<String, s> e() {
        return this.f34228b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.a(this.f34227a, pVar.f34227a) && Intrinsics.a(this.f34228b, pVar.f34228b);
    }

    public int hashCode() {
        String str = this.f34227a;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.f34228b.hashCode();
    }

    @NotNull
    public String toString() {
        return "Questionnaire(id=" + this.f34227a + ", sections=" + this.f34228b + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        parcel.writeString(this.f34227a);
        Map<String, s> map = this.f34228b;
        parcel.writeInt(map.size());
        for (Map.Entry next : map.entrySet()) {
            parcel.writeString((String) next.getKey());
            ((s) next.getValue()).writeToParcel(parcel, i10);
        }
    }

    public p(String str, @NotNull Map<String, s> map) {
        this.f34227a = str;
        this.f34228b = map;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(String str, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? new LinkedHashMap() : map);
    }
}
