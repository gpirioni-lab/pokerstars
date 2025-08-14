package com.google.android.play.core.assetpacks;

import android.os.RemoteException;
import com.google.android.play.core.internal.zzah;
import com.google.android.play.core.internal.zzu;
import com.google.android.play.core.tasks.zzi;

final class zzaj extends zzah {
    final /* synthetic */ int zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ int zzd;
    final /* synthetic */ zzi zze;
    final /* synthetic */ zzaw zzf;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    zzaj(zzaw zzaw, zzi zzi, int i10, String str, String str2, int i11, zzi zzi2) {
        super(zzi);
        this.zzf = zzaw;
        this.zza = i10;
        this.zzb = str;
        this.zzc = str2;
        this.zzd = i11;
        this.zze = zzi2;
    }

    /* access modifiers changed from: protected */
    public final void zza() {
        try {
            ((zzu) this.zzf.zzf.zze()).zzd(this.zzf.zzc, zzaw.zzk(this.zza, this.zzb, this.zzc, this.zzd), zzaw.zzA(), new zzan(this.zzf, this.zze));
        } catch (RemoteException e10) {
            zzaw.zza.zzb("getChunkFileDescriptor(%s, %s, %d, session=%d)", this.zzb, this.zzc, Integer.valueOf(this.zzd), Integer.valueOf(this.zza));
            this.zze.zzd(new RuntimeException(e10));
        }
    }
}
