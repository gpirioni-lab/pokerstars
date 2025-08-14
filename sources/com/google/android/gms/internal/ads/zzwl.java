package com.google.android.gms.internal.ads;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.RendererCapabilities;

final class zzwl extends zzwz implements Comparable {
    private final int zze;
    private final boolean zzf;
    @Nullable
    private final String zzg = zzxd.zzg(this.zzd.zzd);
    private final zzwr zzh;
    private final boolean zzi;
    private final int zzj;
    private final int zzk;
    private final int zzl;
    private final boolean zzm;
    private final int zzn;
    private final int zzo;
    private final boolean zzp;
    private final int zzq;
    private final int zzr;
    private final int zzs;
    private final int zzt;
    private final boolean zzu;
    private final boolean zzv;

    public zzwl(int i10, zzcy zzcy, int i11, zzwr zzwr, int i12, boolean z10, zzfrj zzfrj) {
        super(i10, zzcy, i11);
        int i13;
        int i14;
        boolean z11;
        int i15;
        boolean z12;
        boolean z13;
        boolean z14;
        this.zzh = zzwr;
        int i16 = 0;
        this.zzi = zzxd.zzn(i12, false);
        int i17 = 0;
        while (true) {
            i13 = Integer.MAX_VALUE;
            if (i17 >= zzwr.zzq.size()) {
                i17 = Integer.MAX_VALUE;
                i14 = 0;
                break;
            }
            i14 = zzxd.zza(this.zzd, (String) zzwr.zzq.get(i17), false);
            if (i14 > 0) {
                break;
            }
            i17++;
        }
        this.zzk = i17;
        this.zzj = i14;
        int i18 = this.zzd.zzf;
        this.zzl = Integer.bitCount(0);
        zzam zzam = this.zzd;
        int i19 = zzam.zzf;
        this.zzm = true;
        if (1 != (zzam.zze & 1)) {
            z11 = false;
        } else {
            z11 = true;
        }
        this.zzp = z11;
        this.zzq = zzam.zzz;
        this.zzr = zzam.zzA;
        this.zzs = zzam.zzi;
        this.zzf = zzfrj.zza(zzam);
        Configuration configuration = Resources.getSystem().getConfiguration();
        String[] split = zzfk.zza >= 24 ? configuration.getLocales().toLanguageTags().split(",", -1) : new String[]{zzfk.zzy(configuration.locale)};
        for (int i20 = 0; i20 < split.length; i20++) {
            split[i20] = zzfk.zzA(split[i20]);
        }
        int i21 = 0;
        while (true) {
            if (i21 >= split.length) {
                i21 = Integer.MAX_VALUE;
                i15 = 0;
                break;
            }
            i15 = zzxd.zza(this.zzd, split[i21], false);
            if (i15 > 0) {
                break;
            }
            i21++;
        }
        this.zzn = i21;
        this.zzo = i15;
        int i22 = 0;
        while (true) {
            if (i22 < zzwr.zzu.size()) {
                String str = this.zzd.zzm;
                if (str != null && str.equals(zzwr.zzu.get(i22))) {
                    i13 = i22;
                    break;
                }
                i22++;
            } else {
                break;
            }
        }
        this.zzt = i13;
        if ((i12 & RendererCapabilities.MODE_SUPPORT_MASK) == 128) {
            z12 = true;
        } else {
            z12 = false;
        }
        this.zzu = z12;
        if ((i12 & 64) == 64) {
            z13 = true;
        } else {
            z13 = false;
        }
        this.zzv = z13;
        zzwr zzwr2 = this.zzh;
        if (zzxd.zzn(i12, zzwr2.zzR) && ((z14 = this.zzf) || zzwr2.zzL)) {
            i16 = (!zzxd.zzn(i12, false) || !z14 || this.zzd.zzi == -1 || (!zzwr2.zzT && z10)) ? 1 : 2;
        }
        this.zze = i16;
    }

    /* renamed from: zza */
    public final int compareTo(zzwl zzwl) {
        zzfvm zzfvm;
        if (!this.zzf || !this.zzi) {
            zzfvm = zzxd.zzc.zza();
        } else {
            zzfvm = zzxd.zzc;
        }
        zzfts zzc = zzfts.zzj().zzd(this.zzi, zzwl.zzi).zzc(Integer.valueOf(this.zzk), Integer.valueOf(zzwl.zzk), zzfvm.zzc().zza()).zzb(this.zzj, zzwl.zzj).zzb(this.zzl, zzwl.zzl).zzd(this.zzp, zzwl.zzp).zzd(true, true).zzc(Integer.valueOf(this.zzn), Integer.valueOf(zzwl.zzn), zzfvm.zzc().zza()).zzb(this.zzo, zzwl.zzo).zzd(this.zzf, zzwl.zzf).zzc(Integer.valueOf(this.zzt), Integer.valueOf(zzwl.zzt), zzfvm.zzc().zza());
        Integer valueOf = Integer.valueOf(this.zzs);
        Integer valueOf2 = Integer.valueOf(zzwl.zzs);
        boolean z10 = this.zzh.zzA;
        zzfts zzc2 = zzc.zzc(valueOf, valueOf2, zzxd.zzd).zzd(this.zzu, zzwl.zzu).zzd(this.zzv, zzwl.zzv).zzc(Integer.valueOf(this.zzq), Integer.valueOf(zzwl.zzq), zzfvm).zzc(Integer.valueOf(this.zzr), Integer.valueOf(zzwl.zzr), zzfvm);
        Integer valueOf3 = Integer.valueOf(this.zzs);
        Integer valueOf4 = Integer.valueOf(zzwl.zzs);
        if (!zzfk.zzD(this.zzg, zzwl.zzg)) {
            zzfvm = zzxd.zzd;
        }
        return zzc2.zzc(valueOf3, valueOf4, zzfvm).zza();
    }

    public final int zzb() {
        return this.zze;
    }

    public final /* bridge */ /* synthetic */ boolean zzc(zzwz zzwz) {
        String str;
        zzwl zzwl = (zzwl) zzwz;
        boolean z10 = this.zzh.zzO;
        zzam zzam = this.zzd;
        int i10 = zzam.zzz;
        if (i10 == -1) {
            return false;
        }
        zzam zzam2 = zzwl.zzd;
        if (i10 != zzam2.zzz || (str = zzam.zzm) == null || !TextUtils.equals(str, zzam2.zzm)) {
            return false;
        }
        boolean z11 = this.zzh.zzN;
        int i11 = this.zzd.zzA;
        if (i11 != -1 && i11 == zzwl.zzd.zzA && this.zzu == zzwl.zzu && this.zzv == zzwl.zzv) {
            return true;
        }
        return false;
    }
}
