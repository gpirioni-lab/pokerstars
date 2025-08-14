package com.google.android.play.core.assetpacks;

import com.google.android.play.core.assetpacks.model.AssetPackStatus;
import java.io.InputStream;

final class zzce extends zzdg {
    final int zza;
    final long zzb;
    final String zzc;
    final String zzd;
    final int zze;
    final int zzf;
    final int zzg;
    final long zzh;
    @AssetPackStatus
    final int zzi;
    final InputStream zzj;

    zzce(int i10, String str, int i11, long j10, String str2, String str3, int i12, int i13, int i14, long j11, @AssetPackStatus int i15, InputStream inputStream) {
        super(i10, str);
        this.zza = i11;
        this.zzb = j10;
        this.zzc = str2;
        this.zzd = str3;
        this.zze = i12;
        this.zzf = i13;
        this.zzg = i14;
        this.zzh = j11;
        this.zzi = i15;
        this.zzj = inputStream;
    }

    /* access modifiers changed from: package-private */
    public final boolean zza() {
        return this.zzf + 1 == this.zzg;
    }
}
