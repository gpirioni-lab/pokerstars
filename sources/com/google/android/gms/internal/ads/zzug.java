package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C;
import java.io.IOException;

final class zzug implements zztq, zztp {
    /* access modifiers changed from: private */
    public final zztq zza;
    private final long zzb;
    private zztp zzc;

    public zzug(zztq zztq, long j10) {
        this.zza = zztq;
        this.zzb = j10;
    }

    public final long zza(long j10, zzlr zzlr) {
        return this.zza.zza(j10 - this.zzb, zzlr) + this.zzb;
    }

    public final long zzb() {
        long zzb2 = this.zza.zzb();
        if (zzb2 == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return zzb2 + this.zzb;
    }

    public final long zzc() {
        long zzc2 = this.zza.zzc();
        if (zzc2 == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return zzc2 + this.zzb;
    }

    public final long zzd() {
        long zzd = this.zza.zzd();
        return zzd == C.TIME_UNSET ? C.TIME_UNSET : zzd + this.zzb;
    }

    public final long zze(long j10) {
        return this.zza.zze(j10 - this.zzb) + this.zzb;
    }

    public final long zzf(zzxf[] zzxfArr, boolean[] zArr, zzvj[] zzvjArr, boolean[] zArr2, long j10) {
        zzvj[] zzvjArr2 = zzvjArr;
        zzvj[] zzvjArr3 = new zzvj[zzvjArr2.length];
        int i10 = 0;
        while (true) {
            zzvj zzvj = null;
            if (i10 >= zzvjArr2.length) {
                break;
            }
            zzuh zzuh = (zzuh) zzvjArr2[i10];
            if (zzuh != null) {
                zzvj = zzuh.zzc();
            }
            zzvjArr3[i10] = zzvj;
            i10++;
        }
        long zzf = this.zza.zzf(zzxfArr, zArr, zzvjArr3, zArr2, j10 - this.zzb);
        for (int i11 = 0; i11 < zzvjArr2.length; i11++) {
            zzvj zzvj2 = zzvjArr3[i11];
            if (zzvj2 == null) {
                zzvjArr2[i11] = null;
            } else {
                zzvj zzvj3 = zzvjArr2[i11];
                if (zzvj3 == null || ((zzuh) zzvj3).zzc() != zzvj2) {
                    zzvjArr2[i11] = new zzuh(zzvj2, this.zzb);
                }
            }
        }
        return zzf + this.zzb;
    }

    public final /* bridge */ /* synthetic */ void zzg(zzvl zzvl) {
        zztq zztq = (zztq) zzvl;
        zztp zztp = this.zzc;
        zztp.getClass();
        zztp.zzg(this);
    }

    public final zzvs zzh() {
        return this.zza.zzh();
    }

    public final void zzi(zztq zztq) {
        zztp zztp = this.zzc;
        zztp.getClass();
        zztp.zzi(this);
    }

    public final void zzj(long j10, boolean z10) {
        this.zza.zzj(j10 - this.zzb, false);
    }

    public final void zzk() throws IOException {
        this.zza.zzk();
    }

    public final void zzl(zztp zztp, long j10) {
        this.zzc = zztp;
        this.zza.zzl(this, j10 - this.zzb);
    }

    public final void zzm(long j10) {
        this.zza.zzm(j10 - this.zzb);
    }

    public final boolean zzo(long j10) {
        return this.zza.zzo(j10 - this.zzb);
    }

    public final boolean zzp() {
        return this.zza.zzp();
    }
}
