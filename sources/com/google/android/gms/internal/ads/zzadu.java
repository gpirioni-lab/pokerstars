package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Arrays;

public final class zzadu implements zzby {
    public static final Parcelable.Creator<zzadu> CREATOR = new zzadt();
    private static final zzam zzf;
    private static final zzam zzg;
    public final String zza;
    public final String zzb;
    public final long zzc;
    public final long zzd;
    public final byte[] zze;
    private int zzh;

    static {
        zzak zzak = new zzak();
        zzak.zzS(MimeTypes.APPLICATION_ID3);
        zzf = zzak.zzY();
        zzak zzak2 = new zzak();
        zzak2.zzS(MimeTypes.APPLICATION_SCTE35);
        zzg = zzak2.zzY();
    }

    zzadu(Parcel parcel) {
        String readString = parcel.readString();
        int i10 = zzfk.zza;
        this.zza = readString;
        this.zzb = parcel.readString();
        this.zzc = parcel.readLong();
        this.zzd = parcel.readLong();
        this.zze = parcel.createByteArray();
    }

    public zzadu(String str, String str2, long j10, long j11, byte[] bArr) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = j10;
        this.zzd = j11;
        this.zze = bArr;
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzadu.class == obj.getClass()) {
            zzadu zzadu = (zzadu) obj;
            if (this.zzc != zzadu.zzc || this.zzd != zzadu.zzd || !zzfk.zzD(this.zza, zzadu.zza) || !zzfk.zzD(this.zzb, zzadu.zzb) || !Arrays.equals(this.zze, zzadu.zze)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int i11 = this.zzh;
        if (i11 != 0) {
            return i11;
        }
        String str = this.zza;
        int i12 = 0;
        if (str != null) {
            i10 = str.hashCode();
        } else {
            i10 = 0;
        }
        String str2 = this.zzb;
        if (str2 != null) {
            i12 = str2.hashCode();
        }
        long j10 = this.zzc;
        long j11 = this.zzd;
        int hashCode = ((((((((i10 + 527) * 31) + i12) * 31) + ((int) (j10 ^ (j10 >>> 32)))) * 31) + ((int) (j11 ^ (j11 >>> 32)))) * 31) + Arrays.hashCode(this.zze);
        this.zzh = hashCode;
        return hashCode;
    }

    public final String toString() {
        String str = this.zza;
        long j10 = this.zzd;
        long j11 = this.zzc;
        String str2 = this.zzb;
        return "EMSG: scheme=" + str + ", id=" + j10 + ", durationMs=" + j11 + ", value=" + str2;
    }

    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.zza);
        parcel.writeString(this.zzb);
        parcel.writeLong(this.zzc);
        parcel.writeLong(this.zzd);
        parcel.writeByteArray(this.zze);
    }

    public final /* synthetic */ void zza(zzbt zzbt) {
    }
}
