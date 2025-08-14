package com.google.android.play.core.assetpacks;

import com.google.android.play.core.assetpacks.model.AssetPackStatus;
import java.util.List;

final class zzda {
    final String zza;
    final long zzb;
    final String zzc;
    @AssetPackStatus
    int zzd;
    final long zze;
    final List zzf;

    zzda(String str, long j10, @AssetPackStatus int i10, long j11, List list, String str2) {
        this.zza = str;
        this.zzb = j10;
        this.zzd = i10;
        this.zze = j11;
        this.zzf = list;
        this.zzc = str2;
    }
}
