package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.internal.location.zzd;

public final class zzx implements Parcelable.Creator {
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        Parcel parcel2 = parcel;
        int validateObjectHeader = SafeParcelReader.validateObjectHeader(parcel);
        WorkSource workSource = new WorkSource();
        String str = null;
        zzd zzd = null;
        long j10 = Long.MAX_VALUE;
        long j11 = Long.MAX_VALUE;
        long j12 = 3600000;
        long j13 = 600000;
        long j14 = 0;
        long j15 = -1;
        int i10 = 102;
        int i11 = Integer.MAX_VALUE;
        float f10 = 0.0f;
        boolean z10 = false;
        int i12 = 0;
        int i13 = 0;
        boolean z11 = false;
        while (parcel.dataPosition() < validateObjectHeader) {
            int readHeader = SafeParcelReader.readHeader(parcel);
            switch (SafeParcelReader.getFieldId(readHeader)) {
                case 1:
                    i10 = SafeParcelReader.readInt(parcel2, readHeader);
                    break;
                case 2:
                    j12 = SafeParcelReader.readLong(parcel2, readHeader);
                    break;
                case 3:
                    j13 = SafeParcelReader.readLong(parcel2, readHeader);
                    break;
                case 5:
                    j10 = SafeParcelReader.readLong(parcel2, readHeader);
                    break;
                case 6:
                    i11 = SafeParcelReader.readInt(parcel2, readHeader);
                    break;
                case 7:
                    f10 = SafeParcelReader.readFloat(parcel2, readHeader);
                    break;
                case 8:
                    j14 = SafeParcelReader.readLong(parcel2, readHeader);
                    break;
                case 9:
                    z10 = SafeParcelReader.readBoolean(parcel2, readHeader);
                    break;
                case 10:
                    j11 = SafeParcelReader.readLong(parcel2, readHeader);
                    break;
                case 11:
                    j15 = SafeParcelReader.readLong(parcel2, readHeader);
                    break;
                case 12:
                    i12 = SafeParcelReader.readInt(parcel2, readHeader);
                    break;
                case 13:
                    i13 = SafeParcelReader.readInt(parcel2, readHeader);
                    break;
                case 14:
                    str = SafeParcelReader.createString(parcel2, readHeader);
                    break;
                case 15:
                    z11 = SafeParcelReader.readBoolean(parcel2, readHeader);
                    break;
                case 16:
                    workSource = (WorkSource) SafeParcelReader.createParcelable(parcel2, readHeader, WorkSource.CREATOR);
                    break;
                case 17:
                    zzd = (zzd) SafeParcelReader.createParcelable(parcel2, readHeader, zzd.CREATOR);
                    break;
                default:
                    SafeParcelReader.skipUnknownField(parcel2, readHeader);
                    break;
            }
        }
        SafeParcelReader.ensureAtEnd(parcel2, validateObjectHeader);
        return new LocationRequest(i10, j12, j13, j14, j10, j11, i11, f10, z10, j15, i12, i13, str, z11, workSource, zzd);
    }

    public final /* synthetic */ Object[] newArray(int i10) {
        return new LocationRequest[i10];
    }
}
