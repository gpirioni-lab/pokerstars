package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.internal.client.zza;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.client.zzl;
import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.ads.internal.zzt;
import com.google.android.gms.ads.nonagon.signalgeneration.zzf;
import java.util.regex.Pattern;

public final class zzdqq implements zzdba, zza, zzcxc, zzcwm {
    private final Context zza;
    private final zzfcq zzb;
    private final zzdrh zzc;
    private final zzfbr zzd;
    private final zzfbe zze;
    private final zzech zzf;
    @Nullable
    private Boolean zzg;
    private final boolean zzh = ((Boolean) zzba.zzc().zzb(zzbbr.zzgJ)).booleanValue();

    public zzdqq(Context context, zzfcq zzfcq, zzdrh zzdrh, zzfbr zzfbr, zzfbe zzfbe, zzech zzech) {
        this.zza = context;
        this.zzb = zzfcq;
        this.zzc = zzdrh;
        this.zzd = zzfbr;
        this.zze = zzfbe;
        this.zzf = zzech;
    }

    private final zzdrg zzd(String str) {
        String str2;
        zzdrg zza2 = this.zzc.zza();
        zza2.zze(this.zzd.zzb.zzb);
        zza2.zzd(this.zze);
        zza2.zzb("action", str);
        boolean z10 = false;
        if (!this.zze.zzu.isEmpty()) {
            zza2.zzb("ancn", (String) this.zze.zzu.get(0));
        }
        if (this.zze.zzaj) {
            if (true != zzt.zzo().zzx(this.zza)) {
                str2 = "offline";
            } else {
                str2 = "online";
            }
            zza2.zzb("device_connectivity", str2);
            zza2.zzb("event_timestamp", String.valueOf(zzt.zzB().currentTimeMillis()));
            zza2.zzb("offline_ad", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
        }
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzgS)).booleanValue()) {
            if (zzf.zze(this.zzd.zza.zza) != 1) {
                z10 = true;
            }
            zza2.zzb("scar", String.valueOf(z10));
            if (z10) {
                zzl zzl = this.zzd.zza.zza.zzd;
                zza2.zzc("ragent", zzl.zzp);
                zza2.zzc("rtype", zzf.zza(zzf.zzb(zzl)));
            }
        }
        return zza2;
    }

    private final void zze(zzdrg zzdrg) {
        if (this.zze.zzaj) {
            this.zzf.zzd(new zzecj(zzt.zzB().currentTimeMillis(), this.zzd.zzb.zzb.zzb, zzdrg.zzf(), 2));
            return;
        }
        zzdrg.zzg();
    }

    private final boolean zzf() {
        if (this.zzg == null) {
            synchronized (this) {
                if (this.zzg == null) {
                    String str = (String) zzba.zzc().zzb(zzbbr.zzbq);
                    zzt.zzp();
                    String zzn = zzs.zzn(this.zza);
                    boolean z10 = false;
                    if (!(str == null || zzn == null)) {
                        try {
                            z10 = Pattern.matches(str, zzn);
                        } catch (RuntimeException e10) {
                            zzt.zzo().zzu(e10, "CsiActionsListener.isPatternMatched");
                        }
                    }
                    this.zzg = Boolean.valueOf(z10);
                }
            }
        }
        return this.zzg.booleanValue();
    }

    public final void onAdClicked() {
        if (this.zze.zzaj) {
            zze(zzd("click"));
        }
    }

    public final void zza(zze zze2) {
        zze zze3;
        if (this.zzh) {
            zzdrg zzd2 = zzd("ifts");
            zzd2.zzb("reason", "adapter");
            int i10 = zze2.zza;
            String str = zze2.zzb;
            if (zze2.zzc.equals(MobileAds.ERROR_DOMAIN) && (zze3 = zze2.zzd) != null && !zze3.zzc.equals(MobileAds.ERROR_DOMAIN)) {
                zze zze4 = zze2.zzd;
                i10 = zze4.zza;
                str = zze4.zzb;
            }
            if (i10 >= 0) {
                zzd2.zzb("arec", String.valueOf(i10));
            }
            String zza2 = this.zzb.zza(str);
            if (zza2 != null) {
                zzd2.zzb("areec", zza2);
            }
            zzd2.zzg();
        }
    }

    public final void zzb() {
        if (this.zzh) {
            zzdrg zzd2 = zzd("ifts");
            zzd2.zzb("reason", "blocked");
            zzd2.zzg();
        }
    }

    public final void zzc(zzdfx zzdfx) {
        if (this.zzh) {
            zzdrg zzd2 = zzd("ifts");
            zzd2.zzb("reason", "exception");
            if (!TextUtils.isEmpty(zzdfx.getMessage())) {
                zzd2.zzb("msg", zzdfx.getMessage());
            }
            zzd2.zzg();
        }
    }

    public final void zzi() {
        if (zzf()) {
            zzd("adapter_shown").zzg();
        }
    }

    public final void zzj() {
        if (zzf()) {
            zzd("adapter_impression").zzg();
        }
    }

    public final void zzq() {
        if (zzf() || this.zze.zzaj) {
            zze(zzd("impression"));
        }
    }
}
