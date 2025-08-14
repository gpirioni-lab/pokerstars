package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

public final class zzdi implements Parcelable.Creator {
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        Parcel parcel2 = parcel;
        int validateObjectHeader = SafeParcelReader.validateObjectHeader(parcel);
        double d10 = 0.0d;
        double d11 = 0.0d;
        String str = null;
        long j10 = 0;
        int i10 = 0;
        short s10 = 0;
        float f10 = 0.0f;
        int i11 = 0;
        int i12 = -1;
        while (parcel.dataPosition() < validateObjectHeader) {
            int readHeader = SafeParcelReader.readHeader(parcel);
            switch (SafeParcelReader.getFieldId(readHeader)) {
                case 1:
                    str = SafeParcelReader.createString(parcel2, readHeader);
                    break;
                case 2:
                    j10 = SafeParcelReader.readLong(parcel2, readHeader);
                    break;
                case 3:
                    s10 = SafeParcelReader.readShort(parcel2, readHeader);
                    break;
                case 4:
                    d10 = SafeParcelReader.readDouble(parcel2, readHeader);
                    break;
                case 5:
                    d11 = SafeParcelReader.readDouble(parcel2, readHeader);
                    break;
                case 6:
                    f10 = SafeParcelReader.readFloat(parcel2, readHeader);
                    break;
                case 7:
                    i10 = SafeParcelReader.readInt(parcel2, readHeader);
                    break;
                case 8:
                    i11 = SafeParcelReader.readInt(parcel2, readHeader);
                    break;
                case 9:
                    i12 = SafeParcelReader.readInt(parcel2, readHeader);
                    break;
                default:
                    SafeParcelReader.skipUnknownField(parcel2, readHeader);
                    break;
            }
        }
        SafeParcelReader.ensureAtEnd(parcel2, validateObjectHeader);
        return new zzdh(str, i10, s10, d10, d11, f10, j10, i11, i12);
    }

    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzdh[i10];
    }
}
