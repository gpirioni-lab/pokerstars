package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;

final class zzkq {
    public final zztq zza;
    public final Object zzb;
    public final zzvj[] zzc;
    public boolean zzd;
    public boolean zze;
    public zzkr zzf;
    public boolean zzg;
    private final boolean[] zzh;
    private final zzlp[] zzi;
    private final zzxl zzj;
    private final zzlf zzk;
    @Nullable
    private zzkq zzl;
    private zzvs zzm = zzvs.zza;
    private zzxm zzn;
    private long zzo;

    public zzkq(zzlp[] zzlpArr, long j10, zzxl zzxl, zzxu zzxu, zzlf zzlf, zzkr zzkr, zzxm zzxm) {
        this.zzi = zzlpArr;
        this.zzo = j10;
        this.zzj = zzxl;
        this.zzk = zzlf;
        zzts zzts = zzkr.zza;
        this.zzb = zzts.zza;
        this.zzf = zzkr;
        this.zzn = zzxm;
        this.zzc = new zzvj[2];
        this.zzh = new boolean[2];
        long j11 = zzkr.zzb;
        long j12 = zzkr.zzd;
        zztq zzp = zzlf.zzp(zzts, zzxu, j11);
        this.zza = j12 != C.TIME_UNSET ? new zzsx(zzp, true, 0, j12) : zzp;
    }

    private final void zzs() {
        if (zzu()) {
            int i10 = 0;
            while (true) {
                zzxm zzxm = this.zzn;
                if (i10 < zzxm.zza) {
                    zzxm.zzb(i10);
                    zzxf zzxf = this.zzn.zzc[i10];
                    i10++;
                } else {
                    return;
                }
            }
        }
    }

    private final void zzt() {
        if (zzu()) {
            int i10 = 0;
            while (true) {
                zzxm zzxm = this.zzn;
                if (i10 < zzxm.zza) {
                    zzxm.zzb(i10);
                    zzxf zzxf = this.zzn.zzc[i10];
                    i10++;
                } else {
                    return;
                }
            }
        }
    }

    private final boolean zzu() {
        return this.zzl == null;
    }

    public final long zza(zzxm zzxm, long j10, boolean z10) {
        return zzb(zzxm, j10, false, new boolean[2]);
    }

    public final long zzb(zzxm zzxm, long j10, boolean z10, boolean[] zArr) {
        boolean z11;
        zzxm zzxm2 = zzxm;
        int i10 = 0;
        while (true) {
            boolean z12 = true;
            if (i10 >= zzxm2.zza) {
                break;
            }
            boolean[] zArr2 = this.zzh;
            if (z10 || !zzxm.zza(this.zzn, i10)) {
                z12 = false;
            }
            zArr2[i10] = z12;
            i10++;
        }
        int i11 = 0;
        while (true) {
            zzlp[] zzlpArr = this.zzi;
            if (i11 >= 2) {
                break;
            }
            zzlpArr[i11].zzb();
            i11++;
        }
        zzs();
        this.zzn = zzxm2;
        zzt();
        long zzf2 = this.zza.zzf(zzxm2.zzc, this.zzh, this.zzc, zArr, j10);
        int i12 = 0;
        while (true) {
            zzlp[] zzlpArr2 = this.zzi;
            if (i12 >= 2) {
                break;
            }
            zzlpArr2[i12].zzb();
            i12++;
        }
        this.zze = false;
        int i13 = 0;
        while (true) {
            zzvj[] zzvjArr = this.zzc;
            if (i13 >= 2) {
                return zzf2;
            }
            if (zzvjArr[i13] != null) {
                zzdy.zzf(zzxm.zzb(i13));
                this.zzi[i13].zzb();
                this.zze = true;
            } else {
                if (zzxm2.zzc[i13] == null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zzdy.zzf(z11);
            }
            i13++;
        }
    }

    public final long zzc() {
        long j10;
        if (!this.zzd) {
            return this.zzf.zzb;
        }
        if (this.zze) {
            j10 = this.zza.zzb();
        } else {
            j10 = Long.MIN_VALUE;
        }
        if (j10 == Long.MIN_VALUE) {
            return this.zzf.zze;
        }
        return j10;
    }

    public final long zzd() {
        if (!this.zzd) {
            return 0;
        }
        return this.zza.zzc();
    }

    public final long zze() {
        return this.zzo;
    }

    public final long zzf() {
        return this.zzf.zzb + this.zzo;
    }

    @Nullable
    public final zzkq zzg() {
        return this.zzl;
    }

    public final zzvs zzh() {
        return this.zzm;
    }

    public final zzxm zzi() {
        return this.zzn;
    }

    public final zzxm zzj(float f10, zzcw zzcw) throws zzil {
        zzxm zzo2 = this.zzj.zzo(this.zzi, this.zzm, this.zzf.zza, zzcw);
        for (zzxf zzxf : zzo2.zzc) {
        }
        return zzo2;
    }

    public final void zzk(long j10) {
        zzdy.zzf(zzu());
        this.zza.zzo(j10 - this.zzo);
    }

    public final void zzl(float f10, zzcw zzcw) throws zzil {
        this.zzd = true;
        this.zzm = this.zza.zzh();
        zzxm zzj2 = zzj(f10, zzcw);
        zzkr zzkr = this.zzf;
        long j10 = zzkr.zzb;
        long j11 = zzkr.zze;
        if (j11 != C.TIME_UNSET && j10 >= j11) {
            j10 = Math.max(0, j11 - 1);
        }
        long zza2 = zza(zzj2, j10, false);
        long j12 = this.zzo;
        zzkr zzkr2 = this.zzf;
        this.zzo = j12 + (zzkr2.zzb - zza2);
        this.zzf = zzkr2.zzb(zza2);
    }

    public final void zzm(long j10) {
        zzdy.zzf(zzu());
        if (this.zzd) {
            this.zza.zzm(j10 - this.zzo);
        }
    }

    public final void zzn() {
        zzs();
        zzlf zzlf = this.zzk;
        zztq zztq = this.zza;
        try {
            if (zztq instanceof zzsx) {
                zzlf.zzi(((zzsx) zztq).zza);
            } else {
                zzlf.zzi(zztq);
            }
        } catch (RuntimeException e10) {
            zzes.zzd("MediaPeriodHolder", "Period release failed.", e10);
        }
    }

    public final void zzo(@Nullable zzkq zzkq) {
        if (zzkq != this.zzl) {
            zzs();
            this.zzl = zzkq;
            zzt();
        }
    }

    public final void zzp(long j10) {
        this.zzo = MediaPeriodQueue.INITIAL_RENDERER_POSITION_OFFSET_US;
    }

    public final void zzq() {
        zztq zztq = this.zza;
        if (zztq instanceof zzsx) {
            long j10 = this.zzf.zzd;
            if (j10 == C.TIME_UNSET) {
                j10 = Long.MIN_VALUE;
            }
            ((zzsx) zztq).zzn(0, j10);
        }
    }

    public final boolean zzr() {
        return this.zzd && (!this.zze || this.zza.zzb() == Long.MIN_VALUE);
    }
}
