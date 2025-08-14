package com.google.android.gms.internal.ads;

public final class zzgwg extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzgwg zzb;
    private int zzd;
    private zzgqi zze;
    private zzgqi zzf;
    private byte zzg = 2;

    static {
        zzgwg zzgwg = new zzgwg();
        zzb = zzgwg;
        zzgrq.zzaU(zzgwg.class, zzgwg);
    }

    private zzgwg() {
        zzgqi zzgqi = zzgqi.zzb;
        this.zze = zzgqi;
        this.zzf = zzgqi;
    }

    public static zzgwf zza() {
        return (zzgwf) zzb.zzaA();
    }

    static /* synthetic */ void zzd(zzgwg zzgwg, zzgqi zzgqi) {
        zzgwg.zzd |= 1;
        zzgwg.zze = zzgqi;
    }

    static /* synthetic */ void zze(zzgwg zzgwg, zzgqi zzgqi) {
        zzgwg.zzd |= 2;
        zzgwg.zzf = zzgqi;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzg);
        }
        byte b10 = 1;
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ᔊ\u0000\u0002ည\u0001", new Object[]{"zzd", "zze", "zzf"});
        } else if (i11 == 3) {
            return new zzgwg();
        } else {
            if (i11 == 4) {
                return new zzgwf((zzgvk) null);
            }
            if (i11 == 5) {
                return zzb;
            }
            if (obj == null) {
                b10 = 0;
            }
            this.zzg = b10;
            return null;
        }
    }
}
