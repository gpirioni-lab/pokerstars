package com.google.android.gms.internal.gtm;

import java.util.List;

public final class zzae extends zzxj implements zzyv {
    /* access modifiers changed from: private */
    public static final zzae zza;
    private zzxo zzd = zzxj.zzag();
    private zzxo zze = zzxj.zzag();
    private zzxo zzf = zzxj.zzag();
    private zzxo zzg = zzxj.zzag();
    private zzxo zzh = zzxj.zzag();
    private zzxo zzi = zzxj.zzag();
    private zzxo zzj = zzxj.zzag();
    private zzxo zzk = zzxj.zzag();
    private zzxo zzl = zzxj.zzag();
    private zzxo zzm = zzxj.zzag();

    static {
        zzae zzae = new zzae();
        zza = zzae;
        zzxj.zzan(zzae.class, zzae);
    }

    private zzae() {
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzxj.zzak(zza, "\u0001\n\u0000\u0000\u0001\n\n\u0000\n\u0000\u0001\u0016\u0002\u0016\u0003\u0016\u0004\u0016\u0005\u0016\u0006\u0016\u0007\u0016\b\u0016\t\u0016\n\u0016", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm"});
        } else if (i11 == 3) {
            return new zzae();
        } else {
            if (i11 == 4) {
                return new zzad((zzn) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zza;
        }
    }

    public final List zzc() {
        return this.zzj;
    }

    public final List zzd() {
        return this.zzl;
    }

    public final List zze() {
        return this.zzf;
    }

    public final List zzf() {
        return this.zzh;
    }

    public final List zzg() {
        return this.zze;
    }

    public final List zzh() {
        return this.zzd;
    }

    public final List zzi() {
        return this.zzk;
    }

    public final List zzj() {
        return this.zzm;
    }

    public final List zzk() {
        return this.zzg;
    }

    public final List zzl() {
        return this.zzi;
    }
}
