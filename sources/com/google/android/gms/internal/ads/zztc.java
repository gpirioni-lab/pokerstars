package com.google.android.gms.internal.ads;

public final class zztc implements zzvl {
    protected final zzvl[] zza;

    public zztc(zzvl[] zzvlArr) {
        this.zza = zzvlArr;
    }

    public final long zzb() {
        long j10 = Long.MAX_VALUE;
        for (zzvl zzb : this.zza) {
            long zzb2 = zzb.zzb();
            if (zzb2 != Long.MIN_VALUE) {
                j10 = Math.min(j10, zzb2);
            }
        }
        if (j10 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j10;
    }

    public final long zzc() {
        long j10 = Long.MAX_VALUE;
        for (zzvl zzc : this.zza) {
            long zzc2 = zzc.zzc();
            if (zzc2 != Long.MIN_VALUE) {
                j10 = Math.min(j10, zzc2);
            }
        }
        if (j10 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j10;
    }

    public final void zzm(long j10) {
        for (zzvl zzm : this.zza) {
            zzm.zzm(j10);
        }
    }

    public final boolean zzo(long j10) {
        boolean z10;
        long j11 = j10;
        boolean z11 = false;
        while (true) {
            long zzc = zzc();
            if (zzc == Long.MIN_VALUE) {
                break;
            }
            boolean z12 = false;
            for (zzvl zzvl : this.zza) {
                long zzc2 = zzvl.zzc();
                if (zzc2 == Long.MIN_VALUE || zzc2 > j11) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (zzc2 == zzc || z10) {
                    z12 |= zzvl.zzo(j11);
                }
            }
            z11 |= z12;
            if (!z12) {
                break;
            }
        }
        return z11;
    }

    public final boolean zzp() {
        for (zzvl zzp : this.zza) {
            if (zzp.zzp()) {
                return true;
            }
        }
        return false;
    }
}
