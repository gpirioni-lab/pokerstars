package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.util.Comparator;

final class zzkp implements Comparator {
    final /* synthetic */ zzrc zza;
    final /* synthetic */ zzie zzb;

    zzkp(zzks zzks, zzrc zzrc, zzie zzie) {
        this.zza = zzrc;
        this.zzb = zzie;
    }

    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        zzqz zzqz = (zzqz) obj;
        zzqz zzqz2 = (zzqz) obj2;
        if (zzqz == null) {
            if (zzqz2 != null) {
                return 1;
            }
            return 0;
        } else if (zzqz2 == null) {
            return -1;
        } else {
            zzqz zzd = this.zza.zzi().zzd(this.zzb, zzqz, zzqz2);
            Preconditions.checkState(zzd instanceof zzrb);
            return (int) ((zzrb) zzd).zzi().doubleValue();
        }
    }
}
