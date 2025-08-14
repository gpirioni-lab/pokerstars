package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.internal.client.zza;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.util.zzs;
import com.google.android.gms.ads.internal.zzt;
import java.util.regex.Pattern;

public final class zzeai implements zzdba, zza, zzcxc, zzcwm {
    private final Context zza;
    private final zzfcq zzb;
    private final zzfbr zzc;
    private final zzfbe zzd;
    private final zzech zze;
    @Nullable
    private Boolean zzf;
    private final boolean zzg = ((Boolean) zzba.zzc().zzb(zzbbr.zzgJ)).booleanValue();
    @NonNull
    private final zzfgo zzh;
    private final String zzi;

    public zzeai(Context context, zzfcq zzfcq, zzfbr zzfbr, zzfbe zzfbe, zzech zzech, @NonNull zzfgo zzfgo, String str) {
        this.zza = context;
        this.zzb = zzfcq;
        this.zzc = zzfbr;
        this.zzd = zzfbe;
        this.zze = zzech;
        this.zzh = zzfgo;
        this.zzi = str;
    }

    private final zzfgn zzd(String str) {
        String str2;
        zzfgn zzb2 = zzfgn.zzb(str);
        zzb2.zzh(this.zzc, (zzbzn) null);
        zzb2.zzf(this.zzd);
        zzb2.zza("request_id", this.zzi);
        if (!this.zzd.zzu.isEmpty()) {
            zzb2.zza("ancn", (String) this.zzd.zzu.get(0));
        }
        if (this.zzd.zzaj) {
            if (true != zzt.zzo().zzx(this.zza)) {
                str2 = "offline";
            } else {
                str2 = "online";
            }
            zzb2.zza("device_connectivity", str2);
            zzb2.zza("event_timestamp", String.valueOf(zzt.zzB().currentTimeMillis()));
            zzb2.zza("offline_ad", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
        }
        return zzb2;
    }

    private final void zze(zzfgn zzfgn) {
        if (this.zzd.zzaj) {
            this.zze.zzd(new zzecj(zzt.zzB().currentTimeMillis(), this.zzc.zzb.zzb.zzb, this.zzh.zza(zzfgn), 2));
            return;
        }
        this.zzh.zzb(zzfgn);
    }

    private final boolean zzf() {
        if (this.zzf == null) {
            synchronized (this) {
                if (this.zzf == null) {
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
                    this.zzf = Boolean.valueOf(z10);
                }
            }
        }
        return this.zzf.booleanValue();
    }

    public final void onAdClicked() {
        if (this.zzd.zzaj) {
            zze(zzd("click"));
        }
    }

    public final void zza(zze zze2) {
        zze zze3;
        if (this.zzg) {
            int i10 = zze2.zza;
            String str = zze2.zzb;
            if (zze2.zzc.equals(MobileAds.ERROR_DOMAIN) && (zze3 = zze2.zzd) != null && !zze3.zzc.equals(MobileAds.ERROR_DOMAIN)) {
                zze zze4 = zze2.zzd;
                i10 = zze4.zza;
                str = zze4.zzb;
            }
            String zza2 = this.zzb.zza(str);
            zzfgn zzd2 = zzd("ifts");
            zzd2.zza("reason", "adapter");
            if (i10 >= 0) {
                zzd2.zza("arec", String.valueOf(i10));
            }
            if (zza2 != null) {
                zzd2.zza("areec", zza2);
            }
            this.zzh.zzb(zzd2);
        }
    }

    public final void zzb() {
        if (this.zzg) {
            zzfgo zzfgo = this.zzh;
            zzfgn zzd2 = zzd("ifts");
            zzd2.zza("reason", "blocked");
            zzfgo.zzb(zzd2);
        }
    }

    public final void zzc(zzdfx zzdfx) {
        if (this.zzg) {
            zzfgn zzd2 = zzd("ifts");
            zzd2.zza("reason", "exception");
            if (!TextUtils.isEmpty(zzdfx.getMessage())) {
                zzd2.zza("msg", zzdfx.getMessage());
            }
            this.zzh.zzb(zzd2);
        }
    }

    public final void zzi() {
        if (zzf()) {
            this.zzh.zzb(zzd("adapter_shown"));
        }
    }

    public final void zzj() {
        if (zzf()) {
            this.zzh.zzb(zzd("adapter_impression"));
        }
    }

    public final void zzq() {
        if (zzf() || this.zzd.zzaj) {
            zze(zzd("impression"));
        }
    }
}
