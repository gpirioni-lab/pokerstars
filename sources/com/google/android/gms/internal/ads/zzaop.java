package com.google.android.gms.internal.ads;

public final class zzaop extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzaop zzb;
    private int zzd;
    private long zze = -1;
    private long zzf = -1;
    private long zzg = -1;
    private long zzh = -1;
    private long zzi = -1;
    private long zzj = -1;
    private int zzk = 1000;
    private long zzl = -1;
    private long zzm = -1;
    private long zzn = -1;
    private int zzo = 1000;
    private long zzp = -1;
    private long zzq = -1;
    private long zzr = -1;
    private long zzs = -1;
    private long zzt;
    private long zzu;
    private long zzv = -1;
    private long zzw = -1;
    private long zzx = -1;
    private long zzy = -1;

    static {
        zzaop zzaop = new zzaop();
        zzb = zzaop;
        zzgrq.zzaU(zzaop.class, zzaop);
    }

    private zzaop() {
    }

    public static zzaoo zza() {
        return (zzaoo) zzb.zzaA();
    }

    static /* synthetic */ void zzd(zzaop zzaop, long j10) {
        zzaop.zzd |= 1;
        zzaop.zze = j10;
    }

    static /* synthetic */ void zze(zzaop zzaop, long j10) {
        zzaop.zzd |= 2;
        zzaop.zzf = j10;
    }

    static /* synthetic */ void zzf(zzaop zzaop, long j10) {
        zzaop.zzd |= 4;
        zzaop.zzg = j10;
    }

    static /* synthetic */ void zzg(zzaop zzaop, long j10) {
        zzaop.zzd |= 8;
        zzaop.zzh = j10;
    }

    static /* synthetic */ void zzh(zzaop zzaop) {
        zzaop.zzd &= -9;
        zzaop.zzh = -1;
    }

    static /* synthetic */ void zzi(zzaop zzaop, long j10) {
        zzaop.zzd |= 16;
        zzaop.zzi = j10;
    }

    static /* synthetic */ void zzj(zzaop zzaop, long j10) {
        zzaop.zzd |= 32;
        zzaop.zzj = j10;
    }

    static /* synthetic */ void zzk(zzaop zzaop, long j10) {
        zzaop.zzd |= 128;
        zzaop.zzl = j10;
    }

    static /* synthetic */ void zzl(zzaop zzaop, long j10) {
        zzaop.zzd |= 256;
        zzaop.zzm = j10;
    }

    static /* synthetic */ void zzm(zzaop zzaop, long j10) {
        zzaop.zzd |= 512;
        zzaop.zzn = j10;
    }

    static /* synthetic */ void zzn(zzaop zzaop, long j10) {
        zzaop.zzd |= 2048;
        zzaop.zzp = j10;
    }

    static /* synthetic */ void zzo(zzaop zzaop, long j10) {
        zzaop.zzd |= 4096;
        zzaop.zzq = j10;
    }

    static /* synthetic */ void zzp(zzaop zzaop, long j10) {
        zzaop.zzd |= 8192;
        zzaop.zzr = j10;
    }

    static /* synthetic */ void zzq(zzaop zzaop, long j10) {
        zzaop.zzd |= 16384;
        zzaop.zzs = j10;
    }

    static /* synthetic */ void zzr(zzaop zzaop, long j10) {
        zzaop.zzd |= 32768;
        zzaop.zzt = j10;
    }

    static /* synthetic */ void zzs(zzaop zzaop, long j10) {
        zzaop.zzd |= 65536;
        zzaop.zzu = j10;
    }

    static /* synthetic */ void zzt(zzaop zzaop, long j10) {
        zzaop.zzd |= 131072;
        zzaop.zzv = j10;
    }

    static /* synthetic */ void zzu(zzaop zzaop, long j10) {
        zzaop.zzd |= 262144;
        zzaop.zzw = j10;
    }

    static /* synthetic */ void zzv(zzaop zzaop, int i10) {
        zzaop.zzk = i10 - 1;
        zzaop.zzd |= 64;
    }

    static /* synthetic */ void zzw(zzaop zzaop, int i10) {
        zzaop.zzo = i10 - 1;
        zzaop.zzd |= 1024;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            zzgru zzgru = zzaoy.zza;
            return zzgrq.zzaR(zzb, "\u0001\u0015\u0000\u0001\u0001\u0015\u0015\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007᠌\u0006\bဂ\u0007\tဂ\b\nဂ\t\u000b᠌\n\fဂ\u000b\rဂ\f\u000eဂ\r\u000fဂ\u000e\u0010ဂ\u000f\u0011ဂ\u0010\u0012ဂ\u0011\u0013ဂ\u0012\u0014ဂ\u0013\u0015ဂ\u0014", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", zzgru, "zzl", "zzm", "zzn", "zzo", zzgru, "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy"});
        } else if (i11 == 3) {
            return new zzaop();
        } else {
            if (i11 == 4) {
                return new zzaoo((zzanu) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }
}
