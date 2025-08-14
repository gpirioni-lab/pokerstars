package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.remoteconfig.RemoteConfigConstants;

final class zzfpg extends zzfpy {
    final /* synthetic */ zzfpm zza;
    final /* synthetic */ zzfpp zzb;
    final /* synthetic */ TaskCompletionSource zzc;
    final /* synthetic */ zzfpk zzd;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    zzfpg(zzfpk zzfpk, TaskCompletionSource taskCompletionSource, zzfpm zzfpm, zzfpp zzfpp, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.zzd = zzfpk;
        this.zza = zzfpm;
        this.zzb = zzfpp;
        this.zzc = taskCompletionSource2;
    }

    /* JADX WARNING: type inference failed for: r1v3, types: [android.os.IInterface, com.google.android.gms.internal.ads.zzfpu] */
    /* access modifiers changed from: protected */
    public final void zza() {
        try {
            ? zze = this.zzd.zza.zze();
            zzfpk zzfpk = this.zzd;
            String zzb2 = zzfpk.zzd;
            zzfpm zzfpm = this.zza;
            String zzb3 = zzfpk.zzd;
            Bundle bundle = new Bundle();
            bundle.putBinder("windowToken", zzfpm.zze());
            bundle.putString("adFieldEnifd", zzfpm.zzf());
            bundle.putInt("layoutGravity", zzfpm.zzc());
            bundle.putFloat("layoutVerticalMargin", zzfpm.zza());
            bundle.putInt("displayMode", 0);
            bundle.putInt("windowWidthPx", zzfpm.zzd());
            bundle.putBoolean("stableSessionToken", false);
            bundle.putString("callerPackage", zzb3);
            if (zzfpm.zzg() != null) {
                bundle.putString(RemoteConfigConstants.RequestFieldKey.APP_ID, zzfpm.zzg());
            }
            zze.zzf(zzb2, bundle, new zzfpj(this.zzd, this.zzb));
        } catch (RemoteException e10) {
            zzfpk.zzb.zzb(e10, "show overlay display from: %s", this.zzd.zzd);
            this.zzc.trySetException(new RuntimeException(e10));
        }
    }
}
