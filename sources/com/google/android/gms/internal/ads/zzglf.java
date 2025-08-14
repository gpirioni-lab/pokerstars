package com.google.android.gms.internal.ads;

public final class zzglf extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzglf zzb;
    private int zzd;
    private zzgli zze;
    /* access modifiers changed from: private */
    public int zzf;

    static {
        zzglf zzglf = new zzglf();
        zzb = zzglf;
        zzgrq.zzaU(zzglf.class, zzglf);
    }

    private zzglf() {
    }

    public static zzgle zzc() {
        return (zzgle) zzb.zzaA();
    }

    public static zzglf zze(zzgqi zzgqi, zzgrc zzgrc) throws zzgsc {
        return (zzglf) zzgrq.zzaG(zzb, zzgqi, zzgrc);
    }

    static /* synthetic */ void zzg(zzglf zzglf, zzgli zzgli) {
        zzgli.getClass();
        zzglf.zze = zzgli;
        zzglf.zzd |= 1;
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
            return new zzglf();
        } else {
            if (i11 == 4) {
                return new zzgle((zzgld) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }

    public final zzgli zzf() {
        zzgli zzgli = this.zze;
        return zzgli == null ? zzgli.zze() : zzgli;
    }
}
