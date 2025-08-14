package com.google.android.gms.internal.ads;

public final class zzfic extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzfic zzb;
    /* access modifiers changed from: private */
    public zzgrz zzd = zzgrq.zzaN();

    static {
        zzfic zzfic = new zzfic();
        zzb = zzfic;
        zzgrq.zzaU(zzfic.class, zzfic);
    }

    private zzfic() {
    }

    public static zzfhz zzc() {
        return (zzfhz) zzb.zzaA();
    }

    static /* synthetic */ void zzf(zzfic zzfic, zzfib zzfib) {
        zzfib.getClass();
        zzgrz zzgrz = zzfic.zzd;
        if (!zzgrz.zzc()) {
            zzfic.zzd = zzgrq.zzaO(zzgrz);
        }
        zzfic.zzd.add(zzfib);
    }

    public final int zza() {
        return this.zzd.size();
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", zzfib.class});
        } else if (i11 == 3) {
            return new zzfic();
        } else {
            if (i11 == 4) {
                return new zzfhz((zzfhy) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }
}
