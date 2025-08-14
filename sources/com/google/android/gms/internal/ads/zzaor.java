package com.google.android.gms.internal.ads;

public final class zzaor extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzaor zzb;
    private int zzd;
    private long zze = -1;
    private long zzf = -1;
    private long zzg = -1;
    private long zzh = -1;
    private long zzi = -1;
    private long zzj = -1;
    private long zzk = -1;
    private long zzl = -1;

    static {
        zzaor zzaor = new zzaor();
        zzb = zzaor;
        zzgrq.zzaU(zzaor.class, zzaor);
    }

    private zzaor() {
    }

    public static zzaoq zza() {
        return (zzaoq) zzb.zzaA();
    }

    static /* synthetic */ void zzd(zzaor zzaor, long j10) {
        zzaor.zzd |= 1;
        zzaor.zze = j10;
    }

    static /* synthetic */ void zze(zzaor zzaor, long j10) {
        zzaor.zzd |= 4;
        zzaor.zzg = j10;
    }

    static /* synthetic */ void zzf(zzaor zzaor, long j10) {
        zzaor.zzd |= 8;
        zzaor.zzh = j10;
    }

    static /* synthetic */ void zzg(zzaor zzaor, long j10) {
        zzaor.zzd |= 16;
        zzaor.zzi = j10;
    }

    static /* synthetic */ void zzh(zzaor zzaor, long j10) {
        zzaor.zzd |= 32;
        zzaor.zzj = j10;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဂ\u0006\bဂ\u0007", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl"});
        } else if (i11 == 3) {
            return new zzaor();
        } else {
            if (i11 == 4) {
                return new zzaoq((zzanu) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }
}
