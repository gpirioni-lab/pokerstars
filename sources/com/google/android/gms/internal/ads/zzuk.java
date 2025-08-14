package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public final class zzuk extends zztb {
    private static final zzbp zza;
    private final zztu[] zzb;
    private final zzcw[] zzc;
    private final ArrayList zzd;
    private final Map zze;
    private final zzfuz zzf;
    private int zzg = -1;
    private long[][] zzh;
    @Nullable
    private zzuj zzi;
    private final zztd zzj;

    static {
        zzar zzar = new zzar();
        zzar.zza("MergingMediaSource");
        zza = zzar.zzc();
    }

    public zzuk(boolean z10, boolean z11, zztu... zztuArr) {
        zztd zztd = new zztd();
        this.zzb = zztuArr;
        this.zzj = zztd;
        this.zzd = new ArrayList(Arrays.asList(zztuArr));
        this.zzc = new zzcw[zztuArr.length];
        this.zzh = new long[0][];
        this.zze = new HashMap();
        this.zzf = zzfvh.zzb(8).zzb(2).zza();
    }

    /* access modifiers changed from: protected */
    public final /* bridge */ /* synthetic */ void zzA(Object obj, zztu zztu, zzcw zzcw) {
        int i10;
        if (this.zzi == null) {
            if (this.zzg == -1) {
                i10 = zzcw.zzb();
                this.zzg = i10;
            } else {
                int zzb2 = zzcw.zzb();
                int i11 = this.zzg;
                if (zzb2 != i11) {
                    this.zzi = new zzuj(0);
                    return;
                }
                i10 = i11;
            }
            if (this.zzh.length == 0) {
                int[] iArr = new int[2];
                iArr[1] = this.zzc.length;
                iArr[0] = i10;
                this.zzh = (long[][]) Array.newInstance(Long.TYPE, iArr);
            }
            this.zzd.remove(zztu);
            this.zzc[((Integer) obj).intValue()] = zzcw;
            if (this.zzd.isEmpty()) {
                zzo(this.zzc[0]);
            }
        }
    }

    public final void zzG(zztq zztq) {
        zzui zzui = (zzui) zztq;
        int i10 = 0;
        while (true) {
            zztu[] zztuArr = this.zzb;
            if (i10 < zztuArr.length) {
                zztuArr[i10].zzG(zzui.zzn(i10));
                i10++;
            } else {
                return;
            }
        }
    }

    public final zztq zzI(zzts zzts, zzxu zzxu, long j10) {
        int length = this.zzb.length;
        zztq[] zztqArr = new zztq[length];
        int zza2 = this.zzc[0].zza(zzts.zza);
        for (int i10 = 0; i10 < length; i10++) {
            zztqArr[i10] = this.zzb[i10].zzI(zzts.zzc(this.zzc[i10].zzf(zza2)), zzxu, j10 - this.zzh[zza2][i10]);
        }
        return new zzui(this.zzj, this.zzh[zza2], zztqArr);
    }

    public final zzbp zzJ() {
        zztu[] zztuArr = this.zzb;
        return zztuArr.length > 0 ? zztuArr[0].zzJ() : zza;
    }

    /* access modifiers changed from: protected */
    public final void zzn(@Nullable zzhk zzhk) {
        super.zzn(zzhk);
        for (int i10 = 0; i10 < this.zzb.length; i10++) {
            zzB(Integer.valueOf(i10), this.zzb[i10]);
        }
    }

    /* access modifiers changed from: protected */
    public final void zzq() {
        super.zzq();
        Arrays.fill(this.zzc, (Object) null);
        this.zzg = -1;
        this.zzi = null;
        this.zzd.clear();
        Collections.addAll(this.zzd, this.zzb);
    }

    public final void zzt(zzbp zzbp) {
        this.zzb[0].zzt(zzbp);
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final /* bridge */ /* synthetic */ zzts zzy(Object obj, zzts zzts) {
        if (((Integer) obj).intValue() == 0) {
            return zzts;
        }
        return null;
    }

    public final void zzz() throws IOException {
        zzuj zzuj = this.zzi;
        if (zzuj == null) {
            super.zzz();
            return;
        }
        throw zzuj;
    }
}
