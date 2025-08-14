package com.google.android.gms.internal.ads;

public final class zzaym extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzaym zzb;
    private int zzd;
    private String zze = "";
    private zzbac zzf;
    private int zzg;
    private zzbae zzh;
    private int zzi;
    private int zzj = 1000;
    private int zzk = 1000;
    private int zzl = 1000;

    static {
        zzaym zzaym = new zzaym();
        zzb = zzaym;
        zzgrq.zzaU(zzaym.class, zzaym);
    }

    private zzaym() {
    }

    public static zzaym zzc() {
        return zzb;
    }

    static /* synthetic */ void zzd(zzaym zzaym, String str) {
        zzaym.zzd |= 1;
        zzaym.zze = str;
    }

    static /* synthetic */ void zze(zzaym zzaym, zzbae zzbae) {
        zzbae.getClass();
        zzaym.zzh = zzbae;
        zzaym.zzd |= 8;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            zzgru zzgru = zzayr.zza;
            return zzgrq.zzaR(zzb, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဉ\u0001\u0003င\u0002\u0004ဉ\u0003\u0005င\u0004\u0006᠌\u0005\u0007᠌\u0006\b᠌\u0007", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", zzgru, "zzk", zzgru, "zzl", zzgru});
        } else if (i11 == 3) {
            return new zzaym();
        } else {
            if (i11 == 4) {
                return new zzayl((zzaxl) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }
}
