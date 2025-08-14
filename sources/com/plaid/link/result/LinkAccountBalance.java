package com.plaid.link.result;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.plaid.internal.da;
import com.plaid.internal.f9;
import com.plaid.internal.v5;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\b\u0018\u0000 %2\u00020\u0001:\u0001%B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J>\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0017J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0006HÖ\u0001J\u0019\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0019HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000f\u0010\u000bR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006&"}, d2 = {"Lcom/plaid/link/result/LinkAccountBalance;", "Landroid/os/Parcelable;", "available", "", "current", "currency", "", "localized", "Lcom/plaid/link/result/LocalizedLinkAccountBalance;", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Lcom/plaid/link/result/LocalizedLinkAccountBalance;)V", "getAvailable", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getCurrency", "()Ljava/lang/String;", "getCurrent", "getLocalized", "()Lcom/plaid/link/result/LocalizedLinkAccountBalance;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Lcom/plaid/link/result/LocalizedLinkAccountBalance;)Lcom/plaid/link/result/LinkAccountBalance;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "Companion", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LinkAccountBalance implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<LinkAccountBalance> CREATOR = new Creator();
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    @SerializedName("available")
    private final Double available;
    @SerializedName("currency")
    private final String currency;
    @SerializedName("current")
    private final Double current;
    @SerializedName("localized")
    private final LocalizedLinkAccountBalance localized;

    @Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/plaid/link/result/LinkAccountBalance$Companion;", "", "Lcom/plaid/internal/v5;", "balance", "Lcom/plaid/link/result/LinkAccountBalance;", "convert$link_sdk_release", "(Lcom/plaid/internal/v5;)Lcom/plaid/link/result/LinkAccountBalance;", "convert", "<init>", "()V", "link-sdk_release"}, k = 1, mv = {1, 6, 0})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final LinkAccountBalance convert$link_sdk_release(v5 v5Var) {
            String str;
            String str2 = null;
            if (v5Var == null) {
                return null;
            }
            Double a10 = v5Var.a();
            Double c10 = v5Var.c();
            String b10 = v5Var.b();
            f9 d10 = v5Var.d();
            if (d10 == null) {
                str = null;
            } else {
                str = d10.a();
            }
            f9 d11 = v5Var.d();
            if (d11 != null) {
                str2 = d11.b();
            }
            return new LinkAccountBalance(a10, c10, b10, new LocalizedLinkAccountBalance(str, str2));
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<LinkAccountBalance> {
        @NotNull
        public final LinkAccountBalance createFromParcel(@NotNull Parcel parcel) {
            LocalizedLinkAccountBalance localizedLinkAccountBalance = null;
            Double valueOf = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            Double valueOf2 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            String readString = parcel.readString();
            if (parcel.readInt() != 0) {
                localizedLinkAccountBalance = LocalizedLinkAccountBalance.CREATOR.createFromParcel(parcel);
            }
            return new LinkAccountBalance(valueOf, valueOf2, readString, localizedLinkAccountBalance);
        }

        @NotNull
        public final LinkAccountBalance[] newArray(int i10) {
            return new LinkAccountBalance[i10];
        }
    }

    public LinkAccountBalance() {
        this((Double) null, (Double) null, (String) null, (LocalizedLinkAccountBalance) null, 15, (DefaultConstructorMarker) null);
    }

    public LinkAccountBalance(Double d10, Double d11, String str, LocalizedLinkAccountBalance localizedLinkAccountBalance) {
        this.available = d10;
        this.current = d11;
        this.currency = str;
        this.localized = localizedLinkAccountBalance;
    }

    public static /* synthetic */ LinkAccountBalance copy$default(LinkAccountBalance linkAccountBalance, Double d10, Double d11, String str, LocalizedLinkAccountBalance localizedLinkAccountBalance, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d10 = linkAccountBalance.available;
        }
        if ((i10 & 2) != 0) {
            d11 = linkAccountBalance.current;
        }
        if ((i10 & 4) != 0) {
            str = linkAccountBalance.currency;
        }
        if ((i10 & 8) != 0) {
            localizedLinkAccountBalance = linkAccountBalance.localized;
        }
        return linkAccountBalance.copy(d10, d11, str, localizedLinkAccountBalance);
    }

    public final Double component1() {
        return this.available;
    }

    public final Double component2() {
        return this.current;
    }

    public final String component3() {
        return this.currency;
    }

    public final LocalizedLinkAccountBalance component4() {
        return this.localized;
    }

    @NotNull
    public final LinkAccountBalance copy(Double d10, Double d11, String str, LocalizedLinkAccountBalance localizedLinkAccountBalance) {
        return new LinkAccountBalance(d10, d11, str, localizedLinkAccountBalance);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LinkAccountBalance)) {
            return false;
        }
        LinkAccountBalance linkAccountBalance = (LinkAccountBalance) obj;
        return Intrinsics.a(this.available, linkAccountBalance.available) && Intrinsics.a(this.current, linkAccountBalance.current) && Intrinsics.a(this.currency, linkAccountBalance.currency) && Intrinsics.a(this.localized, linkAccountBalance.localized);
    }

    public final Double getAvailable() {
        return this.available;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final Double getCurrent() {
        return this.current;
    }

    public final LocalizedLinkAccountBalance getLocalized() {
        return this.localized;
    }

    public int hashCode() {
        Double d10 = this.available;
        int i10 = 0;
        int hashCode = (d10 == null ? 0 : d10.hashCode()) * 31;
        Double d11 = this.current;
        int hashCode2 = (hashCode + (d11 == null ? 0 : d11.hashCode())) * 31;
        String str = this.currency;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        LocalizedLinkAccountBalance localizedLinkAccountBalance = this.localized;
        if (localizedLinkAccountBalance != null) {
            i10 = localizedLinkAccountBalance.hashCode();
        }
        return hashCode3 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder a10 = da.a("LinkAccountBalance(available=");
        a10.append(this.available);
        a10.append(", current=");
        a10.append(this.current);
        a10.append(", currency=");
        a10.append(this.currency);
        a10.append(", localized=");
        a10.append(this.localized);
        a10.append(')');
        return a10.toString();
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        Double d10 = this.available;
        if (d10 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeDouble(d10.doubleValue());
        }
        Double d11 = this.current;
        if (d11 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeDouble(d11.doubleValue());
        }
        parcel.writeString(this.currency);
        LocalizedLinkAccountBalance localizedLinkAccountBalance = this.localized;
        if (localizedLinkAccountBalance == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        localizedLinkAccountBalance.writeToParcel(parcel, i10);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LinkAccountBalance(Double d10, Double d11, String str, LocalizedLinkAccountBalance localizedLinkAccountBalance, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : d10, (i10 & 2) != 0 ? null : d11, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? null : localizedLinkAccountBalance);
    }
}
