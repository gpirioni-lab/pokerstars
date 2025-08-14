package com.google.android.gms.internal.gtm;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.analytics.zzr;
import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public final class zzbs extends zzbu {
    /* access modifiers changed from: private */
    public final zzcm zza;

    public zzbs(zzbx zzbx, zzby zzby) {
        super(zzbx);
        Preconditions.checkNotNull(zzby);
        this.zza = new zzcm(zzbx, zzby);
    }

    public final long zza(zzbz zzbz) {
        zzV();
        Preconditions.checkNotNull(zzbz);
        zzr.zzh();
        long zzb = this.zza.zzb(zzbz, true);
        if (zzb != 0) {
            return zzb;
        }
        this.zza.zzk(zzbz);
        return 0;
    }

    public final void zzc() {
        zzV();
        Context zzo = zzo();
        if (!zzfk.zza(zzo) || !zzfp.zzh(zzo)) {
            zze((zzdb) null);
            return;
        }
        Intent intent = new Intent("com.google.android.gms.analytics.ANALYTICS_DISPATCH");
        intent.setComponent(new ComponentName(zzo, "com.google.android.gms.analytics.AnalyticsService"));
        zzo.startService(intent);
    }

    /* access modifiers changed from: protected */
    public final void zzd() {
        this.zza.zzW();
    }

    public final void zze(zzdb zzdb) {
        zzV();
        zzq().zzi(new zzbq(this, zzdb));
    }

    public final void zzf(String str, Runnable runnable) {
        Preconditions.checkNotEmpty(str, "campaign param can't be empty");
        zzq().zzi(new zzbm(this, str, runnable));
    }

    public final void zzg() {
        zzV();
        zzw();
        zzq().zzi(new zzbp(this));
    }

    public final void zzh(zzez zzez) {
        Preconditions.checkNotNull(zzez);
        zzV();
        zzF("Hit delivery requested", zzez);
        zzq().zzi(new zzbo(this, zzez));
    }

    /* access modifiers changed from: package-private */
    public final void zzi() {
        zzr.zzh();
        this.zza.zzl();
    }

    /* access modifiers changed from: package-private */
    public final void zzj() {
        zzr.zzh();
        this.zza.zzm();
    }

    public final void zzk() {
        zzV();
        zzr.zzh();
        zzcm zzcm = this.zza;
        zzr.zzh();
        zzcm.zzV();
        zzcm.zzN("Service disconnected");
    }

    public final void zzl(int i10) {
        zzV();
        zzF("setLocalDispatchPeriod (sec)", Integer.valueOf(i10));
        zzq().zzi(new zzbn(this, i10));
    }

    public final void zzm() {
        this.zza.zzZ();
    }

    public final boolean zzn() {
        zzV();
        try {
            zzq().zzg(new zzbr(this)).get(4, TimeUnit.SECONDS);
            return true;
        } catch (InterruptedException e10) {
            zzR("syncDispatchLocalHits interrupted", e10);
            return false;
        } catch (ExecutionException e11) {
            zzJ("syncDispatchLocalHits failed", e11);
            return false;
        } catch (TimeoutException e12) {
            zzR("syncDispatchLocalHits timed out", e12);
            return false;
        }
    }
}
