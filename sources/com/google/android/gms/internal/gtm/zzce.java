package com.google.android.gms.internal.gtm;

import android.content.ComponentName;
import android.os.RemoteException;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.analytics.zzr;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.stats.ConnectionTracker;
import java.util.Collections;

@VisibleForTesting
public final class zzce extends zzbu {
    /* access modifiers changed from: private */
    public final zzcd zza = new zzcd(this);
    private final zzcy zzb;
    private final zzfq zzc;
    private zzfa zzd;

    protected zzce(zzbx zzbx) {
        super(zzbx);
        this.zzc = new zzfq(zzbx.zzr());
        this.zzb = new zzca(this, zzbx);
    }

    static /* synthetic */ void zzb(zzce zzce, ComponentName componentName) {
        zzr.zzh();
        if (zzce.zzd != null) {
            zzce.zzd = null;
            zzce.zzO("Disconnected from device AnalyticsService", componentName);
            zzce.zzs().zzk();
        }
    }

    static /* synthetic */ void zzi(zzce zzce, zzfa zzfa) {
        zzr.zzh();
        zzce.zzd = zzfa;
        zzce.zzj();
        zzce.zzs().zzj();
    }

    private final void zzj() {
        this.zzc.zzb();
        zzcy zzcy = this.zzb;
        zzw();
        zzcy.zzg(((Long) zzew.zzK.zzb()).longValue());
    }

    public final void zzc() {
        zzr.zzh();
        zzV();
        try {
            ConnectionTracker.getInstance().unbindService(zzo(), this.zza);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        if (this.zzd != null) {
            this.zzd = null;
            zzs().zzk();
        }
    }

    /* access modifiers changed from: protected */
    public final void zzd() {
    }

    public final boolean zze() {
        zzr.zzh();
        zzV();
        zzfa zzfa = this.zzd;
        if (zzfa == null) {
            return false;
        }
        try {
            zzfa.zze();
            zzj();
            return true;
        } catch (RemoteException unused) {
            zzN("Failed to clear hits from AnalyticsService");
            return false;
        }
    }

    public final boolean zzf() {
        zzr.zzh();
        zzV();
        if (this.zzd != null) {
            return true;
        }
        zzfa zza2 = this.zza.zza();
        if (zza2 == null) {
            return false;
        }
        this.zzd = zza2;
        zzj();
        return true;
    }

    public final boolean zzg() {
        zzr.zzh();
        zzV();
        if (this.zzd != null) {
            return true;
        }
        return false;
    }

    public final boolean zzh(zzez zzez) {
        String str;
        Preconditions.checkNotNull(zzez);
        zzr.zzh();
        zzV();
        zzfa zzfa = this.zzd;
        if (zzfa == null) {
            return false;
        }
        if (zzez.zzh()) {
            zzw();
            str = zzcv.zzi();
        } else {
            zzw();
            str = zzcv.zzk();
        }
        try {
            zzfa.zzf(zzez.zzg(), zzez.zzd(), str, Collections.emptyList());
            zzj();
            return true;
        } catch (RemoteException unused) {
            zzN("Failed to send hits to AnalyticsService");
            return false;
        }
    }
}
