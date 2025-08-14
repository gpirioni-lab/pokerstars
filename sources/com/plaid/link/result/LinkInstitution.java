package com.plaid.link.result;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.plaid.internal.da;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\t\u0010\f\u001a\u00020\rHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\rHÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\u0019\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\rHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0019"}, d2 = {"Lcom/plaid/link/result/LinkInstitution;", "Landroid/os/Parcelable;", "id", "", "name", "(Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LinkInstitution implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<LinkInstitution> CREATOR = new Creator();
    @SerializedName("institution_id")
    @NotNull

    /* renamed from: id  reason: collision with root package name */
    private final String f23709id;
    @SerializedName("institution_name")
    @NotNull
    private final String name;

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<LinkInstitution> {
        @NotNull
        public final LinkInstitution createFromParcel(@NotNull Parcel parcel) {
            return new LinkInstitution(parcel.readString(), parcel.readString());
        }

        @NotNull
        public final LinkInstitution[] newArray(int i10) {
            return new LinkInstitution[i10];
        }
    }

    public LinkInstitution(@NotNull String str, @NotNull String str2) {
        this.f23709id = str;
        this.name = str2;
    }

    public static /* synthetic */ LinkInstitution copy$default(LinkInstitution linkInstitution, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = linkInstitution.f23709id;
        }
        if ((i10 & 2) != 0) {
            str2 = linkInstitution.name;
        }
        return linkInstitution.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.f23709id;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    @NotNull
    public final LinkInstitution copy(@NotNull String str, @NotNull String str2) {
        return new LinkInstitution(str, str2);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LinkInstitution)) {
            return false;
        }
        LinkInstitution linkInstitution = (LinkInstitution) obj;
        return Intrinsics.a(this.f23709id, linkInstitution.f23709id) && Intrinsics.a(this.name, linkInstitution.name);
    }

    @NotNull
    public final String getId() {
        return this.f23709id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.name.hashCode() + (this.f23709id.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder a10 = da.a("LinkInstitution(id=");
        a10.append(this.f23709id);
        a10.append(", name=");
        a10.append(this.name);
        a10.append(')');
        return a10.toString();
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        parcel.writeString(this.f23709id);
        parcel.writeString(this.name);
    }
}
