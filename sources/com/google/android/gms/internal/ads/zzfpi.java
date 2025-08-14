package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.remoteconfig.RemoteConfigConstants;

final class zzfpi extends zzfpy {
    final /* synthetic */ zzfpr zza;
    final /* synthetic */ int zzb;
    final /* synthetic */ zzfpp zzc;
    final /* synthetic */ TaskCompletionSource zzd;
    final /* synthetic */ zzfpk zze;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    zzfpi(zzfpk zzfpk, TaskCompletionSource taskCompletionSource, zzfpr zzfpr, int i10, zzfpp zzfpp, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.zze = zzfpk;
        this.zza = zzfpr;
        this.zzb = i10;
        this.zzc = zzfpp;
        this.zzd = taskCompletionSource2;
    }

    /* JADX WARNING: type inference failed for: r0v3, types: [android.os.IInterface, com.google.android.gms.internal.ads.zzfpu] */
    /* access modifiers changed from: protected */
    public final void zza() {
        try {
            ? zze2 = this.zze.zza.zze();
            zzfpr zzfpr = this.zza;
            String zzb2 = this.zze.zzd;
            int i10 = this.zzb;
            Bundle bundle = new Bundle();
            bundle.putString("sessionToken", zzfpr.zzb());
            bundle.putInt("displayMode", i10);
            bundle.putString("callerPackage", zzb2);
            bundle.putString(RemoteConfigConstants.RequestFieldKey.APP_ID, zzfpr.zza());
            zze2.zzg(bundle, new zzfpj(this.zze, this.zzc));
        } catch (RemoteException e10) {
            zzfpk.zzb.zzb(e10, "switchDisplayMode overlay display to %d from: %s", Integer.valueOf(this.zzb), this.zze.zzd);
            this.zzd.trySetException(new RuntimeException(e10));
        }
    }
}
