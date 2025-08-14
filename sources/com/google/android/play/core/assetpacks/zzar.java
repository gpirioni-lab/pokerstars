package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import com.google.android.play.core.tasks.zzi;

final class zzar extends zzal {
    final int zzc;
    final String zzd;
    final int zze;
    final /* synthetic */ zzaw zzf;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    zzar(zzaw zzaw, zzi zzi, int i10, String str, int i11) {
        super(zzaw, zzi);
        this.zzf = zzaw;
        this.zzc = i10;
        this.zzd = str;
        this.zze = i11;
    }

    public final void zzd(Bundle bundle) {
        this.zzf.zzf.zzs(this.zza);
        int i10 = bundle.getInt("error_code");
        zzaw.zza.zzb("onError(%d), retrying notifyModuleCompleted...", Integer.valueOf(i10));
        int i11 = this.zze;
        if (i11 > 0) {
            this.zzf.zzD(this.zzc, this.zzd, i11 - 1);
        }
    }
}
