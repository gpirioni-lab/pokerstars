package com.google.android.gms.internal.ads;

public final class zzbaz extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzbaz zzb;
    private int zzd;
    private boolean zze;
    private int zzf;

    static {
        zzbaz zzbaz = new zzbaz();
        zzb = zzbaz;
        zzgrq.zzaU(zzbaz.class, zzbaz);
    }

    private zzbaz() {
    }

    public static zzbay zza() {
        return (zzbay) zzb.zzaA();
    }

    static /* synthetic */ void zzd(zzbaz zzbaz, boolean z10) {
        zzbaz.zzd |= 1;
        zzbaz.zze = z10;
    }

    static /* synthetic */ void zze(zzbaz zzbaz, int i10) {
        zzbaz.zzd |= 2;
        zzbaz.zzf = i10;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002င\u0001", new Object[]{"zzd", "zze", "zzf"});
        } else if (i11 == 3) {
            return new zzbaz();
        } else {
            if (i11 == 4) {
                return new zzbay((zzaxl) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }

    public final boolean zzf() {
        return this.zze;
    }
}
