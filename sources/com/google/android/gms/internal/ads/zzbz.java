package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import java.util.Arrays;
import java.util.List;

public final class zzbz implements Parcelable {
    public static final Parcelable.Creator<zzbz> CREATOR = new zzbx();
    public final long zza;
    private final zzby[] zzb;

    public zzbz(long j10, zzby... zzbyArr) {
        this.zza = j10;
        this.zzb = zzbyArr;
    }

    zzbz(Parcel parcel) {
        this.zzb = new zzby[parcel.readInt()];
        int i10 = 0;
        while (true) {
            zzby[] zzbyArr = this.zzb;
            if (i10 < zzbyArr.length) {
                zzbyArr[i10] = (zzby) parcel.readParcelable(zzby.class.getClassLoader());
                i10++;
            } else {
                this.zza = parcel.readLong();
                return;
            }
        }
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzbz.class == obj.getClass()) {
            zzbz zzbz = (zzbz) obj;
            if (!Arrays.equals(this.zzb, zzbz.zzb) || this.zza != zzbz.zza) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long j10 = this.zza;
        return (Arrays.hashCode(this.zzb) * 31) + ((int) (j10 ^ (j10 >>> 32)));
    }

    public final String toString() {
        String str;
        String arrays = Arrays.toString(this.zzb);
        long j10 = this.zza;
        if (j10 == C.TIME_UNSET) {
            str = "";
        } else {
            str = ", presentationTimeUs=" + j10;
        }
        return "entries=" + arrays + str;
    }

    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.zzb.length);
        for (zzby writeParcelable : this.zzb) {
            parcel.writeParcelable(writeParcelable, 0);
        }
        parcel.writeLong(this.zza);
    }

    public final int zza() {
        return this.zzb.length;
    }

    public final zzby zzb(int i10) {
        return this.zzb[i10];
    }

    public final zzbz zzc(zzby... zzbyArr) {
        int length = zzbyArr.length;
        if (length == 0) {
            return this;
        }
        long j10 = this.zza;
        zzby[] zzbyArr2 = this.zzb;
        int i10 = zzfk.zza;
        int length2 = zzbyArr2.length;
        Object[] copyOf = Arrays.copyOf(zzbyArr2, length2 + length);
        System.arraycopy(zzbyArr, 0, copyOf, length2, length);
        return new zzbz(j10, (zzby[]) copyOf);
    }

    public final zzbz zzd(@Nullable zzbz zzbz) {
        return zzbz == null ? this : zzc(zzbz.zzb);
    }

    public zzbz(List list) {
        this(C.TIME_UNSET, (zzby[]) list.toArray(new zzby[0]));
    }
}
