package com.google.android.gms.internal.ads;

public final class zzgkw extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzgkw zzb;
    private int zzd;
    private zzgkz zze;
    /* access modifiers changed from: private */
    public int zzf;

    static {
        zzgkw zzgkw = new zzgkw();
        zzb = zzgkw;
        zzgrq.zzaU(zzgkw.class, zzgkw);
    }

    private zzgkw() {
    }

    public static zzgkv zzc() {
        return (zzgkv) zzb.zzaA();
    }

    public static zzgkw zze() {
        return zzb;
    }

    public static zzgkw zzf(zzgqi zzgqi, zzgrc zzgrc) throws zzgsc {
        return (zzgkw) zzgrq.zzaG(zzb, zzgqi, zzgrc);
    }

    static /* synthetic */ void zzh(zzgkw zzgkw, zzgkz zzgkz) {
        zzgkz.getClass();
        zzgkw.zze = zzgkz;
        zzgkw.zzd |= 1;
    }

    public final int zza() {
        return this.zzf;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b", new Object[]{"zzd", "zze", "zzf"});
        } else if (i11 == 3) {
            return new zzgkw();
        } else {
            if (i11 == 4) {
                return new zzgkv((zzgku) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }

    public final zzgkz zzg() {
        zzgkz zzgkz = this.zze;
        return zzgkz == null ? zzgkz.zze() : zzgkz;
    }
}
