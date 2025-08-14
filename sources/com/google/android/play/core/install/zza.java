package com.google.android.play.core.install;

import com.google.android.play.core.install.model.InstallErrorCode;
import com.google.android.play.core.install.model.InstallStatus;
import com.plaid.internal.f;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

final class zza extends InstallState {
    private final int zza;
    private final long zzb;
    private final long zzc;
    private final int zzd;
    private final String zze;

    zza(int i10, long j10, long j11, int i11, String str) {
        this.zza = i10;
        this.zzb = j10;
        this.zzc = j11;
        this.zzd = i11;
        if (str != null) {
            this.zze = str;
            return;
        }
        throw new NullPointerException("Null packageName");
    }

    public final long bytesDownloaded() {
        return this.zzb;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof InstallState) {
            InstallState installState = (InstallState) obj;
            if (this.zza == installState.installStatus() && this.zzb == installState.bytesDownloaded() && this.zzc == installState.totalBytesToDownload() && this.zzd == installState.installErrorCode() && this.zze.equals(installState.packageName())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.zza;
        long j10 = this.zzb;
        long j11 = this.zzc;
        return ((((((((i10 ^ 1000003) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.zzd) * 1000003) ^ this.zze.hashCode();
    }

    @InstallErrorCode
    public final int installErrorCode() {
        return this.zzd;
    }

    @InstallStatus
    public final int installStatus() {
        return this.zza;
    }

    public final String packageName() {
        return this.zze;
    }

    public final String toString() {
        int i10 = this.zza;
        long j10 = this.zzb;
        long j11 = this.zzc;
        int i11 = this.zzd;
        String str = this.zze;
        StringBuilder sb2 = new StringBuilder(str.length() + f.SDK_ASSET_ILLUSTRATION_SIGNIN_HEADER_VALUE);
        sb2.append("InstallState{installStatus=");
        sb2.append(i10);
        sb2.append(", bytesDownloaded=");
        sb2.append(j10);
        sb2.append(", totalBytesToDownload=");
        sb2.append(j11);
        sb2.append(", installErrorCode=");
        sb2.append(i11);
        sb2.append(", packageName=");
        sb2.append(str);
        sb2.append(StyleConstants.SpecialSymbols.PLACEHOLDER_END);
        return sb2.toString();
    }

    public final long totalBytesToDownload() {
        return this.zzc;
    }
}
