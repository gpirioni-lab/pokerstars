package com.google.android.gms.internal.ads;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.zzg;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;

public final class zzcvm {
    private final zzfge zza;
    private final zzcag zzb;
    private final ApplicationInfo zzc;
    private final String zzd;
    private final List zze;
    private final PackageInfo zzf;
    private final zzgyn zzg;
    private final String zzh;
    private final zzesm zzi;
    private final zzg zzj;
    private final zzfca zzk;

    public zzcvm(zzfge zzfge, zzcag zzcag, ApplicationInfo applicationInfo, String str, List list, @Nullable PackageInfo packageInfo, zzgyn zzgyn, zzg zzg2, String str2, zzesm zzesm, zzfca zzfca) {
        this.zza = zzfge;
        this.zzb = zzcag;
        this.zzc = applicationInfo;
        this.zzd = str;
        this.zze = list;
        this.zzf = packageInfo;
        this.zzg = zzgyn;
        this.zzh = str2;
        this.zzi = zzesm;
        this.zzj = zzg2;
        this.zzk = zzfca;
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ zzbun zza(ListenableFuture listenableFuture) throws Exception {
        boolean z10;
        Bundle bundle = (Bundle) listenableFuture.get();
        zzcag zzcag = this.zzb;
        ApplicationInfo applicationInfo = this.zzc;
        String str = this.zzd;
        List list = this.zze;
        PackageInfo packageInfo = this.zzf;
        String str2 = (String) ((ListenableFuture) this.zzg.zzb()).get();
        String str3 = this.zzh;
        if (!((Boolean) zzba.zzc().zzb(zzbbr.zzha)).booleanValue() || !this.zzj.zzQ()) {
            z10 = false;
        } else {
            z10 = true;
        }
        return new zzbun(bundle, zzcag, applicationInfo, str, list, packageInfo, str2, str3, (zzfdu) null, (String) null, z10, this.zzk.zzb());
    }

    public final ListenableFuture zzb() {
        zzfge zzfge = this.zza;
        return zzffo.zzc(this.zzi.zza(new Bundle()), zzffy.SIGNALS, zzfge).zza();
    }

    public final ListenableFuture zzc() {
        ListenableFuture zzb2 = zzb();
        return this.zza.zza(zzffy.REQUEST_PARCEL, zzb2, (ListenableFuture) this.zzg.zzb()).zza(new zzcvl(this, zzb2)).zza();
    }
}
