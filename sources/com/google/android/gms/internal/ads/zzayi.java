package com.google.android.gms.internal.ads;

public final class zzayi extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzayi zzb;
    private int zzd;
    private String zze = "";
    private zzgrz zzf = zzgrq.zzaN();
    private int zzg = 1000;
    private int zzh = 1000;
    private int zzi = 1000;

    static {
        zzayi zzayi = new zzayi();
        zzb = zzayi;
        zzgrq.zzaU(zzayi.class, zzayi);
    }

    private zzayi() {
    }

    public static zzayi zzc() {
        return zzb;
    }

    static /* synthetic */ void zzd(zzayi zzayi, String str) {
        str.getClass();
        zzayi.zzd |= 1;
        zzayi.zze = str;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            zzgru zzgru = zzayr.zza;
            return zzgrq.zzaR(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003᠌\u0001\u0004᠌\u0002\u0005᠌\u0003", new Object[]{"zzd", "zze", "zzf", zzaye.class, "zzg", zzgru, "zzh", zzgru, "zzi", zzgru});
        } else if (i11 == 3) {
            return new zzayi();
        } else {
            if (i11 == 4) {
                return new zzayh((zzaxl) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }
}
