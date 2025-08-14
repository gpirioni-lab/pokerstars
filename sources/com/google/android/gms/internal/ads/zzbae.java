package com.google.android.gms.internal.ads;

public final class zzbae extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzbae zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        zzbae zzbae = new zzbae();
        zzb = zzbae;
        zzgrq.zzaU(zzbae.class, zzbae);
    }

    private zzbae() {
    }

    public static zzbad zza() {
        return (zzbad) zzb.zzaA();
    }

    static /* synthetic */ void zzd(zzbae zzbae, int i10) {
        zzbae.zzd |= 1;
        zzbae.zze = i10;
    }

    static /* synthetic */ void zze(zzbae zzbae, int i10) {
        zzbae.zzd |= 2;
        zzbae.zzf = i10;
    }

    static /* synthetic */ void zzf(zzbae zzbae, int i10) {
        zzbae.zzd |= 4;
        zzbae.zzg = i10;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        } else if (i11 == 3) {
            return new zzbae();
        } else {
            if (i11 == 4) {
                return new zzbad((zzaxl) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }
}
