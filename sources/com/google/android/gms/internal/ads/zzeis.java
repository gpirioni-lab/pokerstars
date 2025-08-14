package com.google.android.gms.internal.ads;

import android.os.Bundle;
import androidx.annotation.VisibleForTesting;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Iterator;

public final class zzeis implements zzedn {
    private final zzedp zza;
    private final zzedt zzb;
    private final zzfge zzc;
    private final zzfyo zzd;

    public zzeis(zzfge zzfge, zzfyo zzfyo, zzedp zzedp, zzedt zzedt) {
        this.zzc = zzfge;
        this.zzd = zzfyo;
        this.zzb = zzedt;
        this.zza = zzedp;
    }

    @VisibleForTesting
    static final String zze(String str, int i10) {
        return "Error from: " + str + ", code: " + i10;
    }

    public final ListenableFuture zza(zzfbr zzfbr, zzfbe zzfbe) {
        zzedq zzedq;
        Class<AdMobAdapter> cls = AdMobAdapter.class;
        Iterator it = zzfbe.zzu.iterator();
        while (true) {
            if (!it.hasNext()) {
                zzedq = null;
                break;
            }
            try {
                zzedq = this.zza.zza((String) it.next(), zzfbe.zzw);
                break;
            } catch (zzfcf unused) {
            }
        }
        if (zzedq == null) {
            return zzfye.zzg(new zzegp("Unable to instantiate mediation adapter class."));
        }
        zzcas zzcas = new zzcas();
        zzedq.zzc.zza(new zzeir(this, zzedq, zzcas));
        if (zzfbe.zzN) {
            Bundle bundle = zzfbr.zza.zza.zzd.zzm;
            Bundle bundle2 = bundle.getBundle(cls.getName());
            if (bundle2 == null) {
                bundle2 = new Bundle();
                bundle.putBundle(cls.getName(), bundle2);
            }
            bundle2.putBoolean("render_test_ad_label", true);
        }
        zzfge zzfge = this.zzc;
        return zzffo.zzd(new zzeip(this, zzfbr, zzfbe, zzedq), this.zzd, zzffy.ADAPTER_LOAD_AD_SYN, zzfge).zzb(zzffy.ADAPTER_LOAD_AD_ACK).zzd(zzcas).zzb(zzffy.ADAPTER_WRAP_ADAPTER).zze(new zzeiq(this, zzfbr, zzfbe, zzedq)).zza();
    }

    public final boolean zzb(zzfbr zzfbr, zzfbe zzfbe) {
        return !zzfbe.zzu.isEmpty();
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ Object zzc(zzfbr zzfbr, zzfbe zzfbe, zzedq zzedq, Void voidR) throws Exception {
        return this.zzb.zza(zzfbr, zzfbe, zzedq);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzd(zzfbr zzfbr, zzfbe zzfbe, zzedq zzedq) throws Exception {
        this.zzb.zzb(zzfbr, zzfbe, zzedq);
    }
}
