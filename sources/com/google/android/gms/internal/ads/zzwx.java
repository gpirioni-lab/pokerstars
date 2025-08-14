package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

final class zzwx extends zzwz implements Comparable {
    private final int zze;
    private final boolean zzf;
    private final boolean zzg;
    private final boolean zzh;
    private final int zzi;
    private final int zzj;
    private final int zzk;
    private final int zzl;
    private final boolean zzm;

    public zzwx(int i10, zzcy zzcy, int i11, zzwr zzwr, int i12, @Nullable String str) {
        super(i10, zzcy, i11);
        boolean z10;
        boolean z11;
        zzfud zzfud;
        int i13;
        boolean z12;
        boolean z13;
        int i14 = 0;
        this.zzf = zzxd.zzn(i12, false);
        int i15 = this.zzd.zze;
        int i16 = zzwr.zzy;
        if (1 != (i15 & 1)) {
            z10 = false;
        } else {
            z10 = true;
        }
        this.zzg = z10;
        if ((i15 & 2) != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.zzh = z11;
        if (zzwr.zzw.isEmpty()) {
            zzfud = zzfud.zzm("");
        } else {
            zzfud = zzwr.zzw;
        }
        int i17 = 0;
        while (true) {
            if (i17 >= zzfud.size()) {
                i17 = Integer.MAX_VALUE;
                i13 = 0;
                break;
            }
            i13 = zzxd.zza(this.zzd, (String) zzfud.get(i17), false);
            if (i13 > 0) {
                break;
            }
            i17++;
        }
        this.zzi = i17;
        this.zzj = i13;
        int i18 = this.zzd.zzf;
        int bitCount = Integer.bitCount(0);
        this.zzk = bitCount;
        int i19 = this.zzd.zzf;
        this.zzm = false;
        if (zzxd.zzg(str) == null) {
            z12 = true;
        } else {
            z12 = false;
        }
        int zza = zzxd.zza(this.zzd, str, z12);
        this.zzl = zza;
        if (i13 > 0 || ((zzwr.zzw.isEmpty() && bitCount > 0) || this.zzg || (this.zzh && zza > 0))) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (zzxd.zzn(i12, zzwr.zzR) && z13) {
            i14 = 1;
        }
        this.zze = i14;
    }

    /* renamed from: zza */
    public final int compareTo(zzwx zzwx) {
        zzfvm zzfvm;
        zzfts zzd = zzfts.zzj().zzd(this.zzf, zzwx.zzf).zzc(Integer.valueOf(this.zzi), Integer.valueOf(zzwx.zzi), zzfvm.zzc().zza()).zzb(this.zzj, zzwx.zzj).zzb(this.zzk, zzwx.zzk).zzd(this.zzg, zzwx.zzg);
        Boolean valueOf = Boolean.valueOf(this.zzh);
        Boolean valueOf2 = Boolean.valueOf(zzwx.zzh);
        if (this.zzj == 0) {
            zzfvm = zzfvm.zzc();
        } else {
            zzfvm = zzfvm.zzc().zza();
        }
        zzfts zzb = zzd.zzc(valueOf, valueOf2, zzfvm).zzb(this.zzl, zzwx.zzl);
        if (this.zzk == 0) {
            zzb = zzb.zze(false, false);
        }
        return zzb.zza();
    }

    public final int zzb() {
        return this.zze;
    }

    public final /* bridge */ /* synthetic */ boolean zzc(zzwz zzwz) {
        zzwx zzwx = (zzwx) zzwz;
        return false;
    }
}
