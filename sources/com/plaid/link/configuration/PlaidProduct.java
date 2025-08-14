package com.plaid.link.configuration;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005HÖ\u0001J\u0019\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005HÖ\u0001j\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, d2 = {"Lcom/plaid/link/configuration/PlaidProduct;", "", "Landroid/os/Parcelable;", "(Ljava/lang/String;I)V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "ASSETS", "AUTH", "DEPOSIT_SWITCH", "IDENTITY", "INCOME", "INVESTMENTS", "LIABILITIES", "LIABILITIES_REPORT", "PAYMENT_INITIATION", "TRANSACTIONS", "link-sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public enum PlaidProduct implements Parcelable {
    ASSETS,
    AUTH,
    DEPOSIT_SWITCH,
    IDENTITY,
    INCOME,
    INVESTMENTS,
    LIABILITIES,
    LIABILITIES_REPORT,
    PAYMENT_INITIATION,
    TRANSACTIONS;
    
    @NotNull
    public static final Parcelable.Creator<PlaidProduct> CREATOR = null;

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PlaidProduct> {
        @NotNull
        public final PlaidProduct createFromParcel(@NotNull Parcel parcel) {
            return PlaidProduct.valueOf(parcel.readString());
        }

        @NotNull
        public final PlaidProduct[] newArray(int i10) {
            return new PlaidProduct[i10];
        }
    }

    /* access modifiers changed from: public */
    static {
        CREATOR = new Creator();
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        parcel.writeString(name());
    }
}
