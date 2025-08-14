package com.google.android.gms.internal.ads;

public final class zzglc extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzglc zzb;
    private int zzd;
    /* access modifiers changed from: private */
    public int zze;
    private zzgli zzf;
    /* access modifiers changed from: private */
    public zzgqi zzg = zzgqi.zzb;

    static {
        zzglc zzglc = new zzglc();
        zzb = zzglc;
        zzgrq.zzaU(zzglc.class, zzglc);
    }

    private zzglc() {
    }

    public static zzglb zzc() {
        return (zzglb) zzb.zzaA();
    }

    public static zzglc zze(zzgqi zzgqi, zzgrc zzgrc) throws zzgsc {
        return (zzglc) zzgrq.zzaG(zzb, zzgqi, zzgrc);
    }

    static /* synthetic */ void zzi(zzglc zzglc, zzgli zzgli) {
        zzgli.getClass();
        zzglc.zzf = zzgli;
        zzglc.zzd |= 1;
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
            return zzgrq.zzaR(zzb, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zzd", "zze", "zzf", "zzg"});
        } else if (i11 == 3) {
            return new zzglc();
        } else {
            if (i11 == 4) {
                return new zzglb((zzgla) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }

    public final zzgli zzf() {
        zzgli zzgli = this.zzf;
        return zzgli == null ? zzgli.zze() : zzgli;
    }

    public final zzgqi zzg() {
        return this.zzg;
    }
}
