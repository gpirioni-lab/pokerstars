package com.google.android.play.core.splitinstall;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.play.core.internal.zzcb;
import com.google.android.play.core.tasks.zzi;
import java.util.List;

class zzbb extends zzcb {
    final zzi zza;
    final /* synthetic */ zzbc zzb;

    zzbb(zzbc zzbc, zzi zzi) {
        this.zzb = zzbc;
        this.zza = zzi;
    }

    public void zzb(int i10, Bundle bundle) throws RemoteException {
        this.zzb.zza.zzs(this.zza);
        zzbc.zzb.zzd("onCancelInstall(%d)", Integer.valueOf(i10));
    }

    public void zzc(Bundle bundle) throws RemoteException {
        this.zzb.zza.zzs(this.zza);
        zzbc.zzb.zzd("onDeferredInstall", new Object[0]);
    }

    public void zzd(Bundle bundle) throws RemoteException {
        this.zzb.zza.zzs(this.zza);
        zzbc.zzb.zzd("onDeferredLanguageInstall", new Object[0]);
    }

    public void zze(Bundle bundle) throws RemoteException {
        this.zzb.zza.zzs(this.zza);
        zzbc.zzb.zzd("onDeferredLanguageUninstall", new Object[0]);
    }

    public void zzf(Bundle bundle) throws RemoteException {
        this.zzb.zza.zzs(this.zza);
        zzbc.zzb.zzd("onDeferredUninstall", new Object[0]);
    }

    public void zzg(int i10, Bundle bundle) throws RemoteException {
        this.zzb.zza.zzs(this.zza);
        zzbc.zzb.zzd("onGetSession(%d)", Integer.valueOf(i10));
    }

    public void zzh(List list) throws RemoteException {
        this.zzb.zza.zzs(this.zza);
        zzbc.zzb.zzd("onGetSessionStates", new Object[0]);
    }

    public void zzi(int i10, Bundle bundle) throws RemoteException {
        this.zzb.zza.zzs(this.zza);
        zzbc.zzb.zzd("onStartInstall(%d)", Integer.valueOf(i10));
    }

    public final void zzj(int i10, Bundle bundle) throws RemoteException {
        this.zzb.zza.zzs(this.zza);
        zzbc.zzb.zzd("onCompleteInstall(%d)", Integer.valueOf(i10));
    }

    public final void zzk(Bundle bundle) throws RemoteException {
        this.zzb.zza.zzs(this.zza);
        zzbc.zzb.zzd("onCompleteInstallForAppUpdate", new Object[0]);
    }

    public final void zzl(Bundle bundle) throws RemoteException {
        this.zzb.zza.zzs(this.zza);
        int i10 = bundle.getInt("error_code");
        zzbc.zzb.zzb("onError(%d)", Integer.valueOf(i10));
        this.zza.zzd(new SplitInstallException(i10));
    }

    public final void zzm(Bundle bundle) throws RemoteException {
        this.zzb.zza.zzs(this.zza);
        zzbc.zzb.zzd("onGetSplitsForAppUpdate", new Object[0]);
    }
}
