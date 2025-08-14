package com.google.android.play.core.assetpacks;

import com.google.android.play.core.assetpacks.model.AssetPackErrorCode;
import com.google.android.play.core.assetpacks.model.AssetPackStatus;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

final class zzbn extends AssetPackState {
    private final String zza;
    private final int zzb;
    private final int zzc;
    private final long zzd;
    private final long zze;
    private final int zzf;
    private final int zzg;
    private final String zzh;
    private final String zzi;

    zzbn(String str, int i10, int i11, long j10, long j11, int i12, int i13, String str2, String str3) {
        if (str != null) {
            this.zza = str;
            this.zzb = i10;
            this.zzc = i11;
            this.zzd = j10;
            this.zze = j11;
            this.zzf = i12;
            this.zzg = i13;
            if (str2 != null) {
                this.zzh = str2;
                if (str3 != null) {
                    this.zzi = str3;
                    return;
                }
                throw new NullPointerException("Null installedVersionTag");
            }
            throw new NullPointerException("Null availableVersionTag");
        }
        throw new NullPointerException("Null name");
    }

    public final long bytesDownloaded() {
        return this.zzd;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AssetPackState) {
            AssetPackState assetPackState = (AssetPackState) obj;
            if (this.zza.equals(assetPackState.name()) && this.zzb == assetPackState.status() && this.zzc == assetPackState.errorCode() && this.zzd == assetPackState.bytesDownloaded() && this.zze == assetPackState.totalBytesToDownload() && this.zzf == assetPackState.transferProgressPercentage() && this.zzg == assetPackState.zza() && this.zzh.equals(assetPackState.zzd()) && this.zzi.equals(assetPackState.zze())) {
                return true;
            }
            return false;
        }
        return false;
    }

    @AssetPackErrorCode
    public final int errorCode() {
        return this.zzc;
    }

    public final int hashCode() {
        int hashCode = this.zza.hashCode();
        int i10 = this.zzb;
        int i11 = this.zzc;
        long j10 = this.zzd;
        long j11 = this.zze;
        return ((((((((((((((((hashCode ^ 1000003) * 1000003) ^ i10) * 1000003) ^ i11) * 1000003) ^ ((int) ((j10 >>> 32) ^ j10))) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.zzf) * 1000003) ^ this.zzg) * 1000003) ^ this.zzh.hashCode()) * 1000003) ^ this.zzi.hashCode();
    }

    public final String name() {
        return this.zza;
    }

    @AssetPackStatus
    public final int status() {
        return this.zzb;
    }

    public final String toString() {
        String str = this.zza;
        int i10 = this.zzb;
        int i11 = this.zzc;
        long j10 = this.zzd;
        long j11 = this.zze;
        int i12 = this.zzf;
        int i13 = this.zzg;
        String str2 = this.zzh;
        String str3 = this.zzi;
        StringBuilder sb2 = new StringBuilder(str.length() + 261 + str2.length() + str3.length());
        sb2.append("AssetPackState{name=");
        sb2.append(str);
        sb2.append(", status=");
        sb2.append(i10);
        sb2.append(", errorCode=");
        sb2.append(i11);
        sb2.append(", bytesDownloaded=");
        sb2.append(j10);
        sb2.append(", totalBytesToDownload=");
        sb2.append(j11);
        sb2.append(", transferProgressPercentage=");
        sb2.append(i12);
        sb2.append(", updateAvailability=");
        sb2.append(i13);
        sb2.append(", availableVersionTag=");
        sb2.append(str2);
        sb2.append(", installedVersionTag=");
        sb2.append(str3);
        sb2.append(StyleConstants.SpecialSymbols.PLACEHOLDER_END);
        return sb2.toString();
    }

    public final long totalBytesToDownload() {
        return this.zze;
    }

    public final int transferProgressPercentage() {
        return this.zzf;
    }

    public final int zza() {
        return this.zzg;
    }

    public final String zzd() {
        return this.zzh;
    }

    public final String zze() {
        return this.zzi;
    }
}
