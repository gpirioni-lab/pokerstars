package com.google.android.gms.tagmanager;

import android.content.Context;
import android.content.IntentFilter;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.internal.ShowFirstParty;

@VisibleForTesting
@ShowFirstParty
final class zzfe extends zzex {
    /* access modifiers changed from: private */
    public static final Object zza = new Object();
    private static zzfe zzb;
    /* access modifiers changed from: private */
    public Context zzc;
    /* access modifiers changed from: private */
    public zzcc zzd;
    private boolean zze = true;
    private boolean zzf = false;
    /* access modifiers changed from: private */
    public boolean zzg = true;
    private zzfa zzh;
    private zzdj zzi;
    private boolean zzj = false;
    private volatile zzcb zzk;
    private final zzey zzl = new zzey(this);

    private zzfe() {
    }

    public static zzfe zzg() {
        if (zzb == null) {
            zzb = new zzfe();
        }
        return zzb;
    }

    /* access modifiers changed from: private */
    public final boolean zzm() {
        return this.zzj || !this.zzg;
    }

    public final synchronized void zza() {
        if (!this.zzf) {
            zzdg.zzb.zzd("Dispatch call queued. Dispatch will run once initialization is complete.");
            this.zze = true;
            return;
        }
        this.zzk.zze(new zzez(this));
    }

    public final synchronized void zzb() {
        if (!zzm()) {
            this.zzh.zzb();
        }
    }

    public final synchronized void zzc(boolean z10) {
        zzi(this.zzj, z10);
    }

    /* access modifiers changed from: package-private */
    public final synchronized zzcc zzf() {
        if (this.zzd == null) {
            if (this.zzc != null) {
                this.zzd = new zzdv(this.zzl, this.zzc);
            } else {
                throw new IllegalStateException("Cant get a store unless we have a context");
            }
        }
        if (this.zzh == null) {
            zzfd zzfd = new zzfd(this, (zzfc) null);
            this.zzh = zzfd;
            zzfd.zzc(1800000);
        }
        this.zzf = true;
        if (this.zze) {
            zza();
            this.zze = false;
        }
        if (this.zzi == null) {
            zzdj zzdj = new zzdj(this);
            this.zzi = zzdj;
            Context context = this.zzc;
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            context.registerReceiver(zzdj, intentFilter);
            IntentFilter intentFilter2 = new IntentFilter();
            intentFilter2.addAction("com.google.analytics.RADIO_POWERED");
            intentFilter2.addCategory(context.getPackageName());
            context.registerReceiver(zzdj, intentFilter2);
        }
        return this.zzd;
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public final synchronized void zzi(boolean z10, boolean z11) {
        boolean zzm = zzm();
        this.zzj = z10;
        this.zzg = z11;
        if (zzm() == zzm) {
            return;
        }
        if (zzm()) {
            this.zzh.zza();
            zzdg.zzb.zzd("PowerSaveMode initiated.");
            return;
        }
        this.zzh.zzc(1800000);
        zzdg.zzb.zzd("PowerSaveMode terminated.");
    }

    /* access modifiers changed from: package-private */
    public final synchronized void zzl(Context context, zzcb zzcb) {
        if (this.zzc == null) {
            this.zzc = context.getApplicationContext();
            if (this.zzk == null) {
                this.zzk = zzcb;
            }
        }
    }
}
