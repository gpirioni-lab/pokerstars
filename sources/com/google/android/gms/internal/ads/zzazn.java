package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.List;

public final class zzazn extends zzgrq implements zzgtb {
    private static final zzgrw zzb = new zzazl();
    /* access modifiers changed from: private */
    public static final zzazn zzd;
    private int zze;
    private long zzf;
    private int zzg;
    private long zzh;
    private long zzi;
    private zzgrv zzj = zzgrq.zzaJ();
    private zzazi zzk;
    private int zzl;
    private int zzm;
    private int zzn;
    private int zzo;
    private int zzp;
    private int zzq;
    private long zzr;

    static {
        zzazn zzazn = new zzazn();
        zzd = zzazn;
        zzgrq.zzaU(zzazn.class, zzazn);
    }

    private zzazn() {
    }

    static /* synthetic */ void zzA(zzazn zzazn, int i10) {
        zzazn.zzm = i10 - 1;
        zzazn.zze |= 64;
    }

    static /* synthetic */ void zzB(zzazn zzazn, int i10) {
        zzazn.zzn = i10 - 1;
        zzazn.zze |= 128;
    }

    static /* synthetic */ void zzC(zzazn zzazn, int i10) {
        zzazn.zzp = i10 - 1;
        zzazn.zze |= 512;
    }

    public static zzazm zzg() {
        return (zzazm) zzd.zzaA();
    }

    public static zzazn zzi(byte[] bArr) throws zzgsc {
        return (zzazn) zzgrq.zzaF(zzd, bArr);
    }

    static /* synthetic */ void zzl(zzazn zzazn, long j10) {
        zzazn.zze |= 1;
        zzazn.zzf = j10;
    }

    static /* synthetic */ void zzm(zzazn zzazn, long j10) {
        zzazn.zze |= 4;
        zzazn.zzh = j10;
    }

    static /* synthetic */ void zzn(zzazn zzazn, long j10) {
        zzazn.zze |= 8;
        zzazn.zzi = j10;
    }

    static /* synthetic */ void zzo(zzazn zzazn, Iterable iterable) {
        zzgrv zzgrv = zzazn.zzj;
        if (!zzgrv.zzc()) {
            zzazn.zzj = zzgrq.zzaK(zzgrv);
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            zzazn.zzj.zzh(((zzayc) it.next()).zza());
        }
    }

    static /* synthetic */ void zzp(zzazn zzazn, zzazi zzazi) {
        zzazi.getClass();
        zzazn.zzk = zzazi;
        zzazn.zze |= 16;
    }

    static /* synthetic */ void zzq(zzazn zzazn, int i10) {
        zzazn.zze |= 256;
        zzazn.zzo = i10;
    }

    static /* synthetic */ void zzr(zzazn zzazn, zzazr zzazr) {
        zzazn.zzq = zzazr.zza();
        zzazn.zze |= 1024;
    }

    static /* synthetic */ void zzs(zzazn zzazn, long j10) {
        zzazn.zze |= 2048;
        zzazn.zzr = j10;
    }

    static /* synthetic */ void zzy(zzazn zzazn, int i10) {
        zzazn.zzg = i10 - 1;
        zzazn.zze |= 2;
    }

    static /* synthetic */ void zzz(zzazn zzazn, int i10) {
        zzazn.zzl = i10 - 1;
        zzazn.zze |= 32;
    }

    public final int zza() {
        return this.zzo;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            zzgru zzgru = zzayr.zza;
            return zzgrq.zzaR(zzd, "\u0001\r\u0000\u0001\u0001\r\r\u0000\u0001\u0000\u0001ဂ\u0000\u0002᠌\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005ࠞ\u0006ဉ\u0004\u0007᠌\u0005\b᠌\u0006\t᠌\u0007\nင\b\u000b᠌\t\f᠌\n\rဂ\u000b", new Object[]{"zze", "zzf", "zzg", zzgru, "zzh", "zzi", "zzj", zzayb.zza, "zzk", "zzl", zzgru, "zzm", zzgru, "zzn", zzgru, "zzo", "zzp", zzgru, "zzq", zzazq.zza, "zzr"});
        } else if (i11 == 3) {
            return new zzazn();
        } else {
            if (i11 == 4) {
                return new zzazm((zzaxl) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzd;
        }
    }

    public final long zzc() {
        return this.zzi;
    }

    public final long zzd() {
        return this.zzh;
    }

    public final long zze() {
        return this.zzf;
    }

    public final zzazi zzf() {
        zzazi zzazi = this.zzk;
        return zzazi == null ? zzazi.zzd() : zzazi;
    }

    public final zzazr zzj() {
        zzazr zzb2 = zzazr.zzb(this.zzq);
        return zzb2 == null ? zzazr.UNSPECIFIED : zzb2;
    }

    public final List zzk() {
        return new zzgrx(this.zzj, zzb);
    }

    public final int zzt() {
        int zza = zzays.zza(this.zzm);
        if (zza == 0) {
            return 1;
        }
        return zza;
    }

    public final int zzu() {
        int zza = zzays.zza(this.zzn);
        if (zza == 0) {
            return 1;
        }
        return zza;
    }

    public final int zzv() {
        int zza = zzays.zza(this.zzp);
        if (zza == 0) {
            return 1;
        }
        return zza;
    }

    public final int zzw() {
        int zza = zzays.zza(this.zzg);
        if (zza == 0) {
            return 1;
        }
        return zza;
    }

    public final int zzx() {
        int zza = zzays.zza(this.zzl);
        if (zza == 0) {
            return 1;
        }
        return zza;
    }
}
