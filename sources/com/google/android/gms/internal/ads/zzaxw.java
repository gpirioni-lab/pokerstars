package com.google.android.gms.internal.ads;

public final class zzaxw extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzaxw zzb;
    private int zzd;
    private boolean zze;
    private int zzf;

    static {
        zzaxw zzaxw = new zzaxw();
        zzb = zzaxw;
        zzgrq.zzaU(zzaxw.class, zzaxw);
    }

    private zzaxw() {
    }

    public static zzaxv zza() {
        return (zzaxv) zzb.zzaA();
    }

    public static zzaxw zzd() {
        return zzb;
    }

    static /* synthetic */ void zze(zzaxw zzaxw, boolean z10) {
        zzaxw.zzd |= 1;
        zzaxw.zze = z10;
    }

    static /* synthetic */ void zzf(zzaxw zzaxw, int i10) {
        zzaxw.zzd |= 2;
        zzaxw.zzf = i10;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဋ\u0001", new Object[]{"zzd", "zze", "zzf"});
        } else if (i11 == 3) {
            return new zzaxw();
        } else {
            if (i11 == 4) {
                return new zzaxv((zzaxl) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }
}
