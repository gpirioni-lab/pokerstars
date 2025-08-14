package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.play.core.assetpacks.model.AssetPackErrorCode;
import com.google.android.play.core.assetpacks.model.AssetPackStatus;
import com.google.android.play.core.assetpacks.model.zzb;

public abstract class AssetPackState {
    public static AssetPackState zzb(@NonNull String str, @AssetPackStatus int i10, @AssetPackErrorCode int i11, long j10, long j11, double d10, int i12, String str2, String str3) {
        return new zzbn(str, i10, i11, j10, j11, (int) Math.rint(100.0d * d10), i12, str2, str3);
    }

    static AssetPackState zzc(Bundle bundle, String str, zzco zzco, zzeb zzeb, zzbe zzbe) {
        Bundle bundle2 = bundle;
        String str2 = str;
        int zza = zzbe.zza(bundle2.getInt(zzb.zza("status", str2)), str2);
        int i10 = bundle2.getInt(zzb.zza("error_code", str2));
        long j10 = bundle2.getLong(zzb.zza("bytes_downloaded", str2));
        long j11 = bundle2.getLong(zzb.zza("total_bytes_to_download", str2));
        double zza2 = zzco.zza(str2);
        long j12 = bundle2.getLong(zzb.zza("pack_version", str2));
        long j13 = bundle2.getLong(zzb.zza("pack_base_version", str2));
        int i11 = 1;
        int i12 = 4;
        if (zza != 4) {
            i12 = zza;
        } else if (!(j13 == 0 || j13 == j12)) {
            i11 = 2;
        }
        return zzb(str, i12, i10, j10, j11, zza2, i11, bundle2.getString(zzb.zza("pack_version_tag", str2), String.valueOf(bundle2.getInt("app_version_code"))), zzeb.zza(str2));
    }

    public abstract long bytesDownloaded();

    @AssetPackErrorCode
    public abstract int errorCode();

    public abstract String name();

    @AssetPackStatus
    public abstract int status();

    public abstract long totalBytesToDownload();

    public abstract int transferProgressPercentage();

    public abstract int zza();

    public abstract String zzd();

    public abstract String zze();
}
