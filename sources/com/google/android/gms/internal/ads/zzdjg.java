package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.util.Clock;
import java.lang.ref.WeakReference;
import java.util.HashMap;

public final class zzdjg implements View.OnClickListener {
    @VisibleForTesting
    @Nullable
    String zza;
    @VisibleForTesting
    @Nullable
    Long zzb;
    @VisibleForTesting
    @Nullable
    WeakReference zzc;
    private final zzdnb zzd;
    private final Clock zze;
    @Nullable
    private zzbgq zzf;
    @Nullable
    private zzbir zzg;

    public zzdjg(zzdnb zzdnb, Clock clock) {
        this.zzd = zzdnb;
        this.zze = clock;
    }

    private final void zzd() {
        View view;
        this.zza = null;
        this.zzb = null;
        WeakReference weakReference = this.zzc;
        if (weakReference != null && (view = (View) weakReference.get()) != null) {
            view.setClickable(false);
            view.setOnClickListener((View.OnClickListener) null);
            this.zzc = null;
        }
    }

    public final void onClick(View view) {
        WeakReference weakReference = this.zzc;
        if (weakReference != null && weakReference.get() == view) {
            if (!(this.zza == null || this.zzb == null)) {
                HashMap hashMap = new HashMap();
                hashMap.put(TtmlNode.ATTR_ID, this.zza);
                hashMap.put("time_interval", String.valueOf(this.zze.currentTimeMillis() - this.zzb.longValue()));
                hashMap.put("messageType", "onePointFiveClick");
                this.zzd.zzg("sendMessageToNativeJs", hashMap);
            }
            zzd();
        }
    }

    @Nullable
    public final zzbgq zza() {
        return this.zzf;
    }

    public final void zzb() {
        if (this.zzf != null && this.zzb != null) {
            zzd();
            try {
                this.zzf.zze();
            } catch (RemoteException e10) {
                zzcaa.zzl("#007 Could not call remote method.", e10);
            }
        }
    }

    public final void zzc(zzbgq zzbgq) {
        this.zzf = zzbgq;
        zzbir zzbir = this.zzg;
        if (zzbir != null) {
            this.zzd.zzk("/unconfirmedClick", zzbir);
        }
        zzdjf zzdjf = new zzdjf(this, zzbgq);
        this.zzg = zzdjf;
        this.zzd.zzi("/unconfirmedClick", zzdjf);
    }
}
