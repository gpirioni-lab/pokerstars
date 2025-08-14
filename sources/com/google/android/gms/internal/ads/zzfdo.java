package com.google.android.gms.internal.ads;

import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zzl;
import com.google.android.gms.ads.internal.client.zzw;
import com.google.android.gms.ads.internal.zzt;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

final class zzfdo implements zzfdn {
    private final ConcurrentHashMap zza;
    private final zzfdu zzb;
    private final zzfdq zzc = new zzfdq();

    public zzfdo(zzfdu zzfdu) {
        this.zza = new ConcurrentHashMap(zzfdu.zzd);
        this.zzb = zzfdu;
    }

    private final void zzf() {
        Parcelable.Creator<zzfdu> creator = zzfdu.CREATOR;
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzgk)).booleanValue()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.zzb.zzb);
            sb2.append(" PoolCollection");
            sb2.append(this.zzc.zzb());
            int i10 = 0;
            for (Map.Entry entry : this.zza.entrySet()) {
                i10++;
                sb2.append(i10);
                sb2.append(". ");
                sb2.append(entry.getValue());
                sb2.append(StyleConstants.SpecialSymbols.STYLE_COLOR_PREFIX);
                sb2.append(((zzfdx) entry.getKey()).hashCode());
                sb2.append("    ");
                for (int i11 = 0; i11 < ((zzfdm) entry.getValue()).zzb(); i11++) {
                    sb2.append("[O]");
                }
                for (int zzb2 = ((zzfdm) entry.getValue()).zzb(); zzb2 < this.zzb.zzd; zzb2++) {
                    sb2.append("[ ]");
                }
                sb2.append("\n");
                sb2.append(((zzfdm) entry.getValue()).zzg());
                sb2.append("\n");
            }
            while (i10 < this.zzb.zzc) {
                i10++;
                sb2.append(i10);
                sb2.append(".\n");
            }
            zzcaa.zze(sb2.toString());
        }
    }

    public final zzfdu zza() {
        return this.zzb;
    }

    @Nullable
    public final synchronized zzfdw zzb(zzfdx zzfdx) {
        zzfdw zzfdw;
        zzfdm zzfdm = (zzfdm) this.zza.get(zzfdx);
        if (zzfdm != null) {
            zzfdw = zzfdm.zze();
            if (zzfdw == null) {
                this.zzc.zze();
            }
            zzfek zzf = zzfdm.zzf();
            if (zzfdw != null) {
                zzaxt zza2 = zzaxz.zza();
                zzaxr zza3 = zzaxs.zza();
                zza3.zzd(2);
                zzaxv zza4 = zzaxw.zza();
                zza4.zza(zzf.zza);
                zza4.zzb(zzf.zzb);
                zza3.zza(zza4);
                zza2.zza(zza3);
                zzfdw.zza.zzb().zzc().zzi((zzaxz) zza2.zzal());
            }
            zzf();
        } else {
            this.zzc.zzf();
            zzf();
            zzfdw = null;
        }
        return zzfdw;
    }

    @Deprecated
    public final zzfdx zzc(zzl zzl, String str, zzw zzw) {
        return new zzfdy(zzl, str, new zzbur(this.zzb.zza).zza().zzk, this.zzb.zzf, zzw);
    }

    public final synchronized boolean zzd(zzfdx zzfdx, zzfdw zzfdw) {
        boolean zzh;
        zzfdm zzfdm = (zzfdm) this.zza.get(zzfdx);
        zzfdw.zzd = zzt.zzB().currentTimeMillis();
        if (zzfdm == null) {
            zzfdu zzfdu = this.zzb;
            zzfdm = new zzfdm(zzfdu.zzd, zzfdu.zze * 1000);
            int size = this.zza.size();
            zzfdu zzfdu2 = this.zzb;
            if (size == zzfdu2.zzc) {
                int i10 = zzfdu2.zzg;
                int i11 = i10 - 1;
                zzfdx zzfdx2 = null;
                if (i10 != 0) {
                    long j10 = Long.MAX_VALUE;
                    if (i11 == 0) {
                        for (Map.Entry entry : this.zza.entrySet()) {
                            if (((zzfdm) entry.getValue()).zzc() < j10) {
                                j10 = ((zzfdm) entry.getValue()).zzc();
                                zzfdx2 = (zzfdx) entry.getKey();
                            }
                        }
                        if (zzfdx2 != null) {
                            this.zza.remove(zzfdx2);
                        }
                    } else if (i11 == 1) {
                        for (Map.Entry entry2 : this.zza.entrySet()) {
                            if (((zzfdm) entry2.getValue()).zzd() < j10) {
                                j10 = ((zzfdm) entry2.getValue()).zzd();
                                zzfdx2 = (zzfdx) entry2.getKey();
                            }
                        }
                        if (zzfdx2 != null) {
                            this.zza.remove(zzfdx2);
                        }
                    } else if (i11 == 2) {
                        int i12 = Integer.MAX_VALUE;
                        for (Map.Entry entry3 : this.zza.entrySet()) {
                            if (((zzfdm) entry3.getValue()).zza() < i12) {
                                i12 = ((zzfdm) entry3.getValue()).zza();
                                zzfdx2 = (zzfdx) entry3.getKey();
                            }
                        }
                        if (zzfdx2 != null) {
                            this.zza.remove(zzfdx2);
                        }
                    }
                    this.zzc.zzg();
                } else {
                    throw null;
                }
            }
            this.zza.put(zzfdx, zzfdm);
            this.zzc.zzd();
        }
        zzh = zzfdm.zzh(zzfdw);
        this.zzc.zzc();
        zzfdp zza2 = this.zzc.zza();
        zzfek zzf = zzfdm.zzf();
        zzaxt zza3 = zzaxz.zza();
        zzaxr zza4 = zzaxs.zza();
        zza4.zzd(2);
        zzaxx zza5 = zzaxy.zza();
        zza5.zza(zza2.zza);
        zza5.zzb(zza2.zzb);
        zza5.zzc(zzf.zzb);
        zza4.zzc(zza5);
        zza3.zza(zza4);
        zzfdw.zza.zzb().zzc().zzj((zzaxz) zza3.zzal());
        zzf();
        return zzh;
    }

    public final synchronized boolean zze(zzfdx zzfdx) {
        zzfdm zzfdm = (zzfdm) this.zza.get(zzfdx);
        if (zzfdm == null) {
            return true;
        }
        if (zzfdm.zzb() < this.zzb.zzd) {
            return true;
        }
        return false;
    }
}
