package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zze;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public final class zzfhr implements Runnable {
    private final List zza = new ArrayList();
    private final zzfhu zzb;
    private String zzc;
    private String zzd;
    private zzfbq zze;
    private zze zzf;
    private Future zzg;
    private int zzh = 2;

    zzfhr(zzfhu zzfhu) {
        this.zzb = zzfhu;
    }

    public final synchronized void run() {
        zzg();
    }

    public final synchronized zzfhr zza(zzfhg zzfhg) {
        if (((Boolean) zzbdd.zzc.zze()).booleanValue()) {
            List list = this.zza;
            zzfhg.zzi();
            list.add(zzfhg);
            Future future = this.zzg;
            if (future != null) {
                future.cancel(false);
            }
            this.zzg = zzcan.zzd.schedule(this, (long) ((Integer) zzba.zzc().zzb(zzbbr.zzis)).intValue(), TimeUnit.MILLISECONDS);
        }
        return this;
    }

    public final synchronized zzfhr zzb(String str) {
        if (((Boolean) zzbdd.zzc.zze()).booleanValue() && zzfhq.zze(str)) {
            this.zzc = str;
        }
        return this;
    }

    public final synchronized zzfhr zzc(zze zze2) {
        if (((Boolean) zzbdd.zzc.zze()).booleanValue()) {
            this.zzf = zze2;
        }
        return this;
    }

    public final synchronized zzfhr zzd(ArrayList arrayList) {
        if (((Boolean) zzbdd.zzc.zze()).booleanValue()) {
            if (!arrayList.contains("banner")) {
                if (!arrayList.contains(AdFormat.BANNER.name())) {
                    if (!arrayList.contains("interstitial")) {
                        if (!arrayList.contains(AdFormat.INTERSTITIAL.name())) {
                            if (!arrayList.contains("native")) {
                                if (!arrayList.contains(AdFormat.NATIVE.name())) {
                                    if (!arrayList.contains("rewarded")) {
                                        if (!arrayList.contains(AdFormat.REWARDED.name())) {
                                            if (arrayList.contains("app_open_ad")) {
                                                this.zzh = 7;
                                            } else if (arrayList.contains("rewarded_interstitial") || arrayList.contains(AdFormat.REWARDED_INTERSTITIAL.name())) {
                                                this.zzh = 6;
                                            }
                                        }
                                    }
                                    this.zzh = 5;
                                }
                            }
                            this.zzh = 8;
                        }
                    }
                    this.zzh = 4;
                }
            }
            this.zzh = 3;
        }
        return this;
    }

    public final synchronized zzfhr zze(String str) {
        if (((Boolean) zzbdd.zzc.zze()).booleanValue()) {
            this.zzd = str;
        }
        return this;
    }

    public final synchronized zzfhr zzf(zzfbq zzfbq) {
        if (((Boolean) zzbdd.zzc.zze()).booleanValue()) {
            this.zze = zzfbq;
        }
        return this;
    }

    public final synchronized void zzg() {
        if (((Boolean) zzbdd.zzc.zze()).booleanValue()) {
            Future future = this.zzg;
            if (future != null) {
                future.cancel(false);
            }
            for (zzfhg zzfhg : this.zza) {
                int i10 = this.zzh;
                if (i10 != 2) {
                    zzfhg.zzm(i10);
                }
                if (!TextUtils.isEmpty(this.zzc)) {
                    zzfhg.zze(this.zzc);
                }
                if (!TextUtils.isEmpty(this.zzd) && !zzfhg.zzk()) {
                    zzfhg.zzd(this.zzd);
                }
                zzfbq zzfbq = this.zze;
                if (zzfbq != null) {
                    zzfhg.zzb(zzfbq);
                } else {
                    zze zze2 = this.zzf;
                    if (zze2 != null) {
                        zzfhg.zza(zze2);
                    }
                }
                this.zzb.zzb(zzfhg.zzl());
            }
            this.zza.clear();
        }
    }

    public final synchronized zzfhr zzh(int i10) {
        if (((Boolean) zzbdd.zzc.zze()).booleanValue()) {
            this.zzh = i10;
        }
        return this;
    }
}
