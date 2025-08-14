package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import java.io.IOException;

public final class zztk implements zztq, zztp {
    public final zzts zza;
    private final long zzb;
    private zztu zzc;
    private zztq zzd;
    @Nullable
    private zztp zze;
    private long zzf = C.TIME_UNSET;
    private final zzxu zzg;

    public zztk(zzts zzts, zzxu zzxu, long j10) {
        this.zza = zzts;
        this.zzg = zzxu;
        this.zzb = j10;
    }

    private final long zzv(long j10) {
        long j11 = this.zzf;
        return j11 != C.TIME_UNSET ? j11 : j10;
    }

    public final long zza(long j10, zzlr zzlr) {
        zztq zztq = this.zzd;
        int i10 = zzfk.zza;
        return zztq.zza(j10, zzlr);
    }

    public final long zzb() {
        zztq zztq = this.zzd;
        int i10 = zzfk.zza;
        return zztq.zzb();
    }

    public final long zzc() {
        zztq zztq = this.zzd;
        int i10 = zzfk.zza;
        return zztq.zzc();
    }

    public final long zzd() {
        zztq zztq = this.zzd;
        int i10 = zzfk.zza;
        return zztq.zzd();
    }

    public final long zze(long j10) {
        zztq zztq = this.zzd;
        int i10 = zzfk.zza;
        return zztq.zze(j10);
    }

    public final long zzf(zzxf[] zzxfArr, boolean[] zArr, zzvj[] zzvjArr, boolean[] zArr2, long j10) {
        long j11;
        long j12 = this.zzf;
        if (j12 == C.TIME_UNSET || j10 != this.zzb) {
            j11 = j10;
        } else {
            this.zzf = C.TIME_UNSET;
            j11 = j12;
        }
        zztq zztq = this.zzd;
        int i10 = zzfk.zza;
        return zztq.zzf(zzxfArr, zArr, zzvjArr, zArr2, j11);
    }

    public final /* bridge */ /* synthetic */ void zzg(zzvl zzvl) {
        zztq zztq = (zztq) zzvl;
        zztp zztp = this.zze;
        int i10 = zzfk.zza;
        zztp.zzg(this);
    }

    public final zzvs zzh() {
        zztq zztq = this.zzd;
        int i10 = zzfk.zza;
        return zztq.zzh();
    }

    public final void zzi(zztq zztq) {
        zztp zztp = this.zze;
        int i10 = zzfk.zza;
        zztp.zzi(this);
    }

    public final void zzj(long j10, boolean z10) {
        zztq zztq = this.zzd;
        int i10 = zzfk.zza;
        zztq.zzj(j10, false);
    }

    public final void zzk() throws IOException {
        try {
            zztq zztq = this.zzd;
            if (zztq != null) {
                zztq.zzk();
                return;
            }
            zztu zztu = this.zzc;
            if (zztu != null) {
                zztu.zzz();
            }
        } catch (IOException e10) {
            throw e10;
        }
    }

    public final void zzl(zztp zztp, long j10) {
        this.zze = zztp;
        zztq zztq = this.zzd;
        if (zztq != null) {
            zztq.zzl(this, zzv(this.zzb));
        }
    }

    public final void zzm(long j10) {
        zztq zztq = this.zzd;
        int i10 = zzfk.zza;
        zztq.zzm(j10);
    }

    public final long zzn() {
        return this.zzf;
    }

    public final boolean zzo(long j10) {
        zztq zztq = this.zzd;
        return zztq != null && zztq.zzo(j10);
    }

    public final boolean zzp() {
        zztq zztq = this.zzd;
        return zztq != null && zztq.zzp();
    }

    public final long zzq() {
        return this.zzb;
    }

    public final void zzr(zzts zzts) {
        long zzv = zzv(this.zzb);
        zztu zztu = this.zzc;
        zztu.getClass();
        zztq zzI = zztu.zzI(zzts, this.zzg, zzv);
        this.zzd = zzI;
        if (this.zze != null) {
            zzI.zzl(this, zzv);
        }
    }

    public final void zzs(long j10) {
        this.zzf = j10;
    }

    public final void zzt() {
        zztq zztq = this.zzd;
        if (zztq != null) {
            zztu zztu = this.zzc;
            zztu.getClass();
            zztu.zzG(zztq);
        }
    }

    public final void zzu(zztu zztu) {
        zzdy.zzf(this.zzc == null);
        this.zzc = zztu;
    }
}
