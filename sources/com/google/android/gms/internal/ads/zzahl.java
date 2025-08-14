package com.google.android.gms.internal.ads;

import java.math.BigInteger;

final class zzahl implements zzaca {
    final /* synthetic */ zzahm zza;

    /* synthetic */ zzahl(zzahm zzahm, zzahk zzahk) {
        this.zza = zzahm;
    }

    public final long zze() {
        zzahm zzahm = this.zza;
        return zzahm.zzd.zzf(zzahm.zzf);
    }

    public final zzaby zzg(long j10) {
        zzahm zzahm = this.zza;
        long zzg = zzahm.zzd.zzg(j10);
        long zzb = zzahm.zzb;
        BigInteger valueOf = BigInteger.valueOf(zzg);
        zzahm zzahm2 = this.zza;
        long longValue = zzb + valueOf.multiply(BigInteger.valueOf(zzahm2.zzc - zzahm2.zzb)).divide(BigInteger.valueOf(this.zza.zzf)).longValue();
        zzahm zzahm3 = this.zza;
        zzacb zzacb = new zzacb(j10, Math.max(zzahm3.zzb, Math.min(longValue - 30000, zzahm3.zzc - 1)));
        return new zzaby(zzacb, zzacb);
    }

    public final boolean zzh() {
        return true;
    }
}
