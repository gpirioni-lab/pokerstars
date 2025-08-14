package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
import android.content.Intent;
import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.ads.internal.zzt;

final class zzbqv implements DialogInterface.OnClickListener {
    final /* synthetic */ zzbqx zza;

    zzbqv(zzbqx zzbqx) {
        this.zza = zzbqx;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        Intent zzb = this.zza.zzb();
        zzt.zzp();
        zzs.zzQ(this.zza.zzb, zzb);
    }
}
