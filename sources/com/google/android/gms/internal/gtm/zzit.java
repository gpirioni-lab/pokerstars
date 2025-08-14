package com.google.android.gms.internal.gtm;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tagmanager.zzck;

final class zzit extends zzck {
    final /* synthetic */ zzjh zza;

    zzit(zzjh zzjh) {
        this.zza = zzjh;
    }

    public final void zze(String str, String str2, Bundle bundle, long j10) throws RemoteException {
        this.zza.zzg.execute(new zzis(this, str2, bundle, String.valueOf(str).concat("+gtm"), j10, str));
    }
}
