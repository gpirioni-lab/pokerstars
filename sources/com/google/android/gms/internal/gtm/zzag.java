package com.google.android.gms.internal.gtm;

import java.util.List;

public final class zzag extends zzxj implements zzyv {
    public static final zzxh zza;
    /* access modifiers changed from: private */
    public static final zzag zzd;
    private int zze;
    private zzxo zzf = zzxj.zzag();
    private zzxo zzg = zzxj.zzag();
    private zzxo zzh = zzxj.zzag();
    private int zzi;
    private zzxo zzj = zzxj.zzag();
    private int zzk;
    private int zzl;

    static {
        zzag zzag = new zzag();
        zzd = zzag;
        zzxj.zzan(zzag.class, zzag);
        zza = zzxj.zzab(zzam.zzj(), zzag, zzag, (zzxm) null, 101, zzaao.MESSAGE, zzag.class);
    }

    private zzag() {
    }

    public final int zza() {
        return this.zzk;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzxj.zzak(zzd, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0004\u0000\u0001\u0016\u0002\u0016\u0003\u0016\u0004င\u0000\u0005\u0016\u0006င\u0001\u0007င\u0002", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl"});
        } else if (i11 == 3) {
            return new zzag();
        } else {
            if (i11 == 4) {
                return new zzaf((zzn) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzd;
        }
    }

    public final int zzc() {
        return this.zzg.size();
    }

    public final int zzd() {
        return this.zzh.size();
    }

    public final List zzf() {
        return this.zzf;
    }

    public final List zzg() {
        return this.zzg;
    }

    public final List zzh() {
        return this.zzh;
    }

    public final List zzi() {
        return this.zzj;
    }
}
