package com.google.android.play.core.assetpacks;

import android.os.RemoteException;
import com.google.android.play.core.internal.zzu;
import com.google.android.play.core.tasks.zzi;

final class zzah extends com.google.android.play.core.internal.zzah {
    final /* synthetic */ int zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzi zzc;
    final /* synthetic */ int zzd;
    final /* synthetic */ zzaw zze;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    zzah(zzaw zzaw, zzi zzi, int i10, String str, zzi zzi2, int i11) {
        super(zzi);
        this.zze = zzaw;
        this.zza = i10;
        this.zzb = str;
        this.zzc = zzi2;
        this.zzd = i11;
    }

    /* access modifiers changed from: protected */
    public final void zza() {
        try {
            ((zzu) this.zze.zzf.zze()).zzh(this.zze.zzc, zzaw.zzz(this.zza, this.zzb), zzaw.zzA(), new zzar(this.zze, this.zzc, this.zza, this.zzb, this.zzd));
        } catch (RemoteException e10) {
            zzaw.zza.zzc(e10, "notifyModuleCompleted", new Object[0]);
        }
    }
}
