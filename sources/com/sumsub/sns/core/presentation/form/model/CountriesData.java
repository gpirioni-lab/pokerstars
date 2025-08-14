package com.sumsub.sns.core.presentation.form.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.sumsub.sns.core.data.model.remote.c;
import com.sumsub.sns.core.domain.b;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B+\u0012\u001a\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010j\u0004\u0018\u0001`\u0012\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001c\u0010\u001dJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\n\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004HÖ\u0001R+\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010j\u0004\u0018\u0001`\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/sumsub/sns/core/presentation/form/model/CountriesData;", "Landroid/os/Parcelable;", "", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "", "Lcom/sumsub/sns/core/data/model/remote/c;", "Lcom/sumsub/sns/core/data/model/PhoneCountryCodeWithMasks;", "phoneCountryCodeWithMasks", "Ljava/util/Map;", "getPhoneCountryCodeWithMasks", "()Ljava/util/Map;", "Lcom/sumsub/sns/core/domain/b;", "countriesData", "Lcom/sumsub/sns/core/domain/b;", "getCountriesData", "()Lcom/sumsub/sns/core/domain/b;", "<init>", "(Ljava/util/Map;Lcom/sumsub/sns/core/domain/b;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
public final class CountriesData implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<CountriesData> CREATOR = new Creator();
    @NotNull
    private final b countriesData;
    private final Map<String, c> phoneCountryCodeWithMasks;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<CountriesData> {
        @NotNull
        public final CountriesData createFromParcel(@NotNull Parcel parcel) {
            LinkedHashMap linkedHashMap;
            if (parcel.readInt() == 0) {
                linkedHashMap = null;
            } else {
                int readInt = parcel.readInt();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(readInt);
                for (int i10 = 0; i10 != readInt; i10++) {
                    linkedHashMap2.put(parcel.readString(), parcel.readParcelable(CountriesData.class.getClassLoader()));
                }
                linkedHashMap = linkedHashMap2;
            }
            return new CountriesData(linkedHashMap, (b) parcel.readParcelable(CountriesData.class.getClassLoader()));
        }

        @NotNull
        public final CountriesData[] newArray(int i10) {
            return new CountriesData[i10];
        }
    }

    public CountriesData(Map<String, c> map, @NotNull b bVar) {
        this.phoneCountryCodeWithMasks = map;
        this.countriesData = bVar;
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CountriesData)) {
            return false;
        }
        CountriesData countriesData2 = (CountriesData) obj;
        return Intrinsics.a(this.phoneCountryCodeWithMasks, countriesData2.phoneCountryCodeWithMasks) && Intrinsics.a(this.countriesData, countriesData2.countriesData);
    }

    @NotNull
    public final b getCountriesData() {
        return this.countriesData;
    }

    public int hashCode() {
        Map<String, c> map = this.phoneCountryCodeWithMasks;
        return ((map == null ? 0 : map.hashCode()) * 31) + this.countriesData.hashCode();
    }

    @NotNull
    public String toString() {
        return "CountriesData(phoneCountryCodeWithMasks=" + this.phoneCountryCodeWithMasks + ", countriesData=" + this.countriesData + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        Map<String, c> map = this.phoneCountryCodeWithMasks;
        if (map == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(map.size());
            for (Map.Entry next : map.entrySet()) {
                parcel.writeString((String) next.getKey());
                parcel.writeParcelable((Parcelable) next.getValue(), i10);
            }
        }
        parcel.writeParcelable(this.countriesData, i10);
    }
}
