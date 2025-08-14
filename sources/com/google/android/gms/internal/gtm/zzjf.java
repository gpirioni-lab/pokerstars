package com.google.android.gms.internal.gtm;

import android.os.RemoteException;

final class zzjf extends zzhi {
    final /* synthetic */ zzjh zza;

    /* synthetic */ zzjf(zzjh zzjh, zzje zzje) {
        this.zza = zzjh;
    }

    public final void zze(boolean z10, String str) throws RemoteException {
        this.zza.zzg.execute(new zzjd(this, z10, str));
    }
}
