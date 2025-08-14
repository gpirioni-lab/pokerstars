package com.google.android.gms.internal.ads;

public final class zzazs extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzazs zzb;
    private int zzd;
    private zzgrz zze = zzgrq.zzaN();
    private int zzf;
    private int zzg;
    private long zzh;
    private String zzi = "";
    private String zzj = "";
    private long zzk;
    private int zzl;

    static {
        zzazs zzazs = new zzazs();
        zzb = zzazs;
        zzgrq.zzaU(zzazs.class, zzazs);
    }

    private zzazs() {
    }

    public static zzazo zza() {
        return (zzazo) zzb.zzaA();
    }

    static /* synthetic */ void zzd(zzazs zzazs, Iterable iterable) {
        zzgrz zzgrz = zzazs.zze;
        if (!zzgrz.zzc()) {
            zzazs.zze = zzgrq.zzaO(zzgrz);
        }
        zzgpr.zzav(iterable, zzazs.zze);
    }

    static /* synthetic */ void zze(zzazs zzazs, int i10) {
        zzazs.zzd |= 1;
        zzazs.zzf = i10;
    }

    static /* synthetic */ void zzf(zzazs zzazs, int i10) {
        zzazs.zzd |= 2;
        zzazs.zzg = i10;
    }

    static /* synthetic */ void zzg(zzazs zzazs, long j10) {
        zzazs.zzd |= 4;
        zzazs.zzh = j10;
    }

    static /* synthetic */ void zzh(zzazs zzazs, String str) {
        str.getClass();
        zzazs.zzd |= 8;
        zzazs.zzi = str;
    }

    static /* synthetic */ void zzi(zzazs zzazs, String str) {
        str.getClass();
        zzazs.zzd |= 16;
        zzazs.zzj = str;
    }

    static /* synthetic */ void zzj(zzazs zzazs, long j10) {
        zzazs.zzd |= 32;
        zzazs.zzk = j10;
    }

    static /* synthetic */ void zzk(zzazs zzazs, int i10) {
        zzazs.zzd |= 64;
        zzazs.zzl = i10;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001\u001b\u0002င\u0000\u0003င\u0001\u0004ဂ\u0002\u0005ဈ\u0003\u0006ဈ\u0004\u0007ဂ\u0005\bင\u0006", new Object[]{"zzd", "zze", zzazn.class, "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl"});
        } else if (i11 == 3) {
            return new zzazs();
        } else {
            if (i11 == 4) {
                return new zzazo((zzaxl) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }
}
