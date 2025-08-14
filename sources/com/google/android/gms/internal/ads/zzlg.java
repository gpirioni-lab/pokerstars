package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import java.util.List;

final class zzlg {
    private static final zzts zzt = new zzts(new Object());
    public final zzcw zza;
    public final zzts zzb;
    public final long zzc;
    public final long zzd;
    public final int zze;
    @Nullable
    public final zzil zzf;
    public final boolean zzg;
    public final zzvs zzh;
    public final zzxm zzi;
    public final List zzj;
    public final zzts zzk;
    public final boolean zzl;
    public final int zzm;
    public final zzch zzn;
    public final boolean zzo;
    public volatile long zzp;
    public volatile long zzq;
    public volatile long zzr;
    public volatile long zzs;

    public zzlg(zzcw zzcw, zzts zzts, long j10, long j11, int i10, @Nullable zzil zzil, boolean z10, zzvs zzvs, zzxm zzxm, List list, zzts zzts2, boolean z11, int i11, zzch zzch, long j12, long j13, long j14, long j15, boolean z12) {
        this.zza = zzcw;
        this.zzb = zzts;
        this.zzc = j10;
        this.zzd = j11;
        this.zze = i10;
        this.zzf = zzil;
        this.zzg = z10;
        this.zzh = zzvs;
        this.zzi = zzxm;
        this.zzj = list;
        this.zzk = zzts2;
        this.zzl = z11;
        this.zzm = i11;
        this.zzn = zzch;
        this.zzp = j12;
        this.zzq = j13;
        this.zzr = j14;
        this.zzs = j15;
        this.zzo = z12;
    }

    public static zzlg zzi(zzxm zzxm) {
        zzcw zzcw = zzcw.zza;
        zzts zzts = zzt;
        return new zzlg(zzcw, zzts, C.TIME_UNSET, 0, 1, (zzil) null, false, zzvs.zza, zzxm, zzfud.zzl(), zzts, false, 0, zzch.zza, 0, 0, 0, 0, false);
    }

    public static zzts zzj() {
        return zzt;
    }

    public final long zza() {
        long j10;
        long j11;
        if (!zzk()) {
            return this.zzr;
        }
        do {
            j10 = this.zzs;
            j11 = this.zzr;
        } while (j10 != this.zzs);
        return zzfk.zzp(zzfk.zzr(j11) + ((long) (((float) (SystemClock.elapsedRealtime() - j10)) * this.zzn.zzc)));
    }

    public final zzlg zzb() {
        return new zzlg(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzi, this.zzj, this.zzk, this.zzl, this.zzm, this.zzn, this.zzp, this.zzq, zza(), SystemClock.elapsedRealtime(), this.zzo);
    }

    public final zzlg zzc(zzts zzts) {
        zzcw zzcw = this.zza;
        return new zzlg(zzcw, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzi, this.zzj, zzts, this.zzl, this.zzm, this.zzn, this.zzp, this.zzq, this.zzr, this.zzs, this.zzo);
    }

    public final zzlg zzd(zzts zzts, long j10, long j11, long j12, long j13, zzvs zzvs, zzxm zzxm, List list) {
        long j14 = j10;
        zzvs zzvs2 = zzvs;
        zzxm zzxm2 = zzxm;
        List list2 = list;
        zzcw zzcw = this.zza;
        return new zzlg(zzcw, zzts, j11, j12, this.zze, this.zzf, this.zzg, zzvs2, zzxm2, list2, this.zzk, this.zzl, this.zzm, this.zzn, this.zzp, j13, j14, SystemClock.elapsedRealtime(), this.zzo);
    }

    public final zzlg zze(boolean z10, int i10) {
        zzcw zzcw = this.zza;
        return new zzlg(zzcw, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzi, this.zzj, this.zzk, z10, i10, this.zzn, this.zzp, this.zzq, this.zzr, this.zzs, this.zzo);
    }

    public final zzlg zzf(@Nullable zzil zzil) {
        zzcw zzcw = this.zza;
        return new zzlg(zzcw, this.zzb, this.zzc, this.zzd, this.zze, zzil, this.zzg, this.zzh, this.zzi, this.zzj, this.zzk, this.zzl, this.zzm, this.zzn, this.zzp, this.zzq, this.zzr, this.zzs, this.zzo);
    }

    public final zzlg zzg(int i10) {
        zzcw zzcw = this.zza;
        return new zzlg(zzcw, this.zzb, this.zzc, this.zzd, i10, this.zzf, this.zzg, this.zzh, this.zzi, this.zzj, this.zzk, this.zzl, this.zzm, this.zzn, this.zzp, this.zzq, this.zzr, this.zzs, this.zzo);
    }

    public final zzlg zzh(zzcw zzcw) {
        return new zzlg(zzcw, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzi, this.zzj, this.zzk, this.zzl, this.zzm, this.zzn, this.zzp, this.zzq, this.zzr, this.zzs, this.zzo);
    }

    public final boolean zzk() {
        return this.zze == 3 && this.zzl && this.zzm == 0;
    }
}
