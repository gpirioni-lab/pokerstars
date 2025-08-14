package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;

public final class zzva extends zzst implements zzur {
    private final zzgh zza;
    private final zzqz zzb;
    private final int zzc;
    private boolean zzd = true;
    private long zze = C.TIME_UNSET;
    private boolean zzf;
    private boolean zzg;
    @Nullable
    private zzhk zzh;
    private zzbp zzi;
    private final zzux zzj;
    private final zzxy zzk;

    /* synthetic */ zzva(zzbp zzbp, zzgh zzgh, zzux zzux, zzqz zzqz, zzxy zzxy, int i10, zzuz zzuz) {
        this.zzi = zzbp;
        this.zza = zzgh;
        this.zzj = zzux;
        this.zzb = zzqz;
        this.zzk = zzxy;
        this.zzc = i10;
    }

    private final void zzw() {
        zzbf zzbf;
        zzcw zzcw;
        long j10 = this.zze;
        boolean z10 = this.zzf;
        boolean z11 = this.zzg;
        zzbp zzJ = zzJ();
        if (z11) {
            zzbf = zzJ.zzf;
        } else {
            zzbf = null;
        }
        zzvn zzvn = r1;
        boolean z12 = z10;
        long j11 = j10;
        zzvn zzvn2 = new zzvn(C.TIME_UNSET, C.TIME_UNSET, C.TIME_UNSET, j10, j11, 0, 0, z12, false, false, (Object) null, zzJ, zzbf);
        if (this.zzd) {
            zzcw = new zzuw(this, zzvn);
        } else {
            zzcw = zzvn;
        }
        zzo(zzcw);
    }

    public final void zzG(zztq zztq) {
        ((zzuv) zztq).zzM();
    }

    public final zztq zzI(zzts zzts, zzxu zzxu, long j10) {
        zzgi zza2 = this.zza.zza();
        zzhk zzhk = this.zzh;
        if (zzhk != null) {
            zza2.zzf(zzhk);
        }
        zzbi zzbi = zzJ().zzd;
        zzbi.getClass();
        Uri uri = zzbi.zzb;
        zzux zzux = this.zzj;
        zzb();
        return new zzuv(uri, zza2, new zzsv(zzux.zza), this.zzb, zzc(zzts), this.zzk, zze(zzts), this, zzxu, (String) null, this.zzc);
    }

    public final synchronized zzbp zzJ() {
        return this.zzi;
    }

    public final void zza(long j10, boolean z10, boolean z11) {
        if (j10 == C.TIME_UNSET) {
            j10 = this.zze;
        }
        if (this.zzd || this.zze != j10 || this.zzf != z10 || this.zzg != z11) {
            this.zze = j10;
            this.zzf = z10;
            this.zzg = z11;
            this.zzd = false;
            zzw();
        }
    }

    /* access modifiers changed from: protected */
    public final void zzn(@Nullable zzhk zzhk) {
        this.zzh = zzhk;
        Looper.myLooper().getClass();
        zzb();
        zzw();
    }

    /* access modifiers changed from: protected */
    public final void zzq() {
    }

    public final synchronized void zzt(zzbp zzbp) {
        this.zzi = zzbp;
    }

    public final void zzz() {
    }
}
