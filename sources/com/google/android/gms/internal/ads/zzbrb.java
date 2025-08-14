package com.google.android.gms.internal.ads;

import android.content.DialogInterface;

final class zzbrb implements DialogInterface.OnClickListener {
    final /* synthetic */ zzbrc zza;

    zzbrb(zzbrc zzbrc) {
        this.zza = zzbrc;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.zza.zzg("User canceled the download.");
    }
}
