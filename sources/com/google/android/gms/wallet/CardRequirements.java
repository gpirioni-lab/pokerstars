package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.ArrayList;
import java.util.Collection;

@SafeParcelable.Class(creator = "CardRequirementsCreator")
public final class CardRequirements extends AbstractSafeParcelable {
    public static final Parcelable.Creator<CardRequirements> CREATOR = new zze();
    @SafeParcelable.Field(id = 1)
    ArrayList<Integer> zzaj;
    @SafeParcelable.Field(defaultValue = "true", id = 2)
    boolean zzak;
    @SafeParcelable.Field(id = 3)
    boolean zzal;
    @SafeParcelable.Field(id = 4)
    int zzam;

    public final class Builder {
        private Builder() {
        }

        public final Builder addAllowedCardNetwork(int i10) {
            CardRequirements cardRequirements = CardRequirements.this;
            if (cardRequirements.zzaj == null) {
                cardRequirements.zzaj = new ArrayList<>();
            }
            CardRequirements.this.zzaj.add(Integer.valueOf(i10));
            return this;
        }

        public final Builder addAllowedCardNetworks(@NonNull Collection<Integer> collection) {
            boolean z10;
            if (collection == null || collection.isEmpty()) {
                z10 = false;
            } else {
                z10 = true;
            }
            Preconditions.checkArgument(z10, "allowedCardNetworks can't be null or empty! You must provide a valid value from WalletConstants.CardNetwork.");
            CardRequirements cardRequirements = CardRequirements.this;
            if (cardRequirements.zzaj == null) {
                cardRequirements.zzaj = new ArrayList<>();
            }
            CardRequirements.this.zzaj.addAll(collection);
            return this;
        }

        public final CardRequirements build() {
            Preconditions.checkNotNull(CardRequirements.this.zzaj, "Allowed card networks must be non-empty! You can set it through addAllowedCardNetwork() or addAllowedCardNetworks() in the CardRequirements Builder.");
            return CardRequirements.this;
        }

        public final Builder setAllowPrepaidCards(boolean z10) {
            CardRequirements.this.zzak = z10;
            return this;
        }

        public final Builder setBillingAddressFormat(int i10) {
            CardRequirements.this.zzam = i10;
            return this;
        }

        public final Builder setBillingAddressRequired(boolean z10) {
            CardRequirements.this.zzal = z10;
            return this;
        }
    }

    @SafeParcelable.Constructor
    CardRequirements(@SafeParcelable.Param(id = 1) ArrayList<Integer> arrayList, @SafeParcelable.Param(id = 2) boolean z10, @SafeParcelable.Param(id = 3) boolean z11, @SafeParcelable.Param(id = 4) int i10) {
        this.zzaj = arrayList;
        this.zzak = z10;
        this.zzal = z11;
        this.zzam = i10;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public final boolean allowPrepaidCards() {
        return this.zzak;
    }

    @Nullable
    public final ArrayList<Integer> getAllowedCardNetworks() {
        return this.zzaj;
    }

    public final int getBillingAddressFormat() {
        return this.zzam;
    }

    public final boolean isBillingAddressRequired() {
        return this.zzal;
    }

    public final void writeToParcel(Parcel parcel, int i10) {
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeIntegerList(parcel, 1, this.zzaj, false);
        SafeParcelWriter.writeBoolean(parcel, 2, this.zzak);
        SafeParcelWriter.writeBoolean(parcel, 3, this.zzal);
        SafeParcelWriter.writeInt(parcel, 4, this.zzam);
        SafeParcelWriter.finishObjectHeader(parcel, beginObjectHeader);
    }

    private CardRequirements() {
        this.zzak = true;
    }
}
