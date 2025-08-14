package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

public final class zzc implements Parcelable.Creator {
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        Parcel parcel2 = parcel;
        int validateObjectHeader = SafeParcelReader.validateObjectHeader(parcel);
        LatLng latLng = null;
        ArrayList<PatternItem> arrayList = null;
        double d10 = 0.0d;
        float f10 = 0.0f;
        int i10 = 0;
        int i11 = 0;
        float f11 = 0.0f;
        boolean z10 = false;
        boolean z11 = false;
        while (parcel.dataPosition() < validateObjectHeader) {
            int readHeader = SafeParcelReader.readHeader(parcel);
            switch (SafeParcelReader.getFieldId(readHeader)) {
                case 2:
                    latLng = (LatLng) SafeParcelReader.createParcelable(parcel2, readHeader, LatLng.CREATOR);
                    break;
                case 3:
                    d10 = SafeParcelReader.readDouble(parcel2, readHeader);
                    break;
                case 4:
                    f10 = SafeParcelReader.readFloat(parcel2, readHeader);
                    break;
                case 5:
                    i10 = SafeParcelReader.readInt(parcel2, readHeader);
                    break;
                case 6:
                    i11 = SafeParcelReader.readInt(parcel2, readHeader);
                    break;
                case 7:
                    f11 = SafeParcelReader.readFloat(parcel2, readHeader);
                    break;
                case 8:
                    z10 = SafeParcelReader.readBoolean(parcel2, readHeader);
                    break;
                case 9:
                    z11 = SafeParcelReader.readBoolean(parcel2, readHeader);
                    break;
                case 10:
                    arrayList = SafeParcelReader.createTypedList(parcel2, readHeader, PatternItem.CREATOR);
                    break;
                default:
                    SafeParcelReader.skipUnknownField(parcel2, readHeader);
                    break;
            }
        }
        SafeParcelReader.ensureAtEnd(parcel2, validateObjectHeader);
        return new CircleOptions(latLng, d10, f10, i10, i11, f11, z10, z11, arrayList);
    }

    public final /* synthetic */ Object[] newArray(int i10) {
        return new CircleOptions[i10];
    }
}
