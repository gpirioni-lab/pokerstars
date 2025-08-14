package com.plaid.link.result;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.plaid.internal.da;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\t\u0010\f\u001a\u00020\rHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\rHÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\u0019\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\rHÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0019"}, d2 = {"Lcom/plaid/link/result/LocalizedLinkAccountBalance;", "Landroid/os/Parcelable;", "available", "", "current", "(Ljava/lang/String;Ljava/lang/String;)V", "getAvailable", "()Ljava/lang/String;", "getCurrent", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LocalizedLinkAccountBalance implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<LocalizedLinkAccountBalance> CREATOR = new Creator();
    @SerializedName("available")
    private final String available;
    @SerializedName("current")
    private final String current;

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<LocalizedLinkAccountBalance> {
        @NotNull
        public final LocalizedLinkAccountBalance createFromParcel(@NotNull Parcel parcel) {
            return new LocalizedLinkAccountBalance(parcel.readString(), parcel.readString());
        }

        @NotNull
        public final LocalizedLinkAccountBalance[] newArray(int i10) {
            return new LocalizedLinkAccountBalance[i10];
        }
    }

    public LocalizedLinkAccountBalance() {
        this((String) null, (String) null, 3, (DefaultConstructorMarker) null);
    }

    public LocalizedLinkAccountBalance(String str, String str2) {
        this.available = str;
        this.current = str2;
    }

    public static /* synthetic */ LocalizedLinkAccountBalance copy$default(LocalizedLinkAccountBalance localizedLinkAccountBalance, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = localizedLinkAccountBalance.available;
        }
        if ((i10 & 2) != 0) {
            str2 = localizedLinkAccountBalance.current;
        }
        return localizedLinkAccountBalance.copy(str, str2);
    }

    public final String component1() {
        return this.available;
    }

    public final String component2() {
        return this.current;
    }

    @NotNull
    public final LocalizedLinkAccountBalance copy(String str, String str2) {
        return new LocalizedLinkAccountBalance(str, str2);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocalizedLinkAccountBalance)) {
            return false;
        }
        LocalizedLinkAccountBalance localizedLinkAccountBalance = (LocalizedLinkAccountBalance) obj;
        return Intrinsics.a(this.available, localizedLinkAccountBalance.available) && Intrinsics.a(this.current, localizedLinkAccountBalance.current);
    }

    public final String getAvailable() {
        return this.available;
    }

    public final String getCurrent() {
        return this.current;
    }

    public int hashCode() {
        String str = this.available;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.current;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return hashCode + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder a10 = da.a("LocalizedLinkAccountBalance(available=");
        a10.append(this.available);
        a10.append(", current=");
        a10.append(this.current);
        a10.append(')');
        return a10.toString();
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        parcel.writeString(this.available);
        parcel.writeString(this.current);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LocalizedLinkAccountBalance(String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2);
    }
}
