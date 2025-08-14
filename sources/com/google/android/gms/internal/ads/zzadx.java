package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import java.util.Arrays;

public final class zzadx implements zzby {
    public static final Parcelable.Creator<zzadx> CREATOR = new zzadw();
    public final int zza;
    public final String zzb;
    public final String zzc;
    public final int zzd;
    public final int zze;
    public final int zzf;
    public final int zzg;
    public final byte[] zzh;

    public zzadx(int i10, String str, String str2, int i11, int i12, int i13, int i14, byte[] bArr) {
        this.zza = i10;
        this.zzb = str;
        this.zzc = str2;
        this.zzd = i11;
        this.zze = i12;
        this.zzf = i13;
        this.zzg = i14;
        this.zzh = bArr;
    }

    zzadx(Parcel parcel) {
        this.zza = parcel.readInt();
        String readString = parcel.readString();
        int i10 = zzfk.zza;
        this.zzb = readString;
        this.zzc = parcel.readString();
        this.zzd = parcel.readInt();
        this.zze = parcel.readInt();
        this.zzf = parcel.readInt();
        this.zzg = parcel.readInt();
        this.zzh = parcel.createByteArray();
    }

    public static zzadx zzb(zzfb zzfb) {
        int zzf2 = zzfb.zzf();
        String zzy = zzfb.zzy(zzfb.zzf(), zzfqu.zza);
        String zzy2 = zzfb.zzy(zzfb.zzf(), zzfqu.zzc);
        int zzf3 = zzfb.zzf();
        int zzf4 = zzfb.zzf();
        int zzf5 = zzfb.zzf();
        int zzf6 = zzfb.zzf();
        int zzf7 = zzfb.zzf();
        byte[] bArr = new byte[zzf7];
        zzfb.zzC(bArr, 0, zzf7);
        return new zzadx(zzf2, zzy, zzy2, zzf3, zzf4, zzf5, zzf6, bArr);
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzadx.class == obj.getClass()) {
            zzadx zzadx = (zzadx) obj;
            if (this.zza == zzadx.zza && this.zzb.equals(zzadx.zzb) && this.zzc.equals(zzadx.zzc) && this.zzd == zzadx.zzd && this.zze == zzadx.zze && this.zzf == zzadx.zzf && this.zzg == zzadx.zzg && Arrays.equals(this.zzh, zzadx.zzh)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((((((this.zza + 527) * 31) + this.zzb.hashCode()) * 31) + this.zzc.hashCode()) * 31) + this.zzd) * 31) + this.zze) * 31) + this.zzf) * 31) + this.zzg) * 31) + Arrays.hashCode(this.zzh);
    }

    public final String toString() {
        String str = this.zzb;
        String str2 = this.zzc;
        return "Picture: mimeType=" + str + ", description=" + str2;
    }

    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.zza);
        parcel.writeString(this.zzb);
        parcel.writeString(this.zzc);
        parcel.writeInt(this.zzd);
        parcel.writeInt(this.zze);
        parcel.writeInt(this.zzf);
        parcel.writeInt(this.zzg);
        parcel.writeByteArray(this.zzh);
    }

    public final void zza(zzbt zzbt) {
        zzbt.zza(this.zzh, this.zza);
    }
}
