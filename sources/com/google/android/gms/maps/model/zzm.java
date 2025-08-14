package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

public final class zzm implements Parcelable.Creator {
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        Parcel parcel2 = parcel;
        int validateObjectHeader = SafeParcelReader.validateObjectHeader(parcel);
        ArrayList<LatLng> arrayList = null;
        Cap cap = null;
        Cap cap2 = null;
        ArrayList<PatternItem> arrayList2 = null;
        ArrayList<StyleSpan> arrayList3 = null;
        float f10 = 0.0f;
        int i10 = 0;
        float f11 = 0.0f;
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        int i11 = 0;
        while (parcel.dataPosition() < validateObjectHeader) {
            int readHeader = SafeParcelReader.readHeader(parcel);
            switch (SafeParcelReader.getFieldId(readHeader)) {
                case 2:
                    arrayList = SafeParcelReader.createTypedList(parcel2, readHeader, LatLng.CREATOR);
                    break;
                case 3:
                    f10 = SafeParcelReader.readFloat(parcel2, readHeader);
                    break;
                case 4:
                    i10 = SafeParcelReader.readInt(parcel2, readHeader);
                    break;
                case 5:
                    f11 = SafeParcelReader.readFloat(parcel2, readHeader);
                    break;
                case 6:
                    z10 = SafeParcelReader.readBoolean(parcel2, readHeader);
                    break;
                case 7:
                    z11 = SafeParcelReader.readBoolean(parcel2, readHeader);
                    break;
                case 8:
                    z12 = SafeParcelReader.readBoolean(parcel2, readHeader);
                    break;
                case 9:
                    cap = (Cap) SafeParcelReader.createParcelable(parcel2, readHeader, Cap.CREATOR);
                    break;
                case 10:
                    cap2 = (Cap) SafeParcelReader.createParcelable(parcel2, readHeader, Cap.CREATOR);
                    break;
                case 11:
                    i11 = SafeParcelReader.readInt(parcel2, readHeader);
                    break;
                case 12:
                    arrayList2 = SafeParcelReader.createTypedList(parcel2, readHeader, PatternItem.CREATOR);
                    break;
                case 13:
                    arrayList3 = SafeParcelReader.createTypedList(parcel2, readHeader, StyleSpan.CREATOR);
                    break;
                default:
                    SafeParcelReader.skipUnknownField(parcel2, readHeader);
                    break;
            }
        }
        SafeParcelReader.ensureAtEnd(parcel2, validateObjectHeader);
        return new PolylineOptions(arrayList, f10, i10, f11, z10, z11, z12, cap, cap2, i11, arrayList2, arrayList3);
    }

    public final /* synthetic */ Object[] newArray(int i10) {
        return new PolylineOptions[i10];
    }
}
