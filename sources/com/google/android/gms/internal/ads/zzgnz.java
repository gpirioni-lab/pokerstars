package com.google.android.gms.internal.ads;

@Deprecated
public final class zzgnz extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzgnz zzb;
    private String zzd = "";
    private zzgrz zze = zzgrq.zzaN();

    static {
        zzgnz zzgnz = new zzgnz();
        zzb = zzgnz;
        zzgrq.zzaU(zzgnz.class, zzgnz);
    }

    private zzgnz() {
    }

    public static zzgnz zzc() {
        return zzb;
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002\u001b", new Object[]{"zzd", "zze", zzgmy.class});
        } else if (i11 == 3) {
            return new zzgnz();
        } else {
            if (i11 == 4) {
                return new zzgny((zzgnx) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }
}
