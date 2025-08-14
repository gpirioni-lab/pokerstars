package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.remoteconfig.RemoteConfigConstants;

final class zzfph extends zzfpy {
    final /* synthetic */ zzfpb zza;
    final /* synthetic */ zzfpp zzb;
    final /* synthetic */ TaskCompletionSource zzc;
    final /* synthetic */ zzfpk zzd;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    zzfph(zzfpk zzfpk, TaskCompletionSource taskCompletionSource, zzfpb zzfpb, zzfpp zzfpp, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.zzd = zzfpk;
        this.zza = zzfpb;
        this.zzb = zzfpp;
        this.zzc = taskCompletionSource2;
    }

    /* JADX WARNING: type inference failed for: r0v3, types: [android.os.IInterface, com.google.android.gms.internal.ads.zzfpu] */
    /* access modifiers changed from: protected */
    public final void zza() {
        try {
            ? zze = this.zzd.zza.zze();
            zzfpb zzfpb = this.zza;
            String zzb2 = this.zzd.zzd;
            Bundle bundle = new Bundle();
            bundle.putString("sessionToken", zzfpb.zzb());
            bundle.putString("callerPackage", zzb2);
            bundle.putString(RemoteConfigConstants.RequestFieldKey.APP_ID, zzfpb.zza());
            zze.zze(bundle, new zzfpj(this.zzd, this.zzb));
        } catch (RemoteException e10) {
            zzfpk.zzb.zzb(e10, "dismiss overlay display from: %s", this.zzd.zzd);
            this.zzc.trySetException(new RuntimeException(e10));
        }
    }
}
