package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public final class zzgnd extends zzgrq implements zzgtb {
    /* access modifiers changed from: private */
    public static final zzgnd zzb;
    /* access modifiers changed from: private */
    public int zzd;
    private zzgrz zze = zzgrq.zzaN();

    static {
        zzgnd zzgnd = new zzgnd();
        zzb = zzgnd;
        zzgrq.zzaU(zzgnd.class, zzgnd);
    }

    private zzgnd() {
    }

    public static zzgna zzd() {
        return (zzgna) zzb.zzaA();
    }

    public static zzgnd zzg(InputStream inputStream, zzgrc zzgrc) throws IOException {
        return (zzgnd) zzgrq.zzaH(zzb, inputStream, zzgrc);
    }

    static /* synthetic */ void zzj(zzgnd zzgnd, zzgnc zzgnc) {
        zzgnc.getClass();
        zzgrz zzgrz = zzgnd.zze;
        if (!zzgrz.zzc()) {
            zzgnd.zze = zzgrq.zzaO(zzgrz);
        }
        zzgnd.zze.add(zzgnc);
    }

    public final int zza() {
        return this.zze.size();
    }

    /* access modifiers changed from: protected */
    public final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzgrq.zzaR(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"zzd", "zze", zzgnc.class});
        } else if (i11 == 3) {
            return new zzgnd();
        } else {
            if (i11 == 4) {
                return new zzgna((zzgmz) null);
            }
            if (i11 != 5) {
                return null;
            }
            return zzb;
        }
    }

    public final int zzc() {
        return this.zzd;
    }

    public final zzgnc zze(int i10) {
        return (zzgnc) this.zze.get(i10);
    }

    public final List zzh() {
        return this.zze;
    }
}
