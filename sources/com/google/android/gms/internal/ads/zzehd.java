package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzba;

public final class zzehd {
    private final zzfcq zza;
    private final zzdoz zzb;
    private final zzdrh zzc;
    private final zzfgo zzd;

    public zzehd(zzfcq zzfcq, zzdoz zzdoz, zzdrh zzdrh, zzfgo zzfgo) {
        this.zza = zzfcq;
        this.zzb = zzdoz;
        this.zzc = zzdrh;
        this.zzd = zzfgo;
    }

    public final void zza(zzfbi zzfbi, zzfbe zzfbe, int i10, zzedr zzedr, long j10) {
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzil)).booleanValue()) {
            zzfgn zzb2 = zzfgn.zzb("adapter_status");
            zzb2.zzg(zzfbi);
            zzb2.zzf(zzfbe);
            zzb2.zza("adapter_l", String.valueOf(j10));
            zzb2.zza("sc", Integer.toString(i10));
            if (zzedr != null) {
                zzb2.zza("arec", Integer.toString(zzedr.zzb().zza));
                String zza2 = this.zza.zza(zzedr.getMessage());
                if (zza2 != null) {
                    zzb2.zza("areec", zza2);
                }
            }
            zzdoy zzb3 = this.zzb.zzb(zzfbe.zzu);
            if (zzb3 != null) {
                zzb2.zza("ancn", zzb3.zza);
                zzbqq zzbqq = zzb3.zzb;
                if (zzbqq != null) {
                    zzb2.zza("adapter_v", zzbqq.toString());
                }
                zzbqq zzbqq2 = zzb3.zzc;
                if (zzbqq2 != null) {
                    zzb2.zza("adapter_sv", zzbqq2.toString());
                }
            }
            this.zzd.zzb(zzb2);
            return;
        }
        zzdrg zza3 = this.zzc.zza();
        zza3.zze(zzfbi);
        zza3.zzd(zzfbe);
        zza3.zzb("action", "adapter_status");
        zza3.zzb("adapter_l", String.valueOf(j10));
        zza3.zzb("sc", Integer.toString(i10));
        if (zzedr != null) {
            zza3.zzb("arec", Integer.toString(zzedr.zzb().zza));
            String zza4 = this.zza.zza(zzedr.getMessage());
            if (zza4 != null) {
                zza3.zzb("areec", zza4);
            }
        }
        zzdoy zzb4 = this.zzb.zzb(zzfbe.zzu);
        if (zzb4 != null) {
            zza3.zzb("ancn", zzb4.zza);
            zzbqq zzbqq3 = zzb4.zzb;
            if (zzbqq3 != null) {
                zza3.zzb("adapter_v", zzbqq3.toString());
            }
            zzbqq zzbqq4 = zzb4.zzc;
            if (zzbqq4 != null) {
                zza3.zzb("adapter_sv", zzbqq4.toString());
            }
        }
        zza3.zzg();
    }
}
