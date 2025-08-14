package com.google.android.gms.internal.ads;

public final class zzgke extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzgke zzb;
    private int zzd;
    /* access modifiers changed from: private */
    public int zze;
    /* access modifiers changed from: private */
    public zzgqi zzf = zzgqi.zzb;
    private zzgkk zzg;

    static {
        zzgke zzgke = new zzgke();
        zzb = zzgke;
        zzgrq.zzaU(zzgke.class, zzgke);
    }

    private zzgke() {
    }

    public static zzgkd zzc() {
        return (zzgkd) zzb.zzaA();
    }

    public static zzgke zze(zzgqi zzgqi, zzgrc zzgrc) throws zzgsc {
        return (zzgke) zzgrq.zzaG(zzb, zzgqi, zzgrc);
    }

    static /* synthetic */ void zzj(zzgke zzgke, zzgkk zzgkk) {
        zzgkk.getClass();
        zzgke.zzg = zzgkk;
        zzgke.zzd |= 1;
    }

    public final int zza() {
        return this.zze;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\n\u0003ဉ\u0000", new Object[]{"zzd", "zze", "zzf", "zzg"});
        } else if (i11 == 3) {
            return new zzgke();
        } else {
            if (i11 == 4) {
                return new zzgkd((zzgkc) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }

    public final zzgkk zzf() {
        zzgkk zzgkk = this.zzg;
        return zzgkk == null ? zzgkk.zze() : zzgkk;
    }

    public final zzgqi zzg() {
        return this.zzf;
    }
}
