package com.google.android.gms.internal.ads;

import android.content.DialogInterface;

final class zzbqw implements DialogInterface.OnClickListener {
    final /* synthetic */ zzbqx zza;

    zzbqw(zzbqx zzbqx) {
        this.zza = zzbqx;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.zza.zzg("Operation denied by user.");
    }
}
