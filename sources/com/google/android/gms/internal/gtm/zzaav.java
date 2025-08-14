package com.google.android.gms.internal.gtm;

import com.pokerstars.mpbba.impl.styler.StyleConstants;

public final class zzaav extends zzxj implements zzyv {
    /* access modifiers changed from: private */
    public static final zzaav zza;
    private int zzd;
    private int zze;
    private String zzf = StyleConstants.SpecialSymbols.WILD_CARD;

    static {
        zzaav zzaav = new zzaav();
        zza = zzaav;
        zzxj.zzan(zzaav.class, zzaav);
    }

    private zzaav() {
    }

    public static zzaav zze() {
        return zza;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzxj.zzak(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", zzaax.zza, "zzf"});
        } else if (i11 == 3) {
            return new zzaav();
        } else {
            if (i11 == 4) {
                return new zzaau((zzaat) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zza;
        }
    }
}
