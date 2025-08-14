package le;

import android.os.Parcel;
import android.os.Parcelable;
import com.pokerstars.mpsrv.PYRAvatarCategoryType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class d implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<d> CREATOR = new a();
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final UUID f26834a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f26835b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final PYRAvatarCategoryType f26836c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final ArrayList<d> f26837d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final ArrayList<c> f26838e;

    public static final class a implements Parcelable.Creator<d> {
        @NotNull
        /* renamed from: a */
        public final d createFromParcel(@NotNull Parcel parcel) {
            UUID uuid = (UUID) parcel.readSerializable();
            String readString = parcel.readString();
            PYRAvatarCategoryType valueOf = PYRAvatarCategoryType.valueOf(parcel.readString());
            int readInt = parcel.readInt();
            ArrayList arrayList = new ArrayList(readInt);
            for (int i10 = 0; i10 != readInt; i10++) {
                arrayList.add(d.CREATOR.createFromParcel(parcel));
            }
            int readInt2 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(readInt2);
            for (int i11 = 0; i11 != readInt2; i11++) {
                arrayList2.add(c.CREATOR.createFromParcel(parcel));
            }
            return new d(uuid, readString, valueOf, arrayList, arrayList2);
        }

        @NotNull
        /* renamed from: b */
        public final d[] newArray(int i10) {
            return new d[i10];
        }
    }

    public d(@NotNull UUID uuid, @NotNull String str, @NotNull PYRAvatarCategoryType pYRAvatarCategoryType, @NotNull ArrayList<d> arrayList, @NotNull ArrayList<c> arrayList2) {
        this.f26834a = uuid;
        this.f26835b = str;
        this.f26836c = pYRAvatarCategoryType;
        this.f26837d = arrayList;
        this.f26838e = arrayList2;
    }

    @NotNull
    public final ArrayList<c> a() {
        return this.f26838e;
    }

    @NotNull
    public final UUID b() {
        return this.f26834a;
    }

    @NotNull
    public final ArrayList<d> c() {
        return this.f26837d;
    }

    @NotNull
    public final String d() {
        return this.f26835b;
    }

    public int describeContents() {
        return 0;
    }

    @NotNull
    public final PYRAvatarCategoryType e() {
        return this.f26836c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.a(this.f26834a, dVar.f26834a) && Intrinsics.a(this.f26835b, dVar.f26835b) && this.f26836c == dVar.f26836c && Intrinsics.a(this.f26837d, dVar.f26837d) && Intrinsics.a(this.f26838e, dVar.f26838e);
    }

    public final boolean f() {
        return this.f26836c == PYRAvatarCategoryType.PYRAGT_ApprovedCustom;
    }

    public int hashCode() {
        return (((((((this.f26834a.hashCode() * 31) + this.f26835b.hashCode()) * 31) + this.f26836c.hashCode()) * 31) + this.f26837d.hashCode()) * 31) + this.f26838e.hashCode();
    }

    @NotNull
    public String toString() {
        UUID uuid = this.f26834a;
        String str = this.f26835b;
        PYRAvatarCategoryType pYRAvatarCategoryType = this.f26836c;
        ArrayList<d> arrayList = this.f26837d;
        ArrayList<c> arrayList2 = this.f26838e;
        return "AvatarCategory(id=" + uuid + ", title=" + str + ", type=" + pYRAvatarCategoryType + ", subcategories=" + arrayList + ", avatars=" + arrayList2 + ")";
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        parcel.writeSerializable(this.f26834a);
        parcel.writeString(this.f26835b);
        parcel.writeString(this.f26836c.name());
        ArrayList<d> arrayList = this.f26837d;
        parcel.writeInt(arrayList.size());
        Iterator<d> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(parcel, i10);
        }
        ArrayList<c> arrayList2 = this.f26838e;
        parcel.writeInt(arrayList2.size());
        Iterator<c> it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            it2.next().writeToParcel(parcel, i10);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(UUID uuid, String str, PYRAvatarCategoryType pYRAvatarCategoryType, ArrayList arrayList, ArrayList arrayList2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(uuid, str, pYRAvatarCategoryType, (i10 & 8) != 0 ? new ArrayList() : arrayList, (i10 & 16) != 0 ? new ArrayList() : arrayList2);
    }
}
