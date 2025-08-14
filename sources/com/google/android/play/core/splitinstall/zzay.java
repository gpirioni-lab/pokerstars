package com.google.android.play.core.splitinstall;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.play.core.tasks.zzi;

final class zzay extends zzbb {
    zzay(zzbc zzbc, zzi zzi) {
        super(zzbc, zzi);
    }

    public final void zzg(int i10, Bundle bundle) throws RemoteException {
        super.zzg(i10, bundle);
        this.zza.zze(SplitInstallSessionState.zzd(bundle));
    }
}
