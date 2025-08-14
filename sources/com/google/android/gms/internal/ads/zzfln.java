package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ShowFirstParty;

@ShowFirstParty
public final class zzfln {
    private final Context zza;
    private final Looper zzb;

    public zzfln(@NonNull Context context, @NonNull Looper looper) {
        this.zza = context;
        this.zzb = looper;
    }

    public final void zza(@NonNull String str) {
        zzfmb zza2 = zzfmd.zza();
        zza2.zza(this.zza.getPackageName());
        zza2.zzc(2);
        zzfly zza3 = zzflz.zza();
        zza3.zza(str);
        zza3.zzb(2);
        zza2.zzb(zza3);
        new zzflo(this.zza, this.zzb, (zzfmd) zza2.zzal()).zza();
    }
}
